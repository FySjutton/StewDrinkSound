package avox.stewsound.mixin;

import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.StewItem;
import net.minecraft.item.SuspiciousStewItem;
import net.minecraft.server.MinecraftServer;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemMixin {
    @Shadow
    public abstract Item asItem();

    @Inject(method = "getEatSound", at = @At("HEAD"), cancellable = true)
    public void getEatSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (asItem() instanceof StewItem || asItem() instanceof SuspiciousStewItem) {
            cir.setReturnValue(SoundEvents.ENTITY_GENERIC_DRINK);
        }
	}
}