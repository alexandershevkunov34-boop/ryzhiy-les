package rfcrt.mixin;

import net.minecraft.server.packs.repository.Pack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// The classic texture pack cannot be switched off.
@Mixin(Pack.class)
public class PackMixin {
    @Inject(method = "isRequired", at = @At("HEAD"), cancellable = true)
    private void rfcrt$required(CallbackInfoReturnable<Boolean> cir) {
        if (((Pack) (Object) this).getId().equals("programmer_art")) cir.setReturnValue(true);
    }
}
