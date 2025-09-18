package listener;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerBedEnterEvent;
import org.bukkit.event.player.PlayerBedLeaveEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.Set;

public class Sleep extends JavaPlugin implements Listener {

    private Set<Player> sleepingPlayers = new HashSet<>();

    @EventHandler
    public void onPlayerSleep(PlayerBedEnterEvent event) {
        Player player = event.getPlayer();

        // Füge den Spieler zur Menge der schlafenden Spieler hinzu
        sleepingPlayers.add(player);

        // Überprüfe, ob 25% der Spieler schlafen
        checkSleepingThreshold();

        // Aktualisiere die Action Bar für alle Spieler
        updateActionBar();
    }
    @EventHandler

    public void onPlayerWake(PlayerBedLeaveEvent event) {
        Player player = event.getPlayer();

        // Entferne den Spieler aus der Menge der schlafenden Spieler
        sleepingPlayers.remove(player);

        // Überprüfe, ob 25% der Spieler schlafen
        checkSleepingThreshold();

        // Aktualisiere die Action Bar für alle Spieler
        updateActionBar();
    }

    private void checkSleepingThreshold() {
        int totalPlayers = Bukkit.getOnlinePlayers().size();
        if (totalPlayers == 0) return; // Kein Spieler online, nichts tun

        int requiredSleepers = (int) Math.ceil(totalPlayers * 0.25); // Mindestens 25% der Spieler
        if (sleepingPlayers.size() >= requiredSleepers) {
            // Wenn genug Spieler schlafen, stelle die Zeit auf Tag
            World world = Bukkit.getServer().getWorlds().get(0); // Hauptwelt
            if (world != null) {
                world.setTime(0);
                world.setStorm(false); // Beendet eventuell aktiven Regen
            }
            sleepingPlayers.clear(); // Setze die Schlafenden zurück
        }
    }

    private void updateActionBar() {
        int totalPlayers = Bukkit.getOnlinePlayers().size();
        int requiredSleepers = (int) Math.ceil(totalPlayers * 0.25); // Mindestens 25% der Spieler
        int currentSleepers = sleepingPlayers.size();

        // Nachricht für die Action Bar
        String actionBarMessage = String.format("§e%d/%d Spieler schlafen...", currentSleepers, requiredSleepers);

        // Sende die Nachricht an alle Spieler
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendActionBar(actionBarMessage);
        }
    }
}
