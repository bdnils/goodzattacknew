package commands;

import de.goodzclan.gooDzAttack.ToggleManager;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.List;

public class ToggleCommand extends Command{

    private final ToggleManager toggleManager;

    public ToggleCommand(String name, ToggleManager toggleManager) {
        super(name);
        this.toggleManager = toggleManager;
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args) {
        if (args.length == 0) {
            sender.sendMessage(ChatColor.RED + "Usage: /toggle <eventname|list>");
            return true;
        }
        if (sender instanceof Player) {
            Player player = (Player) sender;
           if(!player.isOp()) {
               return true;
           }
        }

        if (args[0].equalsIgnoreCase("list")) {
            sender.sendMessage(ChatColor.GREEN + "Available toggleable events:");
            toggleManager.getAvailableEvents().forEach(event -> {
                boolean state = toggleManager.isEventEnabled(event);
                sender.sendMessage(ChatColor.YELLOW + event + ": " + (state ? ChatColor.GREEN + "ON" : ChatColor.RED + "OFF"));
            });
            return true;
        }

        String eventName = args[0].toLowerCase();
        if (!toggleManager.getAvailableEvents().contains(eventName)) {
            sender.sendMessage(ChatColor.RED + "Unknown event: " + eventName);
            return true;
        }

        boolean newState = !toggleManager.isEventEnabled(eventName);
        toggleManager.setEventState(eventName, newState);

        String stateMessage = newState ? ChatColor.GREEN + "enabled" : ChatColor.RED + "disabled";
        sender.sendMessage(ChatColor.YELLOW + "Event " + eventName + " is now " + stateMessage + ".");

        return true;
    }

}
