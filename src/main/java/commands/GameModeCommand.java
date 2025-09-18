package commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class GameModeCommand extends Command {

    public GameModeCommand(@NotNull String name) {
        super(name);
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] args) {
        // Prüfen, ob der Absender ein Spieler ist
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Dieser Befehl kann nur von Spielern ausgeführt werden.");
            return true;
        }

        Player player = (Player) sender;

        // Prüfen, ob ein Argument angegeben wurde
        if (args.length != 1) {
            player.sendMessage(ChatColor.RED + "Benutzung: /gm <0|1|2|3>");
            return true;
        }

        // Gamemode anhand des Arguments setzen
        switch (args[0]) {
            case "0": // Survival Mode
                if (player.hasPermission("gm.survival") || player.isOp()) {
                    player.setGameMode(GameMode.SURVIVAL);
                    player.sendMessage(ChatColor.GREEN + "Du bist jetzt im Survival-Modus.");
                } else {
                    player.sendMessage(ChatColor.RED + "Du hast keine Berechtigung, den Survival-Modus zu setzen.");
                }
                break;

            case "1": // Creative Mode
                if (player.hasPermission("gm.creative") || player.isOp()) {
                    player.setGameMode(GameMode.CREATIVE);
                    player.sendMessage(ChatColor.GREEN + "Du bist jetzt im Creative-Modus.");
                } else {
                    player.sendMessage(ChatColor.RED + "Du hast keine Berechtigung, den Creative-Modus zu setzen.");
                }
                break;

            case "2": // Adventure Mode
                if (player.hasPermission("gm.adventure") || player.isOp()) {
                    player.setGameMode(GameMode.ADVENTURE);
                    player.sendMessage(ChatColor.GREEN + "Du bist jetzt im Adventure-Modus.");
                } else {
                    player.sendMessage(ChatColor.RED + "Du hast keine Berechtigung, den Adventure-Modus zu setzen.");
                }
                break;

            case "3": // Spectator Mode
                if (player.hasPermission("gm.spectator") || player.isOp()) {
                    player.setGameMode(GameMode.SPECTATOR);
                    player.sendMessage(ChatColor.GREEN + "Du bist jetzt im Spectator-Modus.");
                } else {
                    player.sendMessage(ChatColor.RED + "Du hast keine Berechtigung, den Spectator-Modus zu setzen.");
                }
                break;

            default: // Ungültige Eingabe
                player.sendMessage(ChatColor.RED + "Ungültiger Gamemode. Benutzung: /gm <0|1|2|3>");
                break;
        }
        return true;
    }
}
