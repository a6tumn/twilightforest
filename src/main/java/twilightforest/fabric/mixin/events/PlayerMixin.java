package twilightforest.fabric.mixin.events;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.TFCommonEvents;

@Mixin(Player.class)
abstract class PlayerMixin {

	@Inject(
		method = "tick()V",
		at = @At("TAIL"),
		allow = 1
	)
	private void tf$tick(CallbackInfo ci) {
		TFCommonEvents.PLAYER_TICK.invoker().playerTick((Player) (Object) this);
	}
}
