package twilightforest.datagen.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.ParrotImitation;
import net.neoforged.neoforge.registries.datamaps.builtin.Transformable;
import twilightforest.init.*;

import java.util.concurrent.CompletableFuture;

public class DataMapGenerator extends DataMapProvider {
	public DataMapGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
		super(output, provider);
	}

	@Override
	protected void gather(HolderLookup.Provider provider) {

		var blockTransformers = this.builder(NeoForgeDataMaps.TRANSFORMABLES);
		blockTransformers.add(TFBlocks.TWILIGHT_OAK_LOG, Transformable.stripping(TFBlocks.TWILIGHT_OAK_LOG.get(), TFBlocks.STRIPPED_TWILIGHT_OAK_LOG.get()), false);
		blockTransformers.add(TFBlocks.CANOPY_LOG, Transformable.stripping(TFBlocks.CANOPY_LOG.get(), TFBlocks.STRIPPED_CANOPY_LOG.get()), false);
		blockTransformers.add(TFBlocks.MANGROVE_LOG, Transformable.stripping(TFBlocks.MANGROVE_LOG.get(), TFBlocks.STRIPPED_MANGROVE_LOG.get()), false);
		blockTransformers.add(TFBlocks.DARK_LOG, Transformable.stripping(TFBlocks.DARK_LOG.get(), TFBlocks.STRIPPED_DARK_LOG.get()), false);
		blockTransformers.add(TFBlocks.TIME_LOG, Transformable.stripping(TFBlocks.TIME_LOG.get(), TFBlocks.STRIPPED_TIME_LOG.get()), false);
		blockTransformers.add(TFBlocks.TRANSFORMATION_LOG, Transformable.stripping(TFBlocks.TRANSFORMATION_LOG.get(), TFBlocks.STRIPPED_TRANSFORMATION_LOG.get()), false);
		blockTransformers.add(TFBlocks.MINING_LOG, Transformable.stripping(TFBlocks.MINING_LOG.get(), TFBlocks.STRIPPED_MINING_LOG.get()), false);
		blockTransformers.add(TFBlocks.SORTING_LOG, Transformable.stripping(TFBlocks.SORTING_LOG.get(), TFBlocks.STRIPPED_SORTING_LOG.get()), false);
		blockTransformers.add(TFBlocks.TWILIGHT_OAK_WOOD, Transformable.stripping(TFBlocks.TWILIGHT_OAK_WOOD.get(), TFBlocks.STRIPPED_TWILIGHT_OAK_WOOD.get()), false);
		blockTransformers.add(TFBlocks.CANOPY_WOOD, Transformable.stripping(TFBlocks.CANOPY_WOOD.get(), TFBlocks.STRIPPED_CANOPY_WOOD.get()), false);
		blockTransformers.add(TFBlocks.MANGROVE_WOOD, Transformable.stripping(TFBlocks.MANGROVE_WOOD.get(), TFBlocks.STRIPPED_MANGROVE_WOOD.get()), false);
		blockTransformers.add(TFBlocks.DARK_WOOD, Transformable.stripping(TFBlocks.DARK_WOOD.get(), TFBlocks.STRIPPED_DARK_WOOD.get()), false);
		blockTransformers.add(TFBlocks.TIME_WOOD, Transformable.stripping(TFBlocks.TIME_WOOD.get(), TFBlocks.STRIPPED_TIME_WOOD.get()), false);
		blockTransformers.add(TFBlocks.TRANSFORMATION_WOOD, Transformable.stripping(TFBlocks.TRANSFORMATION_WOOD.get(), TFBlocks.STRIPPED_TRANSFORMATION_WOOD.get()), false);
		blockTransformers.add(TFBlocks.MINING_WOOD, Transformable.stripping(TFBlocks.MINING_WOOD.get(), TFBlocks.STRIPPED_MINING_WOOD.get()), false);
		blockTransformers.add(TFBlocks.SORTING_WOOD, Transformable.stripping(TFBlocks.SORTING_WOOD.get(), TFBlocks.STRIPPED_SORTING_WOOD.get()), false);

		var parrot = this.builder(NeoForgeDataMaps.PARROT_IMITATIONS);
		parrot.add(TFEntities.ALPHA_YETI, new ParrotImitation(TFSounds.ALPHA_YETI_PARROT.get()), false);
		parrot.add(TFEntities.BLOCKCHAIN_GOBLIN, new ParrotImitation(TFSounds.REDCAP_PARROT.get()), false);
		parrot.add(TFEntities.CARMINITE_BROODLING, new ParrotImitation(SoundEvents.PARROT_IMITATE_SPIDER), false);
		parrot.add(TFEntities.CARMINITE_GOLEM, new ParrotImitation(TFSounds.CARMINITE_GOLEM_PARROT.get()), false);
		parrot.add(TFEntities.FIRE_BEETLE, new ParrotImitation(SoundEvents.PARROT_IMITATE_SPIDER), false);
		parrot.add(TFEntities.CARMINITE_GHASTLING, new ParrotImitation(SoundEvents.PARROT_IMITATE_GHAST), false);
		parrot.add(TFEntities.CARMINITE_GHASTGUARD, new ParrotImitation(SoundEvents.PARROT_IMITATE_GHAST), false);
		parrot.add(TFEntities.HEDGE_SPIDER, new ParrotImitation(SoundEvents.PARROT_IMITATE_SPIDER), false);
		parrot.add(TFEntities.HELMET_CRAB, new ParrotImitation(SoundEvents.PARROT_IMITATE_SPIDER), false);
		parrot.add(TFEntities.HOSTILE_WOLF, new ParrotImitation(TFSounds.HOSTILE_WOLF_PARROT.get()), false);
		parrot.add(TFEntities.HYDRA, new ParrotImitation(TFSounds.HYDRA_PARROT.get()), false);
		parrot.add(TFEntities.STABLE_ICE_CORE, new ParrotImitation(TFSounds.ICE_CORE_PARROT.get()), false);
		parrot.add(TFEntities.KING_SPIDER, new ParrotImitation(SoundEvents.PARROT_IMITATE_SPIDER), false);
		parrot.add(TFEntities.KOBOLD, new ParrotImitation(TFSounds.KOBOLD_PARROT.get()), false);
		parrot.add(TFEntities.LICH, new ParrotImitation(SoundEvents.PARROT_IMITATE_BLAZE), false);
		parrot.add(TFEntities.MAZE_SLIME, new ParrotImitation(SoundEvents.PARROT_IMITATE_SLIME), false);
		parrot.add(TFEntities.LICH_MINION, new ParrotImitation(SoundEvents.PARROT_IMITATE_ZOMBIE), false);
		parrot.add(TFEntities.MINOSHROOM, new ParrotImitation(TFSounds.MINOTAUR_PARROT.get()), false);
		parrot.add(TFEntities.MINOTAUR, new ParrotImitation(TFSounds.MINOTAUR_PARROT.get()), false);
		parrot.add(TFEntities.MIST_WOLF, new ParrotImitation(TFSounds.HOSTILE_WOLF_PARROT.get()), false);
		parrot.add(TFEntities.MOSQUITO_SWARM, new ParrotImitation(TFSounds.MOSQUITO_PARROT.get()), false);
		parrot.add(TFEntities.NAGA, new ParrotImitation(TFSounds.NAGA_PARROT.get()), false);
		parrot.add(TFEntities.KNIGHT_PHANTOM, new ParrotImitation(TFSounds.WRAITH_PARROT.get()), false);
		parrot.add(TFEntities.PINCH_BEETLE, new ParrotImitation(SoundEvents.PARROT_IMITATE_SPIDER), false);
		parrot.add(TFEntities.REDCAP, new ParrotImitation(TFSounds.REDCAP_PARROT.get()), false);
		parrot.add(TFEntities.REDCAP_SAPPER, new ParrotImitation(TFSounds.REDCAP_PARROT.get()), false);
		parrot.add(TFEntities.SKELETON_DRUID, new ParrotImitation(SoundEvents.PARROT_IMITATE_SKELETON), false);
		parrot.add(TFEntities.SLIME_BEETLE, new ParrotImitation(SoundEvents.PARROT_IMITATE_SLIME), false);
		parrot.add(TFEntities.SNOW_GUARDIAN, new ParrotImitation(TFSounds.ICE_CORE_PARROT.get()), false);
		parrot.add(TFEntities.SNOW_QUEEN, new ParrotImitation(TFSounds.ICE_CORE_PARROT.get()), false);
		parrot.add(TFEntities.SWARM_SPIDER, new ParrotImitation(SoundEvents.PARROT_IMITATE_SPIDER), false);
		parrot.add(TFEntities.TOWERWOOD_BORER, new ParrotImitation(SoundEvents.PARROT_IMITATE_SILVERFISH), false);
		parrot.add(TFEntities.DEATH_TOME, new ParrotImitation(TFSounds.DEATH_TOME_PARROT.get()), false);
		parrot.add(TFEntities.UR_GHAST, new ParrotImitation(SoundEvents.PARROT_IMITATE_GHAST), false);
		parrot.add(TFEntities.WINTER_WOLF, new ParrotImitation(TFSounds.HOSTILE_WOLF_PARROT.get()), false);
		parrot.add(TFEntities.WRAITH, new ParrotImitation(TFSounds.WRAITH_PARROT.get()), false);
		parrot.add(TFEntities.YETI, new ParrotImitation(TFSounds.ALPHA_YETI_PARROT.get()), false);
	}
}
