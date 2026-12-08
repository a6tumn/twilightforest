package twilightforest.init;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.chunkgenerators.*;

@SuppressWarnings("unused")
public class TFDensityFunctions {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<MapCodec<? extends DensityFunction>> BIOME_DRIVEN_TERRAIN = registryUtil.registerDensityFunctionType("biome_driven_terrain", TerrainDensityRouter.CODEC);
	public static final Holder<MapCodec<? extends DensityFunction>> BIOME_DRIVEN_NOISE = registryUtil.registerDensityFunctionType("biome_driven_noise", NoiseDensityRouter.CODEC);
	public static final Holder<MapCodec<? extends DensityFunction>> FOCUSED = registryUtil.registerDensityFunctionType("focused", FocusedDensityFunction.CODEC);
	public static final Holder<MapCodec<? extends DensityFunction>> HOLLOW_HILL = registryUtil.registerDensityFunctionType("hollow_hill", HollowHillFunction.CODEC);
	public static final Holder<MapCodec<? extends DensityFunction>> COORD_MIN = registryUtil.registerDensityFunctionType("coord_min", AbsoluteDifferenceFunction.Min.CODEC);
	public static final Holder<MapCodec<? extends DensityFunction>> COORD_MAX = registryUtil.registerDensityFunctionType("coord_max", AbsoluteDifferenceFunction.Max.CODEC);
	public static final Holder<MapCodec<? extends DensityFunction>> OPEN_WATER_PROXIMITY = registryUtil.registerDensityFunctionType("open_water_proximity", OpenWaterProximityFunction.CODEC);

	public static void register() {
		TFCommon.LOGGER.info("Registering density function types...");
	}
}
