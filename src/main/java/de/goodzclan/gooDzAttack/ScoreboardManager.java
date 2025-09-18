package de.goodzclan.gooDzAttack;

import de.goodzclan.core.spigot.player.PlayerData;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scoreboard.*;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ScoreboardManager implements Listener {

    final JavaPlugin plugin;

    public ScoreboardManager(JavaPlugin plugin) {
        this.plugin = plugin;
        startUpdater();
    }

    // Setzt das Scoreboard für einen Spieler
    public void setScoreboard(Player player) {
        // Scoreboard erstellen
        org.bukkit.scoreboard.ScoreboardManager manager = Bukkit.getScoreboardManager();

        if (manager == null) {
            return; // Sicherheitsprüfung: Manager existiert nicht
        }

        // Neues Scoreboard erstellen
        Scoreboard scoreboard = manager.getNewScoreboard();

        // Hauptanzeige (Objective) erstellen
        Objective objective = scoreboard.registerNewObjective("timecraften", "dummy",
                ChatColor.GOLD + "TimeCraften.de");
        objective.setDisplaySlot(DisplaySlot.SIDEBAR);

        // Spieler-Rang abrufen


        // Leerzeile hinzufügen
        Score emptyLine2 = objective.getScore("   "); // Eine Zeile mit Leerzeichen
        emptyLine2.setScore(5);

        // Todeszähler (Score)
        int deaths = player.getStatistic(org.bukkit.Statistic.DEATHS); // Anzahl der Tode des Spielers
        Score deathScore = objective.getScore(ChatColor.GOLD + "Tode: " + ChatColor.WHITE + deaths);
        deathScore.setScore(4);

        // Aktuelles Datum
        String currentDate = new SimpleDateFormat("dd.MM.yyyy").format(new Date());
        Score dateScore = objective.getScore(ChatColor.GOLD + "Datum: " + ChatColor.WHITE + currentDate);
        dateScore.setScore(3);


        PlayerData data = PlayerData.getPlayerDataByPlayer(player);
        // Spielzeit (nicht mehr direkt sichtbar, aber vorbereitet)
        long currentSessionMillis = System.currentTimeMillis() - data.getJoinTime();
        long totalPlayTimeMillis = data.getPlayTime() + currentSessionMillis;


        long totalPlayTimeSeconds = totalPlayTimeMillis / 1000;

        objective.getScore(ChatColor.GOLD + "Spielzeit: " + ChatColor.WHITE + formatPlayTime(totalPlayTimeSeconds)).setScore(2);



        Score emptyLine = objective.getScore(" "); // Eine Zeile mit Leerzeichen
        emptyLine.setScore(1);

        Score author =  objective.getScore(ChatColor.GOLD + "GooDzDevelopment");
        author.setScore(0);

        // Scoreboard zuweisen
        player.setScoreboard(scoreboard);
    }

    // Event: Spieler betritt den Server
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        setScoreboard(player); // Setze das Scoreboard für den Spieler
    }

    // Event: Spieler stirbt
    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        setScoreboard(player); // Aktualisiere das Scoreboard nach einem Tod
    }
    public String formatPlayTime(long totalSeconds) {
        if (totalSeconds < 0) {
            return "Unbekannt";
        }

        // Die Berechnung bleibt unverändert
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;

        // Das Format wird angepasst:
        // %d für Stunden (ohne führende Null)
        // %02d für Minuten (mit führender Null, z.B. "05m")
        return String.format("%dh %02dm", hours, minutes);
    }
    private void startUpdater() {
        new BukkitRunnable() {
            @Override
            public void run() {
                for (Player player : Bukkit.getOnlinePlayers()) {
                    setScoreboard(player);
                }
            }
        }.runTaskTimer(GooDzAttack.getInstance(), 0L, 20L * 5); // alle 5 Sekunden aktualisieren
    }
}
