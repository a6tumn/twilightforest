package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;

public interface TwilightForestBlockStateExtension {

	default boolean twilightforest$onDestroyedByPlayer(Level level, BlockPos pos, Player player, ItemStack toolStack, boolean willHarvest, FluidState fluid) {
		return self().getBlock().twilightforest$onDestroyedByPlayer(self(), level, pos, player, toolStack, willHarvest, fluid);
	}

	default Integer twilightforest$getBeaconColorMultiplier(LevelReader level, BlockPos pos, BlockPos beacon) {
		return self().getBlock().twilightforest$getBeaconColorMultiplier(self(), level, pos, beacon);
	}

	private BlockState self() {
		return (BlockState) this;
	}
}
