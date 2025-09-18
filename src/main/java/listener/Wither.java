package listener;

import de.goodzclan.gooDzAttack.DropChances;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.Random;

public class Wither extends JavaPlugin implements Listener {

    private final Random random = new Random();

    @EventHandler
    public void onWitherDeath(EntityDeathEvent event) {
        // Prüfen, ob der getötete Mob ein Wither ist
        if (event.getEntityType() == EntityType.WITHER) {
            // 1 zu 100 Wahrscheinlichkeit (1%)
            if (random.nextDouble() < DropChances.wither) { // Generiert eine Zahl von 0 bis 99, 1% Treffer wenn es 0 ist
                // Buch mit Schärfe VI erstellen
                ItemStack enchantedBook = new ItemStack(Material.ENCHANTED_BOOK);
                EnchantmentStorageMeta meta = (EnchantmentStorageMeta) enchantedBook.getItemMeta();
                if (meta != null) {
                    meta.addStoredEnchant(Enchantment.FORTUNE, 4, true); // Sharpness VI
                    enchantedBook.setItemMeta(meta);
                }

                // Das Buch an der Position des Withers droppen
                event.getEntity().getWorld().dropItemNaturally(event.getEntity().getLocation(), enchantedBook);

                // Spieler ermitteln, der den Wither getötet hat
                String killerName = "Unbekannt";
                if (event.getEntity().getKiller() instanceof Player) {
                    Player killer = event.getEntity().getKiller();
                    killerName = killer.getName();
                }

                // Nachricht an alle Spieler senden
                String message = "§f[§6GooDzAttack§f] "+ ChatColor.BLUE + "Der Wither hat ein Buch mit Schärfe VI gedroppt!" +
                        ChatColor.WHITE + " Getötet von: " + ChatColor.GREEN + killerName;
                Bukkit.broadcastMessage(message);
            }
        }
    }
}

