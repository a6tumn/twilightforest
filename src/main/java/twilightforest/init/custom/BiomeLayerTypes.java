package twilightforest.init.custom;

import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.TFRegistries;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.layer.*;
import twilightforest.world.components.layer.vanillalegacy.BiomeLayerType;
import twilightforest.world.components.layer.vanillalegacy.SmoothLayer;
import twilightforest.world.components.layer.vanillalegacy.ZoomLayer;

public class BiomeLayerTypes {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Codec<BiomeLayerType> CODEC = Codec.lazyInitialized(TFRegistries.BIOME_LAYER_TYPE::byNameCodec);

	public static final Holder<BiomeLayerType> RANDOM_BIOMES = registryUtil.registerBiomeLayerType("random_biomes", () -> RandomBiomeLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> KEY_BIOMES = registryUtil.registerBiomeLayerType("key_biomes", () -> KeyBiomesLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> COMPANION_BIOMES = registryUtil.registerBiomeLayerType("companion_biomes", () -> CompanionBiomesLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> ZOOM = registryUtil.registerBiomeLayerType("zoom", () -> ZoomLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> STABILIZE = registryUtil.registerBiomeLayerType("stabilize", () -> StabilizeLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> BORDER = registryUtil.registerBiomeLayerType("border", () -> BorderLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> SEAM = registryUtil.registerBiomeLayerType("seam", () -> SeamLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> SMOOTH = registryUtil.registerBiomeLayerType("smooth", () -> SmoothLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> FILTERED = registryUtil.registerBiomeLayerType("filtered", () -> FilteredBiomeLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> MEDIAN = registryUtil.registerBiomeLayerType("median", () -> MedianLayer.Factory.CODEC);

	public static void register() {
		TFCommon.LOGGER.info("Registering biome layer types...");
	}
}
