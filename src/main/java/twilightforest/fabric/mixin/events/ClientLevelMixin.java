package twilightforest.fabric.mixin.events;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.TFCommonEvents;

@Mixin(ClientLevel.class)
abstract class ClientLevelMixin {

	@Inject(
		method = "tickNonPassenger(Lnet/minecraft/world/entity/Entity;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;tick()V",
			shift = At.Shift.AFTER
		),
		allow = 1
	)
	private void tf$tickNonPassenger(
		Entity entity,
		CallbackInfo ci
	) {
		TFCommonEvents.ENTITY_TICK.invoker().entityTick(entity);
	}
}
