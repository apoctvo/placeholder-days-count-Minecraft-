package id.seiken.totaldays;

import org.bukkit.plugin.java.JavaPlugin;

public final class TotalDays extends JavaPlugin {
    @Override
    public void onEnable() {
        new TotalDaysExpansion(this).register();
        getLogger().info("Placeholder TotalDays terdaftar.");
    }
}
