package listener;

import de.goodzclan.gooDzAttack.ToggleManager;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ToggleListener implements Listener {


    private final ToggleManager toggleManager;

    public ToggleListener(ToggleManager toggleManager) {
        this.toggleManager = toggleManager;
    }

    @EventHandler
    public void onPlayerDamage(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player && event.getEntity() instanceof Player) {
            if (!toggleManager.isEventEnabled("pvp")) {
                event.setCancelled(true);
                Player damager = (Player) event.getDamager();
                damager.sendMessage(ChatColor.RED + "PvP is currently disabled!");
            }
        }
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        if (!toggleManager.isEventEnabled("block-placing")) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(ChatColor.RED + "Block placing is currently disabled!");
        }
    }


    /**
     * Listener to handle block breaking events
     */


    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if (!toggleManager.isEventEnabled("block-breaking")) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(ChatColor.RED + "Block breaking is currently disabled!");
        }
    }


    /**
     * Listener to handle mob spawning events
     */

    @EventHandler
    public void onMobSpawn(CreatureSpawnEvent event) {
        if (!toggleManager.isEventEnabled("mob-spawning")) {
            event.setCancelled(true);
        }
    }
}

