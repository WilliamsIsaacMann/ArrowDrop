package itamio.arrowdrop;

/** Pure decision rules shared by every variant. */
public final class ArrowDropRules {
    /** Raw JSON shape of arrowdrop.json; null fields mean "use the default". */
    public static final class RawConfig {
        public Boolean enabled = Boolean.TRUE;
        public Integer max_arrows = 64;
        public Boolean drop_for_players = Boolean.TRUE;
    }

    private ArrowDropRules() {
    }

    public static RawConfig defaultConfig() {
        return new RawConfig();
    }

    /** How many arrows to drop for a mob that died with {@code stuck} arrows in it. */
    public static int dropsFor(int stuck, int maxArrows, boolean forPlayer, boolean dropForPlayers) {
        if (stuck <= 0) {
            return 0;
        }
        if (forPlayer && !dropForPlayers) {
            return 0;
        }
        return Math.min(stuck, Math.max(0, maxArrows));
    }
}
