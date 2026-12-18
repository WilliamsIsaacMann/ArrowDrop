package itamio.arrowdrop;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLPaths;

/** Forge entry point. Drops arrows stuck in mobs when they die. */
@Mod(ArrowDropMod.MODID)
public class ArrowDropMod {
    public static final String MODID = "arrowdrop";

    public ArrowDropMod() {
        ArrowDropConfig.load(FMLPaths.CONFIGDIR.get().resolve("arrowdrop.json"));
        MinecraftForge.EVENT_BUS.register(new ArrowDropHandler());
    }
}
