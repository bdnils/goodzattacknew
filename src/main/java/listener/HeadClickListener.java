package listener;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

public class HeadClickListener implements Listener {



    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        // Überprüfen, ob das geklickte Inventar das gewünschte ist
        if (event.getView().getTitle().equals("Online-Spieler")) {
            event.setCancelled(true); // Klickaktionen blockieren

            ItemStack clickedItem = event.getCurrentItem();

            // Überprüfen, ob ein gültiges Item angeklickt wurde
            if (clickedItem != null && clickedItem.getType() == Material.PLAYER_HEAD) {
                SkullMeta meta = (SkullMeta) clickedItem.getItemMeta();

                if (meta != null && meta.getOwningPlayer() != null) {
                    Player target = meta.getOwningPlayer().getPlayer();
                    Player player = (Player) event.getWhoClicked();

                    if (target != null && target.isOnline()) {
                        // Spieler teleportieren
                        player.teleport(target.getLocation());
                        player.sendMessage("§aDu wurdest zu §e" + target.getName() + " §ateleportiert.");
                    } else {
                        player.sendMessage("§cDieser Spieler ist nicht mehr online.");
                    }
                }
            }
        }
    }
}
