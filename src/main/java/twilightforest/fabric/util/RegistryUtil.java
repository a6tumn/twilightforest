package twilightforest.fabric.util;

import com.mojang.serialization.MapCodec;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.predicates.DataComponentPredicate;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.saveddata.maps.MapDecorationType;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import tamaized.beanification.Component;
import twilightforest.TFRegistries;
import twilightforest.TwilightForestMod;
import twilightforest.item.travellers_gear.modifiers.TravellersModifier;
import twilightforest.item.travellers_gear.modifiers.display.ItemDisplayType;
import twilightforest.util.Enforcement;
import twilightforest.world.components.chunkblanketing.ChunkBlanketProcessor;
import twilightforest.world.components.chunkblanketing.ChunkBlanketType;
import twilightforest.world.components.layer.vanillalegacy.BiomeLayerType;
import twilightforest.world.components.structures.markerhandler.TemplateMarkerHandlerType;

@Component
public class RegistryUtil {

	public Holder<BiomeLayerType> registerBiomeLayerType(String name, BiomeLayerType value) {
		return Registry.registerForHolder(
			TFRegistries.BIOME_LAYER_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<ChunkBlanketType> registerChunkBlanketType(String name, MapCodec<? extends ChunkBlanketProcessor> codec) {
		return Registry.registerForHolder(
			TFRegistries.CHUNK_BLANKET_TYPES,
			TwilightForestMod.prefix(name),
			() -> codec
		);
	}

	public Holder<Enforcement> registerEnforcement(String name, Enforcement value) {
		return Registry.registerForHolder(
			TFRegistries.ENFORCEMENT,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<ItemDisplayType> registerItemDisplayType(String name, ItemDisplayType value) {
		return Registry.registerForHolder(
			TFRegistries.ITEM_DISPLAY_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<TemplateMarkerHandlerType> registerTemplateMarkerHandlerType(String name, TemplateMarkerHandlerType value) {
		return Registry.registerForHolder(
			TFRegistries.TEMPLATE_MARKER_HANDLER_TYPES,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<MapCodec<? extends TravellersModifier>> registerTravellersModifierType(String name, MapCodec<? extends TravellersModifier> codec) {
		return Registry.registerForHolder(
			TFRegistries.TRAVELLERS_MODIFIER_TYPE,
			TwilightForestMod.prefix(name),
			codec
		);
	}

	public <T extends CriterionTriggerInstance, C extends CriterionTrigger<T>> Holder<C> registerCriterionTrigger(String name, C value) {
		return Registry.registerForHolder(
			BuiltInRegistries.TRIGGER_TYPES,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<Attribute> registerAttribute(String name, Attribute value) {
		return Registry.registerForHolder(
			BuiltInRegistries.ATTRIBUTE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public <T extends BlockEntity> Holder<BlockEntityType<T>> registerBlockEntityType(String name, BlockEntityType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.BLOCK_ENTITY_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public <T extends Block> Holder<T> registerBlock(String name, T value) {
		return Registry.registerForHolder(
			BuiltInRegistries.BLOCK,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<MapCodec<? extends WorldCarver>> registerCarverType(String name, MapCodec<? extends WorldCarver> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.CARVER_TYPE,
			TwilightForestMod.prefix(name),
			codec
		);
	}

	public Holder<ConsumeEffect.Type<?>> registerConsumeEffectType(String name, ConsumeEffect.Type<?> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.CONSUME_EFFECT_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<CreativeModeTab> registerCreativeModeTab(String name, CreativeModeTab value) {
		return Registry.registerForHolder(
			BuiltInRegistries.CREATIVE_MODE_TAB,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public <T> Holder<DataComponentType<T>> registerDataComponentType(String name, DataComponentType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.DATA_COMPONENT_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<MapCodec<? extends DensityFunction>> registerDensityFunctionType(String name, MapCodec<? extends DensityFunction> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.DENSITY_FUNCTION_TYPE,
			TwilightForestMod.prefix(name),
			codec
		);
	}

	public Holder<MapCodec<? extends EnchantmentEntityEffect>> registerEnchantmentEntityEffectType(String name, MapCodec<? extends EnchantmentEntityEffect> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.ENCHANTMENT_ENTITY_EFFECT_TYPE,
			TwilightForestMod.prefix(name),
			codec
		);
	}

	public <T extends Entity> Holder<EntityType<T>> registerEntityType(String name, EntityType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.ENTITY_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<FoliagePlacerType<?>> registerFoliagePlacerType(String name, FoliagePlacerType<?> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.FOLIAGE_PLACER_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public <T extends TreeDecorator> Holder<TreeDecoratorType<T>> registerTreeDecoratorType(String name, TreeDecoratorType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.TREE_DECORATOR_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<MapCodec<? extends PlacementModifier>> registerPlacementModifierType(String name, MapCodec<? extends PlacementModifier> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.PLACEMENT_MODIFIER_TYPE,
			TwilightForestMod.prefix(name),
			codec
		);
	}

	public <T extends TrunkPlacer> Holder<TrunkPlacerType<T>> registerTrunkPlacerType(String name, TrunkPlacerType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.TRUNK_PLACER_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<MapCodec<? extends Feature>> registerFeatureType(String name, MapCodec<? extends Feature> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.FEATURE_TYPE,
			TwilightForestMod.prefix(name),
			codec
		);
	}

	public <T> Holder<GameRule<T>> registerGameRule(String name, GameRule<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.GAME_RULE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public <T extends Item> Holder<T> registerItem(String name, T value) {
		return Registry.registerForHolder(
			BuiltInRegistries.ITEM,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<DataComponentPredicate.Type<?>> registerDataComponentPredicateType(String name, DataComponentPredicate.Type<?> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.DATA_COMPONENT_PREDICATE_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<MapCodec<? extends LootItemCondition>> registerLootConditionType(String name, MapCodec<? extends LootItemCondition> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.LOOT_CONDITION_TYPE,
			TwilightForestMod.prefix(name),
			codec
		);
	}

	public Holder<MapCodec<? extends LootItemFunction>> registerLootFunctionType(String name, MapCodec<? extends LootItemFunction> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.LOOT_FUNCTION_TYPE,
			TwilightForestMod.prefix(name),
			codec
		);
	}

	public Holder<MapCodec<? extends ContextIntProvider>> registerContextIntProviderType(String name, MapCodec<? extends ContextIntProvider> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.CONTEXT_INT_PROVIDER_TYPE,
			TwilightForestMod.prefix(name),
			codec
		);
	}

	public Holder<MapDecorationType> registerMapDecorationType(String name, MapDecorationType value) {
		return Registry.registerForHolder(
			BuiltInRegistries.MAP_DECORATION_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<MenuType<?>> registerMenuType(String name, MenuType<?> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.MENU,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<MobEffect> registerMobEffect(String name, MobEffect value) {
		return Registry.registerForHolder(
			BuiltInRegistries.MOB_EFFECT,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public <T extends ParticleType<?>> Holder<T> registerParticleType(String name, T value) {
		return Registry.registerForHolder(
			BuiltInRegistries.PARTICLE_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public <T extends Recipe<?>> Holder<RecipeSerializer<T>> registerRecipeSerializer(String name, RecipeSerializer<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.RECIPE_SERIALIZER,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public <T extends Recipe<?>> Holder<RecipeType<T>> registerRecipeType(String name, RecipeType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.RECIPE_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<SoundEvent> registerSoundEvent(String name, SoundEvent value) {
		return Registry.registerForHolder(
			BuiltInRegistries.SOUND_EVENT,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<Identifier> registerCustomStat(String name, Identifier value) {
		return Registry.registerForHolder(
			BuiltInRegistries.CUSTOM_STAT,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<StructurePieceType> registerStructurePiece(String name, StructurePieceType value) {
		return Registry.registerForHolder(
			BuiltInRegistries.STRUCTURE_PIECE,
			TwilightForestMod.prefix(name),
			value
		);
	}

	public Holder<MapCodec<? extends StructurePlacement>> registerStructurePlacement(String name, MapCodec<? extends StructurePlacement> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.STRUCTURE_PLACEMENT,
			TwilightForestMod.prefix(name),
			codec
		);
	}

	public Holder<MapCodec<? extends StructureProcessor>> registerStructureProcessor(String name, MapCodec<? extends StructureProcessor> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.STRUCTURE_PROCESSOR,
			TwilightForestMod.prefix(name),
			codec
		);
	}

	public <T extends Structure> Holder<StructureType<?>> registerStructureType(String name, StructureType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.STRUCTURE_TYPE,
			TwilightForestMod.prefix(name),
			value
		);
	}
}
