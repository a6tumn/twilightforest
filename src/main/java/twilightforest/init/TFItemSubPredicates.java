package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.core.component.predicates.DataComponentPredicate;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.advancements.predicate.ItemColorPredicate;
import twilightforest.fabric.util.RegistryUtil;

public class TFItemSubPredicates {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<DataComponentPredicate.Type<?>> COLOR = registryUtil.registerDataComponentPredicateType("color", ItemColorPredicate.TYPE);

	public static void register() {
		TFCommon.LOGGER.info("Registering data component predicate types...");
	}
}
