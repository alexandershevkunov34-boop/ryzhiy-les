package rfcrt.mixin;

import com.mojang.blaze3d.audio.SoundBuffer;
import java.nio.ByteBuffer;
import javax.sound.sampled.AudioFormat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import rfcrt.Retro;

@Mixin(SoundBuffer.class)
public class SoundMixin {
    @Inject(method = "<init>", at = @At("TAIL"), remap = false)
    private void rfcrt$retro(ByteBuffer data, AudioFormat format, CallbackInfo ci) {
        Retro.apply(data, format);
    }
}
