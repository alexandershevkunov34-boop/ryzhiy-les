package rfcrt.mixin;

import java.util.Collection;
import java.util.Set;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Puts the mod's blocks into the Natural Blocks tab.
@Mixin(CreativeModeTab.class)
public class TabMixin {
    @Shadow private Collection<ItemStack> displayItems;
    @Shadow private Set<ItemStack> displayItemsSearchTab;

    @Inject(method = "buildContents", at = @At("TAIL"))
    private void rfcrt$add(CreativeModeTab.ItemDisplayParameters params, CallbackInfo ci) {
        if ((Object) this != BuiltInRegistries.CREATIVE_MODE_TAB.get(CreativeModeTabs.NATURAL_BLOCKS)) return;
        for (String name : new String[] {"red_grass_block", "red_grass", "dark_log", "red_leaves", "yellow_leaves"}) {
            ItemStack stack = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("rf", name)));
            displayItems.add(stack);
            displayItemsSearchTab.add(stack);
        }
    }
}
