package rfcrt.mixin;

import com.mojang.datafixers.util.Pair;
import java.util.function.Consumer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.OverworldBiomeBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import rfcrt.RedForest;

// Gives a small share of forest places to the red forest. No vanilla biome is replaced everywhere.
@Mixin(OverworldBiomeBuilder.class)
public class BiomeMixin {
    @ModifyVariable(method = "addBiomes", at = @At("HEAD"), argsOnly = true)
    private Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> rfcrt$red(
            Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> out) {
        return pair -> {
            boolean forest = pair.getSecond() == Biomes.FOREST || pair.getSecond() == Biomes.BIRCH_FOREST;
            if (forest && pair.getFirst().weirdness().min() > 2600L) {
                out.accept(Pair.of(pair.getFirst(), RedForest.BIOME));
            } else {
                out.accept(pair);
            }
        };
    }
}
