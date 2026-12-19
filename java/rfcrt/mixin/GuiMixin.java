package rfcrt.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Shadow;
import rfcrt.Crt;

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
    private void rfcrt$restore(GuiGraphics g, DeltaTracker delta, CallbackInfo ci) {
        g.pose().popPose();
    }

    @Shadow private int toolHighlightTimer;
    @Shadow private ItemStack lastToolHighlight;

    @Inject(method = "renderSelectedItemName", at = @At("HEAD"))
    private void rfcrt$name(GuiGraphics g, CallbackInfo ci) {
        float scale = 1.35f;
        // vanilla draws the name lower when there are no hearts (creative)
        boolean hearts = Minecraft.getInstance().gameMode.canHurtPlayer();
        float x = g.guiWidth() / 2f, y = g.guiHeight() - (hearts ? 55f : 41f);
        float lift = hearts ? 20f : 19f;
        g.pose().pushPose();
        g.pose().translate(x, y - lift, 0);
        g.pose().scale(scale, scale, 1f);
        g.pose().translate(-x, -y, 0);
        if (toolHighlightTimer > 0 && !lastToolHighlight.isEmpty()) {
            float half = Minecraft.getInstance().font.width(lastToolHighlight.getHoverName()) * scale / 2f + 4f;
            Crt.NAME[0] = (x - half) / g.guiWidth();
            Crt.NAME[2] = (x + half) / g.guiWidth();
            Crt.NAME[1] = 1f - (y - lift + 9f) / g.guiHeight();
            Crt.NAME[3] = 1f - (y - lift - 9f) / g.guiHeight();
        }
    }

    @Inject(method = "renderSelectedItemName", at = @At("RETURN"))
    private void rfcrt$nameEnd(GuiGraphics g, CallbackInfo ci) {
        g.pose().popPose();
    }

    // Hearts, food and experience move up so the tall hotbar does not cover them.
    @Inject(method = {"renderPlayerHealth", "renderVehicleHealth", "renderExperienceBar", "renderExperienceLevel"}, at = @At("HEAD"))
    private void rfcrt$lift(CallbackInfo ci, @Local(argsOnly = true) GuiGraphics g) {
        g.pose().pushPose();
        g.pose().translate(0, -11, 0);
    }

    @Inject(method = {"renderPlayerHealth", "renderVehicleHealth", "renderExperienceBar", "renderExperienceLevel"}, at = @At("RETURN"))
    private void rfcrt$liftEnd(CallbackInfo ci, @Local(argsOnly = true) GuiGraphics g) {
        g.pose().popPose();
    }
}
