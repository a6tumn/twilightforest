package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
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

	default float twilightforest$getExplosionResistance(BlockState state, BlockGetter level, BlockPos pos, Explosion explosion) {
		return self().getExplosionResistance();
	}

	default boolean twilightforest$canEntityDestroy(BlockState state, BlockGetter level, BlockPos pos, Entity entity) {
		if (entity instanceof EnderDragon)
			return !this.self().defaultBlockState().is(BlockTags.DRAGON_IMMUNE);
		else if ((entity instanceof WitherBoss) || (entity instanceof WitherSkull))
			return state.isAir() || WitherBoss.canDestroy(state);

		return true;
	}

	private Block self() {
		return (Block) this;
	}
}
