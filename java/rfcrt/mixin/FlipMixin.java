package rfcrt.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import rfcrt.Crt;

@Mixin(RenderSystem.class)
public class FlipMixin {
    @Inject(method = "flipFrame", at = @At("HEAD"), remap = false)
    private static void rfcrt$draw(long window, CallbackInfo ci) {
        Crt.draw(window);
    }
}
