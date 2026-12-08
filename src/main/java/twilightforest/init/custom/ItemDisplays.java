package twilightforest.init.custom;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.client.overlay.display.ClockDisplay;
import twilightforest.client.overlay.display.CompassDisplay;
import twilightforest.client.overlay.display.MapDisplay;
import twilightforest.client.overlay.display.MoonDialDisplay;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.init.TFItems;
import twilightforest.item.travellers_gear.modifiers.display.ItemDisplayType;

import java.util.Optional;

public class ItemDisplays {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<ItemDisplayType> MAP = registryUtil.registerItemDisplayType("map", new ItemDisplayType(stack -> stack.getItem() instanceof MapItem, () -> new MapDisplay(), Optional.of(TFCommon.prefix("textures/item/map_display.png"))));
	public static final Holder<ItemDisplayType> COMPASS = registryUtil.registerItemDisplayType("compass", new ItemDisplayType(stack -> stack.is(Items.COMPASS), () -> new CompassDisplay(), Optional.of(TFCommon.prefix("textures/item/compass_display.png"))));
	public static final Holder<ItemDisplayType> CLOCK = registryUtil.registerItemDisplayType("clock", new ItemDisplayType(stack -> stack.is(Items.CLOCK), () -> new ClockDisplay(), Optional.of(TFCommon.prefix("textures/item/clock_display.png"))));
	public static final Holder<ItemDisplayType> MOON_DIAL = registryUtil.registerItemDisplayType("moon_dial", new ItemDisplayType(stack -> stack.is(TFItems.MOON_DIAL), () -> new MoonDialDisplay(), Optional.of(TFCommon.prefix("textures/item/moon_dial_display.png"))));

	public static void register() {
		TFCommon.LOGGER.info("Registering item display types...");
	}
}
