package listener;

import org.bukkit.*;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.Vector;

import java.util.List;

public class Ak47Listener implements Listener {

    @EventHandler
    public void onPlayerUseAK47(PlayerInteractEvent event) {
        Player player = event.getPlayer();

        // Prüfen, ob der Spieler eine Diamond Hoe mit der Lore "AK 47" in der Hand hält
        ItemStack itemInHand = player.getInventory().getItemInMainHand();
        if (itemInHand.getType() != Material.DIAMOND_HOE) return;

        ItemMeta meta = itemInHand.getItemMeta();
        if (meta == null || !meta.hasLore()) return;

        List<String> lore = meta.getLore();
        if (!lore.contains("AK 47")) return;

        // Nur Linksklick erkennen
        switch (event.getAction()) {
            case LEFT_CLICK_AIR:
            case LEFT_CLICK_BLOCK:
                shootAK47(player);
                break;
            default:
                break;
        }
    }

    private void shootAK47(Player player) {

        player.playSound(player.getLocation(), "minecraft:entity.firework_rocket.blast", 1.0f, 1.0f);

        Location start = player.getEyeLocation(); // Startpunkt des Schusses (Augenhöhe)
        Vector direction = start.getDirection(); // Richtung, in die der Spieler schaut
        World world = player.getWorld();

        // Maximale Reichweite des Schusses
        int maxDistance = 400;

        // Schrittweite der Partikel (je kleiner, desto mehr Partikel pro Block)
        double step = 0.5;

        for (double distance = 0; distance < maxDistance; distance += step) {
            // Nächsten Punkt entlang der Schussrichtung berechnen
            Location point = start.clone().add(direction.clone().multiply(distance));

            // Partikel anzeigen
            world.spawnParticle(Particle.FLAME, point, 1, 0, 0, 0, 0);

            // Prüfen, ob der Punkt einen Block oder eine Entity trifft
            if (point.getBlock().getType() != Material.AIR) {
                break; // Schuss stoppt an einem Block
            }

            // Entity-Treffer prüfen
            for (Entity entity : world.getNearbyEntities(point, 0.5, 0.5, 0.5)) {
                if (entity instanceof LivingEntity && entity != player) {
                    LivingEntity target = (LivingEntity) entity;
                    target.damage(25, player); // 10 Schaden zufügen
                    return; // Schuss stoppt nach dem Treffer
                }
            }
        }
    }
}
