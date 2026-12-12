package twilightforest.fabric.mixin.events;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twilightforest.fabric.TFCommonEvents;

@Mixin(LivingEntity.class)
abstract class LivingEntityMixin {

	@Inject(
		method = "causeFallDamage(DFLnet/minecraft/world/damagesource/DamageSource;)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;causeFallDamage(DFLnet/minecraft/world/damagesource/DamageSource;)Z"
		),
		cancellable = true,
		allow = 1
	)
	private void tf$causeFallDamage(
		double fallDistance,
		float damageModifier,
		DamageSource damageSource,
		CallbackInfoReturnable<Boolean> cir,
		@Local(name = "effectiveFallDistance") double effectiveFallDistance
	) {
		if (!TFCommonEvents.LIVING_FALL.invoker().livingFall((LivingEntity) (Object) this, effectiveFallDistance, damageModifier))
			cir.setReturnValue(false);
	}

	@Inject(
		method = "jumpFromGround()V",
		at = @At(
			value = "FIELD",
			target = "Lnet/minecraft/world/entity/LivingEntity;needsSync:Z",
			opcode = Opcodes.PUTFIELD,
			shift = At.Shift.AFTER
		),
		allow = 1
	)
	private void tf$jumpFromGround(CallbackInfo ci) {
		TFCommonEvents.LIVING_JUMP.invoker().livingJump((LivingEntity) (Object) this);
	}
}
