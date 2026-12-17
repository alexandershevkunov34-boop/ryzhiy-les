#version 150

vec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {
    bool haze = fogStart < 100000.0 && fogEnd >= 127.5;
    float f;
    if (haze) {
        float t = clamp((vertexDistance - 6.0) / 122.0, 0.0, 1.0);
        f = (1.0 - exp(-3.0 * t * t)) / (1.0 - exp(-3.0));
    } else {
        if (vertexDistance <= fogStart) return inColor;
        f = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;
    }
    float grey = dot(inColor.rgb, vec3(0.3, 0.59, 0.11));
    vec3 base = haze ? mix(inColor.rgb, vec3(grey), 0.5 * f) : inColor.rgb;
    return vec4(mix(base, fogColor.rgb, f * fogColor.a), inColor.a);
}

float linear_fog_fade(float vertexDistance, float fogStart, float fogEnd) {
    if (vertexDistance <= fogStart) return 1.0;
    else if (vertexDistance >= fogEnd) return 0.0;
    return smoothstep(fogEnd, fogStart, vertexDistance);
}

float fog_distance(vec3 pos, int shape) {
    if (shape == 0) return length(pos);
    return max(length(pos.xz), abs(pos.y));
}

float fog_distance(mat4 modelViewMat, vec3 pos, int shape) {
    if (shape == 0) return length((modelViewMat * vec4(pos, 1.0)).xyz);
    return max(length((modelViewMat * vec4(pos.x, 0.0, pos.z, 1.0)).xyz), length((modelViewMat * vec4(0.0, pos.y, 0.0, 1.0)).xyz));
}
