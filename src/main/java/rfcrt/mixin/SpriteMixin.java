package rfcrt.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

// Hotbar and buttons use the mod's own low quality sprites, whatever texture packs are on.
@Mixin(GuiGraphics.class)
public class SpriteMixin {
    @ModifyVariable(method = "blitSprite(Lnet/minecraft/resources/ResourceLocation;IIIII)V", at = @At("HEAD"), argsOnly = true)
    private ResourceLocation rfcrt$swap(ResourceLocation sprite) {
        return switch (sprite.toString()) {
            case "minecraft:hud/hotbar", "minecraft:hud/hotbar_selection", "minecraft:widget/button",
                 "minecraft:widget/button_highlighted", "minecraft:widget/button_disabled",
                 "minecraft:hud/heart/full", "minecraft:hud/heart/half", "minecraft:hud/heart/container",
                 "minecraft:hud/food_full", "minecraft:hud/food_half", "minecraft:hud/food_empty" ->
                    ResourceLocation.fromNamespaceAndPath("rf", sprite.getPath());
            default -> sprite;
        };
    }
}
