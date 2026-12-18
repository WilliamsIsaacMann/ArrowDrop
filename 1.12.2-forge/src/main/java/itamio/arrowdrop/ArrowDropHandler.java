package itamio.arrowdrop;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/** Drops the arrows stuck in a mob when it dies. */
public final class ArrowDropHandler {

    @SubscribeEvent
    public void onLivingDeath(LivingDeathEvent event) {
        if (!ArrowDropConfig.enabled()) {
            return;
        }
        EntityLivingBase entity = event.getEntityLiving();
        if (entity == null) {
            return;
        }
        int stuck = entity.getArrowCount();
        if (stuck <= 0) {
            return;
        }
        World world = entity.world;
        if (world.isRemote) {
            return;
        }
        entity.setArrowCount(0);
        int drops = ArrowDropRules.dropsFor(
                stuck,
                ArrowDropConfig.maxArrows(),
                entity instanceof EntityPlayer,
                ArrowDropConfig.dropForPlayers());
        for (int i = 0; i < drops; i++) {
            entity.entityDropItem(new ItemStack(Items.ARROW), 0.5f);
        }
    }
}
