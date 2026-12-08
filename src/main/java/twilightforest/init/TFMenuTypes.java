package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.inventory.UncraftingMenu;

public class TFMenuTypes {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<MenuType<UncraftingMenu>> UNCRAFTING = registryUtil.registerMenuType("uncrafting", new MenuType<>(UncraftingMenu::fromNetwork, FeatureFlags.REGISTRY.allFlags()));

	public static void register() {
		TFCommon.LOGGER.info("Registering menu types...");
	}
}
