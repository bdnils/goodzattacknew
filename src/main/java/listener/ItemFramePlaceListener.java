package listener;

import de.goodzclan.gooDzAttack.GooDzAttack;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.hanging.HangingBreakEvent;
import org.bukkit.event.hanging.HangingPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public class ItemFramePlaceListener implements Listener {

    @EventHandler
    public void onItemFramePlace(HangingPlaceEvent event) {
        // Prüfe, ob ein ItemFrame platziert wurde
        if (event.getEntity().getType() != EntityType.ITEM_FRAME && event.getEntity().getType() != EntityType.GLOW_ITEM_FRAME) {
            return;
        }

        // Überprüfe, ob der Spieler ein unsichtbares ItemFrame platziert hat
        ItemStack handItem = event.getPlayer().getInventory().getItemInMainHand();
        if (handItem.getType() != Material.ITEM_FRAME && handItem.getType() != Material.GLOW_ITEM_FRAME) {
            return;
        }

        ItemMeta meta = handItem.getItemMeta();
        if (meta == null) {
            return;
        }

        NamespacedKey invisibleKey = new NamespacedKey(GooDzAttack.getInstance(), "invisible_frame");
        if (meta.getPersistentDataContainer().has(invisibleKey, PersistentDataType.BYTE)) {
            event.setCancelled(true);
            // Unsichtbares ItemFrame setzen
            Location location = event.getEntity().getLocation();
            ItemFrame frame = (ItemFrame) location.getWorld().spawnEntity(location, event.getEntity().getType());
            NamespacedKey invisibleKey2 = new NamespacedKey(GooDzAttack.getInstance(), "invisible_frame");
            frame.getPersistentDataContainer().set(invisibleKey2, PersistentDataType.BYTE, (byte) 1);
            frame.setVisible(false); // Unsichtbar machen
            frame.setFixed(false); // Optional: Fixiert den Rahmen

            // Entferne das platzierte Item aus dem Inventar (im Überlebensmodus)
            if (event.getPlayer().getGameMode() != org.bukkit.GameMode.CREATIVE) {
                handItem.setAmount(handItem.getAmount() - 1);
                event.getPlayer().getInventory().setItemInMainHand(handItem);
            }

            // Verhindere das Standard-Platzieren des ItemFrames
        }
    }

    @EventHandler
    public void onItemFrameBreak(HangingBreakEvent event) {
        // Überprüfe, ob das ItemFrame zerstört wird
        if (event.getEntity().getType() != EntityType.ITEM_FRAME && event.getEntity().getType() != EntityType.GLOW_ITEM_FRAME) {
            return;
        }
        ItemFrame itemFrame = (ItemFrame) event.getEntity();

        // Überprüfe, ob das ItemFrame unsichtbar ist (mit dem NBT-Daten-Schlüssel)
        NamespacedKey invisibleKey = new NamespacedKey(GooDzAttack.getInstance(), "invisible_frame");
        PersistentDataContainer dataContainer = itemFrame.getPersistentDataContainer();

        if (dataContainer.has(invisibleKey, PersistentDataType.BYTE)) {

            if (event.getEntity().getType() == EntityType.GLOW_ITEM_FRAME) {
                ItemStack invisibleItemFrame = new ItemStack(Material.GLOW_ITEM_FRAME); // Normales Item Frame
                ItemMeta meta = invisibleItemFrame.getItemMeta();

                if (meta != null) {
                    // PersistentDataContainer für Unsichtbarkeit setzen
                    NamespacedKey invisibleKey3 = new NamespacedKey(GooDzAttack.getInstance(), "invisible_frame");
                    meta.getPersistentDataContainer().set(invisibleKey3, PersistentDataType.BYTE, (byte) 1);

                    // Optional: Name und Beschreibung setzen
                    meta.setDisplayName("§aUnsichtbarer Glow Item Frame");
                    meta.setLore(List.of("§7Ein unsichtbarer Rahmen", "§eZum Dekorieren verwenden!"));
                    invisibleItemFrame.setItemMeta(meta);
                    event.getEntity().getLocation().getWorld().dropItemNaturally(event.getEntity().getLocation(), invisibleItemFrame);
                    event.setCancelled(true);
                    event.getEntity().remove();
                }
            }
            else if (event.getEntity().getType() == EntityType.ITEM_FRAME) {
            ItemStack invisibleItemFrame = new ItemStack(Material.ITEM_FRAME); // Normales Item Frame
            ItemMeta meta = invisibleItemFrame.getItemMeta();

            if (meta != null) {
                // PersistentDataContainer für Unsichtbarkeit setzen
                NamespacedKey invisibleKey3 = new NamespacedKey(GooDzAttack.getInstance(), "invisible_frame");
                meta.getPersistentDataContainer().set(invisibleKey3, PersistentDataType.BYTE, (byte) 1);

                // Optional: Name und Beschreibung setzen
                meta.setDisplayName("§aUnsichtbarer Item Frame");
                meta.setLore(List.of("§7Ein unsichtbarer Rahmen", "§eZum Dekorieren verwenden!"));
                invisibleItemFrame.setItemMeta(meta);
                event.getEntity().getLocation().getWorld().dropItemNaturally(event.getEntity().getLocation(), invisibleItemFrame);
                event.setCancelled(true);
                event.getEntity().remove();
            }
            }
        }
    }
    @EventHandler
    public void onPlayerPlace(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) return;
        ItemStack item = event.getItem();
        if (item == null || item.getType() != Material.ARMOR_STAND) return;
        if (item.getItemMeta() == null || !item.getItemMeta().getDisplayName().contains("§6ArmorStand mit Händen")) return;

        event.setCancelled(true); // Verhindere Standard-Platzierung

        Location loc = event.getClickedBlock().getRelative(event.getBlockFace()).getLocation().add(0.5, 0, 0.5);

// Ermittle grobe Richtung basierend auf Yaw
        float yaw = event.getPlayer().getLocation().getYaw();
        float rotation = getBlockFaceYaw(yaw); // z. B. 0, 90, 180, 270

        loc.setYaw(rotation+180); // Setzt die Richtung des ArmorStands

        ArmorStand stand = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
        NamespacedKey invisibleKey2 = new NamespacedKey(GooDzAttack.getInstance(), "hand");
        stand.getPersistentDataContainer().set(invisibleKey2, PersistentDataType.BYTE, (byte) 1);
        stand.setArms(true);

        // Entferne 1 Item aus der Hand
        ItemStack hand = event.getPlayer().getInventory().getItemInMainHand();
        hand.setAmount(hand.getAmount() - 1);
    }
    @EventHandler
    public void onArmorStandBreak(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof ArmorStand)) return;
        if (!(event.getDamager() instanceof Player)) return;

        ArmorStand stand = (ArmorStand) event.getEntity();
        NamespacedKey key = new NamespacedKey(GooDzAttack.getInstance(), "hand");
        if (!stand.getPersistentDataContainer().has(key, PersistentDataType.BYTE)) return;

        event.setCancelled(true); // Verhindere Standard-Zerstörung
        stand.remove(); // Entferne den ArmorStand

        // Gib dem Spieler das Item zurück
        Player player = (Player) event.getDamager();
        ItemStack item = new ItemStack(Material.ARMOR_STAND);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName("§6ArmorStand mit Händen");

        // Markiere das Item ebenfalls mit dem Tag
        meta.getPersistentDataContainer().set(key, PersistentDataType.BYTE, (byte) 1);
        item.setItemMeta(meta);

        player.getWorld().dropItemNaturally(stand.getLocation(), item);
    }
    private float getBlockFaceYaw(float yaw) {
        yaw = yaw % 360;
        if (yaw < 0) yaw += 360;

        if (yaw >= 45 && yaw < 135) return 90;       // Osten
        if (yaw >= 135 && yaw < 225) return 180;     // Süden
        if (yaw >= 225 && yaw < 315) return 270;     // Westen
        return 0;                                    // Norden
    }

}
