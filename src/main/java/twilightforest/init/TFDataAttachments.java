package twilightforest.init;

import com.mojang.authlib.GameProfile;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.minecraft.core.UUIDUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.Unit;
import twilightforest.TwilightForestMod;
import twilightforest.components.entity.*;
import twilightforest.util.BlockCapabilityDirectionalCache;
import twilightforest.util.Codecs;

public class TFDataAttachments {

	public static final AttachmentType<Boolean> FEATHER_FAN = AttachmentRegistry.create(TwilightForestMod.prefix("feather_fan_falling"), b -> b.initializer(() -> false).persistent(Codec.BOOL.fieldOf("feather_fan_falling").codec()).syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all()));
	public static final AttachmentType<PotionFlaskTrackingAttachment> FLASK_DOSES = AttachmentRegistry.create(TwilightForestMod.prefix("flask_doses"), b -> b.initializer(PotionFlaskTrackingAttachment::new).persistent(PotionFlaskTrackingAttachment.CODEC.codec()));
	public static final AttachmentType<FortificationShieldAttachment> FORTIFICATION_SHIELDS = AttachmentRegistry.create(TwilightForestMod.prefix("fortification_shields"), b -> b.initializer(FortificationShieldAttachment::new).persistent(FortificationShieldAttachment.CODEC.codec()).syncWith(FortificationShieldAttachment.STREAM_CODEC, AttachmentSyncPredicate.all()));
	public static final AttachmentType<GiantPickaxeMiningAttachment> GIANT_PICKAXE_MINING = AttachmentRegistry.create(TwilightForestMod.prefix("giant_pickaxe_mining"), b -> b.initializer(GiantPickaxeMiningAttachment::new));
	public static final AttachmentType<YetiThrowAttachment> YETI_THROWING = AttachmentRegistry.create(TwilightForestMod.prefix("yeti_throwing"), b -> b.initializer(YetiThrowAttachment::new));
	public static final AttachmentType<MultiplayerInclusivityAttachment> MULTIPLAYER_FIGHT = AttachmentRegistry.create(TwilightForestMod.prefix("multiplayer_fight"), b -> b.initializer(MultiplayerInclusivityAttachment::new));
	public static final AttachmentType<TFPortalAttachment> TF_PORTAL_COOLDOWN = AttachmentRegistry.create(TwilightForestMod.prefix("tf_portal_cooldown"), b -> b.initializer(TFPortalAttachment::new));
	public static final AttachmentType<SmashBlocksEnchantmentAttachment> SMASH_BLOCKS = AttachmentRegistry.create(TwilightForestMod.prefix("smash_blocks"), b -> b.initializer(SmashBlocksEnchantmentAttachment::new).persistent(SmashBlocksEnchantmentAttachment.CODEC.codec()));
	public static final AttachmentType<GameProfile> ZOMBIFIED_PLAYER = AttachmentRegistry.create(TwilightForestMod.prefix("zombified_player"), b -> b.initializer(() -> UUIDUtil.createOfflineProfile("GizmoTheMoonPig")).persistent(Codecs.SIMPLE_GAME_PROFILE.codec()));
	public static final AttachmentType<Unit> LEASH_PATHFINDER_OVERRIDE = AttachmentRegistry.create(TwilightForestMod.prefix("leashed_pathfinder_override"), b -> b.initializer(() -> Unit.INSTANCE).persistent(MapCodec.unit(Unit.INSTANCE).codec()));
	public static final AttachmentType<Unit> BANISHED_TO_TWILIGHT_FOREST = AttachmentRegistry.create(TwilightForestMod.prefix("twilightforest_banished"), b -> b.initializer(() -> Unit.INSTANCE).persistent(MapCodec.unit(Unit.INSTANCE).codec()).copyOnDeath());
	public static final AttachmentType<TravellersWingsAttachment> TRAVELLERS_WINGS = AttachmentRegistry.create(TwilightForestMod.prefix("travellers_wings"), b -> b.initializer(TravellersWingsAttachment::new));
	public static final AttachmentType<TravellersWingsAnimAttachment> TRAVELLERS_WINGS_ANIM = AttachmentRegistry.create(TwilightForestMod.prefix("travellers_wings_anim"), b -> b.initializer(TravellersWingsAnimAttachment::new));
	public static final AttachmentType<Boolean> IS_USING_GOGGLES_ZOOM_MODIFIER = AttachmentRegistry.create(TwilightForestMod.prefix("is_using_goggles_zoom_modifier"), b -> b.initializer(() -> false).persistent(Codec.BOOL.fieldOf("zooming").codec()).syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all()));
	public static final AttachmentType<Boolean> TRAVELLERS_GOGGLES_RED_THREAD_VISION = AttachmentRegistry.create(TwilightForestMod.prefix("travellers_goggles_red_thread_vision"), b -> b.initializer(() -> true).persistent(Codec.BOOL.fieldOf("red_thread_vision").codec()));
	public static final AttachmentType<Long> LAST_TICK_WATER_WALKING = AttachmentRegistry.create(TwilightForestMod.prefix("last_tick_water_walking"), b -> b.initializer(() -> 0L).persistent(Codec.LONG.fieldOf("last_water_walking_tick").codec()));
	public static final AttachmentType<Boolean> HAS_DOUBLE_JUMP = AttachmentRegistry.create(TwilightForestMod.prefix("has_double_jump"), b -> b.initializer(() -> false).persistent(Codec.BOOL.fieldOf("double_jump").codec()));
	public static final AttachmentType<Integer> DOUBLE_JUMP_VALIDATOR = AttachmentRegistry.create(TwilightForestMod.prefix("double_jump_validator"), b -> b.initializer(() -> 0).persistent(Codec.INT.fieldOf("double_jump_count").codec()));
	public static final AttachmentType<Integer> DOUBLE_JUMP_VALIDATOR_LAST_CHECK = AttachmentRegistry.create(TwilightForestMod.prefix("double_jump_validator_last_check"), b -> b.initializer(() -> 0).persistent(Codec.INT.fieldOf("last_double_jump_count").codec()));
	public static final AttachmentType<Long> LAST_DAMAGE_ARMOR_TIME = AttachmentRegistry.create(TwilightForestMod.prefix("last_damage_armor_time"), b -> b.initializer(() -> 0L).persistent(Codec.LONG.fieldOf("last_armor_damage_timestamp").codec()));
	public static final AttachmentType<Integer> LAST_JUMP_KEY_PRESS_TIME = AttachmentRegistry.create(TwilightForestMod.prefix("last_jump_key_press_time"), b -> b.initializer(() -> 0).persistent(Codec.INT.fieldOf("last_jump_key_press").codec()));
	public static final AttachmentType<Float> LAST_HORIZONTAL_IMPULSE = AttachmentRegistry.create(TwilightForestMod.prefix("last_horizontal_impulse"), b -> b.initializer(() -> 0F).persistent(Codec.FLOAT.fieldOf("last_horizontal_impulse").codec()));
	public static final AttachmentType<Float> LAST_NON_ZERO_HORIZONTAL_IMPULSE = AttachmentRegistry.create(TwilightForestMod.prefix("last_non_horizontal_impulse"), b -> b.initializer(() -> 0F).persistent(Codec.FLOAT.fieldOf("last_non_horizontal_impulse").codec()));
	public static final AttachmentType<Integer> LAST_HORIZONTAL_WALKING_TIME = AttachmentRegistry.create(TwilightForestMod.prefix("last_horizontal_walking_time"), b -> b.initializer(() -> 0).persistent(Codec.INT.fieldOf("last_horizontal_walk_time").codec()));
	public static final AttachmentType<Integer> SIDESTEP_VALIDATOR = AttachmentRegistry.create(TwilightForestMod.prefix("sidestep_validator"), b -> b.initializer(() -> 0).persistent(Codec.INT.fieldOf("side_step_count").codec()));
	public static final AttachmentType<Integer> SIDESTEP_VALIDATOR_LAST_CHECK = AttachmentRegistry.create(TwilightForestMod.prefix("sidestep_validator_last_check"), b -> b.initializer(() -> 0).persistent(Codec.INT.fieldOf("last_side_step_count").codec()));
	public static final AttachmentType<Boolean> IS_GRADUALLY_GLIDING = AttachmentRegistry.create(TwilightForestMod.prefix("is_gradually_gliding"), b -> b.initializer(() -> false).persistent(Codec.BOOL.fieldOf("gliding").codec()).syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all()));
	public static final AttachmentType<SlimySolesAttachment> SLIMY_SOLES_BOUNCE_INFO = AttachmentRegistry.create(TwilightForestMod.prefix("slimy_soles_bounce_info"), b -> b.initializer(SlimySolesAttachment::new).persistent(SlimySolesAttachment.CODEC.codec()));
	public static final AttachmentType<CharmAttachment> CHARM_INVENTORY = AttachmentRegistry.create(TwilightForestMod.prefix("charm_inventory"), b -> b.initializer(CharmAttachment::new).persistent(CharmAttachment.CODEC.codec()).copyOnDeath());
	public static final AttachmentType<BlockCapabilityDirectionalCache<Storage<ItemVariant>>> SORTING_CORE_CAPABILITY_CACHE = AttachmentRegistry.create(TwilightForestMod.prefix("sorting_core_capability_cache"), b -> b.initializer(() -> new BlockCapabilityDirectionalCache<>(ItemStorage.SIDED)));
	public static final AttachmentType<CompoundTag> FABRIC_CHARM_DATA = AttachmentRegistry.create(TwilightForestMod.prefix("charm_data"), b -> b.initializer(CompoundTag::new).persistent(CompoundTag.CODEC));
	public static final AttachmentType<Boolean> FABRIC_ENDER_ARROW = AttachmentRegistry.create(TwilightForestMod.prefix("is_ender_arrow"), b -> b.initializer(() -> false).persistent(Codec.BOOL));
}
