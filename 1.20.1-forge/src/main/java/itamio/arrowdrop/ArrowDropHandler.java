package itamio.arrowdrop;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/** Drops the arrows stuck in a mob when it dies. */
public final class ArrowDropHandler {

    @SubscribeEvent
    public void onLivingDeath(LivingDeathEvent event) {
        if (!ArrowDropConfig.enabled()) {
            return;
        }
        LivingEntity entity = event.getEntity();
        if (entity == null || entity.level().isClientSide) {
            return;
        }
        int stuck = entity.getArrowCount();
        if (stuck <= 0) {
            return;
        }
        entity.setArrowCount(0);
        int drops = ArrowDropRules.dropsFor(
                stuck,
                ArrowDropConfig.maxArrows(),
                entity instanceof Player,
                ArrowDropConfig.dropForPlayers());
        for (int i = 0; i < drops; i++) {
            ItemEntity item = new ItemEntity(entity.level(), entity.getX(), entity.getY(), entity.getZ(),
                    new ItemStack(Items.ARROW));
            entity.level().addFreshEntity(item);
        }
    }
}
