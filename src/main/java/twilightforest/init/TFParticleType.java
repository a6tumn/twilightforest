package twilightforest.init;

import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import tamaized.beanification.Autowired;
import twilightforest.fabric.util.RegistryUtil;

import java.util.function.Function;

public class TFParticleType {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<ParticleType<?>> LARGE_FLAME = registryUtil.registerParticleType("large_flame", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> LEAF_RUNE = registryUtil.registerParticleType("leaf_rune", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> BOSS_TEAR = registryUtil.registerParticleType("boss_tear", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> GHAST_TRAP = registryUtil.registerParticleType("ghast_trap", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> PROTECTION = registryUtil.registerParticleType("protection", FabricParticleTypes.simple(true));
	public static final Holder<ParticleType<?>> SNOW = registryUtil.registerParticleType("snow", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> SNOW_WARNING = registryUtil.registerParticleType("snow_warning", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> EXTENDED_SNOW_WARNING = registryUtil.registerParticleType("extended_snow_warning", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> SNOW_GUARDIAN = registryUtil.registerParticleType("snow_guardian", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> ICE_BEAM = registryUtil.registerParticleType("ice_beam", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> ANNIHILATE = registryUtil.registerParticleType("annihilate", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> PERFECT_DODGE = registryUtil.registerParticleType("perfect_dodge", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> DOUBLE_JUMP = registryUtil.registerParticleType("double_jump", FabricParticleTypes.simple(true));
	public static final Holder<ParticleType<?>> HUGE_SMOKE = registryUtil.registerParticleType("huge_smoke", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> FIREFLY = registryUtil.registerParticleType("firefly", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> WANDERING_FIREFLY = registryUtil.registerParticleType("wandering_firefly", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> PARTICLE_SPAWNER_FIREFLY = registryUtil.registerParticleType("particle_spawner_firefly", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> FALLEN_LEAF = register("fallen_leaf", false, ColorParticleOption::codec, ColorParticleOption::streamCodec);
	public static final Holder<ParticleType<?>> DIM_FLAME = registryUtil.registerParticleType("dim_flame", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> OMINOUS_FLAME = registryUtil.registerParticleType("ominous_flame", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> SORTING_PARTICLE = registryUtil.registerParticleType("sorting_particle", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> TRANSFORMATION_PARTICLE = registryUtil.registerParticleType("transformation_particle", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> LOG_CORE_PARTICLE = registryUtil.registerParticleType("log_core_particle", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> CLOUD_PUFF = registryUtil.registerParticleType("cloud_puff", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> MAGIC_EFFECT = register("magic_effect", false, ColorParticleOption::codec, ColorParticleOption::streamCodec);
	public static final Holder<ParticleType<?>> ANGRY_LICH = registryUtil.registerParticleType("angry_lich", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> TWILIGHT_ORB = registryUtil.registerParticleType("twilight_orb", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> SHIELD_BREAK = registryUtil.registerParticleType("shield_break", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<?>> DRYING_RACK = registryUtil.registerParticleType("drying_rack", FabricParticleTypes.simple(false));

	private static <T extends ParticleOptions> Holder<ParticleType<?>> register(String name, boolean overrideLimiter, Function<ParticleType<T>, MapCodec<T>> codec, Function<ParticleType<T>, StreamCodec<? super RegistryFriendlyByteBuf, T>> streamCodec) {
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
}
