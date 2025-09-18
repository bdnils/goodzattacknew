package commands;

import de.goodzclan.gooDzAttack.GooDzAttack;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

public class ActionBarCommand extends Command {

    public ActionBarCommand(String name) {
        super(name);
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args)  {
        if (!sender.hasPermission("limitedengine.actionbar")) {
            sender.sendMessage("§cDazu hast du keine Berechtigung.");
            return true;
        }

        if (args.length < 1) {
            sender.sendMessage("§cBenutzung: /actionbar <nachricht>");
            return true;
        }

        // Nachricht zusammensetzen
        StringBuilder msgBuilder = new StringBuilder();
        for (String arg : args) {
            msgBuilder.append(arg).append(" ");
        }

        String rawMessage = msgBuilder.toString().trim();
        String coloredMessage = ChatColor.translateAlternateColorCodes('&', rawMessage);

        sendActionbarToAll(coloredMessage, 200); // 60 Ticks = ca. 3 Sekunden

        sender.sendMessage("§aActionbar gesendet an alle Spieler.");
        return true;
    }

    private void sendActionbarToAll(String message, int durationTicks) {
        new BukkitRunnable() {
            int ticksLeft = durationTicks;

            @Override
            public void run() {
                if (ticksLeft <= 0) {
                    cancel();
                    return;
                }

                for (Player player : Bukkit.getOnlinePlayers()) {
                    player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                            new TextComponent(message));
                }

                ticksLeft -= 10;
            }
        }.runTaskTimer(GooDzAttack.getInstance(), 0L, 10L); // Wiederhole alle 0.5 Sekunden
    }
}
