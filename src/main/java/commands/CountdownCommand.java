package commands;

import de.goodzclan.gooDzAttack.GooDzAttack;
import org.bukkit.Bukkit;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

public class CountdownCommand extends Command {



    public CountdownCommand(String name) {
        super(name);
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] args) {
        if (!sender.hasPermission("limitedengine.countdown")) {
            sender.sendMessage("§cDazu hast du keine Berechtigung.");
            return true;
        }

        if (args.length != 1) {
            sender.sendMessage("§cBenutzung: /countdown <Sekunden>");
            return true;
        }

        int seconds;
        try {
            seconds = Integer.parseInt(args[0]);
            if (seconds <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            sender.sendMessage("§cBitte gib eine gültige positive Zahl ein.");
            return true;
        }

        startCountdown(seconds);
        return true;
    }

    private void startCountdown(int seconds) {
        new BukkitRunnable() {
            int timeLeft = seconds;

            @Override
            public void run() {
                if (timeLeft <= 0) {
                    for (Player player : Bukkit.getOnlinePlayers()) {
                        player.sendTitle("§aLos geht's!", "", 10, 40, 10);
                        player.playSound(player.getLocation(), "entity.player.levelup", 1.0f, 1.0f);
                    }
                    cancel();
                    return;
                }

                for (Player player : Bukkit.getOnlinePlayers()) {
                    player.sendTitle("§e" + timeLeft, "", 0, 20, 0);
                    player.playSound(player.getLocation(), "block.note_block.hat", 1.0f, 1.5f);
                }

                timeLeft--;
            }
        }.runTaskTimer(GooDzAttack.getInstance(), 0L, 20L); // 20 Ticks = 1 Sekunde
    }
}
