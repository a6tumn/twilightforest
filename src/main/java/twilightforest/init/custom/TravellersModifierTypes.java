package twilightforest.init.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.item.travellers_gear.modifiers.*;

public class TravellersModifierTypes {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<MapCodec<? extends TravellersModifier>> ATTRIBUTE_ENTRY = registryUtil.registerTravellersModifierType("attribute", TravellersEntryModifier.CODEC);
	public static final Holder<MapCodec<? extends TravellersModifier>> BUILTIN = registryUtil.registerTravellersModifierType("builtin", BuiltinTravellersComponentModifier.CODEC);
	public static final Holder<MapCodec<? extends TravellersModifier>> COMPONENT = registryUtil.registerTravellersModifierType("component", TravellersComponentModifier.CODEC);
	public static final Holder<MapCodec<? extends TravellersModifier>> TRANSFERABLE_COMPONENT = registryUtil.registerTravellersModifierType("transferable_component", TransferableComponentModifier.CODEC);

	public static void register() {
		TFCommon.LOGGER.info("Registering travellers modifier types...");
	}
}
