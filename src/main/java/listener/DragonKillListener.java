package listener;

import de.goodzclan.gooDzAttack.DropChances;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;

import java.util.Random;

public class DragonKillListener implements Listener {

    private static final double DROP_CHANCE = DropChances.enderdragon; // 5% Drop-Chance

    @EventHandler
    public void onDragonDeath(EntityDeathEvent event) {
        // Überprüfen, ob der Enderdrache gestorben ist
        if (event.getEntity() instanceof EnderDragon) {
            // Überprüfen, ob ein Spieler den Drachen getötet hat
            if (event.getEntity().getKiller() instanceof Player) {
                Player killer = event.getEntity().getKiller();

                // Zufallszahl generieren
                Random random = new Random();
                if (random.nextDouble() < DROP_CHANCE) {
                    // Sharpness VI Buch erstellen
                    ItemStack Looting = new ItemStack(Material.ENCHANTED_BOOK);
                    EnchantmentStorageMeta meta = (EnchantmentStorageMeta) Looting.getItemMeta();
                    if (meta != null) {
                        meta.addStoredEnchant(Enchantment.SHARPNESS, 6, true);
                        Looting.setItemMeta(meta);
                    }

                    // Buch dem Spieler geben
                    event.getEntity().getWorld().dropItemNaturally(event.getEntity().getLocation(), Looting);

                    // Spieler benachrichtigen
                    Bukkit.broadcastMessage("§f[§6GooDzAttack§f] Der Spieler " + killer.getName() + " hat ein Sharpness VI Buch gedropt");
                    Bukkit.getLogger().info(killer.getName() + " hat ein Sharpness VI Buch erhalten.");
                }
            }
        }
    }
}
