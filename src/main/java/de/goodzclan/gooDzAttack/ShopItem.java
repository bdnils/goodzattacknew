package de.goodzclan.gooDzAttack;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class ShopItem {
    private final Material material;
    private final String displayName;
    private final List<String> lore;
    private final int price;
    private final int amount;
    private final Material pricetype;


    // Konstruktor
    public ShopItem(Material material, String displayName, List<String> lore, int price, int amount, Material pricetype) {
        this.material = material;
        this.displayName = displayName;
        this.lore = lore;
        this.price = price;
        this.amount = amount;
        this.pricetype = pricetype;
    }

    // Getter für Material
    public Material getMaterial() {
        return material;
    }

    // Getter für Display Name
    public String getDisplayName() {
        return displayName;
    }

    // Getter für Lore
    public List<String> getLore() {
        return lore;
    }

    // Getter für Price
    public int getPrice() {
        return price;
    }

    // Getter für Amount
    public int getAmount() {
        return amount;
    }
    public Material getPricetype() {
        return pricetype;
    }
}
