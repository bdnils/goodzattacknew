package de.goodzclan.gooDzAttack;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.UUID;

public class CreateHeads {

    public static ItemStack createHead() {
        // Erstelle einen neuen Player-Head
        ItemStack head = new ItemStack(Material.PLAYER_HEAD, 1);
        SkullMeta skullMeta = (SkullMeta) head.getItemMeta();

        if (skullMeta != null) {
            // UUID für den Kopf (zufällig generiert)
            UUID uuid = UUID.randomUUID();

            // Base64-Textur (hier ist dein Textur-String)
            String base64 = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGI1M2M5N2U0NzEwMGU4M2U5ZDQ2NGIzNGI2M2IyNDdiZTQzMmUxZGI5YmU3MDFhNTJiNjA0MjY5NDJjOGUyZiJ9fX0=";

            // Setze die Textur
            Bukkit.getUnsafe().modifyItemStack(head,
                    "{SkullOwner:{Id:\"" + uuid + "\",Properties:{textures:[{Value:\"" + base64 + "\"}]}}}");

            // Optional: Einen Namen für den Kopf festlegen
            skullMeta.setDisplayName("§6Custom Kopf");

            // Setze die Metadaten zurück zum Kopf
            head.setItemMeta(skullMeta);
        }

        return head;
    }
}
