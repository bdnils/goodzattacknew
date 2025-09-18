package listener;

import de.goodzclan.gooDzAttack.DropChances;
import org.bukkit.Material;
import org.bukkit.entity.Zombie;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Random;

public final class ZombieKillListener implements Listener {

    @EventHandler
    public void onEntityDeath(final @NotNull EntityDeathEvent event) {
        if (!(event.getEntity() instanceof Zombie)) return;
        if (event.getEntity().getKiller() == null) return;
        final Random random = new Random();
        if (random.nextDouble() < DropChances.zombie) {
            final ItemStack fireworkRocket = new ItemStack(Material.FIREWORK_ROCKET);
            event.getEntity().getWorld().dropItemNaturally(event.getEntity().getLocation(), fireworkRocket);
        }
    }
}
