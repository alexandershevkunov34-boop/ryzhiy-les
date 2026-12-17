package rfcrt;

import org.lwjgl.glfw.GLFW;
import static org.lwjgl.opengl.GL33C.*;

public final class Crt {
    private static int program, vao, texture;
    /** Area (uv) that gets the bad JPEG look this frame: the held item's name. */
    public static final float[] NAME = new float[4];
    private static final int[] W = new int[1], H = new int[1];

    private static final String VERT = """
        #version 150
        out vec2 uv;
        void main() {
            uv = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
            gl_Position = vec4(uv * 2.0 - 1.0, 0.0, 1.0);
        }""";

    private static final String FRAG = """
        #version 150
        uniform sampler2D screen;
        uniform vec4 nameRect;
        in vec2 uv;
        out vec4 color;
        void main() {
            vec2 size = vec2(textureSize(screen, 0));
            float px = max(1.5, size.y / 540.0);
            vec2 p = (floor(uv * size / px) + 0.5) * px / size;
            vec2 o = px * 0.8 / size;
            vec3 mid = texture(screen, p).rgb;
            vec3 around = (texture(screen, p + vec2(o.x, 0)).rgb + texture(screen, p - vec2(o.x, 0)).rgb
                         + texture(screen, p + vec2(0, o.y)).rgb + texture(screen, p - vec2(0, o.y)).rgb) * 0.25;
            vec3 c = clamp(mid + (mid - around) * 0.3, 0.0, 1.0);
            c = pow(c, vec3(0.82)) * 1.06;
            c = mix(c, vec3(0.70, 0.76, 0.86), 0.04);
            if (mod(floor(uv.y * size.y / px), 2.0) > 0.5) c *= 0.93;
            vec2 v = uv - 0.5;
            c *= 1.0 - dot(v, v) * 0.2;
            if (uv.x > nameRect.x && uv.x < nameRect.z && uv.y > nameRect.y && uv.y < nameRect.w) {
                float b = max(3.0, floor(size.y / 270.0));
                vec2 cell = floor(uv * size / b);
                vec3 avg = vec3(0.0);
                for (int i = 0; i < 4; i++)
                    avg += texture(screen, (cell + vec2(i % 2, i / 2) * 0.5 + 0.25) * b / size).rgb * 0.25;
                vec3 weights = vec3(0.3, 0.59, 0.11);
                float detail = dot(texture(screen, (floor(uv * size / 2.0) + 0.5) * 2.0 / size).rgb, weights);
                float ring = fract(sin(dot(cell, vec2(12.9898, 78.233))) * 43758.5453) - 0.5;
                c = avg + (detail - dot(avg, weights)) * 0.85 + ring * 0.06;
                c = clamp(floor(c * 14.0 + 0.5) / 14.0, 0.0, 1.0);
            }
            color = vec4(c, 1.0);
        }""";

    private static int shader(int type, String source) {
        int id = glCreateShader(type);
        glShaderSource(id, source);
        glCompileShader(id);
        if (glGetShaderi(id, GL_COMPILE_STATUS) == 0) throw new IllegalStateException(glGetShaderInfoLog(id));
        return id;
    }

    /** Width the game renders at: a bit wider than shown, so the picture looks squeezed. */
    public static int fit(int width, int height) {
        return height > 0 ? Math.min(width, height * 3 / 2) : width;
    }

    /** Width of the 4:3 area on screen. */
    public static int shown(int width, int height) {
        return height > 0 ? Math.min(width, height * 4 / 3) : width;
    }

    public static void draw(long window) {
        GLFW.glfwGetFramebufferSize(window, W, H);
        if (W[0] <= 0 || H[0] <= 0) return;
        int width = fit(W[0], H[0]), out = shown(W[0], H[0]);
        if (program == 0) {
            program = glCreateProgram();
            glAttachShader(program, shader(GL_VERTEX_SHADER, VERT));
            glAttachShader(program, shader(GL_FRAGMENT_SHADER, FRAG));
            glLinkProgram(program);
            vao = glGenVertexArrays();
            texture = glGenTextures();
        }
        int oldProgram = glGetInteger(GL_CURRENT_PROGRAM), oldVao = glGetInteger(GL_VERTEX_ARRAY_BINDING);
        int oldActive = glGetInteger(GL_ACTIVE_TEXTURE), oldFbo = glGetInteger(GL_FRAMEBUFFER_BINDING);
        glActiveTexture(GL_TEXTURE0);
        int oldTexture = glGetInteger(GL_TEXTURE_BINDING_2D);
        int[] viewport = new int[4];
        glGetIntegerv(GL_VIEWPORT, viewport);
        boolean blend = glIsEnabled(GL_BLEND), depth = glIsEnabled(GL_DEPTH_TEST);
        boolean cull = glIsEnabled(GL_CULL_FACE), scissor = glIsEnabled(GL_SCISSOR_TEST);

        glBindFramebuffer(GL_FRAMEBUFFER, 0);
        glDisable(GL_BLEND); glDisable(GL_DEPTH_TEST); glDisable(GL_CULL_FACE); glDisable(GL_SCISSOR_TEST);
        float[] clear = new float[4];
        glGetFloatv(GL_COLOR_CLEAR_VALUE, clear);
        glClearColor(0, 0, 0, 1);
        glBindTexture(GL_TEXTURE_2D, texture);
        glCopyTexImage2D(GL_TEXTURE_2D, 0, GL_RGB8, 0, 0, width, H[0], 0);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        glClear(GL_COLOR_BUFFER_BIT);
        glClearColor(clear[0], clear[1], clear[2], clear[3]);
        glViewport((W[0] - out) / 2, 0, out, H[0]);
        glUseProgram(program);
        glUniform4f(glGetUniformLocation(program, "nameRect"), NAME[0], NAME[1], NAME[2], NAME[3]);
        java.util.Arrays.fill(NAME, 0f);
        glBindVertexArray(vao);
        glDrawArrays(GL_TRIANGLES, 0, 3);

        glBindVertexArray(oldVao);
        glUseProgram(oldProgram);
        glBindTexture(GL_TEXTURE_2D, oldTexture);
        glActiveTexture(oldActive);
        glBindFramebuffer(GL_FRAMEBUFFER, oldFbo);
        glViewport(viewport[0], viewport[1], viewport[2], viewport[3]);
        if (blend) glEnable(GL_BLEND);
        if (depth) glEnable(GL_DEPTH_TEST);
        if (cull) glEnable(GL_CULL_FACE);
        if (scissor) glEnable(GL_SCISSOR_TEST);
    }
}
