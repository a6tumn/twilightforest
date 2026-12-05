package twilightforest.init;

import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.core.Holder;
import tamaized.beanification.Autowired;
import twilightforest.advancements.*;
import twilightforest.advancements.AddModifierTrigger;
import twilightforest.fabric.util.RegistryUtil;

public class TFAdvancements {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<CriterionTrigger<?>> MADE_TF_PORTAL = registryUtil.registerCriterionTrigger("make_tf_portal", new SimpleAdvancementTrigger());
	public static final Holder<CriterionTrigger<?>> CONSUME_HYDRA_CHOP = registryUtil.registerCriterionTrigger("consume_hydra_chop_on_low_hunger", new SimpleAdvancementTrigger());
	public static final Holder<CriterionTrigger<?>> QUEST_RAM_COMPLETED = registryUtil.registerCriterionTrigger("complete_quest_ram", new SimpleAdvancementTrigger());
	public static final Holder<CriterionTrigger<?>> PLACED_TROPHY_ON_PEDESTAL = registryUtil.registerCriterionTrigger("placed_on_trophy_pedestal", new SimpleAdvancementTrigger());
	public static final Holder<CriterionTrigger<?>> ACTIVATED_GHAST_TRAP = registryUtil.registerCriterionTrigger("activate_ghast_trap", new SimpleAdvancementTrigger());
	public static final Holder<CriterionTrigger<?>> STRUCTURE_CLEARED = registryUtil.registerCriterionTrigger("structure_cleared", new StructureClearedTrigger());
	public static final Holder<CriterionTrigger<?>> DRINK_FROM_FLASK = registryUtil.registerCriterionTrigger("drink_from_flask", new DrinkFromFlaskTrigger());
	public static final Holder<CriterionTrigger<?>> KILL_BUG = registryUtil.registerCriterionTrigger("kill_bug", new KillBugTrigger());
	public static final Holder<CriterionTrigger<?>> HURT_BOSS = registryUtil.registerCriterionTrigger("hurt_boss", new HurtBossTrigger());
	public static final Holder<CriterionTrigger<?>> KILL_ALL_PHANTOMS = registryUtil.registerCriterionTrigger("kill_all_phantoms", new SimpleAdvancementTrigger());
	public static final Holder<CriterionTrigger<?>> UNCRAFT_ITEM = registryUtil.registerCriterionTrigger("uncraft_item", new UncraftItemTrigger());
	public static final Holder<CriterionTrigger<?>> BROKE_GLASS_SWORD = registryUtil.registerCriterionTrigger("broke_glass_sword", new SimpleAdvancementTrigger());
	public static final Holder<CriterionTrigger<?>> ADD_MODIFIER = registryUtil.registerCriterionTrigger("add_modifier", new AddModifierTrigger());
}
