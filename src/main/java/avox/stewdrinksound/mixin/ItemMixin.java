package avox.stewdrinksound.mixin;

import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(Item.class)
public abstract class ItemMixin {
    @Shadow
    public abstract Item asItem();

    @Inject(method = "getEatSound", at = @At("HEAD"), cancellable = true)
    public void getEatSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (List.of(Items.MUSHROOM_STEW, Items.SUSPICIOUS_STEW, Items.RABBIT_STEW, Items.BEETROOT_SOUP).contains(asItem())) {
            cir.setReturnValue(SoundEvents.ENTITY_GENERIC_DRINK);
        }
	}
}