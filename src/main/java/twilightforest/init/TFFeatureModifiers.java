package twilightforest.init;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.feature.trees.treeplacers.*;
import twilightforest.world.components.placements.AvoidLandmarkModifier;
import twilightforest.world.components.placements.ChunkBlanketingModifier;
import twilightforest.world.components.placements.ChunkCenterModifier;

public final class TFFeatureModifiers {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<TrunkPlacerType<BranchingTrunkPlacer>> TRUNK_BRANCHING = registryUtil.registerTrunkPlacerType("branching_trunk_placer", new TrunkPlacerType<>(BranchingTrunkPlacer.CODEC));
	public static final Holder<TrunkPlacerType<TrunkRiser>> TRUNK_RISER = registryUtil.registerTrunkPlacerType("trunk_mover_upper", new TrunkPlacerType<>(TrunkRiser.CODEC));

	public static final Holder<FoliagePlacerType<LeafSpheroidFoliagePlacer>> FOLIAGE_SPHEROID = registryUtil.registerFoliagePlacerType("spheroid_foliage_placer", new FoliagePlacerType<>(LeafSpheroidFoliagePlacer.CODEC));

	public static final Holder<TreeDecoratorType<TreeCorePlacer>> CORE_PLACER = registryUtil.registerTreeDecoratorType("core_placer", new TreeDecoratorType<>(TreeCorePlacer.CODEC));
	public static final Holder<TreeDecoratorType<TrunkSideDecorator>> TRUNKSIDE_DECORATOR = registryUtil.registerTreeDecoratorType("trunkside_decorator", new TreeDecoratorType<>(TrunkSideDecorator.CODEC));
	public static final Holder<TreeDecoratorType<TreeRootsDecorator>> TREE_ROOTS = registryUtil.registerTreeDecoratorType("tree_roots", new TreeDecoratorType<>(TreeRootsDecorator.CODEC));
	public static final Holder<TreeDecoratorType<DangleFromTreeDecorator>> DANGLING_DECORATOR = registryUtil.registerTreeDecoratorType("dangle_from_tree_decorator", new TreeDecoratorType<>(DangleFromTreeDecorator.CODEC));

	public static final Holder<MapCodec<? extends PlacementModifier>> NO_STRUCTURE = registryUtil.registerPlacementModifierType("no_structure", AvoidLandmarkModifier.CODEC);
	public static final Holder<MapCodec<? extends PlacementModifier>> CHUNK_CENTERER = registryUtil.registerPlacementModifierType("chunk_centerer", ChunkCenterModifier.CODEC);
	public static final Holder<MapCodec<? extends PlacementModifier>> CHUNK_BLANKETING = registryUtil.registerPlacementModifierType("chunk_blanketing", ChunkBlanketingModifier.CODEC);

	public static void register() {
		TFCommon.LOGGER.info("Registering trunk placer types...");
		TFCommon.LOGGER.info("Registering foliage placer types...");
		TFCommon.LOGGER.info("Registering tree decorator types...");
		TFCommon.LOGGER.info("Registering placement modifier types...");
	}
}
