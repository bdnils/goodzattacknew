package listener;

import de.goodzclan.gooDzAttack.GooDzAttack;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.projectiles.ProjectileSource;

public class SnowEventListener implements Listener {

    public void unregister() {
        BlockBreakEvent.getHandlerList().unregister(this);
        ProjectileHitEvent.getHandlerList().unregister(this);
    }

    @EventHandler
    public void onSnowBlockBreak(BlockBreakEvent event) {
        if (event.getBlock().getType() == Material.SNOW_BLOCK) {
            Bukkit.getScheduler().runTask(GooDzAttack.getInstance(), () -> {
                event.getPlayer().getInventory().addItem(new ItemStack(Material.SNOWBALL, 4));
                event.setDropItems(false);
            });
        }
    }

    @EventHandler
    public void onSnowballHit(ProjectileHitEvent event) {
        if (event.getEntity().getType() == org.bukkit.entity.EntityType.SNOWBALL) {
            ProjectileSource shooter = event.getEntity().getShooter();
            if (shooter != null) {
                if (event.getHitBlock() != null && event.getHitBlock().getType() == Material.SNOW_BLOCK) {
                    Bukkit.getScheduler().runTask(GooDzAttack.getInstance(), () -> {
                        event.getHitBlock().setType(Material.AIR);
                    });
                }
            }
        }
    }
}

