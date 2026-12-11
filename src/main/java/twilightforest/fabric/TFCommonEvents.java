package twilightforest.fabric;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.HitResult;

public final class TFCommonEvents {

	public static final Event<EntityTickPost> ENTITY_TICK_POST = EventFactory.create(EntityTickPost.class, EventFactory.Behavior.INVOKE_ALL);
	public interface EntityTickPost { void entityTickPost(Entity entity); }

	public static final Event<PlayerTickPre> PLAYER_TICK_PRE = EventFactory.create(PlayerTickPre.class, EventFactory.Behavior.INVOKE_ALL);
	public interface PlayerTickPre { void playerTickPre(Player player); }

	public static final Event<PlayerTickPost> PLAYER_TICK_POST = EventFactory.create(PlayerTickPost.class, EventFactory.Behavior.INVOKE_ALL);
	public interface PlayerTickPost { void playerTickPost(Player player); }

	public static final Event<ProjectileImpact> PROJECTILE_IMPACT = EventFactory.create(ProjectileImpact.class, EventFactory.Behavior.STOP_ON_FALSE);
	public interface ProjectileImpact { boolean projectileImpact(Projectile projectile, HitResult ray); }
}
