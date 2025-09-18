package commands;


import de.goodzclan.gooDzAttack.GooDzAttack;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.*;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;

public class SummonCommand extends Command {

    public SummonCommand(@NotNull String name) {
        super(name);
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] args) {
        if (sender instanceof Player) {
            if (sender.isOp()) {

                if (args.length == 0) {
                    Player p = (Player) sender;
                    Inventory bossInventory = Bukkit.createInventory(null, 9 * 3, "Wähle deinen Boss (nur Ansicht)");

                    // Graue Glasscheiben in alle Slots hinzufügen
                    ItemStack grayGlass = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
                    ItemMeta grayGlassMeta = grayGlass.getItemMeta();
                    if (grayGlassMeta != null) {
                        grayGlassMeta.setDisplayName(" ");
                        grayGlass.setItemMeta(grayGlassMeta);
                    }
                    for (int i = 0; i < bossInventory.getSize(); i++) {
                        bossInventory.setItem(i, grayGlass);
                    }

                    // Zombie Boss Kopf
                    ItemStack zombieBoss = new ItemStack(Material.ZOMBIE_HEAD);
                    ItemMeta zombieMeta = zombieBoss.getItemMeta();
                    if (zombieMeta != null) {
                        zombieMeta.setDisplayName("§aZombieboss");
                        zombieMeta.setLore(Arrays.asList("§7Befehl: /boss zombie", "§eLinksklick um den Boss zu spawnen", "§aLeben: 1000 "));
                        zombieBoss.setItemMeta(zombieMeta);
                    }
                    bossInventory.setItem(11, zombieBoss); // Platz 2, Reihe 2

                    // Skelett Boss Kopf
                    ItemStack skeletonBoss = new ItemStack(Material.SKELETON_SKULL);
                    ItemMeta skeletonMeta = skeletonBoss.getItemMeta();
                    if (skeletonMeta != null) {
                        skeletonMeta.setDisplayName("§aSkelettboss");
                        skeletonMeta.setLore(Arrays.asList("§7Befehl: /boss skelett", "§eLinksklick um den Boss zu spawnen", "§aLeben: 2000 "));
                        skeletonBoss.setItemMeta(skeletonMeta);
                    }
                    bossInventory.setItem(12, skeletonBoss); // Platz 3, Reihe 2

                    // Spinnen Boss Kopf
                    ItemStack spiderBoss = new ItemStack(Material.SPIDER_SPAWN_EGG); // Spinnenkopf gibt es nicht, daher Spawn-Ei
                    ItemMeta spiderMeta = spiderBoss.getItemMeta();
                    if (spiderMeta != null) {
                        spiderMeta.setDisplayName("§cComing Soon");
                        spiderMeta.setLore(Arrays.asList("§7Befehl: /boss spinne", "§eLinksklick um den Boss zu spawnen"));
                        spiderBoss.setItemMeta(spiderMeta);
                    }
                    bossInventory.setItem(13, spiderBoss); // Platz 4, Reihe 2

                    // Öffne das Inventar für den Spieler
                    p.openInventory(bossInventory);
                    return true;
                }

                if (args[0].equalsIgnoreCase("zombie")) {

                    Player player = (Player) sender;
                    Zombie zombie = (Zombie) player.getWorld().spawnEntity(player.getLocation(), EntityType.ZOMBIE);
                    zombie.setCustomNameVisible(true);
                    zombie.getAttribute(Attribute.MAX_HEALTH).setBaseValue(1000.0); // 10x normal health
                    zombie.setHealth(1000.0);
                    zombie.getAttribute(Attribute.ATTACK_DAMAGE).setBaseValue(24.0); // 4x normal damage
                    zombie.setCustomName("§a§lZombieboss §c§l" + (int) zombie.getHealth() + "❤");
                    zombie.getAttribute(Attribute.SCALE).setBaseValue(3.0);
                    zombie.getAttribute(Attribute.BURNING_TIME).setBaseValue(0.0);
                    zombie.getAttribute(Attribute.FALL_DAMAGE_MULTIPLIER).setBaseValue(0.0);
                    zombie.getAttribute(Attribute.MOVEMENT_SPEED).setBaseValue(zombie.getAttribute(Attribute.MOVEMENT_SPEED).getBaseValue() * 2); // Increase movement speed
                    zombie.setMetadata("Zombieboss", new FixedMetadataValue(GooDzAttack.getInstance(), true));

                    return true;
                }
                if (args[0].equalsIgnoreCase("skelett")) {

                    Player player = (Player) sender;
                    Skeleton skeleton = (Skeleton) player.getWorld().spawnEntity(player.getLocation(), EntityType.SKELETON);
                    skeleton.setCustomNameVisible(true);
                    skeleton.getAttribute(Attribute.MAX_HEALTH).setBaseValue(2000.0);
                    skeleton.setHealth(2000.0);
                    skeleton.getAttribute(Attribute.BURNING_TIME).setBaseValue(0.0);
                    skeleton.getAttribute(Attribute.ATTACK_DAMAGE).setBaseValue(50);
                    skeleton.getAttribute(Attribute.FALL_DAMAGE_MULTIPLIER).setBaseValue(0.0);
                    skeleton.setCustomName("§a§lTom §c§l" + (int) skeleton.getHealth() + "❤");
                    skeleton.getAttribute(Attribute.SCALE).setBaseValue(1.5);
                    skeleton.setMetadata("Skelett", new FixedMetadataValue(GooDzAttack.getInstance(), true));

                    new BukkitRunnable() {
                        @Override
                        public void run() {
                            // Überprüfen, ob das Skelett noch lebt
                            if (skeleton.isDead() || !skeleton.isValid()) {
                                this.cancel(); // Stoppt den Task, wenn das Skelett nicht mehr existiert
                                return;
                            }

                            // Erstellen eines neuen Pfeils
                            Arrow arrow = skeleton.launchProjectile(Arrow.class);
                            arrow.setDamage(10);
                        }
                    }.runTaskTimer(GooDzAttack.getInstance(), 0, 10); // 20 Ticks = 1 Sekunde (Ändere das Intervall für schnelleres Schießen)
                }

            }
            return false;
        }
        return false;
    }
}

