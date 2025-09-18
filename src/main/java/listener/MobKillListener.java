package listener;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;

import java.util.Random;

public class MobKillListener implements Listener {

    private final Random random = new Random();

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        // Überprüfen, ob ein Spieler den Mob getötet hat
        if (event.getEntity().getKiller() instanceof Player) {
            Player killer = event.getEntity().getKiller();

            // 1 zu 10.000 Wahrscheinlichkeit
            int chance = random.nextInt(10000) + 1; // Zufallszahl zwischen 1 und 10000
            if (chance < 5) {
                // Unbreaking V Buch erstellen
                ItemStack unbreakingBook = new ItemStack(Material.ENCHANTED_BOOK);
                EnchantmentStorageMeta meta = (EnchantmentStorageMeta) unbreakingBook.getItemMeta();
                if (meta != null) {
                    meta.addStoredEnchant(Enchantment.UNBREAKING, 5, true);
                    unbreakingBook.setItemMeta(meta);

                    // Buch an den Todesort droppen
                    event.getEntity().getWorld().dropItemNaturally(event.getEntity().getLocation(), unbreakingBook);

                    // Spieler informieren
                    killer.sendMessage("§f[§6GooDzAttack§f] §aGlückwunsch! Du hast ein seltenes Buch (Unbreaking V) erhalten!");
                    Bukkit.broadcastMessage("§f[§6GooDzAttack§f] Der Spieler " + killer.getName() + " hat ein Unbreaking V Buch erhalten");
                    Bukkit.getLogger().info(killer.getName() + " hat ein Unbreaking V Buch gedroppt bekommen.");
                }
            }
        }

    }
}