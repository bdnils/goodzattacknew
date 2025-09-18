package commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;

public class ShopCommand extends Command implements Listener {

    private final JavaPlugin plugin;
    private boolean isShopActive = false;
    private final Set<Player> bypassPlayers = new HashSet<>();

    // Definiere hier den Bereich, in dem das Bauen/Abbauen blockiert werden soll
    private final Location corner1 = new Location(Bukkit.getWorld("world"), 328, -64, 122); // Erste Ecke
    private final Location corner2 = new Location(Bukkit.getWorld("world"), 588, 256, -136); // Zweite Ecke

    public ShopCommand(JavaPlugin plugin) {
        super(plugin.getName());
        this.plugin = plugin;
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Dieser Befehl kann nur von einem Spieler ausgeführt werden.");
            return true;
        }
        if (sender.isOp() || sender.hasPermission("shop.use")) {
            if (args.length != 1) {
                sender.sendMessage(ChatColor.RED + "Benutzung: /shop <on/off>");
                return true;
            }

            if (args[0].equalsIgnoreCase("on")) {
                isShopActive = true;
                sender.sendMessage(ChatColor.GREEN + "Der Shop-Bereich ist jetzt geschützt.");
            } else if (args[0].equalsIgnoreCase("off")) {
                isShopActive = false;
                sender.sendMessage(ChatColor.YELLOW + "Der Shop-Bereich ist jetzt nicht mehr geschützt.");
            } else {
                sender.sendMessage(ChatColor.RED + "Ungültiges Argument. Benutzung: /shop <on/off>");
            }
        }

        return true;
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();

        if (isShopActive && !bypassPlayers.contains(player) && !player.isOp() && isInShopArea(event.getBlock().getLocation())) {
            event.setCancelled(true);
            player.sendMessage(ChatColor.RED + "Du kannst in diesem Bereich keine Blöcke abbauen.");
        }
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        Player player = event.getPlayer();

        if (isShopActive && !bypassPlayers.contains(player) && !player.isOp() && isInShopArea(event.getBlock().getLocation())) {
            event.setCancelled(true);
            player.sendMessage(ChatColor.RED + "Du kannst in diesem Bereich keine Blöcke platzieren.");
        }
    }

    private boolean isInShopArea(Location location) {
        if (!location.getWorld().equals(corner1.getWorld())) return false;
        int x1 = Math.min(corner1.getBlockX(), corner2.getBlockX());
        int y1 = Math.min(corner1.getBlockY(), corner2.getBlockY());
        int z1 = Math.min(corner1.getBlockZ(), corner2.getBlockZ());
        int x2 = Math.max(corner1.getBlockX(), corner2.getBlockX());
        int y2 = Math.max(corner1.getBlockY(), corner2.getBlockY());
        int z2 = Math.max(corner1.getBlockZ(), corner2.getBlockZ());
        return location.getBlockX() >= x1 && location.getBlockX() <= x2
                && location.getBlockY() >= y1 && location.getBlockY() <= y2
                && location.getBlockZ() >= z1 && location.getBlockZ() <= z2;
    }


}

