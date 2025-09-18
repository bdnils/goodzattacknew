package commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class SignCommand extends Command {

    public SignCommand(String name) {
        super(name);
        this.setDescription("Adds a signature to the item in the player's hand.");
        this.setUsage("/sing");
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args) {
        // Check if the sender is a player
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "This command can only be used by players.");
            return true;
        }

        Player player = (Player) sender;

        // Check if the player has permission
        if (!player.hasPermission("sing.use") && !player.isOp()) {
            player.sendMessage(ChatColor.RED + "You don't have permission to use this command.");
            return true;
        }

        // Get the item in the player's hand
        ItemStack itemInHand = player.getInventory().getItemInMainHand();
        if (itemInHand == null) {
            player.sendMessage(ChatColor.RED + "You must be holding an item to use this command.");
            return true;
        }

        // Get the item's meta data
        ItemMeta meta = itemInHand.getItemMeta();
        if (meta == null) {
            player.sendMessage(ChatColor.RED + "You must be holding a valid item to use this command.");
            return true;

        }

        // Create the lore with the signature
        List<String> lore = meta.hasLore() ? meta.getLore() : new ArrayList<>();
        assert lore != null;
        String date = new SimpleDateFormat("dd/MM/yyyy").format(new Date());
        String signature = ChatColor.DARK_RED + "Signed by " + ChatColor.BOLD + player.getName() + ChatColor.DARK_RED + " on " + ChatColor.BOLD + date;
        lore.add(signature);

        // Update the item's lore
        meta.setLore(lore);
        itemInHand.setItemMeta(meta);

        // Notify the player
        player.sendMessage(ChatColor.GREEN + "§f[§6GooDzAttack§f] You have successfully signed the item in your hand.");

        return true;
    }
}
