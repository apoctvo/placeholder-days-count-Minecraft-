package id.seiken.totaldays;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public final class TotalDays extends JavaPlugin {

    @Override
    public void onEnable() {
        new TotalDaysExpansion(this).register();
        getLogger().info("Placeholder TotalDays terdaftar.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (args.length != 2 || !args[0].equalsIgnoreCase("reset")) {
            sender.sendMessage("§eGunakan: /" + label + " reset <overworld|nether|end|all>");
            return true;
        }
        if (!sender.hasPermission("totaldays.reset")) {
            sender.sendMessage("§cKamu tidak punya izin.");
            return true;
        }

        List<World> targets = new ArrayList<>();
        switch (args[1].toLowerCase()) {
            case "overworld" -> addByEnv(targets, World.Environment.NORMAL);
            case "nether" -> addByEnv(targets, World.Environment.NETHER);
            case "end" -> addByEnv(targets, World.Environment.THE_END);
            case "all" -> targets.addAll(Bukkit.getWorlds());
            default -> {
                sender.sendMessage("§cDimensi tidak dikenal. Pilih: overworld, nether, end, all");
                return true;
            }
        }
        if (targets.isEmpty()) {
            sender.sendMessage("§cTidak ada world untuk dimensi itu.");
            return true;
        }

        for (World w : targets) {
            w.setFullTime(0L);
            boolean ok = w.getFullTime() < 24000L; // tick sudah ~0 (toleransi 1 tick berjalan)
            sender.sendMessage((ok ? "§a✔ " : "§c✘ ") + "§f" + w.getName()
                    + (ok ? " direset ke tick 0." : " gagal direset (waktunya mengikuti world lain)."));
        }
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String alias, String[] args) {
        if (args.length == 1) return List.of("reset");
        if (args.length == 2 && args[0].equalsIgnoreCase("reset"))
            return List.of("overworld", "nether", "end", "all");
        return List.of();
    }

    private void addByEnv(List<World> list, World.Environment env) {
        for (World w : Bukkit.getWorlds()) if (w.getEnvironment() == env) list.add(w);
    }
}
