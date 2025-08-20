package avox.stewdrinksound.mixin;

import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.item.consume.ConsumeEffect;
import net.minecraft.item.consume.PlaySoundConsumeEffect;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ConsumableComponent.Builder.class)
public abstract class ConsumableComponentBuilderMixin {

    @Shadow public abstract ConsumableComponent.Builder consumeEffect(ConsumeEffect consumeEffect);

    @Inject(method = "finishSound", at = @At("HEAD"), cancellable = true)
    private void onFinishSound(RegistryEntry<SoundEvent> finishSound, CallbackInfoReturnable<ConsumableComponent.Builder> cir) {
        cir.setReturnValue(consumeEffect(new PlaySoundConsumeEffect(SoundEvents.ENTITY_GENERIC_DRINK)));
        cir.cancel();
    }
}
