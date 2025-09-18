package commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class Teamchat extends Command {

    public Teamchat(@NotNull String name) {
        super(name);
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Nur Spieler können diesen Befehl nutzen!");
            return true;
        }

        Player player = (Player) sender;

        if (!player.isOp() && !player.hasPermission("goodzattack.tc")) {
            player.sendMessage(ChatColor.RED + "Du hast keine Berechtigung, diesen Befehl zu verwenden.");
            return true;
        }
        // Prüfen, ob Argumente vorhanden sind
        if (args.length == 0) {
            player.sendMessage(ChatColor.RED + "Benutze: /tc <Nachricht>");
            return true;
        }

        // Nachricht zusammenbauen
        StringBuilder messageBuilder = new StringBuilder();
        for (String arg : args) {
            messageBuilder.append(arg).append(" ");
        }
        String message = messageBuilder.toString().trim();

        // Nachricht an alle OP-Spieler senden
        String formattedMessage = ChatColor.DARK_GRAY + "[" + ChatColor.GOLD + "TeamChat" + ChatColor.DARK_GRAY + "] "
                + ChatColor.GREEN + player.getName() + ChatColor.WHITE + ": " + message;
        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            if (onlinePlayer.isOp()) {
                onlinePlayer.sendMessage(formattedMessage);
            }
        }

        return true;
    }
}
