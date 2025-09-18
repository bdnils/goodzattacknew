package de.goodzclan.gooDzAttack;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;
import java.util.UUID;

public class CreateHead {

    public static ItemStack createHead() {
        // Erstelle einen neuen Player-Head
        ItemStack head = new ItemStack(Material.PLAYER_HEAD, 1);
        SkullMeta skullMeta = (SkullMeta) head.getItemMeta();

        if (skullMeta != null) {
            // Setze den Namen des "Spielers" (hier: Luck)
            skullMeta.setOwningPlayer(Bukkit.getOfflinePlayer("luece"));

            // Optional: Einen Namen für den Kopf festlegen
            skullMeta.setDisplayName("§6LuckyCharm");

            // Optional: Setze eine Lore für den Kopf
            skullMeta.setLore(List.of("§7Ein magischer Kopf,", "§7der Glück bringen soll."));

            // Setze die Metadaten zurück zum Kopf
            head.setItemMeta(skullMeta);
        }

        return head;
    }


    public static void giveHeadToPlayer(Player player) {
        // Erstelle den Kopf
        ItemStack customHead = createHead();

        // Gib den Kopf dem Spieler
        player.getInventory().addItem(customHead);

        // Nachricht an den Spieler
        player.sendMessage("§aDu hast einen benutzerdefinierten Kopf erhalten!");
    }

    public static ItemStack createArmorStand() {
        ItemStack armorStand = new ItemStack(Material.ARMOR_STAND);
        ItemMeta armorStandMeta = armorStand.getItemMeta();
        armorStandMeta.setDisplayName("§6ArmorStand mit Händen");
        NamespacedKey invisibleKey = new NamespacedKey(GooDzAttack.getInstance(), "hand");
        armorStandMeta.getPersistentDataContainer().set(invisibleKey, PersistentDataType.BYTE, (byte) 1);
        armorStand.setItemMeta(armorStandMeta);
        return armorStand;
    }


}
