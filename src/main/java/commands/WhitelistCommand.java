package commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class WhitelistCommand extends Command {


    public WhitelistCommand(@NotNull String name) {
        super(name);
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] args){
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Dieser Befehl kann nur von einem Spieler ausgeführt werden.");
            return true;
        }
        if (!sender.isOp() && !sender.hasPermission("fastwl.use")) {
            sender.sendMessage("§cDu musst Operator sein, um diesen Befehl auszuführen.");
            return true;
        }

        if (args.length < 1) {
            sender.sendMessage(ChatColor.RED + "Bitte gib mindestens einen Spielernamen an.");
            return true;
        }

        Player player = (Player) sender;

        for (String playerName : args) {
            if (Bukkit.getPlayer(playerName) != null) {
                Bukkit.getWhitelistedPlayers().add(Bukkit.getOfflinePlayer(playerName));
                player.sendMessage(ChatColor.GREEN + playerName + " wurde zur Whitelist hinzugefügt.");
                Bukkit.reloadWhitelist();
            } else {
                player.sendMessage(ChatColor.YELLOW + playerName + " ist nicht online, wird aber trotzdem zur Whitelist hinzugefügt.");
                Bukkit.getOfflinePlayer(playerName).setWhitelisted(true);
                Bukkit.reloadWhitelist();
            }
        }

        return true;
    }
}
