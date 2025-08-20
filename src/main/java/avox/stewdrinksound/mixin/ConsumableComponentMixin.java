package avox.stewdrinksound.mixin;

import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ConsumableComponent.class)
public abstract class ConsumableComponentMixin {
    @Inject(method = "spawnParticlesAndPlaySound", at = @At("HEAD"), cancellable = true)
    private void onSpawnSound(net.minecraft.util.math.random.Random random, LivingEntity user, ItemStack stack, int particleCount, CallbackInfo ci) {
        if (List.of(Items.MUSHROOM_STEW, Items.SUSPICIOUS_STEW, Items.RABBIT_STEW, Items.BEETROOT_SOUP).contains(stack.getItem())) {
            user.playSound(SoundEvents.ENTITY_GENERIC_DRINK.value(), 1.0F, 1.0F);
            ci.cancel();
        }
    }
}
