package rfcrt.mixin;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.resources.metadata.animation.FrameSize;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceMetadata;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import rfcrt.Jpeg;

// Keeps the game's own HUD icons, just badly compressed.
@Mixin(SpriteContents.class)
public class IconMixin {
    @Inject(method = "<init>", at = @At("TAIL"))
    private void rfcrt$crush(ResourceLocation name, FrameSize size, NativeImage image, ResourceMetadata meta, CallbackInfo ci) {
        String p = name.getPath();
        if (p.startsWith("hud/heart/") || p.startsWith("hud/food_") || p.startsWith("hud/armor_")
                || p.startsWith("hud/air") || p.startsWith("hud/experience_bar")) {
            Jpeg.crush(image);
        }
    }
}
