package listener;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.plugin.java.JavaPlugin;

public class EnderDragonLevitationListener implements Listener {

    private final JavaPlugin plugin;
    private final int checkIntervalTicks = 30 * 20; // 30 Sekunden in Ticks
    private final int levitationDurationTicks = 5 * 20; // 5 Sekunden in Ticks
    private final double radius = 50; // Radius um den Enderdragon in Blöcken

    public EnderDragonLevitationListener(JavaPlugin plugin) {
        this.plugin = plugin;

        // Starte den wiederkehrenden Task
        startLevitationTask();
    }

    private void startLevitationTask() {
        new BukkitRunnable() {
            @Override
            public void run() {
                // Hole die End-Welt
                World endWorld = Bukkit.getWorld("world_the_end");
                if (endWorld == null) return;

                // Suche den Enderdragon in der End-Welt
                for (Entity entity : endWorld.getEntities()) {
                    if (entity instanceof EnderDragon enderDragon) {
                        applyLevitationToNearbyPlayers(enderDragon.getLocation());
                    }
                }
            }
        }.runTaskTimer(plugin, 0, checkIntervalTicks); // Wiederhole alle 30 Sekunden
    }

    private void applyLevitationToNearbyPlayers(Location dragonLocation) {
        World world = dragonLocation.getWorld();
        if (world == null) return;

        // Suche alle Spieler in der Nähe des Drachen
        for (Player player : world.getPlayers()) {
            if (player.getLocation().distance(dragonLocation) <= radius) {
                // Füge dem Spieler den Levitation-Effekt hinzu
                player.addPotionEffect(new PotionEffect(PotionEffectType.LEVITATION, levitationDurationTicks, 1));
            }
        }
    }
}
