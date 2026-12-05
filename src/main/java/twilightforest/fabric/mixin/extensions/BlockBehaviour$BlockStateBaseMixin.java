package twilightforest.fabric.mixin.extensions;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase")
abstract class BlockBehaviour$BlockStateBaseMixin {

	@Shadow
	protected abstract BlockState asState();

	@ModifyReturnValue(
		method = "getPistonPushReaction()Lnet/minecraft/world/level/material/PushReaction;",
		at = @At("RETURN"),
		allow = 1
	)
	private PushReaction tf$getPistonPushReaction(PushReaction original) {
		PushReaction pushReaction = tf$self().getBlock().twilightforest$getPistonPushReaction(this.asState());
		return pushReaction != null
			? pushReaction
			: original;
	}

	@Unique
	private BlockBehaviour.BlockStateBase tf$self() {
		return (BlockBehaviour.BlockStateBase) (Object) this;
	}
}
