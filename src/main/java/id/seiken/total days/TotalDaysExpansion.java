package id.seiken.totaldays;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * %totaldays_current% (dimensi tempat player berada) / %totaldays_overworld% / %totaldays_nether% / %totaldays_end%
 * %totaldays_world_<namaworld>%  (nama world bebas)
 * Tambahkan akhiran _ticks untuk nilai tick, mis. %totaldays_overworld_ticks%
 */
public final class TotalDaysExpansion extends PlaceholderExpansion {
    private static final long DAY = 24000L;
    private final TotalDays plugin;

    public TotalDaysExpansion(TotalDays plugin) { this.plugin = plugin; }

    @Override public @NotNull String getIdentifier() { return "totaldays"; }
    @Override public @NotNull String getAuthor() { return "Seiken"; }
    @Override public @NotNull String getVersion() { return plugin.getPluginMeta().getVersion(); }
    @Override public boolean persist() { return true; }

    @Override
    public String onRequest(org.bukkit.OfflinePlayer player, @NotNull String params) {
        String p = params.toLowerCase();
        boolean ticks = p.endsWith("_ticks");
        if (ticks) p = p.substring(0, p.length() - 6);

        World world;
        switch (p) {
            case "current" -> {
                Player online = player == null ? null : player.getPlayer();
                if (online == null) return "N/A";
                world = online.getWorld();
            }
            case "overworld" -> world = find(World.Environment.NORMAL);
            case "nether" -> world = find(World.Environment.NETHER);
            case "end" -> world = find(World.Environment.THE_END);
            default -> {
                if (p.startsWith("world_")) {
                    world = Bukkit.getWorld(params.substring(6, params.length() - (ticks ? 6 : 0)));
                } else return null;
            }
        }
        if (world == null) return "N/A";
        long t = world.getFullTime();
        return String.valueOf(ticks ? t : t / DAY);
    }

    private World find(World.Environment env) {
        for (World w : Bukkit.getWorlds()) if (w.getEnvironment() == env) return w;
        return null;
    }
}
