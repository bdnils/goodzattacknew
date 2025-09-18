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

public class Warden extends JavaPlugin implements Listener {
    private final Random random = new Random();

    @EventHandler
    public void onWardenDeath(EntityDeathEvent event) {
        // Prüfen, ob der getötete Mob ein Wither ist
        if (event.getEntityType() == EntityType.WARDEN) {
            // 1 zu 100 Wahrscheinlichkeit (1%)
            if (random.nextDouble() < DropChances.warden2) { // Generiert eine Zahl von 0 bis 99, 1% Treffer wenn es 0 ist
                // Buch mit Schärfe VI erstellen
                ItemStack gap = new ItemStack(Material.ENCHANTED_GOLDEN_APPLE);


                // Das Buch an der Position des Withers droppen
                event.getEntity().getWorld().dropItemNaturally(event.getEntity().getLocation(), gap);

                // Spieler ermitteln, der den Wither getötet hat
                String killerName = "Unbekannt";
                if (event.getEntity().getKiller() instanceof Player) {
                    Player killer = event.getEntity().getKiller();
                    killerName = killer.getName();
                    String message = ChatColor.BLUE + "§f[§6GooDzAttack§f] Der Warden hat einen OP-Goldapfel gedroppt!";
                    killer.sendMessage(message);
                }

                // Nachricht an alle Spieler senden


            }
            int chance = random.nextInt(50000) + 1; // Zufallszahl zwischen 1 und 10000
            if (chance == 1) {
                // Unbreaking V Buch erstellen
                ItemStack unbreakingBook = new ItemStack(Material.ENCHANTED_BOOK);
                EnchantmentStorageMeta meta = (EnchantmentStorageMeta) unbreakingBook.getItemMeta();
                if (meta != null) {
                    meta.addStoredEnchant(Enchantment.PROTECTION, 7, true);
                    unbreakingBook.setItemMeta(meta);

                    // Buch an den Todesort droppen
                    event.getEntity().getWorld().dropItemNaturally(event.getEntity().getLocation(), unbreakingBook);
                }
                String killerName = "Unbekannt";
                if (event.getEntity().getKiller() instanceof Player) {
                    Player killer = event.getEntity().getKiller();
                    killerName = killer.getName();

                }
                Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §cDer Warden hat ein Protection 7 Buch gedroppt getötet von: " + ChatColor.GREEN + killerName);
            }


                if (random.nextDouble() < DropChances.warden) { // Generiert eine Zahl von 0 bis 99, 1% Treffer wenn es 0 ist
                // Buch mit Schärfe VI erstellen
                ItemStack Looting = new ItemStack(Material.ENCHANTED_BOOK);
                EnchantmentStorageMeta meta = (EnchantmentStorageMeta) Looting.getItemMeta();
                if (meta != null) {
                    meta.addStoredEnchant(Enchantment.PROTECTION, 5, true);
                    Looting.setItemMeta(meta);
                }
                event.getEntity().getWorld().dropItemNaturally(event.getEntity().getLocation(), Looting);
                String killerName = "Unbekannt";
                if (event.getEntity().getKiller() instanceof Player) {
                    Player killer = event.getEntity().getKiller();
                    killerName = killer.getName();

                }
                Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §cDer Warden hat ein Protection 5 Buch gedroppt getötet von: " +ChatColor.GREEN + killerName);


            }
        }
    }
}
