package listener;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.projectiles.ProjectileSource;

import java.util.ArrayList;
import java.util.List;

public class ShopProtectionListener implements Listener {

    // Bereichsdefinition (Liste für mehrere Bereiche)
    private final World world = Bukkit.getWorld("world");
    private final List<ProtectedArea> protectedAreas = new ArrayList<>();

    // Konstruktor, um geschützte Bereiche hinzuzufügen
    public ShopProtectionListener() {
        // Bereich 1
        protectedAreas.add(new ProtectedArea(-319, 846, -64, 256, 1455, 2320)); // X, Y, Z
        // Bereich 2 (Beispiel)

        // Bereich 3 (Beispiel)
         // X, Y, Z
    }

    // Verhindert das Mob-Spawning in den geschützten Bereichen


    // Deaktiviert PvP und Projektilschaden in den geschützten Bereichen
    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        EntityDamageEvent.DamageCause damageCause = event.getCause();
        if (event.getEntity().getWorld() != world) return; // Nur in der definierten Welt

        Location location = event.getEntity().getLocation();
        if (isInAnyProtectedArea(location)) {
            // Prüfe auf PvP
            if (event.getDamager() instanceof Player && event.getEntity() instanceof Player) {
                event.setCancelled(true); // PvP deaktiviert
            }

            // Prüfe auf Schaden durch Projektile (z. B. Pfeile oder Armbrustbolzen)
            if (event.getDamager() instanceof Projectile) {
                Projectile projectile = (Projectile) event.getDamager();
                ProjectileSource shooter = projectile.getShooter();

                // Falls der Schütze ein Spieler ist
                if (shooter instanceof Player) {
                    event.setCancelled(true); // Schaden durch Projektile deaktiviert
                }
            }
            if(damageCause == EntityDamageEvent.DamageCause.FALL) {
                event.setCancelled(true);
            }
        }
    }
    public void onExplosion(EntityExplodeEvent event) {
        Location explosionLocation = event.getLocation();
        if(isInAnyProtectedArea(explosionLocation)) {
            event.setCancelled(true);
        }
    }

    // Methode zum Überprüfen, ob die Location in einem der geschützten Bereiche liegt
    private boolean isInAnyProtectedArea(Location location) {
        if (location.getWorld() != world) return false;

        double x = location.getX();
        double y = location.getY();
        double z = location.getZ();

        // Prüfe, ob die Location in einem der Bereiche liegt
        for (ProtectedArea area : protectedAreas) {
            if (x >= area.minX && x <= area.maxX &&
                    y >= area.minY && y <= area.maxY &&
                    z >= area.minZ && z <= area.maxZ) {
                return true;
            }
        }
        return false;
    }

    // Klasse zur Definition eines geschützten Bereichs
    private static class ProtectedArea {
        private final int minX, maxX, minY, maxY, minZ, maxZ;

        public ProtectedArea(int minX, int maxX, int minY, int maxY, int minZ, int maxZ) {
            this.minX = minX;
            this.maxX = maxX;
            this.minY = minY;
            this.maxY = maxY;
            this.minZ = minZ;
            this.maxZ = maxZ;
        }
    }
}
