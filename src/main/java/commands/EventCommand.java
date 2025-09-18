package commands;



import de.goodzclan.gooDzAttack.EventManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class EventCommand extends Command {

    private final EventManager eventManager;

    public EventCommand(@NotNull String name,EventManager eventManager) {
        super(name);
        this.eventManager = eventManager;

    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args) {
       if (!sender.isOp()) {
           sender.sendMessage("§cYou must be op to use this command!");
           return true;
       }

        if (args.length < 1) {
            sender.sendMessage("§cUsage: /event <on|off>");
            return true;
        }

        if (args[0].equalsIgnoreCase("on")) {
            if (!eventManager.isEventEnabled()) {
                eventManager.enableEvents();
                sender.sendMessage("§aSnow event enabled!");
            } else {
                sender.sendMessage("§cSnow event is already enabled!");
            }
        } else if (args[0].equalsIgnoreCase("off")) {
            if (eventManager.isEventEnabled()) {
                eventManager.disableEvents();
                sender.sendMessage("§aSnow event disabled!");
            } else {
                sender.sendMessage("§cSnow event is already disabled!");
            }
        } else {
            sender.sendMessage("§cInvalid argument. Use /event <on|off>");
        }

        return true;
    }
}

