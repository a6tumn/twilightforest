package twilightforest.init;

import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;

import java.util.function.Function;

public class TFParticleType {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<SimpleParticleType> LARGE_FLAME = registryUtil.registerParticleType("large_flame", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> LEAF_RUNE = registryUtil.registerParticleType("leaf_rune", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> BOSS_TEAR = registryUtil.registerParticleType("boss_tear", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> GHAST_TRAP = registryUtil.registerParticleType("ghast_trap", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> PROTECTION = registryUtil.registerParticleType("protection", FabricParticleTypes.simple(true));
	public static final Holder<SimpleParticleType> SNOW = registryUtil.registerParticleType("snow", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> SNOW_WARNING = registryUtil.registerParticleType("snow_warning", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> EXTENDED_SNOW_WARNING = registryUtil.registerParticleType("extended_snow_warning", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> SNOW_GUARDIAN = registryUtil.registerParticleType("snow_guardian", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> ICE_BEAM = registryUtil.registerParticleType("ice_beam", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> ANNIHILATE = registryUtil.registerParticleType("annihilate", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> PERFECT_DODGE = registryUtil.registerParticleType("perfect_dodge", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> DOUBLE_JUMP = registryUtil.registerParticleType("double_jump", FabricParticleTypes.simple(true));
	public static final Holder<SimpleParticleType> HUGE_SMOKE = registryUtil.registerParticleType("huge_smoke", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> FIREFLY = registryUtil.registerParticleType("firefly", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> WANDERING_FIREFLY = registryUtil.registerParticleType("wandering_firefly", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> PARTICLE_SPAWNER_FIREFLY = registryUtil.registerParticleType("particle_spawner_firefly", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<ColorParticleOption>> FALLEN_LEAF = register("fallen_leaf", false, ColorParticleOption::codec, ColorParticleOption::streamCodec);
	public static final Holder<SimpleParticleType> DIM_FLAME = registryUtil.registerParticleType("dim_flame", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> OMINOUS_FLAME = registryUtil.registerParticleType("ominous_flame", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> SORTING_PARTICLE = registryUtil.registerParticleType("sorting_particle", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> TRANSFORMATION_PARTICLE = registryUtil.registerParticleType("transformation_particle", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> LOG_CORE_PARTICLE = registryUtil.registerParticleType("log_core_particle", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> CLOUD_PUFF = registryUtil.registerParticleType("cloud_puff", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<ColorParticleOption>> MAGIC_EFFECT = register("magic_effect", false, ColorParticleOption::codec, ColorParticleOption::streamCodec);
	public static final Holder<SimpleParticleType> ANGRY_LICH = registryUtil.registerParticleType("angry_lich", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> TWILIGHT_ORB = registryUtil.registerParticleType("twilight_orb", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> SHIELD_BREAK = registryUtil.registerParticleType("shield_break", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> DRYING_RACK = registryUtil.registerParticleType("drying_rack", FabricParticleTypes.simple(false));

	private static <T extends ParticleOptions> Holder<ParticleType<T>> register(String name, boolean overrideLimiter, Function<ParticleType<T>, MapCodec<T>> codec, Function<ParticleType<T>, StreamCodec<? super RegistryFriendlyByteBuf, T>> streamCodec) {
		return registryUtil.registerParticleType(name, new ParticleType<T>(overrideLimiter) {
			@Override
			public MapCodec<T> codec() {
				return codec.apply(this);
			}

			@Override
			public StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec() {
				return streamCodec.apply(this);
			}
		});
	}

	public static void register() {
		TFCommon.LOGGER.info("Registering particle types...");
	}
}
