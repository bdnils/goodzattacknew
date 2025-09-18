package listener;

import de.goodzclan.gooDzAttack.DropChances;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Guardian;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;

import java.util.Random;

public class GuardianKillListener implements Listener {

    private static final double DROP_CHANCE = DropChances.guardian; // 2% Drop-Chance

    @EventHandler
    public void onGuardianDeath(EntityDeathEvent event) {
        // Überprüfen, ob ein Guardian gestorben ist
        if (event.getEntity() instanceof Guardian) {
            // Überprüfen, ob ein Spieler den Guardian getötet hat
            if (event.getEntity().getKiller() instanceof Player) {
                Player killer = event.getEntity().getKiller();

                // Zufallszahl generieren
                Random random = new Random();
                if (random.nextDouble() < DROP_CHANCE) {
                    // Plünderung V Buch erstellen
                    ItemStack Looting = new ItemStack(Material.ENCHANTED_BOOK);
                    EnchantmentStorageMeta meta = (EnchantmentStorageMeta) Looting.getItemMeta();
                    if (meta != null) {
                        meta.addStoredEnchant(Enchantment.LOOTING, 5, true);
                        Looting.setItemMeta(meta);
                    }

                    // Buch dem Spieler geben
                    killer.getInventory().addItem(Looting);

                    // Spieler benachrichtigen
                    killer.sendMessage("§6Du hast ein Buch mit §ePlünderung V §6erhalten!");
                    Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §aDer Spieler " + killer.getName() +  " hat ein Plünderung V Buch erhalten");
                    Bukkit.getLogger().info(killer.getName() + " hat ein Plünderung V Buch erhalten.");
                }
            }
        }
    }
}
