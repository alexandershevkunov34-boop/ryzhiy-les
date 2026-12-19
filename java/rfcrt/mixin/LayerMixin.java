package rfcrt.mixin;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// The grass plant needs a see-through layer.
@Mixin(ItemBlockRenderTypes.class)
public class LayerMixin {
    @Inject(method = "getChunkRenderType", at = @At("HEAD"), cancellable = true)
    private static void rfcrt$cutout(BlockState state, CallbackInfoReturnable<RenderType> cir) {
        if (BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString().equals("rf:red_grass")) {
            cir.setReturnValue(RenderType.cutout());
        }
    }
}
