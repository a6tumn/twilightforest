package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.structure.StructureType;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.structures.type.*;

public class TFStructureTypes {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<StructureType<?>> LANDMARK_WRAPPED = registryUtil.registerStructureType("landmark", () -> LandmarkWrappedStructure.CODEC);
	public static final Holder<StructureType<?>> PROGRESSION_WRAPPED = registryUtil.registerStructureType("progression", () -> ProgressionWrappedStructure.CODEC);
	public static final Holder<StructureType<?>> FALLEN_TRUNK = registryUtil.registerStructureType("fallen_trunk", () -> FallenTrunkStructure.CODEC);
	public static final Holder<StructureType<?>> HOLLOW_TREE = registryUtil.registerStructureType("hollow_tree", () -> HollowTreeStructure.CODEC);
	public static final Holder<StructureType<?>> CAMP = registryUtil.registerStructureType("camp", () -> CampStructure.CODEC);
	public static final Holder<StructureType<?>> HEDGE_MAZE = registryUtil.registerStructureType("hedge_maze", () -> HedgeMazeStructure.CODEC);
	public static final Holder<StructureType<?>> HOLLOW_HILL = registryUtil.registerStructureType("hollow_hill", () -> HollowHillStructure.CODEC);
	public static final Holder<StructureType<?>> QUEST_GROVE = registryUtil.registerStructureType("quest_grove", () -> QuestGroveStructure.CODEC);
	public static final Holder<StructureType<?>> MUSHROOM_TOWER = registryUtil.registerStructureType("mushroom_tower", () -> MushroomTowerStructure.CODEC);
	public static final Holder<StructureType<?>> NAGA_COURTYARD = registryUtil.registerStructureType("naga_courtyard", () -> NagaCourtyardStructure.CODEC);
	public static final Holder<StructureType<?>> LICH_TOWER = registryUtil.registerStructureType("lich_tower", () -> LichTowerStructure.CODEC);
	public static final Holder<StructureType<?>> LABYRINTH = registryUtil.registerStructureType("labyrinth", () -> LabyrinthStructure.CODEC);
	public static final Holder<StructureType<?>> HYDRA_LAIR = registryUtil.registerStructureType("hydra_lair", () -> HydraLairStructure.CODEC);
	public static final Holder<StructureType<?>> KNIGHT_STRONGHOLD = registryUtil.registerStructureType("knight_stronghold", () -> KnightStrongholdStructure.CODEC);
	public static final Holder<StructureType<?>> DARK_TOWER = registryUtil.registerStructureType("dark_tower", () -> DarkTowerStructure.CODEC);
	public static final Holder<StructureType<?>> YETI_CAVE = registryUtil.registerStructureType("yeti_cave", () -> YetiCaveStructure.CODEC);
	public static final Holder<StructureType<?>> AURORA_PALACE = registryUtil.registerStructureType("aurora_palace", () -> AuroraPalaceStructure.CODEC);
	public static final Holder<StructureType<?>> TROLL_CAVE = registryUtil.registerStructureType("troll_cave", () -> TrollCaveStructure.CODEC);
	public static final Holder<StructureType<?>> GIANT_HOUSE = registryUtil.registerStructureType("giant_house", () -> GiantHouseStructure.CODEC);
	public static final Holder<StructureType<?>> FINAL_CASTLE = registryUtil.registerStructureType("final_castle", () -> FinalCastleStructure.CODEC);

	public static void register() {
		TFCommon.LOGGER.info("Registering structure types...");
	}
}
