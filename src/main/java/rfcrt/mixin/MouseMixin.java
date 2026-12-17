package rfcrt.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import rfcrt.Crt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

// Keeps menu clicks aligned with the centred picture.
@Mixin(MouseHandler.class)
public class MouseMixin {
    @ModifyVariable(method = "onMove", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private double rfcrt$move(double x) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.screen == null) return x;
        int full = mc.getWindow().getScreenWidth();
        int width = Crt.shown(full, mc.getWindow().getScreenHeight());
        return (x - (full - width) / 2.0) * full / width;
    }
}
