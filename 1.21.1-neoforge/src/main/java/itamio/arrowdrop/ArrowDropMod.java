package itamio.arrowdrop;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.NeoForge;

/** NeoForge entry point. Drops arrows stuck in mobs when they die. */
@Mod(ArrowDropMod.MODID)
public class ArrowDropMod {
    public static final String MODID = "arrowdrop";

    public ArrowDropMod(IEventBus modEventBus) {
        ArrowDropConfig.load(FMLPaths.CONFIGDIR.get().resolve("arrowdrop.json"));
        NeoForge.EVENT_BUS.register(new ArrowDropHandler());
    }
}
