package commands;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;

public class OnlineHeadsCommand extends Command {

    public OnlineHeadsCommand(@NotNull String name) {
        super(name);
    }


    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Nur Spieler können diesen Befehl ausführen.");
            return true;
        }

        Player player = (Player) sender;

        // Überprüfen, ob der Spieler OP ist oder die Berechtigung "onlineheads.use" hat
        if (!player.isOp() && !player.hasPermission("onlineheads.use")) {
            player.sendMessage("§cDu hast keine Berechtigung, diesen Befehl zu benutzen.");
            return true;
        }

        // Inventar erstellen
        Inventory inventory = Bukkit.createInventory(null, 54, "Online-Spieler");

        // Köpfe der Spieler hinzufügen
        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            ItemStack head = new ItemStack(Material.PLAYER_HEAD);
            SkullMeta meta = (SkullMeta) head.getItemMeta();

            if (meta != null) {
                meta.setOwningPlayer(onlinePlayer);
                meta.setDisplayName("§a" + onlinePlayer.getName());
                head.setItemMeta(meta);
            }

            inventory.addItem(head);
        }

        // Inventar öffnen
        player.openInventory(inventory);
        return true;
    }
}



