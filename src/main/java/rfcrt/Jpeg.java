package rfcrt;

import com.mojang.blaze3d.platform.NativeImage;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Random;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;

/** Runs a picture through a low quality JPEG, keeping its transparency. */
public final class Jpeg {
    public static void crush(NativeImage image) {
        int w = image.getWidth(), h = image.getHeight();
        BufferedImage in = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Random noise = new Random(7);
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                int p = image.getPixelRGBA(x, y); // ABGR
                int n = noise.nextInt(31) - 15;
                in.setRGB(x, y, clamp((p & 255) + n) << 16 | clamp((p >> 8 & 255) + n) << 8 | clamp((p >> 16 & 255) + n));
            }
        }
        try {
            ImageWriter writer = ImageIO.getImageWritersByFormatName("jpg").next();
            ImageWriteParam param = writer.getDefaultWriteParam();
            param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
            param.setCompressionQuality(0.2f);
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            try (ImageOutputStream out = ImageIO.createImageOutputStream(bytes)) {
                writer.setOutput(out);
                writer.write(null, new IIOImage(in, null, null), param);
            } finally {
                writer.dispose();
            }
            BufferedImage result = ImageIO.read(new ByteArrayInputStream(bytes.toByteArray()));
            for (int y = 0; y < h; y++) {
                for (int x = 0; x < w; x++) {
                    int c = result.getRGB(x, y);
                    int alpha = image.getPixelRGBA(x, y) & 0xFF000000;
                    image.setPixelRGBA(x, y, alpha | (c & 255) << 16 | (c & 0xFF00) | (c >> 16 & 255));
                }
            }
        } catch (Exception e) {
            // keep the picture as it was
        }
    }

    private static int clamp(int v) {
        return Math.max(0, Math.min(255, v));
    }
}
