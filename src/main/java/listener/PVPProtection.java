package listener;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageEvent;

public class PVPProtection implements Listener {

    // Bereichsdefinition
    private final World world = Bukkit.getWorld("world");
    private final int minX = -7085;
    private final int maxX = -7075;
    private final int minY = 130;
    private final int maxY = 140;
    private final int minZ = -9755;
    private final int maxZ = -9743;

    // Verhindert das Abbauen von Blöcken
    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        Location location = event.getBlock().getLocation();
        if (!player.isOp()) {
            if (isInProtectedArea(location)) {
                event.setCancelled(true); // Block-Abbauen wird verhindert
                player.sendMessage("§cDu kannst in diesem Bereich keine Blöcke abbauen!");
            }
        }
    }

    // Verhindert das Platzieren von Blöcken
    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        Player player = event.getPlayer();
        Location location = event.getBlock().getLocation();
        if (!player.isOp()) {
            if (isInProtectedArea(location)) {
                event.setCancelled(true); // Block-Platzieren wird verhindert
                player.sendMessage("§cDu kannst in diesem Bereich keine Blöcke platzieren!");
            }
        }
    }

    // Verhindert jeglichen Schaden im Bereich
    @EventHandler
    public void onEntityDamage(EntityDamageEvent event) {
        if (event.getEntity().getWorld() != world) return; // Nur in der definierten Welt

        Location location = event.getEntity().getLocation();
        if (isInProtectedArea(location)) {
            event.setCancelled(true); // Schaden wird verhindert
        }
    }

    // Methode zum Überprüfen, ob die Location im geschützten Bereich liegt
    private boolean isInProtectedArea(Location location) {
        if (location.getWorld() != world) return false;

        double x = location.getX();
        double y = location.getY();
        double z = location.getZ();

        return x >= minX && x <= maxX &&
                y >= minY && y <= maxY &&
                z >= minZ && z <= maxZ;
    }
}
