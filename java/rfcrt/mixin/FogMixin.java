package rfcrt.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.renderer.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Fog distance set in code, so renderers with their own shaders (Sodium) get it too.
@Mixin(FogRenderer.class)
public class FogMixin {
    @Inject(method = "setupFog", at = @At("TAIL"))
    private static void rfcrt$near(CallbackInfo ci) {
        float end = RenderSystem.getShaderFogEnd();
        if (end > 128f) {
            RenderSystem.setShaderFogEnd(128f);
            RenderSystem.setShaderFogStart(Math.min(RenderSystem.getShaderFogStart(), 24f));
        }
    }
}
