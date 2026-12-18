package itamio.arrowdrop;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

import java.nio.file.Path;

@Mod(modid = ArrowDropMod.MODID, name = "Arrows Shot Into Mobs Are Dropped When They Die", version = "1.0.0",
        acceptableRemoteVersions = "*")
public class ArrowDropMod {
    public static final String MODID = "arrowdrop";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        Path configDir = event.getSuggestedConfigurationFile().getParentFile().toPath();
        ArrowDropConfig.load(configDir.resolve("arrowdrop.json"));
        MinecraftForge.EVENT_BUS.register(new ArrowDropHandler());
    }
}
