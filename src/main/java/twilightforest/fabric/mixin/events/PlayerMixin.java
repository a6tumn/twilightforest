package twilightforest.fabric.mixin.events;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import twilightforest.fabric.TFCommonEvents;

@Mixin(Player.class)
abstract class PlayerMixin {

	@WrapMethod(
		method = "tick()V",
		allow = 1
	)
	private void tf$tick(Operation<Void> original) {
		Player self = (Player) (Object) this;
		TFCommonEvents.PLAYER_TICK_PRE.invoker().playerTickPre(self);
		original.call();
		TFCommonEvents.PLAYER_TICK_POST.invoker().playerTickPost(self);
	}
}
