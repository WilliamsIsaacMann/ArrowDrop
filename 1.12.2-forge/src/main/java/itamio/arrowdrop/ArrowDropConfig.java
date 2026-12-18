package itamio.arrowdrop;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Loads and saves arrowdrop.json. The active config is an immutable snapshot
 * swapped atomically on reload; invalid files leave the old one.
 */
public final class ArrowDropConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static volatile ArrowDropRules.RawConfig current = ArrowDropRules.defaultConfig();

    private ArrowDropConfig() {
    }

    public static ArrowDropRules.RawConfig get() {
        return current;
    }

    public static boolean enabled() {
        ArrowDropRules.RawConfig cfg = current;
        return cfg.enabled == null || cfg.enabled.booleanValue();
    }

    public static int maxArrows() {
        ArrowDropRules.RawConfig cfg = current;
        return cfg.max_arrows == null ? 64 : Math.max(0, cfg.max_arrows);
    }

    public static boolean dropForPlayers() {
        ArrowDropRules.RawConfig cfg = current;
        return cfg.drop_for_players == null || cfg.drop_for_players.booleanValue();
    }

    /** Reads path, writing the default file first when it does not exist. */
    public static void load(Path path) {
        try {
            if (!Files.exists(path)) {
                save(path);
                return;
            }
            try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
                ArrowDropRules.RawConfig cfg = GSON.fromJson(reader, ArrowDropRules.RawConfig.class);
                if (cfg != null) {
                    current = cfg;
                }
            }
        } catch (Exception e) {
            System.err.println("[Arrows Dropped On Death] could not read " + path + ": " + e);
        }
    }

    public static void save(Path path) throws IOException {
        Path parent = path.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        try (Writer writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            GSON.toJson(ArrowDropRules.defaultConfig(), writer);
        }
    }
}
