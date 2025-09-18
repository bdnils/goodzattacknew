package listener;

import commands.VanishCommand;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class JoinLeaveListener implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        // Spieler-Join-Nachricht ändern

        String playerName = event.getPlayer().getName();
        event.setJoinMessage("§a[+] §f" + playerName);
        }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        // Spieler-Leave-Nachricht ändern

        String playerName = event.getPlayer().getName();
        event.setQuitMessage("§c[-] §f" + playerName);

    }
}
