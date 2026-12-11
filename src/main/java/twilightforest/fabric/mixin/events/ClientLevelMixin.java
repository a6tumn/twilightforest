package twilightforest.fabric.mixin.events;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.TFCommonEvents;

@Mixin(ClientLevel.class)
abstract class ClientLevelMixin {

	@WrapOperation(
		method = "tickNonPassenger(Lnet/minecraft/world/entity/Entity;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;tick()V"
		),
		allow = 1
	)
	private void tf$tickNonPassenger(
		Entity instance,
		Operation<Void> original
	) {
		original.call(instance);
		TFCommonEvents.ENTITY_TICK_POST.invoker().entityTickPost(instance);
	}
}
