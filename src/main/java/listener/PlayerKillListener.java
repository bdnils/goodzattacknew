package listener;

import de.goodzclan.gooDzAttack.GooDzAttack;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

public class PlayerKillListener implements Listener {

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        // Stelle sicher, dass der Mörder ein Spieler ist
        if (event.getEntity().getKiller() != null && event.getEntity().getKiller().getType() == EntityType.PLAYER) {
            Player victim = event.getEntity();

            ItemStack victimSkull = createPlayerHead(victim);
            if (victimSkull == null) return;
            // Lasse den Kopf an der Todesposition des Opfers fallen
            Bukkit.getScheduler().runTaskLater(GooDzAttack.getInstance(), () -> {
                victim.getWorld().dropItemNaturally(victim.getLocation(), victimSkull);
            }, 1L);
        }
    }

    private ItemStack createPlayerHead(final Player player) {
        ItemStack skull = new ItemStack(Material.PLAYER_HEAD, 1);
        SkullMeta skullMeta = (SkullMeta) skull.getItemMeta();
        if (skullMeta != null) {
            skullMeta.setOwningPlayer(player);
            skull.setItemMeta(skullMeta);
            return skull;
        }
        return null;
    }
}