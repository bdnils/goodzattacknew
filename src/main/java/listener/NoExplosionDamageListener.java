package listener;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class NoExplosionDamageListener implements Listener {

    @EventHandler
    public void onExplosion(EntityExplodeEvent event) {
        Location explosionLocation = event.getLocation();

        // Koordinatenbereich festlegen
        int minX = 1001;
        int maxX = 1186;
        int minZ = -702;
        int maxZ = -505;

        // Überprüfen, ob die Explosion innerhalb des Bereichs liegt
        double x = explosionLocation.getX();
        double z = explosionLocation.getZ();

        if (x >= minX && x <= maxX && z >= minZ && z <= maxZ) {
            // Verhindert die Zerstörung von Blöcken
            event.blockList().clear();
        }
    }
}
