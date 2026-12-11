package twilightforest.fabric;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.HitResult;

public final class TFCommonEvents {

	public static final Event<EntityTick> ENTITY_TICK = EventFactory.create(EntityTick.class, EventFactory.Behavior.INVOKE_ALL);
	public interface EntityTick { void entityTick(Entity entity); }

	public static final Event<PlayerTick> PLAYER_TICK = EventFactory.create(PlayerTick.class, EventFactory.Behavior.INVOKE_ALL);
	public interface PlayerTick { void playerTick(Player player); }

	public static final Event<ProjectileImpact> PROJECTILE_IMPACT = EventFactory.create(ProjectileImpact.class, EventFactory.Behavior.STOP_ON_FALSE);
	public interface ProjectileImpact { boolean projectileImpact(Projectile projectile, HitResult ray); }
}
