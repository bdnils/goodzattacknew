package commands;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public class ArmorSeeCommand extends Command {


    public ArmorSeeCommand(@NotNull String name) {
        super(name);
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] args) {
        // Überprüfen, ob der Sender ein Spieler ist und OP-Rechte hat
        if (sender instanceof Player) {
            Player player = (Player) sender;

            // Überprüfen, ob der Name des anderen Spielers übergeben wurde
            if (args.length != 1) {
                player.sendMessage("§f[§6GooDzAttack§f] §cVerwendung: /armorsee <Spielername>");
                return false;
            }

            String targetName = args[0];
            Player targetPlayer = Bukkit.getPlayer(targetName);

            // Überprüfen, ob der angegebene Spieler online ist
            if (targetPlayer == null) {
                player.sendMessage("§f[§6GooDzAttack§f] §cDer Spieler " + targetName + " ist nicht online.");
                return false;
            }

            // Erstelle ein Inventar, um die Rüstung und Offhand zu zeigen
            Inventory inv = Bukkit.createInventory(null, 9, "§6Rüstung und Offhand von " + targetPlayer.getName() + " §f(nur Ansicht).");

            // Rüstung des Zielspielers hinzufügen
            ItemStack helmet = targetPlayer.getInventory().getHelmet();
            ItemStack chestplate = targetPlayer.getInventory().getChestplate();
            ItemStack leggings = targetPlayer.getInventory().getLeggings();
            ItemStack boots = targetPlayer.getInventory().getBoots();

            if (helmet != null) {
                inv.setItem(0, helmet);
            } else {
                inv.setItem(0, createPlaceholderItem("§7Kein Helm"));
            }
            if (chestplate != null) {
                inv.setItem(1, chestplate);
            } else {
                inv.setItem(1, createPlaceholderItem("§7Keine Brustplatte"));
            }
            if (leggings != null) {
                inv.setItem(2, leggings);
            } else {
                inv.setItem(2, createPlaceholderItem("§7Keine Beinschützer"));
            }
            if (boots != null) {
                inv.setItem(3, boots);
            } else {
                inv.setItem(3, createPlaceholderItem("§7Keine Stiefel"));
            }

            // Offhand des Zielspielers hinzufügen
            ItemStack offhandItem = targetPlayer.getInventory().getItemInOffHand();
            if (offhandItem != null && offhandItem.getType() != Material.AIR) {
                inv.setItem(4, offhandItem);
            } else {
                inv.setItem(4, createPlaceholderItem("§7Keine Offhand"));
            }

            // Zeige das Inventar dem Spieler
            player.openInventory(inv);
            return true;
        }
        return false;
    }

    // Hilfsmethode, um ein Platzhalter-Item zu erstellen, wenn keine Rüstung oder Offhand vorhanden ist
    private ItemStack createPlaceholderItem(String name) {
        ItemStack placeholder = new ItemStack(Material.BARRIER);  // Nutzt ein Barrier-Item als Platzhalter
        ItemMeta meta = placeholder.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            placeholder.setItemMeta(meta);
        }
        return placeholder;
    }
}
