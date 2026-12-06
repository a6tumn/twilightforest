package twilightforest.fabric.mixin.extensions;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WalkNodeEvaluator.class)
abstract class WalkNodeEvaluatorMixin {

	@ModifyReturnValue(
		method = "getPathTypeFromState(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/pathfinder/PathType;",
		at = @At("RETURN")
	)
	private static PathType tf$getPathTypeFromState(
		PathType original,
		@Local(argsOnly = true, name = "level") BlockGetter level,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(name = "blockState") BlockState blockState
	) {
		PathType pathType = blockState.twilightforest$getBlockPathType(level, pos, null);
		return pathType != null
			? pathType
			: original;
	}
}
