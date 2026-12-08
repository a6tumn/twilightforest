package twilightforest.init;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.feature.Feature;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.feature.*;
import twilightforest.world.components.feature.config.*;
import twilightforest.world.components.feature.templates.*;
import twilightforest.world.components.feature.trees.*;
import twilightforest.world.components.feature.trollcave.TrollBigMushgloomFeature;
import twilightforest.world.components.feature.trollcave.TrollHugeBrownMushroomFeature;
import twilightforest.world.components.feature.trollcave.TrollHugeRedMushroomFeature;

public class TFFeatureTypes {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<MapCodec<? extends Feature>> SMALL_LAKE = registryUtil.registerFeatureType("small_lake", TFSmallLakeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> BIG_MUSHGLOOM = registryUtil.registerFeatureType("big_mushgloom", BigMushgloomFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> CANOPY_BROWN_MUSHROOM = registryUtil.registerFeatureType("canopy_brown_mushroom", BrownCanopyMushroomFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> CANOPY_RED_MUSHROOM = registryUtil.registerFeatureType("canopy_red_mushroom", RedCanopyMushroomFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> MEGA_OAK = registryUtil.registerFeatureType("mega_oak", MegaOakTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> MEGA_CANOPY = registryUtil.registerFeatureType("mega_canopy", MegaCanopyTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> CAVE_STALACTITE = registryUtil.registerFeatureType("block_spike", BlockSpikeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> DARK_CANOPY_TREE = registryUtil.registerFeatureType("dark_canopy_tree", DarkCanopyTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> DRUID_HUT = registryUtil.registerFeatureType("druid_hut", DruidHutFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> FALLEN_HOLLOW_LOG = registryUtil.registerFeatureType("fallen_hollow_log", FallenHollowLogFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> FALLEN_LEAVES = registryUtil.registerFeatureType("fallen_leaves", FallenLeavesFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> FALLEN_SMALL_LOG = registryUtil.registerFeatureType("fallen_small_log", SmallFallenLogFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> FIRE_JET = registryUtil.registerFeatureType("fire_jet", FireJetFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> FOUNDATION = registryUtil.registerFeatureType("foundation", FoundationFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> GRAVEYARD = registryUtil.registerFeatureType("graveyard", GraveyardFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> GROVE_RUINS = registryUtil.registerFeatureType("grove_ruins", GroveRuinsFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> HOLLOW_STUMP = registryUtil.registerFeatureType("hollow_stump", HollowStumpFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> HUGE_LILY_PAD = registryUtil.registerFeatureType("huge_lily_pad", HugeLilypadFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> HUGE_WATER_LILY = registryUtil.registerFeatureType("huge_water_lily", HugeWaterLilyFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> LAMPPOSTS = registryUtil.registerFeatureType("lampposts", LampostFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> LARGE_WINTER_TREE = registryUtil.registerFeatureType("large_winter_tree", LargeWinterTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> MINERS_TREE = registryUtil.registerFeatureType("miners_tree", MiningTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> MONOLITH = registryUtil.registerFeatureType("monolith", MonolithFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> MYCELIUM_BLOB = registryUtil.registerFeatureType("mycelium_blob", CheckAbovePatchFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> BERRY_BUSH = registryUtil.registerFeatureType("berry_bush", BerryBushFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> UNDERGROUND_PLANTS = registryUtil.registerFeatureType("underground_plants", UndergroundPlantFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> TROLL_BIG_MUSHGLOOM = registryUtil.registerFeatureType("troll_cave_big_mushgloom", TrollBigMushgloomFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> TROLL_HUGE_RED_MUSHROOM = registryUtil.registerFeatureType("troll_cave_huge_red_mushroom", TrollHugeRedMushroomFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> TROLL_HUGE_BROWN_MUSHROOM = registryUtil.registerFeatureType("troll_cave_huge_brown_mushroom", TrollHugeBrownMushroomFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> STONE_CIRCLE = registryUtil.registerFeatureType("stone_circle", StoneCircleFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> THORNS = registryUtil.registerFeatureType("thorns", ThornFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> TREE_OF_TIME = registryUtil.registerFeatureType("tree_of_time", TimeTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> WEBS = registryUtil.registerFeatureType("webs", WebFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> SIMPLE_WELL = registryUtil.registerFeatureType("simple_well", SimpleWellFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> FANCY_WELL = registryUtil.registerFeatureType("fancy_well", FancyWellFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> WOOD_ROOTS = registryUtil.registerFeatureType("wood_roots", WoodRootFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> SNOW_UNDER_TREES = registryUtil.registerFeatureType("snow_under_trees", SnowUnderTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> ENCHANTED_FOREST_VINES = registryUtil.registerFeatureType("enchanted_forest_vines", EnchantedForestVinesFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> WEIGHTED_LIST_SELECTOR = registryUtil.registerFeatureType("weighted_list", WeightedListFeature.MAP_CODEC); // TODO: Perhaps we should use WeightedRandomSelectorFeature instead?

	public static void register() {
		TFCommon.LOGGER.info("Registering feature types...");
	}
}
