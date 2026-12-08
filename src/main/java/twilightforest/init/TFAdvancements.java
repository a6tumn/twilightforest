package twilightforest.init;

import net.minecraft.core.Holder;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.advancements.*;
import twilightforest.advancements.AddModifierTrigger;
import twilightforest.fabric.util.RegistryUtil;

public class TFAdvancements {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<SimpleAdvancementTrigger> MADE_TF_PORTAL = registryUtil.registerCriterionTrigger("make_tf_portal", new SimpleAdvancementTrigger());
	public static final Holder<SimpleAdvancementTrigger> CONSUME_HYDRA_CHOP = registryUtil.registerCriterionTrigger("consume_hydra_chop_on_low_hunger", new SimpleAdvancementTrigger());
	public static final Holder<SimpleAdvancementTrigger> QUEST_RAM_COMPLETED = registryUtil.registerCriterionTrigger("complete_quest_ram", new SimpleAdvancementTrigger());
	public static final Holder<SimpleAdvancementTrigger> PLACED_TROPHY_ON_PEDESTAL = registryUtil.registerCriterionTrigger("placed_on_trophy_pedestal", new SimpleAdvancementTrigger());
	public static final Holder<SimpleAdvancementTrigger> ACTIVATED_GHAST_TRAP = registryUtil.registerCriterionTrigger("activate_ghast_trap", new SimpleAdvancementTrigger());
	public static final Holder<StructureClearedTrigger> STRUCTURE_CLEARED = registryUtil.registerCriterionTrigger("structure_cleared", new StructureClearedTrigger());
	public static final Holder<DrinkFromFlaskTrigger> DRINK_FROM_FLASK = registryUtil.registerCriterionTrigger("drink_from_flask", new DrinkFromFlaskTrigger());
	public static final Holder<KillBugTrigger> KILL_BUG = registryUtil.registerCriterionTrigger("kill_bug", new KillBugTrigger());
	public static final Holder<HurtBossTrigger> HURT_BOSS = registryUtil.registerCriterionTrigger("hurt_boss", new HurtBossTrigger());
	public static final Holder<SimpleAdvancementTrigger> KILL_ALL_PHANTOMS = registryUtil.registerCriterionTrigger("kill_all_phantoms", new SimpleAdvancementTrigger());
	public static final Holder<UncraftItemTrigger> UNCRAFT_ITEM = registryUtil.registerCriterionTrigger("uncraft_item", new UncraftItemTrigger());
	public static final Holder<SimpleAdvancementTrigger> BROKE_GLASS_SWORD = registryUtil.registerCriterionTrigger("broke_glass_sword", new SimpleAdvancementTrigger());
	public static final Holder<AddModifierTrigger> ADD_MODIFIER = registryUtil.registerCriterionTrigger("add_modifier", new AddModifierTrigger());

	public static void register() {
		TFCommon.LOGGER.info("Registering criterion triggers...");
	}
}
