package listener;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Random;

public class OreDropListener implements Listener {

    Random random = new Random();

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        // Check if the block broken is an ore block
        Material blockType = event.getBlock().getType();
        if (isOre(blockType)) {
            // 1 in 10,000 chance
            if (random.nextInt(2000) == 0) {
                // Create an Efficiency VI enchanted book
                ItemStack Looting = new ItemStack(Material.ENCHANTED_BOOK);
                EnchantmentStorageMeta meta = (EnchantmentStorageMeta) Looting.getItemMeta();
                if (meta != null) {
                    meta.addStoredEnchant(Enchantment.EFFICIENCY, 6, true);
                    Looting.setItemMeta(meta);
                }

                // Drop the book at the block's location
                event.getBlock().getWorld().dropItemNaturally(event.getBlock().getLocation(), Looting);

                // Broadcast the event in the chat
                String playerName = event.getPlayer().getName();
                Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §aDer Spieler §e" + playerName + " §ahat ein Effizienz VI Buch gefunden");
            }
        }
    }

    // Helper method to determine if the block is an ore
    private boolean isOre(Material material) {
        return material == Material.COAL_ORE ||
                material == Material.IRON_ORE ||
                material == Material.GOLD_ORE ||
                material == Material.DIAMOND_ORE ||
                material == Material.EMERALD_ORE ||
                material == Material.LAPIS_ORE ||
                material == Material.REDSTONE_ORE ||
                material == Material.NETHER_GOLD_ORE ||
                material == Material.ANCIENT_DEBRIS ||
                material == Material.DEEPSLATE_DIAMOND_ORE ||
                material == Material.DEEPSLATE_EMERALD_ORE ||
                material == Material.DEEPSLATE_GOLD_ORE ||
                material == Material.DEEPSLATE_REDSTONE_ORE ||
                material == Material.DEEPSLATE_IRON_ORE ||
                material == Material.DEEPSLATE_COAL_ORE ||
                material == Material.DEEPSLATE_COPPER_ORE ||
                material == Material.DEEPSLATE_LAPIS_ORE ||
                material == Material.NETHER_QUARTZ_ORE ||
                material == Material.COPPER_ORE;
    }
}
