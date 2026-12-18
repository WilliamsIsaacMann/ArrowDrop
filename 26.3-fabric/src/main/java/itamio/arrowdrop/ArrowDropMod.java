package itamio.arrowdrop;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.loader.api.FabricLoader;

/** Fabric entry point. Drops arrows stuck in mobs when they die. */
public class ArrowDropMod implements ModInitializer {
    public static final String MODID = "arrowdrop";

    @Override
    public void onInitialize() {
        ArrowDropConfig.load(FabricLoader.getInstance().getConfigDir().resolve("arrowdrop.json"));
        ServerLivingEntityEvents.AFTER_DEATH.register(ArrowDropHandler::afterDeath);
    }
}
