package listener;

import de.goodzclan.gooDzAttack.CreateHead;
import de.goodzclan.gooDzAttack.GooDzAttack;
import de.goodzclan.gooDzAttack.ShopItem;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdminShopListener implements Listener {



    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (event.getView().getTitle().equals("§6Adminshop")) {
            event.setCancelled(true); // Verhindere, dass Spieler Items bewegen

            if (event.getClickedInventory() == null || !(event.getWhoClicked() instanceof Player)) {
                return;
            }

            Player player = (Player) event.getWhoClicked();
            int slot = event.getSlot();

            Map<Integer, ShopItem> shopItems = GooDzAttack.getShopItems();
            if (!shopItems.containsKey(slot)) {
                return; // Kein Shop-Item in diesem Slot
            }

            ShopItem shopItem = shopItems.get(slot);

            // Prüfe, ob der Spieler genug Diamanten hat
            int price = shopItem.getPrice();
            Material pricetype = shopItem.getPricetype();
            ItemStack removetype = new ItemStack(pricetype, price);

            if (!player.getInventory().containsAtLeast(removetype, price)) {
                player.sendMessage("§f[§6GooDzAttack§f] §cDu hast nicht genug "+ pricetype+", um dieses Item zu kaufen.");
                return;
            }

            // Entferne die Diamanten
            player.getInventory().removeItem(removetype);

            if (shopItem.getMaterial() != Material.ITEM_FRAME && shopItem.getMaterial() != Material.GLOW_ITEM_FRAME && shopItem.getMaterial() != Material.ARMOR_STAND) {
                ItemStack purchasedItem = new ItemStack(shopItem.getMaterial(), shopItem.getAmount());
                HashMap<Integer, ItemStack> remainingItems = player.getInventory().addItem(purchasedItem);

                // Falls es noch nicht in das Inventar gepasst hat, wird es auf den Boden gedroppt
                if (!remainingItems.isEmpty()) {
                    // Drop das Item, falls das Inventar voll ist
                    player.getWorld().dropItemNaturally(player.getLocation(), purchasedItem);
                }
            } else if (shopItem.getMaterial() == Material.ITEM_FRAME) {
                ItemStack invisibleItemFrame = new ItemStack(Material.ITEM_FRAME); // Normales Item Frame
            ItemMeta meta = invisibleItemFrame.getItemMeta();

            if (meta != null) {
                // PersistentDataContainer für Unsichtbarkeit setzen
                NamespacedKey invisibleKey = new NamespacedKey(GooDzAttack.getInstance(), "invisible_frame");
                meta.getPersistentDataContainer().set(invisibleKey, PersistentDataType.BYTE, (byte) 1);

                // Optional: Name und Beschreibung setzen
                meta.setDisplayName("§aUnsichtbarer Item Frame");
                meta.setLore(List.of("§7Ein unsichtbarer Rahmen", "§eZum Dekorieren verwenden!"));
                invisibleItemFrame.setItemMeta(meta);
            }


                HashMap<Integer, ItemStack> remainingItems = player.getInventory().addItem(invisibleItemFrame);

                // Falls es noch nicht in das Inventar gepasst hat, wird es auf den Boden gedroppt
                if (!remainingItems.isEmpty()) {
                    // Drop das Item, falls das Inventar voll ist
                    player.getWorld().dropItemNaturally(player.getLocation(), invisibleItemFrame);
                }

            } else if (shopItem.getMaterial() == Material.GLOW_ITEM_FRAME) {
                ItemStack invisibleItemFrame = new ItemStack(Material.GLOW_ITEM_FRAME); // Normales Item Frame
                ItemMeta meta = invisibleItemFrame.getItemMeta();

                if (meta != null) {
                    // PersistentDataContainer für Unsichtbarkeit setzen
                    NamespacedKey invisibleKey = new NamespacedKey(GooDzAttack.getInstance(), "invisible_frame");
                    meta.getPersistentDataContainer().set(invisibleKey, PersistentDataType.BYTE, (byte) 1);

                    // Optional: Name und Beschreibung setzen
                    meta.setDisplayName("§aUnsichtbarer Glow Item Frame");
                    meta.setLore(List.of("§7Ein unsichtbarer Rahmen", "§eZum Dekorieren verwenden!"));
                    invisibleItemFrame.setItemMeta(meta);
                }


                HashMap<Integer, ItemStack> remainingItems = player.getInventory().addItem(invisibleItemFrame);

                // Falls es noch nicht in das Inventar gepasst hat, wird es auf den Boden gedroppt
                if (!remainingItems.isEmpty()) {
                    // Drop das Item, falls das Inventar voll ist
                    player.getWorld().dropItemNaturally(player.getLocation(), invisibleItemFrame);
                }
            }
            else if (shopItem.getMaterial() == Material.ARMOR_STAND) {
                HashMap<Integer, ItemStack> remainingItems = player.getInventory().addItem(CreateHead.createArmorStand());

                // Falls es noch nicht in das Inventar gepasst hat, wird es auf den Boden gedroppt
                if (!remainingItems.isEmpty()) {
                    // Drop das Item, falls das Inventar voll ist
                    player.getWorld().dropItemNaturally(player.getLocation(), CreateHead.createArmorStand());
                }
            }

            player.sendMessage("§f[§6GooDzAttack§f] §aDu hast erfolgreich " + shopItem.getDisplayName() + " §afür " + price + " Diamanten gekauft!");
        }
    }
}
