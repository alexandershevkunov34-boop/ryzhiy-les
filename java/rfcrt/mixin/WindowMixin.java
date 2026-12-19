package rfcrt.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import rfcrt.Crt;
import com.mojang.blaze3d.platform.Window;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// The game itself renders in 4:3, so HUD and menus move inwards.
@Mixin(Window.class)
public class WindowMixin {
    @Shadow private int framebufferWidth;
    @Shadow private int framebufferHeight;

    @ModifyVariable(method = "onFramebufferResize", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private int rfcrt$resize(int width, long window, int sameWidth, int height) {
        return Crt.fit(width, height);
    }

    @Inject(method = "refreshFramebufferSize", at = @At("TAIL"))
    private void rfcrt$refresh(CallbackInfo ci) {
        framebufferWidth = Crt.fit(framebufferWidth, framebufferHeight);
    }
}
