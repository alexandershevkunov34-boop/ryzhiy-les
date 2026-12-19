package rfcrt;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.sound.sampled.AudioFormat;

/** Old console / cheap speaker effect, applied in place to 16-bit PCM. */
public final class Retro {
    public static void apply(ByteBuffer data, AudioFormat format) {
        if (format.getSampleSizeInBits() != 16) return;
        ByteBuffer pcm = data.duplicate().order(format.isBigEndian() ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        int channels = format.getChannels();
        float rate = format.getSampleRate();
        int hold = Math.max(1, Math.round(rate / 11025f));
        float low = 1f - (float) Math.exp(-2 * Math.PI * 4500 / rate);
        float high = 1f - (float) Math.exp(-2 * Math.PI * 250 / rate);
        for (int ch = 0; ch < channels; ch++) {
            float held = 0, lp = 0, bass = 0;
            int n = 0;
            for (int i = data.position() + ch * 2; i + 1 < data.limit(); i += channels * 2) {
                if (n++ % hold == 0) held = Math.round(pcm.getShort(i) / 512f) * 512f;
                lp += low * (held - lp);
                bass += high * (lp - bass);
                double out = Math.tanh((lp - bass) / 32768.0 * 1.8) * 0.8 * 32767;
                pcm.putShort(i, (short) out);
            }
        }
    }
}
