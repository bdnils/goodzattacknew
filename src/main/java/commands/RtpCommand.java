package commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RtpCommand extends Command {

    private final Random random = new Random();

    public RtpCommand(@NotNull String name) {
        super(name);
    }


    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] strings) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(ChatColor.RED + "Nur Spieler können diesen Befehl benutzen.");
            return true;
        }

        if (!player.isOp()) {
            player.sendMessage(ChatColor.RED + "Du hast keine Berechtigung für diesen Befehl!");
            return true;
        }

        List<Player> players = new ArrayList<>(Bukkit.getOnlinePlayers());
        players.remove(player); // Sich selbst rausnehmen

        if (players.isEmpty()) {
            player.sendMessage(ChatColor.RED + "Es sind keine anderen Spieler online.");
            return true;
        }

        Player target = players.get(random.nextInt(players.size()));
        player.teleport(target.getLocation());
        player.sendMessage(ChatColor.GREEN + "Du wurdest zu §e" + target.getName() + " §ateleportiert!");

        return true;

    }
}
