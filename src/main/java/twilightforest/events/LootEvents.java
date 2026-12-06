package twilightforest.events;

import com.mojang.datafixers.util.Pair;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import tamaized.beanification.Component;
import tamaized.beanification.PostConstruct;
import twilightforest.components.entity.GiantPickaxeMiningAttachment;
import twilightforest.init.TFDataAttachments;
import twilightforest.init.TFItems;
import twilightforest.loot.conditions.GiantPickUsedCondition;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class LootEvents {

	private static final GiantPickUsedCondition GIANT_PICK_USED = new GiantPickUsedCondition(LootContext.EntityTarget.THIS);

	public static Map<Block, Item> GIANT_BLOCK_CONVERSIONS = new HashMap<>();

	@PostConstruct
	private void setup() {
		LootTableEvents.MODIFY_DROPS.register(this::handleFieryToolDrops);
		LootTableEvents.MODIFY_DROPS.register(this::handleGiantToolGrouping);
	}

	private void handleFieryToolDrops(Holder<LootTable> lootTable, LootContext context, List<ItemStack> drops) {
		ItemInstance tool = context.getOptional(LootContextParams.TOOL);
		if (tool == null || !tool.is(TFItems.FIERY_PICKAXE))
			return;

		List<Pair<ItemStack, Float>> list = drops.stream().map(stack ->
			context.getLevel().recipeAccess().getRecipeFor(
					RecipeType.SMELTING,
					new SingleRecipeInput(stack),
					context.getLevel()
				)
				.map(holder -> {
					ItemStack result = holder.value().assemble(new SingleRecipeInput(stack)).copy();
					result.setCount(stack.getCount() * result.getCount());
					return Pair.of(result, holder.value().experience());
				})
				.filter(pair -> !pair.getFirst().isEmpty())
				.orElse(Pair.of(stack, 0.0F))).toList();

		float xp = (float) list.stream().mapToDouble(Pair::getSecond).sum();
		if (xp > 0.0F && context.getOptional(LootContextParams.THIS_ENTITY) instanceof Entity entity)
			ExperienceOrb.award(context.getLevel(), entity.position(), Math.round(xp));

		drops.clear();
		drops.addAll(list.stream().map(Pair::getFirst).toList());
	}

	private void handleGiantToolGrouping(Holder<LootTable> lootTable, LootContext context, List<ItemStack> drops) {
		if (!GIANT_PICK_USED.test(context))
			return;

		if (context.getOptional(LootContextParams.THIS_ENTITY) instanceof Player player) {
			if (!drops.isEmpty() && drops.getFirst().getItem() instanceof BlockItem block) {
				if (GIANT_BLOCK_CONVERSIONS.containsKey(block.getBlock())) {
					GiantPickaxeMiningAttachment attachment = player.getAttachedOrCreate(TFDataAttachments.GIANT_PICKAXE_MINING);
					int blockConversion = attachment.getGiantBlockConversion();
					attachment.setGiantBlockConversion(blockConversion - 1);
					drops.clear();
					if (blockConversion == 64)
						drops.add(new ItemStack(GIANT_BLOCK_CONVERSIONS.get(block.getBlock())));
				}
			}
		}
	}
}
