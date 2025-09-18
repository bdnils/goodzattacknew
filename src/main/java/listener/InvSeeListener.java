package listener;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;

import java.awt.event.ActionListener;

public class InvSeeListener implements Listener {

    @org.bukkit.event.EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        InventoryView view = event.getView();

        if (event.getView().getTitle().contains("Wähle deinen Boss")) {
            event.setCancelled(true); // Aktionen im Inventar blockieren

            ItemStack clickedItem = event.getCurrentItem();
            if (clickedItem == null || clickedItem.getType() == Material.AIR) return;

            Player player = (Player) event.getWhoClicked();

            // Überprüfen, welcher Kopf geklickt wurde
            if (clickedItem.getType() == Material.ZOMBIE_HEAD && clickedItem.getItemMeta() != null && clickedItem.getItemMeta().getDisplayName().equals("§aZombieboss")) {
                player.closeInventory();
                player.performCommand("boss zombie");
            } else if (clickedItem.getType() == Material.SKELETON_SKULL && clickedItem.getItemMeta() != null && clickedItem.getItemMeta().getDisplayName().equals("§aSkelettboss")) {
                player.closeInventory();
                player.performCommand("boss skelett");
            } else if (clickedItem.getType() == Material.SPIDER_SPAWN_EGG && clickedItem.getItemMeta() != null && clickedItem.getItemMeta().getDisplayName().equals("§cComing Soon")) {
                player.sendMessage("§cDieser Boss ist noch nicht verfügbar!");
                player.closeInventory();
            }
        }
        if (view.getTitle().contains("(nur Ansicht)") && event.getWhoClicked() instanceof Player) {
            event.setCancelled(true);
        }
    }
    }

