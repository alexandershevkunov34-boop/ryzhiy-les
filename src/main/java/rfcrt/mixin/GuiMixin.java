package rfcrt.mixin;

import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import rfcrt.Glitch;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;

@Mixin(Gui.class)
public class GuiMixin {
    @Inject(method = "renderItemHotbar", at = @At("HEAD"))
    private void rfcrt$stretch(GuiGraphics g, DeltaTracker delta, CallbackInfo ci) {
        g.pose().pushPose();
        g.pose().translate(0, g.guiHeight(), 0);
        g.pose().scale(1f, 1.45f, 1f);
        g.pose().translate(0, -g.guiHeight(), 0);
    }

    @Inject(method = "renderItemHotbar", at = @At("RETURN"))
    private void rfcrt$glitch(GuiGraphics g, DeltaTracker delta, CallbackInfo ci) {
        g.pose().pushPose();
        g.pose().translate(0, 0, 250);
        Glitch.draw(g, g.guiWidth() / 2 - 91, g.guiHeight() - 22, 182, 22, 18);
        g.pose().popPose();
        g.pose().popPose();
    }
}
