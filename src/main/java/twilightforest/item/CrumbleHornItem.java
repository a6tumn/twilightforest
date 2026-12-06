package twilightforest.item;

import com.mojang.datafixers.util.Pair;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import twilightforest.init.TFBlocks;
import twilightforest.init.TFSounds;
import twilightforest.init.TFStats;
import twilightforest.util.WorldUtil;

import java.util.Map;

public class CrumbleHornItem extends Item {

	public static final Map<Block, Pair<Block, Float>> CRUMBLE_HORN = Map.<Block, Pair<Block, Float>>ofEntries(
		Map.entry(Blocks.STONE_BRICKS, Pair.of(Blocks.CRACKED_STONE_BRICKS, 0.2F)),
		Map.entry(Blocks.INFESTED_STONE_BRICKS, Pair.of(Blocks.INFESTED_CRACKED_STONE_BRICKS, 0.2F)),
		Map.entry(Blocks.POLISHED_BLACKSTONE_BRICKS, Pair.of(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, 0.2F)),
		Map.entry(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, Pair.of(Blocks.BLACKSTONE, 0.2F)),
		Map.entry(Blocks.NETHER_BRICKS, Pair.of(Blocks.CRACKED_NETHER_BRICKS, 0.2F)),
		Map.entry(Blocks.DEEPSLATE_BRICKS, Pair.of(Blocks.CRACKED_DEEPSLATE_BRICKS, 0.2F)),
		Map.entry(Blocks.DEEPSLATE_TILES, Pair.of(Blocks.CRACKED_DEEPSLATE_TILES, 0.2F)),
		Map.entry(TFBlocks.MAZESTONE_BRICK.value(), Pair.of(TFBlocks.CRACKED_MAZESTONE.value(), 0.2F)),
		Map.entry(TFBlocks.UNDERBRICK.value(), Pair.of(TFBlocks.CRACKED_UNDERBRICK.value(), 0.2F)),
		Map.entry(TFBlocks.DEADROCK.value(), Pair.of(TFBlocks.CRACKED_DEADROCK.value(), 0.2F)),
		Map.entry(TFBlocks.CRACKED_DEADROCK.value(), Pair.of(TFBlocks.WEATHERED_DEADROCK.value(), 0.2F)),
		Map.entry(TFBlocks.TOWERWOOD.value(), Pair.of(TFBlocks.CRACKED_TOWERWOOD.value(), 0.2F)),
		Map.entry(TFBlocks.CASTLE_BRICK.value(), Pair.of(TFBlocks.CRACKED_CASTLE_BRICK.value(), 0.2F)),
		Map.entry(TFBlocks.CRACKED_CASTLE_BRICK.value(), Pair.of(TFBlocks.WORN_CASTLE_BRICK.value(), 0.2F)),
		Map.entry(TFBlocks.NAGASTONE_PILLAR.value(), Pair.of(TFBlocks.CRACKED_NAGASTONE_PILLAR.value(), 0.2F)),
		Map.entry(TFBlocks.ETCHED_NAGASTONE.value(), Pair.of(TFBlocks.CRACKED_ETCHED_NAGASTONE.value(), 0.2F)),
		Map.entry(TFBlocks.CASTLE_BRICK_STAIRS.value(), Pair.of(TFBlocks.CRACKED_CASTLE_BRICK_STAIRS.value(), 0.2F)),
		Map.entry(TFBlocks.NAGASTONE_STAIRS_LEFT.value(), Pair.of(TFBlocks.CRACKED_NAGASTONE_STAIRS_LEFT.value(), 0.2F)),
		Map.entry(TFBlocks.NAGASTONE_STAIRS_RIGHT.value(), Pair.of(TFBlocks.CRACKED_NAGASTONE_STAIRS_RIGHT.value(), 0.2F)),
		Map.entry(Blocks.STONE, Pair.of(Blocks.COBBLESTONE, 0.2F)),
		Map.entry(Blocks.COBBLESTONE, Pair.of(Blocks.GRAVEL, 0.2F)),
		Map.entry(Blocks.SANDSTONE, Pair.of(Blocks.SAND, 0.2F)),
		Map.entry(Blocks.RED_SANDSTONE, Pair.of(Blocks.RED_SAND, 0.2F)),
		Map.entry(Blocks.GRASS_BLOCK, Pair.of(Blocks.DIRT, 0.2F)),
		Map.entry(Blocks.PODZOL, Pair.of(Blocks.DIRT, 0.2F)),
		Map.entry(Blocks.MYCELIUM, Pair.of(Blocks.DIRT, 0.2F)),
		Map.entry(Blocks.COARSE_DIRT, Pair.of(Blocks.DIRT, 0.2F)),
		Map.entry(Blocks.ROOTED_DIRT, Pair.of(Blocks.DIRT, 0.2F)),
		Map.entry(Blocks.COPPER_BLOCK.weathering().oxidized(), Pair.of(Blocks.COPPER_BLOCK.weathering().weathered(), 0.2F)),
		Map.entry(Blocks.COPPER_BLOCK.weathering().weathered(), Pair.of(Blocks.COPPER_BLOCK.weathering().exposed(), 0.2F)),
		Map.entry(Blocks.COPPER_BLOCK.weathering().exposed(), Pair.of(Blocks.COPPER_BLOCK.weathering().unaffected(), 0.2F)),
		Map.entry(Blocks.CUT_COPPER.weathering().oxidized(), Pair.of(Blocks.CUT_COPPER.weathering().weathered(), 0.2F)),
		Map.entry(Blocks.CUT_COPPER.weathering().weathered(), Pair.of(Blocks.CUT_COPPER.weathering().exposed(), 0.2F)),
		Map.entry(Blocks.CUT_COPPER.weathering().exposed(), Pair.of(Blocks.CUT_COPPER.weathering().unaffected(), 0.2F)),
		Map.entry(Blocks.CUT_COPPER_STAIRS.weathering().oxidized(), Pair.of(Blocks.CUT_COPPER_STAIRS.weathering().weathered(), 0.2F)),
		Map.entry(Blocks.CUT_COPPER_STAIRS.weathering().weathered(), Pair.of(Blocks.CUT_COPPER_STAIRS.weathering().exposed(), 0.2F)),
		Map.entry(Blocks.CUT_COPPER_STAIRS.weathering().exposed(), Pair.of(Blocks.CUT_COPPER_STAIRS.weathering().unaffected(), 0.2F)),
		Map.entry(Blocks.CUT_COPPER_SLAB.weathering().oxidized(), Pair.of(Blocks.CUT_COPPER_SLAB.weathering().weathered(), 0.2F)),
		Map.entry(Blocks.CUT_COPPER_SLAB.weathering().weathered(), Pair.of(Blocks.CUT_COPPER_SLAB.weathering().exposed(), 0.2F)),
		Map.entry(Blocks.CUT_COPPER_SLAB.weathering().exposed(), Pair.of(Blocks.CUT_COPPER_SLAB.weathering().unaffected(), 0.2F)),
		Map.entry(Blocks.CHISELED_COPPER.weathering().oxidized(), Pair.of(Blocks.CHISELED_COPPER.weathering().weathered(), 0.2F)),
		Map.entry(Blocks.CHISELED_COPPER.weathering().weathered(), Pair.of(Blocks.CHISELED_COPPER.weathering().exposed(), 0.2F)),
		Map.entry(Blocks.CHISELED_COPPER.weathering().exposed(), Pair.of(Blocks.CHISELED_COPPER.weathering().unaffected(), 0.2F)),
		Map.entry(Blocks.COPPER_GRATE.weathering().oxidized(), Pair.of(Blocks.COPPER_GRATE.weathering().weathered(), 0.2F)),
		Map.entry(Blocks.COPPER_GRATE.weathering().weathered(), Pair.of(Blocks.COPPER_GRATE.weathering().exposed(), 0.2F)),
		Map.entry(Blocks.COPPER_GRATE.weathering().exposed(), Pair.of(Blocks.COPPER_GRATE.weathering().unaffected(), 0.2F)),
		Map.entry(Blocks.COPPER_BULB.weathering().oxidized(), Pair.of(Blocks.COPPER_BULB.weathering().weathered(), 0.2F)),
		Map.entry(Blocks.COPPER_BULB.weathering().weathered(), Pair.of(Blocks.COPPER_BULB.weathering().exposed(), 0.2F)),
		Map.entry(Blocks.COPPER_BULB.weathering().exposed(), Pair.of(Blocks.COPPER_BULB.weathering().unaffected(), 0.2F)),
		Map.entry(Blocks.COPPER_TRAPDOOR.weathering().oxidized(), Pair.of(Blocks.COPPER_TRAPDOOR.weathering().weathered(), 0.2F)),
		Map.entry(Blocks.COPPER_TRAPDOOR.weathering().weathered(), Pair.of(Blocks.COPPER_TRAPDOOR.weathering().exposed(), 0.2F)),
		Map.entry(Blocks.COPPER_TRAPDOOR.weathering().exposed(), Pair.of(Blocks.COPPER_TRAPDOOR.weathering().unaffected(), 0.2F)),
		Map.entry(Blocks.COPPER_DOOR.weathering().oxidized(), Pair.of(Blocks.COPPER_DOOR.weathering().weathered(), 0.2F)),
		Map.entry(Blocks.COPPER_DOOR.weathering().weathered(), Pair.of(Blocks.COPPER_DOOR.weathering().exposed(), 0.2F)),
		Map.entry(Blocks.COPPER_DOOR.weathering().exposed(), Pair.of(Blocks.COPPER_DOOR.weathering().unaffected(), 0.2F)),
		Map.entry(Blocks.GRAVEL, Pair.of(Blocks.AIR, 0.05F)),
		Map.entry(Blocks.DIRT, Pair.of(Blocks.AIR, 0.05F)),
		Map.entry(Blocks.SAND, Pair.of(Blocks.AIR, 0.05F)),
		Map.entry(Blocks.RED_SAND, Pair.of(Blocks.AIR, 0.05F)),
		Map.entry(Blocks.CLAY, Pair.of(Blocks.AIR, 0.05F)),
		Map.entry(Blocks.ANDESITE, Pair.of(Blocks.AIR, 0.05F)),
		Map.entry(Blocks.DIORITE, Pair.of(Blocks.AIR, 0.05F)),
		Map.entry(Blocks.GRANITE, Pair.of(Blocks.AIR, 0.05F))
	);

	public CrumbleHornItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		player.startUsingItem(hand);
		player.playSound(TFSounds.QUEST_RAM_AMBIENT.value(), 1.0F, 0.8F);
		return InteractionResult.CONSUME;
	}

	@Override
	public void onUseTick(Level level, LivingEntity living, ItemStack stack, int count) {
		if (count > 10 && count % 5 == 0 && level instanceof ServerLevel serverLevel) {
			this.doCrumble(serverLevel, living, stack);
			serverLevel.playSound(null, living.getX(), living.getY(), living.getZ(), TFSounds.QUEST_RAM_AMBIENT.value(), living.getSoundSource(), 1.0F, 0.8F);
		}
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack stack) {
		return ItemUseAnimation.TOOT_HORN;
	}

	@Override
	public int getUseDuration(ItemStack stack, LivingEntity user) {
		return 72000;
	}

	@Override
	public boolean twilightforest$canContinueUsing(ItemStack oldStack, ItemStack newStack) {
		return oldStack.getItem() == newStack.getItem();
	}

	@Override
	public boolean twilightforest$shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
		return slotChanged || newStack.getItem() != oldStack.getItem();
	}

	private void doCrumble(ServerLevel serverLevel, LivingEntity living, ItemStack stack) {
		final double centerDistance = 3.0D;
		final int radius = 2;

		Vec3 eyePosition = living.getEyePosition();
		Vec3 lookVec = living.getLookAngle().scale(centerDistance);
		BlockPos center = BlockPos.containing(eyePosition.add(lookVec));

		AABB crumbleBox = AABB.encapsulatingFullBlocks(center.offset(-radius, -radius, -radius), center.offset(radius - 1, radius - 1, radius - 1));

		this.crumbleBlocksInAABB(serverLevel, living, crumbleBox, stack);
	}

	private void crumbleBlocksInAABB(ServerLevel serverLevel, LivingEntity living, AABB box, ItemStack stack) {
		for (BlockPos pos : WorldUtil.getAllInBB(box)) {
			if (this.crumbleBlock(serverLevel, living, pos)) {
				if (living instanceof ServerPlayer player) {
					player.awardStat(TFStats.BLOCKS_CRUMBLED.value());
				}
				stack.hurtAndBreak(1, living,living.getUsedItemHand());
				if (stack.getDamageValue() >= stack.getMaxDamage())
					break;
			}
		}
	}

	private boolean crumbleBlock(ServerLevel serverLevel, LivingEntity living, BlockPos pos) {
		BlockState state = serverLevel.getBlockState(pos);
		Block block = state.getBlock();
		Pair<Block, Float> crumbleMap = CRUMBLE_HORN.get(block);

		if (state.isAir() || crumbleMap == null)
			return false;

		if (living instanceof Player player) {
			if (!PlayerBlockBreakEvents.BEFORE.invoker().beforeBlockBreak(serverLevel, player, pos, state, null))
				return false;
		}

		if (crumbleMap.getFirst() == Blocks.AIR) {
			if (serverLevel.getRandom().nextFloat() < crumbleMap.getSecond()) {
				if (living instanceof ServerPlayer player) {
					if (player.hasCorrectToolForDrops(state)) {
						serverLevel.removeBlock(pos, false);
						block.playerDestroy(serverLevel, player, pos, state, serverLevel.getBlockEntity(pos), ItemStack.EMPTY);
						serverLevel.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(state));
						player.awardStat(Stats.ITEM_USED.get(this));
						return true;
					}
				} else if (serverLevel.getGameRules().get(GameRules.MOB_GRIEFING)) {
					serverLevel.destroyBlock(pos, true);
					return true;
				}
			}
		} else {
			if (serverLevel.getRandom().nextFloat() < crumbleMap.getSecond()) {
				serverLevel.setBlock(pos, crumbleMap.getFirst().withPropertiesOf(state), Block.UPDATE_ALL);
				serverLevel.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(state));
				if (living instanceof ServerPlayer player) {
					player.awardStat(Stats.ITEM_USED.get(this));
				}
				return true;
			}
		}
		return false;
	}
}