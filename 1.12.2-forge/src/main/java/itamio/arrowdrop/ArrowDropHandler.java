package itamio.arrowdrop;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.Map;
import java.util.WeakHashMap;

/**
 * Tracks arrows that hit a mob (1.12.2 removes the arrow entity on impact)
 * and drops them as items when the mob dies.
 */
public final class ArrowDropHandler {
    private final Map<EntityLivingBase, Integer> stuckArrows = new WeakHashMap<>();

    @SubscribeEvent
    public void onLivingHurt(LivingHurtEvent event) {
        EntityLivingBase victim = event.getEntityLiving();
        if (victim == null || victim.world.isRemote) {
            return;
        }
        if (event.getSource().getImmediateSource() instanceof EntityArrow) {
            stuckArrows.merge(victim, 1, Integer::sum);
        }
    }

    @SubscribeEvent
    public void onLivingDeath(LivingDeathEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (entity == null) {
            return;
        }
        Integer tracked = stuckArrows.remove(entity);
        if (tracked == null) {
            return;
        }
        World world = entity.world;
        if (world.isRemote || !ArrowDropConfig.enabled()) {
            return;
        }
        int drops = ArrowDropRules.dropsFor(
                tracked,
                ArrowDropConfig.maxArrows(),
                entity instanceof EntityPlayer,
                ArrowDropConfig.dropForPlayers());
        for (int i = 0; i < drops; i++) {
            entity.entityDropItem(new ItemStack(Items.ARROW), 0.5f);
        }
    }
}
