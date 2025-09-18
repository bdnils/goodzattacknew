package commands;

import de.goodzclan.gooDzAttack.GooDzAttack;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class SitCommand extends Command {

    public SitCommand(String name) {
        super(name);
        this.setDescription("Makes the player sit down.");
        this.setUsage("/sit");
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args) {
        // Check if the sender is a player
        if (!(sender instanceof Player)) {
            sender.sendMessage("This command can only be used by players.");
            return true;
        }
        Player player = (Player) sender;
        Entity vehicle = player.getVehicle();
        if (vehicle instanceof ArmorStand && "SittingStand".equals(vehicle.getCustomName())) {
            player.sendMessage("§f[§6GooDzAttack§f] §cYou are already sitting.");
            return true;
        }

        Location location = player.getLocation();

        // Spawn an invisible ArmorStand
        ArmorStand armorStand = (ArmorStand) player.getWorld().spawnEntity(location, EntityType.ARMOR_STAND);
        armorStand.setVisible(false); // Make the ArmorStand invisible
        armorStand.setGravity(false); // Prevent the ArmorStand from falling
        armorStand.setMarker(true); // Reduce the hitbox
        armorStand.setCustomName("SittingStand"); // Optional: name for identification
        armorStand.setCustomNameVisible(false); // Hide the name

        // Make the player sit on the ArmorStand
        armorStand.addPassenger(player);

        // Inform the player
        player.sendMessage("§f[§6GooDzAttack§f] You are now sitting.");

        // Optional: Remove the ArmorStand when the player dismounts
        Bukkit.getScheduler().runTaskLater(GooDzAttack.getInstance(), () -> {
            if (armorStand.getPassengers().contains(player)) {
                armorStand.remove();
            }
            else armorStand.remove();
        }, 20L * 150); // ArmorStand will be removed after 60 seconds if the player dismounts

        return true;
    }
}
