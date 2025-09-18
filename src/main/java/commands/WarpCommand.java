package commands;

import de.goodzclan.gooDzAttack.GooDzAttack;
import de.goodzclan.gooDzAttack.WarpManager;
import de.goodzclan.gooDzAttack.WarpTask;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.stream.Collectors;

public class WarpCommand extends Command {

    private final WarpManager warpManager;

    public WarpCommand(@NotNull String name, WarpManager warpManager) {
        super(name);
        this.warpManager = warpManager;
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args) {
        if (args.length == 0) {
            sender.sendMessage("§cUsage: /warp <name|add|remove|list>");
            return true;
        }

        // /warp add <name>
        if (args[0].equalsIgnoreCase("add")) {
            if (!(sender instanceof Player)) {
                sender.sendMessage("§cNur Spieler können diesen Befehl ausführen!");
                return true;
            }
            if (!sender.isOp()) {
                sender.sendMessage("§f[§6GooDzAttack§f] §cDu hast keine Berechtigung, diesen Befehl auszuführen!");
                return true;
            }
            if (args.length < 2) {
                sender.sendMessage("§f[§6GooDzAttack§f] §cUsage: /warp add <name>");
                return true;
            }

            Player player = (Player) sender;
            String name = args[1];
            warpManager.addWarp(name, player.getLocation());
            sender.sendMessage("§f[§6GooDzAttack§f] §aWarp §e" + name + " §awurde hinzugefügt!");
            return true;
        }

        // /warp remove <name>
        if (args[0].equalsIgnoreCase("remove")) {
            if (!sender.isOp()) {
                sender.sendMessage("§f[§6GooDzAttack§f] §cDu hast keine Berechtigung, diesen Befehl auszuführen!");
                return true;
            }
            if (args.length < 2) {
                sender.sendMessage("§f[§6GooDzAttack§f] §cUsage: /warp remove <name>");
                return true;
            }

            String name = args[1];
            if (!warpManager.warpExists(name)) {
                sender.sendMessage("§f[§6GooDzAttack§f] §cWarp §e" + name + " §cexistiert nicht!");
                return true;
            }

            warpManager.removeWarp(name);
            sender.sendMessage("§f[§6GooDzAttack§f] §aWarp §e" + name + " §awurde entfernt!");
            return true;
        }

        // /warp list
        if (args[0].equalsIgnoreCase("list")) {
            Map<String, Location> warps = warpManager.getAllWarps();

            if (warps.isEmpty()) {
                sender.sendMessage("§f[§6GooDzAttack§f] §cEs gibt derzeit keine Warps.");
                return true;
            }

            String warpList = warps.keySet()
                    .stream()
                    .sorted()
                    .collect(Collectors.joining(", "));

            sender.sendMessage("§f[§6GooDzAttack§f] §aVerfügbare Warps: §e" + warpList);
            return true;
        }

        // Normaler /warp <name> Befehl
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cNur Spieler können sich teleportieren!");
            return true;
        }

        Player player = (Player) sender;
        String warpName = args[0];
        Location warpLocation = warpManager.getWarp(warpName);

        if (warpLocation == null) {
            player.sendMessage("§f[§6GooDzAttack§f] §cWarp §e" + warpName + " §cexistiert nicht!");
            return true;
        }

        player.sendMessage("§f[§6GooDzAttack§f] §aTeleportation zu §e" + warpName + " §ain 5 Sekunden. Bitte bewege dich nicht!");

        // Starte die Teleportation mit Verzögerung
        new WarpTask(player, warpLocation, warpName, GooDzAttack.getInstance()).start();
        return true;
    }
}
