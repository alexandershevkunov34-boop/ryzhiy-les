package rfcrt.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// The rain texture is grey; it gets its colour here: faded blood in the red forest.
@Mixin(LevelRenderer.class)
public class RainMixin {
    @Unique private float rfcrt$blood;
    @Unique private long rfcrt$last;

    @Inject(method = "renderSnowAndRain", at = @At("HEAD"))
    private void rfcrt$tint(CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) return;
        BlockPos pos = mc.gameRenderer.getMainCamera().getBlockPosition();
        Holder<Biome> biome = mc.level.getBiome(pos);
        boolean red = biome.is(Biomes.OLD_GROWTH_BIRCH_FOREST);
        // fade between the two colours instead of switching at the border
        long now = System.nanoTime();
        float step = Math.min((now - rfcrt$last) / 3.0e9f, 1f);
        rfcrt$last = now;
        rfcrt$blood = red ? Math.min(rfcrt$blood + step, 1f) : Math.max(rfcrt$blood - step, 0f);
        if (!red && rfcrt$blood == 0f && biome.value().getPrecipitationAt(pos) == Biome.Precipitation.SNOW) return;
        float k = rfcrt$blood;
        RenderSystem.setShaderColor(0.45f + k * 0.03f, 0.56f - k * 0.43f, 0.9f - k * 0.79f, 1f);
    }

    @Inject(method = "renderSnowAndRain", at = @At("RETURN"))
    private void rfcrt$reset(CallbackInfo ci) {
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
    }
}
