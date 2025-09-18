package commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.Listener;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.jetbrains.annotations.NotNull;

public class InvSeeCommand extends Command implements Listener {

    public InvSeeCommand(@NotNull String name) {
        super(name);
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] args) {
        // Überprüfe, ob der Befehl von einem Spieler ausgeführt wurde
        if (!(sender instanceof Player)) {
            sender.sendMessage("Nur Spieler können diesen Befehl ausführen.");
            return true;
        }

        Player player = (Player) sender;

        // Überprüfe, ob ein Spielername angegeben wurde
        if (args.length != 1) {
            player.sendMessage("§cBenutzung: /invsee <Spielername>");
            return true;
        }

        // Zielspieler abrufen
        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            player.sendMessage("§cDer angegebene Spieler ist nicht online.");
            return true;
        }

        // Wenn der Spieler nicht die entsprechende Berechtigung hat, nur lesenden Zugriff erlauben
        if (!player.hasPermission("invsee.use")) {
            Inventory clonedInventory = Bukkit.createInventory(null, InventoryType.PLAYER, target.getName() + " (nur Ansicht)");
            clonedInventory.setContents(target.getInventory().getContents());
            player.openInventory(clonedInventory);
            player.sendMessage("§aDu siehst nun das Inventar von §e" + target.getName() + "§a (nur Ansicht).");
            return true;
        }

        // Zielspieler-Inventar öffnen für Spieler mit Berechtigung
        player.openInventory(target.getInventory());
        player.sendMessage("§aDu siehst nun das Inventar von §e" + target.getName() + "§a.");
        return true;
    }
}
