package commands;

import de.goodzclan.gooDzAttack.GooDzAttack;
import me.loving11ish.clans.api.models.Clan;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;

public class VanishCommand extends Command {

    // Liste, um zu speichern, welche Spieler im Vanish-Modus sind
    public final Set<Player> vanishedPlayers = new HashSet<>();

    private static VanishCommand instance;

    public VanishCommand(@NotNull String name) {
        super(name);
        instance = this;
    }
    public static VanishCommand getInstance() {
        return instance; // Gibt die Singleton-Instanz zurück
    }
    public Set<Player> getVanishedPlayers() {
        return vanishedPlayers; // Zugriff auf die vanishedPlayers-Liste
    }


    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] args) {
        {
            // Überprüfen, ob der Absender ein Spieler ist
            if (!(sender instanceof Player)) {
                sender.sendMessage(ChatColor.RED + "Nur Spieler können diesen Befehl ausführen.");
                return true;
            }

            Player player = (Player) sender;

            // Überprüfen, ob der Spieler OP ist
            if (!player.isOp() && !player.hasPermission("goodzattack.vanish")) {
                player.sendMessage(ChatColor.RED + "Du hast keine Berechtigung, diesen Befehl zu verwenden.");
                return true;
            }

            // Prüfen, ob der Spieler im Vanish-Modus ist
            if (vanishedPlayers.contains(player)) {
                // Spieler aus dem Vanish-Modus nehmen
                vanishedPlayers.remove(player);

                // Spieler für alle sichtbar machen
                for (Player otherPlayer : Bukkit.getOnlinePlayers()) {
                    otherPlayer.showPlayer(player); // Spieler anzeigen
                }

                // Spieler in die Tab-Liste zurücksetzen
                final User user = GooDzAttack.getInstance().getLuckPerms().getUserManager().getUser(player.getUniqueId());
                final Clan clan = GooDzAttack.getInstance().getClansLiteAPI().getClanByBukkitPlayer(player);
                String playerListName = "";
                String prefix = user.getCachedData().getMetaData().getPrefix();
                if (prefix != null) {
                    playerListName += ChatColor.translateAlternateColorCodes('&', prefix) + " " + player.getName();
                }
                if (clan != null) {
                    String clanSuffix = clan.getClanPrefix().replace('&', '§');
                    playerListName += " §f[" + clanSuffix + "§f] §f[§a" + player.getStatistic(org.bukkit.Statistic.DEATHS) + "§f]";
                } else {
                    playerListName += " §f[§a" + player.getStatistic(org.bukkit.Statistic.DEATHS) + "§f]";
                }
                player.setPlayerListName(playerListName);


                // Nachricht im Chat
                String playerName = player.getName();
                Bukkit.broadcastMessage("§a[+] §f" + playerName);

                // Feedback an den Spieler
                player.sendMessage(ChatColor.GREEN + "§f[§6GooDzAttack§f] Du bist jetzt wieder sichtbar.");
            } else {
                // Spieler in den Vanish-Modus versetzen
                vanishedPlayers.add(player);

                // Spieler unsichtbar machen
                for (Player otherPlayer : Bukkit.getOnlinePlayers()) {
                    if (!otherPlayer.equals(player)) {
                        otherPlayer.hidePlayer(player); // Spieler verstecken
                    }
                }

                // Spieler aus der Tab-Liste entfernen
                player.setPlayerListName(null);

                // Nachricht im Chat
                String playerName = player.getName();
                Bukkit.broadcastMessage("§c[-] §f" + playerName);

                // Feedback an den Spieler
                player.sendMessage(ChatColor.GREEN + "§f[§6GooDzAttack§f] Du bist jetzt im Vanish-Modus.");
            }

            return true;
        }
    }
}
