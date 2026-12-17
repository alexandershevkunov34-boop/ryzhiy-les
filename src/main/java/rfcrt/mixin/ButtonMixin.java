package rfcrt.mixin;

import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import rfcrt.Glitch;
import net.minecraft.client.gui.components.AbstractButton;

@Mixin(AbstractButton.class)
public class ButtonMixin {
    @Inject(method = "renderWidget", at = @At("TAIL"))
    private void rfcrt$glitch(GuiGraphics g, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        AbstractButton b = (AbstractButton) (Object) this;
        Glitch.draw(g, b.getX(), b.getY(), b.getWidth(), b.getHeight(), 14);
    }
}
