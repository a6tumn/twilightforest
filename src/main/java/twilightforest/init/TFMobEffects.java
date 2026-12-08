package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.potions.FrostedEffect;

public class TFMobEffects {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<MobEffect> FROSTY = registryUtil.registerMobEffect("frosted", new FrostedEffect());

	public static void register() {
		TFCommon.LOGGER.info("Registering mob effects...");
	}
}
