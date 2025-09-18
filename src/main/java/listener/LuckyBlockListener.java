package listener;

import de.goodzclan.gooDzAttack.LootPoolManager;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class LuckyBlockListener implements Listener {

    private final LootPoolManager lootPoolManager;

    // Konstruktor, um den LootPoolManager zu übergeben
    public LuckyBlockListener(LootPoolManager lootPoolManager) {
        this.lootPoolManager = lootPoolManager;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        // Überprüfen, ob der Spieler mit etwas interagiert
        if (event.getItem() == null) return;

        ItemStack item = event.getItem();
        if (item.getType() != Material.PLAYER_HEAD) return; // Nur Spieler-Köpfe

        ItemMeta meta = item.getItemMeta();
        if (meta == null || !meta.hasLore()) return; // Überprüfen, ob eine Lore existiert

        // Überprüfen, ob die Lore "Luckyblock" enthält
        if (!meta.getLore().contains("Luckyblock")) return;

        // Spieler-Referenz
        Player player = event.getPlayer();

        // Item aus dem examplePool abrufen
        try {
            ItemStack reward = lootPoolManager.getItem("examplePool");
            player.getInventory().addItem(reward); // Belohnung ins Inventar geben
            if(reward.getItemMeta().hasDisplayName()) {
                player.sendMessage("§aDu hast ein Item aus dem Luckyblock erhalten: §6" + reward.getItemMeta().getDisplayName());
            }else {
                player.sendMessage("§aDu hast ein Item aus dem Luckyblock erhalten: §6" + reward.getType());
            }
            // Verbrauch des Luckyblocks
            item.setAmount(item.getAmount() - 1); // Reduziert die Anzahl der Köpfe
        } catch (IllegalArgumentException e) {
            player.sendMessage("§cEs gibt kein Loot-Pool mit dem Namen 'examplePool'.");
        } catch (IllegalStateException e) {
            player.sendMessage("§cDer Loot-Pool 'examplePool' ist leer.");
        }
    }
}
