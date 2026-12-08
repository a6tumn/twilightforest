package twilightforest.init;

import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.Unit;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.MoonPhase;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.dimension.DimensionType;
import org.jspecify.annotations.Nullable;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.components.item.*;
import twilightforest.entity.MagicPaintingVariant;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.init.custom.MagicPaintingVariants;

import java.util.Optional;
import java.util.UUID;

public class TFDataComponents {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<DataComponentType<Unit>> EMPERORS_CLOTH = registryUtil.registerDataComponentType("emperors_cloth", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).build());
	public static final Holder<DataComponentType<PotionFlaskComponent>> POTION_FLASK_CONTENTS = registryUtil.registerDataComponentType("flask_contents", DataComponentType.<PotionFlaskComponent>builder().persistent(PotionFlaskComponent.CODEC).networkSynchronized(PotionFlaskComponent.STREAM_CODEC).build());
	public static final Holder<DataComponentType<Unit>> INFINITE_GLASS_SWORD = registryUtil.registerDataComponentType("infinite_glass_sword", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).build());
	public static final Holder<DataComponentType<UUID>> THROWN_PROJECTILE = registryUtil.registerDataComponentType("thrown_projectile", DataComponentType.<UUID>builder().persistent(UUIDUtil.CODEC).networkSynchronized(UUIDUtil.STREAM_CODEC).build());
	public static final Holder<DataComponentType<String>> EXPERIMENT_115_VARIANTS = registryUtil.registerDataComponentType("e115_variant", DataComponentType.<String>builder().persistent(Codec.STRING).networkSynchronized(ByteBufCodecs.STRING_UTF8).build());
	public static final Holder<DataComponentType<SkullCandles>> SKULL_CANDLES = registryUtil.registerDataComponentType("skull_candles", DataComponentType.<SkullCandles>builder().persistent(SkullCandles.CODEC).networkSynchronized(SkullCandles.STREAM_CODEC).build());
	public static final Holder<DataComponentType<CandelabraData>> CANDELABRA_DATA = registryUtil.registerDataComponentType("candelabra_data", DataComponentType.<CandelabraData>builder().persistent(CandelabraData.CODEC).build());
	public static final Holder<DataComponentType<Holder<MagicPaintingVariant>>> MAGIC_PAINTING_VARIANT = registryUtil.registerDataComponentType("magic_painting_variant", DataComponentType.<Holder<MagicPaintingVariant>>builder().persistent(MagicPaintingVariants.CODEC).networkSynchronized(MagicPaintingVariants.STREAM_CODEC).build());
	public static final Holder<DataComponentType<Unit>> TRANSLATABLE_BOOK = registryUtil.registerDataComponentType("translatable_book", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).build());
	public static final Holder<DataComponentType<JarLid>> JAR_LID = register("jar_lid", JarLid.CODEC);
	public static final Holder<DataComponentType<Integer>> CASKET_DAMAGE = registryUtil.registerDataComponentType("casket_damage", DataComponentType.<Integer>builder().persistent(Codec.INT).networkSynchronized(ByteBufCodecs.INT).build());

	public static final Holder<DataComponentType<OreScannerComponent>> ORE_SCANNING = register("ore_scanner", OreScannerComponent.CODEC);
	public static final Holder<DataComponentType<OreScannerData>> ORE_DATA = register("ore_data", OreScannerData.CODEC, OreScannerData.STREAM_CODEC);
	public static final Holder<DataComponentType<Integer>> ORE_LOADING = registryUtil.registerDataComponentType("ore_loading", DataComponentType.<Integer>builder().persistent(ExtraCodecs.NON_NEGATIVE_INT.orElse(0)).networkSynchronized(ByteBufCodecs.VAR_INT).cacheEncoding().build());
	public static final Holder<DataComponentType<Integer>> ORE_RANGE = registryUtil.registerDataComponentType("ore_range", DataComponentType.<Integer>builder().persistent(ExtraCodecs.NON_NEGATIVE_INT.orElse(1)).networkSynchronized(ByteBufCodecs.VAR_INT).cacheEncoding().build());
	public static final Holder<DataComponentType<Block>> ORE_FILTER = registryUtil.registerDataComponentType("ore_filter", DataComponentType.<Block>builder().persistent(BuiltInRegistries.BLOCK.byNameCodec().orElse(Blocks.AIR)).networkSynchronized(ByteBufCodecs.registry(Registries.BLOCK)).cacheEncoding().build());

	public static final Holder<DataComponentType<Unit>> IS_TRAVELLERS_GEAR = registryUtil.registerDataComponentType("travellers_armor", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<ItemAttributeModifiers>> STORED_BROKEN_ATTRIBUTES = registryUtil.registerDataComponentType("stored_broken_attributes", DataComponentType.<ItemAttributeModifiers>builder().persistent(ItemAttributeModifiers.CODEC).networkSynchronized(ItemAttributeModifiers.STREAM_CODEC).cacheEncoding().build());

	public static final Holder<DataComponentType<Unit>> TRAVELLERS_HAS_CHESTPLATE = registryUtil.registerDataComponentType("has_travellers_chestplate", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> TRAVELLERS_HAS_GLOVES = registryUtil.registerDataComponentType("has_travellers_gloves", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> TRAVELLERS_HAS_BELT = registryUtil.registerDataComponentType("has_travellers_belt", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> TRAVELLERS_HAS_WINGS = registryUtil.registerDataComponentType("has_travellers_wings", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> TRAVELLERS_HAS_BOOTS = registryUtil.registerDataComponentType("has_travellers_boots", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());

	public static final Holder<DataComponentType<Float>> AUTO_REPAIR_PROBABILITY = registryUtil.registerDataComponentType("auto_repair_probability", DataComponentType.<Float>builder().persistent(ExtraCodecs.POSITIVE_FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).cacheEncoding().build());
	public static final Holder<DataComponentType<Float>> ZOOM_ABILITY_MODIFIER = registryUtil.registerDataComponentType("zoom_ability_modifier", DataComponentType.<Float>builder().persistent(ExtraCodecs.POSITIVE_FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> IS_USING_GOGGLES_ZOOM = registryUtil.registerDataComponentType("is_using_goggles_zoom", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> RED_THREAD_VISION =registryUtil.registerDataComponentType("red_thread_vision", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> STEALTH_CROUCHING = registryUtil.registerDataComponentType("stealth_crouching", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> ARROW_MAGNETISM = registryUtil.registerDataComponentType("arrow_magnetism", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Float>> EFFICIENT_EATER = registryUtil.registerDataComponentType("efficient_eater", DataComponentType.<Float>builder().persistent(Codec.FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).cacheEncoding().build());
	public static final Holder<DataComponentType<Float>> PERFECT_DODGE_PROBABILITY = registryUtil.registerDataComponentType("perfect_dodge_probability", DataComponentType.<Float>builder().persistent(ExtraCodecs.POSITIVE_FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).cacheEncoding().build());
	public static final Holder<DataComponentType<Integer>> HASTE_AMPLIFIER = registryUtil.registerDataComponentType("haste_amplifier", DataComponentType.<Integer>builder().persistent(ExtraCodecs.UNSIGNED_BYTE).networkSynchronized(ByteBufCodecs.INT).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> SWAP_HOTBAR_ABILITY = registryUtil.registerDataComponentType("swap_hotbar_ability", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> SWAP_HOTBAR_MODIFIER = registryUtil.registerDataComponentType("swap_hotbar_modifier", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Integer>> HIGH_JUMP_AMPLIFIER = registryUtil.registerDataComponentType("high_jump_amplifier", DataComponentType.<Integer>builder().persistent(ExtraCodecs.UNSIGNED_BYTE).networkSynchronized(ByteBufCodecs.INT).cacheEncoding().build());
	public static final Holder<DataComponentType<Float>> GRADUALLY_GLIDING_MULTIPLIER = registryUtil.registerDataComponentType("gradually_gliding_multiplier", DataComponentType.<Float>builder().persistent(ExtraCodecs.POSITIVE_FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> AGILE_RANGER_MODIFIER = registryUtil.registerDataComponentType("agile_ranger_modifier", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> DOUBLE_JUMP = registryUtil.registerDataComponentType("double_jump", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Long>> SIDESTEP_COOLDOWN = registryUtil.registerDataComponentType("sidestep_cooldown", DataComponentType.<Long>builder().persistent(Codec.LONG).networkSynchronized(ByteBufCodecs.VAR_LONG).cacheEncoding().build());
	public static final Holder<DataComponentType<Double>> STRAIGHT_AHEAD_MULTIPLIER = registryUtil.registerDataComponentType("straight_ahead_multiplier", DataComponentType.<Double>builder().persistent(Codec.DOUBLE).networkSynchronized(ByteBufCodecs.DOUBLE).cacheEncoding().build());
	public static final Holder<DataComponentType<Float>> SLIMY_SOLES_COEFFICIENT = registryUtil.registerDataComponentType("slimy_soles_coefficient", DataComponentType.<Float>builder().persistent(ExtraCodecs.POSITIVE_FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> WATER_WALK = registryUtil.registerDataComponentType("water_walk", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> ALL_NIGHT_GOGGLES = registryUtil.registerDataComponentType("all_night_goggles", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<ItemDisplayContents>> ITEM_DISPLAY = registryUtil.registerDataComponentType("item_display", DataComponentType.<ItemDisplayContents>builder().persistent(ItemDisplayContents.CODEC).networkSynchronized(ItemDisplayContents.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> UNRESTRAINED = registryUtil.registerDataComponentType("unrestrained", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());

	public static final Holder<DataComponentType<Unit>> SWIFT_SWIM = registryUtil.registerDataComponentType("swift_swim", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> HIGH_STEP = registryUtil.registerDataComponentType("high_step", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> AQUATIC_AGILITY = registryUtil.registerDataComponentType("aquatic_agility", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());

	// Phase and DimensionType must sync for the Moon Dial's model property and Level for tooltip. DimensionType is the only one allowed to trigger the swap animation in first-person hand
	public static final Holder<DataComponentType<Optional<MoonPhase>>> MOON_DIAL_PHASE = registryUtil.registerDataComponentType("moon_dial_phase", DataComponentType.<Optional<MoonPhase>>builder().persistent(ExtraCodecs.optionalEmptyMap(MoonPhase.CODEC)).networkSynchronized(ByteBufCodecs.VAR_INT.map(index -> MoonPhase.values()[index], MoonPhase::index).apply(ByteBufCodecs::optional)).cacheEncoding().ignoreSwapAnimation().build());
	public static final Holder<DataComponentType<ResourceKey<DimensionType>>> MOON_DIAL_DIMENSION = registryUtil.registerDataComponentType("moon_dial_dimension", DataComponentType.<ResourceKey<DimensionType>>builder().persistent(ResourceKey.codec(Registries.DIMENSION_TYPE)).networkSynchronized(ResourceKey.streamCodec(Registries.DIMENSION_TYPE)).cacheEncoding().build());
	public static final Holder<DataComponentType<ResourceKey<Level>>> MOON_DIAL_LEVEL = registryUtil.registerDataComponentType("moon_dial_level", DataComponentType.<ResourceKey<Level>>builder().persistent(ResourceKey.codec(Registries.DIMENSION)).networkSynchronized(ResourceKey.streamCodec(Registries.DIMENSION)).ignoreSwapAnimation().build());

	private static <T> Holder<DataComponentType<T>> register(String name, final Codec<T> codec) {
		return register(name, codec, null);
	}

	private static <T> Holder<DataComponentType<T>> register(String name, final Codec<T> codec, @Nullable final StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec) {
		if (streamCodec == null) {
			return registryUtil.registerDataComponentType(name, DataComponentType.<T>builder().persistent(codec).build());
		} else {
			return registryUtil.registerDataComponentType(name, DataComponentType.<T>builder().persistent(codec).networkSynchronized(streamCodec).build());
		}
	}

	public static void register() {
		TFCommon.LOGGER.info("Registering data component types...");
	}
}