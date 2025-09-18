package commands;

import de.goodzclan.gooDzAttack.GooDzAttack;
import de.goodzclan.gooDzAttack.ShopItem;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class AdminShopCommand extends Command {

    public AdminShopCommand(@NotNull String name) {
        super(name);
    }
    Map<Integer, ShopItem> shopItems = GooDzAttack.getShopItems();

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Dieser Befehl kann nur von einem Spieler ausgeführt werden.");
            return true;
        }

        Player player = (Player) sender;

        Inventory shopInventory = createShopInventory();
        player.openInventory(shopInventory);
        return true;
    }

    private Inventory createShopInventory() {
        // Erstelle ein Inventar mit maximaler Größe (6 Reihen à 9 Slots)
        Inventory inventory = org.bukkit.Bukkit.createInventory(null, 54, "§6Adminshop");

        ItemStack grayGlass = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta grayGlassMeta = grayGlass.getItemMeta();
        if (grayGlassMeta != null) {
            grayGlassMeta.setDisplayName(" ");
            grayGlass.setItemMeta(grayGlassMeta);
        }

        for (int i = 0; i < inventory.getSize(); i++) {
            inventory.setItem(i, grayGlass);
        }

        // Füge die Shop-Items hinzu
        for (Map.Entry<Integer, ShopItem> entry : GooDzAttack.getShopItems().entrySet()) {
            int slot = entry.getKey();
            ShopItem shopItem = entry.getValue();

            ItemStack itemStack = new ItemStack(shopItem.getMaterial());
            ItemMeta itemMeta = itemStack.getItemMeta();
            if (itemMeta != null) {
                itemMeta.setDisplayName(shopItem.getDisplayName());
                itemMeta.setLore(shopItem.getLore());
                itemStack.setItemMeta(itemMeta);
            }
            itemStack.setAmount(shopItem.getAmount());
            inventory.setItem(slot, itemStack);
        }

        return inventory;
    }
}
