package listener;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DiamondMineListener implements Listener {


    // Map, um den Diamantenfortschritt der Spieler zu speichern
    private final Map<UUID, Integer> diamondCount = new HashMap<>();

    // Map, um die Zeit zu speichern, wann ein Spieler das erste Mal Diamanten abgebaut hat
    private final Map<UUID, Long> firstMineTime = new HashMap<>();


    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();

        // Überprüfe, ob der Spieler ein Diamanterz abgebaut hat
        if (event.getBlock().getType() == Material.DIAMOND_ORE || event.getBlock().getType() == Material.DEEPSLATE_DIAMOND_ORE || event.getBlock().getType() == Material.ANCIENT_DEBRIS) {
            UUID playerId = player.getUniqueId();
            long currentTime = System.currentTimeMillis();

            // Initialisiere den Timer und den Zähler, wenn der Spieler noch nicht erfasst wurde
            firstMineTime.putIfAbsent(playerId, currentTime);
            diamondCount.put(playerId, diamondCount.getOrDefault(playerId, 0) + 1);

            // Überprüfe, ob die Zeitspanne 10 Minuten überschreitet
            long timeElapsed = currentTime - firstMineTime.get(playerId);

            if (timeElapsed > 10 * 60 * 1000) { // 10 Minuten in Millisekunden
                // Timer und Zähler zurücksetzen
                diamondCount.put(playerId, 1);
                firstMineTime.put(playerId, currentTime);
                return;
            }

            // Wenn der Spieler 32 Diamanten in 10 Minuten abgebaut hat
            if (diamondCount.get(playerId) >= 15) {
                notifyOperators(player);

                // Timer und Zähler zurücksetzen
                diamondCount.put(playerId, 0);
                firstMineTime.put(playerId, currentTime);
            }
        }
    }

    private void notifyOperators(Player player) {
        // Nachricht für alle Operatoren erstellen
        Component message = Component.text()
                .content("[Server] ")
                .append(Component.text(player.getName() + " hat 15 Diamanten/Ancientdebris in 10 Minuten abgebaut "))
                .append(Component.text("[Klicke]").clickEvent(ClickEvent.runCommand("/tp " + player.getName())))
                .build();

        // Nachricht an alle Operatoren senden
        for (Player op : Bukkit.getOnlinePlayers()) {
            if (op.isOp()) {
                op.sendMessage(message);
            }
        }
    }
}
