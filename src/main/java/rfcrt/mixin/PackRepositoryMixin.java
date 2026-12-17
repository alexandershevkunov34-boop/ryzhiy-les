package rfcrt.mixin;

import net.minecraft.server.packs.repository.Pack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.server.packs.repository.PackRepository;

// Always enabled, placed right above vanilla so mod textures stay on top.
@Mixin(PackRepository.class)
public class PackRepositoryMixin {
    @Inject(method = "rebuildSelected", at = @At("RETURN"), cancellable = true)
    private void rfcrt$classic(Collection<String> ids, CallbackInfoReturnable<List<Pack>> cir) {
        Pack classic = ((PackRepository) (Object) this).getPack("programmer_art");
        if (classic == null) return;
        List<Pack> packs = new ArrayList<>(cir.getReturnValue());
        packs.removeIf(p -> p.getId().equals("programmer_art"));
        int at = 0;
        for (int i = 0; i < packs.size(); i++) {
            if (packs.get(i).getId().equals("vanilla")) at = i + 1;
        }
        packs.add(at, classic);
        cir.setReturnValue(List.copyOf(packs));
    }
}
