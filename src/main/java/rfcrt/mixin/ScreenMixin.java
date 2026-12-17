package rfcrt.mixin;

import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import rfcrt.Glitch;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Screen.class)
public class ScreenMixin {
    @Shadow public int width;
    @Shadow public int height;

    @Inject(method = "renderWithTooltip", at = @At("TAIL"))
    private void rfcrt$glitch(GuiGraphics g, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        g.pose().pushPose();
        g.pose().translate(0, 0, 450);
        Glitch.draw(g, 0, 0, width, height, 1);
        g.pose().popPose();
    }
}
