package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BeaconBeamBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.PushReaction;
import org.jspecify.annotations.Nullable;

public interface TwilightForestBlockExtension {

	default @Nullable PushReaction twilightforest$getPistonPushReaction(BlockState state) {
		return null;
	}

	default boolean twilightforest$onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player, ItemStack toolStack, boolean willHarvest, FluidState fluid) {
		if (level.isClientSide())
			return level.setBlock(pos, fluid.createLegacyBlock(), 11);
		else
			return level.removeBlock(pos, false);
	}

	default Integer twilightforest$getBeaconColorMultiplier(BlockState state, LevelReader level, BlockPos pos, BlockPos beaconPos) {
		if (!(self() instanceof BeaconBeamBlock beaconBeamBlock))
			throw new AssertionError();
		return beaconBeamBlock.getColor().getTextureDiffuseColor();
	}

	private Block self() {
		return (Block) this;
	}
}
