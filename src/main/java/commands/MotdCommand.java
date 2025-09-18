package commands;

import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public class MotdCommand extends Command {

    public MotdCommand(@NotNull String name) {
        super(name);
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] args){
        if (!sender.hasPermission("motd.set") && !sender.isOp()) {
            sender.sendMessage("§cDu hast keine Berechtigung, die MOTD zu ändern.");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage("§cVerwendung: /motd <Text>");
            return true;
        }

        String input = String.join(" ", args);
        String coloredMotd = ChatColor.translateAlternateColorCodes('&', input);
        Bukkit.getServer().setMotd(coloredMotd);

        sender.sendMessage("§aDie MOTD wurde zu§r " + coloredMotd + " §agesetzt.");
        return true;
    }
}
