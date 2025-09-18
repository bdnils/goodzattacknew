package commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.UUID;

public class EnderChestCommand extends Command implements Listener {

    // Map zur Nachverfolgung der Cooldowns pro Spieler


    public EnderChestCommand(@NotNull String name) {
        super(name);
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§f[§6GooDzAttack§f] Dieser Befehl kann nur von einem Spieler verwendet werden.");
            return true;
        }

        Player player = (Player) sender;
        UUID playerUUID = player.getUniqueId();
        long currentTime = System.currentTimeMillis();

        if (args.length == 0) {
            // Öffne die eigene Endertruhe
            player.openInventory(player.getEnderChest());
            player.sendMessage("§f[§6GooDzAttack§f] Du hast deine Endertruhe geöffnet.");
            return true;
        }

        if (args.length == 1) {
            Player targetPlayer = Bukkit.getPlayer(args[0]);

            if (targetPlayer == null || !targetPlayer.isOnline()) {
                player.sendMessage("§f[§6GooDzAttack§f] §cDer Spieler ist nicht online!");
                return true;
            }

            if (player.isOp()) {
                // OP-Spieler können die Endertruhe eines anderen Spielers vollständig öffnen
                player.openInventory(targetPlayer.getEnderChest());
                player.sendMessage("§f[§6GooDzAttack§f] §fDu hast die §5Endertruhe §fvon §a" + targetPlayer.getName() + " §fgeöffnet.");
            } else {
                // Spieler ohne OP haben nur Lesezugriff (Kopie)

                Inventory clonedInventory = Bukkit.createInventory(null, InventoryType.ENDER_CHEST, "§5Endertruhe von " + targetPlayer.getName() + " (nur Ansicht)");
                clonedInventory.setContents(targetPlayer.getEnderChest().getContents());
                player.openInventory(clonedInventory);
                player.sendMessage("§f[§6GooDzAttack§f] §fDu siehst die §5Endertruhe §fvon §a" + targetPlayer.getName() + " §f(nur Ansicht).");
            }
            return true;
        }

        player.sendMessage("§f[§6GooDzAttack§f] §cBenutzung: /ec [Spielername]");
        return true;
    }
}