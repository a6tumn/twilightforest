package twilightforest.fabric.mixin.events;

import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.TFCommonEvents;

@Mixin(Entity.class)
abstract class EntityMixin {

	@Inject(
		method = "rideTick()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;tick()V",
			shift = At.Shift.AFTER
		),
		allow = 1
	)
	private void tf$rideTick(CallbackInfo ci) {
		TFCommonEvents.ENTITY_TICK.invoker().entityTick((Entity) (Object) this);
	}
}
