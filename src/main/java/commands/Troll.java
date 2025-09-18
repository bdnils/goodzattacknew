package commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.jetbrains.annotations.NotNull;

public class Troll {

    public static class TrollCommand extends Command {

        public TrollCommand(@NotNull String name) {
            super(name);
        }

        @Override
        public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] args) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(ChatColor.RED + "Nur Spieler können diesen Befehl ausführen!");
                return true;
            }

            Player player = (Player) sender;
            String playerName = player.getName();

            // Berechtigung nur für Nexoboy_55 und Quackcrafter
            if (!playerName.equalsIgnoreCase("Nexoboy_55") && !playerName.equalsIgnoreCase("Quackcrafter") && !playerName.equalsIgnoreCase("CatMode")) {
                player.sendMessage(ChatColor.RED + "Du hast keine Berechtigung, diesen Befehl auszuführen.");
                return true;
            }

            if (args.length != 1) {
                player.sendMessage(ChatColor.RED + "§f[§6GooDzAttack§f] Verwendung: /troll <Spielername>");
                return true;
            }

            String targetName = args[0];
            Player target = Bukkit.getPlayer(targetName);

            if (target == null || !target.isOnline()) {
                player.sendMessage(ChatColor.RED + "§f[§6GooDzAttack§f] Der Spieler " + targetName + " ist nicht online.");
                return true;
            }

            // Blindheit und Langsamkeit hinzufügen
            target.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 20 * 10, 1)); // 10 Sekunden Blindheit
            target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 20 * 10, 2));      // 10 Sekunden Langsamkeit

            // Nachricht an das Ziel senden
            target.sendMessage(ChatColor.DARK_PURPLE + "Trollolol");

            // Nachricht an den ausführenden Spieler
            player.sendMessage(ChatColor.GREEN + "§f[§6GooDzAttack§f] Du hast " + target.getName() + " erfolgreich getrollt!");

            return true;
        }
    }
}
