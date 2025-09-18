package listener;

import de.goodzclan.gooDzAttack.DropChances;
import de.goodzclan.gooDzAttack.GooDzAttack;
import org.bukkit.*;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;


import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

public class SummonListener implements Listener {

    private final Map<UUID, Double> damageMap = new HashMap<>();
    private final Random random = new Random();

    // Speichert alle laufenden JumpTasks für Zombiebosse
    private final Map<UUID, BukkitRunnable> jumpTasks = new HashMap<>();
    private final Map<UUID, BukkitRunnable> spinTasks = new HashMap<>();

    @EventHandler(priority = EventPriority.MONITOR)
    public void onEntityDamage(EntityDamageByEntityEvent event) {
        if (event.getEntity() instanceof Zombie zombie && zombie.hasMetadata("Zombieboss") &&
                event.getDamager() instanceof Player) {
            Player player = (Player) event.getDamager();
            damageMap.put(player.getUniqueId(), damageMap.getOrDefault(player.getUniqueId(), 0.0) + event.getFinalDamage());
        }
        if  (event.getEntity() instanceof Skeleton skeleton && skeleton.hasMetadata("Skelett") &&
                event.getDamager() instanceof Player) {
            Player player = (Player) event.getDamager();
            damageMap.put(player.getUniqueId(), damageMap.getOrDefault(player.getUniqueId(), 0.0) + event.getFinalDamage());
        }
    }

    @EventHandler
    public void onZombieDamage(EntityDamageEvent event) {
        // Überprüfe, ob die getroffene Entität ein Zombie ist
        if (event.getEntity() instanceof Zombie) {
            Zombie zombie = (Zombie) event.getEntity();

            // Überprüfe, ob der Zombie einen benutzerdefinierten Namen hat (unser Zombie-Boss)
            if (zombie.getCustomName() != null && zombie.getCustomName().startsWith("§a§lZombieboss §c§l")) {
                // Aktualisiere den Namen mit der neuen Gesundheit
                Bukkit.getScheduler().runTask(GooDzAttack.getInstance(), () -> {
                    zombie.setCustomName("§a§lZombieboss §c§l" + (int) zombie.getHealth() + "❤");
                });

                // Starte die Spring- und Schadenswellen-Logik, wenn der Zombieboss weniger als die Hälfte der Gesundheit hat
                if (zombie.getHealth() <= zombie.getMaxHealth() / 2) {
                    if (!jumpTasks.containsKey(zombie.getUniqueId())) {
                        startJumpTask(zombie);
                    }
                } else {
                    // Stoppe die Spring- und Schadenswellen-Logik, wenn der Zombieboss mehr als die Hälfte der Gesundheit hat
                    cancelJumpTask(zombie);
                }
            }
        }
        if (event.getEntity() instanceof Skeleton) {
            Skeleton skeleton = (Skeleton) event.getEntity();
            if (skeleton.hasMetadata("Skelett")) {
                if (!spinTasks.containsKey(skeleton.getUniqueId())) {
                    startSpinTask(skeleton);
                }
                // Überprüfe, ob der Zombie einen benutzerdefinierten Namen hat (unser Zombie-Boss)
                if (skeleton.getCustomName() != null && skeleton.getCustomName().startsWith("§a§lTom §c§l")) {
                    // Aktualisiere den Namen mit der neuen Gesundheit
                    Bukkit.getScheduler().runTask(GooDzAttack.getInstance(), () -> {
                        skeleton.setCustomName("§a§lTom §c§l" + (int) skeleton.getHealth() + "❤");
                    });
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onEntityDeath(EntityDeathEvent event) {
        if (event.getEntity() instanceof Zombie zombie && zombie.hasMetadata("Zombieboss")) {
            Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §aDer Zombieboss wurde getötet von §c" + event.getEntity().getKiller().getName());

            // Stoppe alle laufenden JumpTasks, wenn der Zombieboss stirbt
            cancelJumpTask(zombie);

            // Belohne Spieler, die Schaden verursacht haben
            for (Player player : event.getEntity().getWorld().getPlayers()) {

                if(damageMap.containsKey(player.getUniqueId())) {
                    player.giveExp(255);

                }
                if (damageMap.containsKey(player.getUniqueId()) && Math.random() <= 0.3) {
                    player.getInventory().addItem(new ItemStack(Material.DIAMOND_BLOCK));
                    player.sendMessage("§f[§6GooDzAttack§f] §aDu hast eine Diamantblock erhalten!");
                }
                if (damageMap.containsKey(player.getUniqueId()) && Math.random() <= 0.01) {
                    ItemStack enchantedBook = new ItemStack(Material.ENCHANTED_BOOK);
                    EnchantmentStorageMeta meta = (EnchantmentStorageMeta) enchantedBook.getItemMeta();
                    meta.addStoredEnchant(Enchantment.SHARPNESS, 6, true);
                    enchantedBook.setItemMeta(meta);
                    player.getInventory().addItem(enchantedBook);
                    Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §a" + player.getName() + " hat ein Verzaubertes Buch erhalten");
                }
                if (damageMap.containsKey(player.getUniqueId()) && Math.random() <= 0.01) {
                    ItemStack enchantedBook = new ItemStack(Material.ENCHANTED_BOOK);
                    EnchantmentStorageMeta meta = (EnchantmentStorageMeta) enchantedBook.getItemMeta();
                    meta.addStoredEnchant(Enchantment.PROTECTION, 5, true);
                    enchantedBook.setItemMeta(meta);
                    player.getInventory().addItem(enchantedBook);
                    Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §a" + player.getName() + " hat ein Verzaubertes Buch erhalten");
                }
                if (damageMap.containsKey(player.getUniqueId()) && Math.random() <= 0.01) {
                    ItemStack enchantedBook = new ItemStack(Material.ENCHANTED_BOOK);
                    EnchantmentStorageMeta meta = (EnchantmentStorageMeta) enchantedBook.getItemMeta();
                    meta.addStoredEnchant(Enchantment.LOOTING, 5, true);
                    enchantedBook.setItemMeta(meta);
                    player.getInventory().addItem(enchantedBook);
                    Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §a" + player.getName() + " hat ein Verzaubertes Buch erhalten");
                }
                if (damageMap.containsKey(player.getUniqueId()) && Math.random() <= 0.01) {
                    ItemStack enchantedBook = new ItemStack(Material.ENCHANTED_BOOK);
                    EnchantmentStorageMeta meta = (EnchantmentStorageMeta) enchantedBook.getItemMeta();
                    meta.addStoredEnchant(Enchantment.FORTUNE, 5, true);
                    enchantedBook.setItemMeta(meta);
                    player.getInventory().addItem(enchantedBook);
                    Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §a" + player.getName() + " hat ein Verzaubertes Buch erhalten");
                }


            }
            damageMap.clear(); // Leeren der Schadensdaten nach dem Tod des Bosses
        }
        if (event.getEntityType() == EntityType.EVOKER) {
            // Entferne Totems aus der Dropliste
            event.getDrops().removeIf(item -> item.getType() == Material.TOTEM_OF_UNDYING);

            // 50% Chance, ein Totem hinzuzufügen
            if (random.nextDouble() < DropChances.totem) {
                event.getDrops().add(new ItemStack(Material.TOTEM_OF_UNDYING, 1));
            }
        }
        if (event.getEntity() instanceof Skeleton skeleton && skeleton.hasMetadata("Skelett")) {
            Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §aTom wurde getötet von §c" + event.getEntity().getKiller().getName());

                cancelSpinTask(skeleton);
            // Belohne Spieler, die Schaden verursacht haben
            for (Player player : event.getEntity().getWorld().getPlayers()) {

                if (damageMap.containsKey(player.getUniqueId())) {
                    player.giveExp(400);

                }
                if (damageMap.containsKey(player.getUniqueId()) && Math.random() <= 0.3) {
                    player.getInventory().addItem(new ItemStack(Material.DIAMOND_BLOCK));
                    player.sendMessage("§f[§6GooDzAttack§f] §aDu hast eine Diamantblock erhalten!");
                }
                if (damageMap.containsKey(player.getUniqueId()) && Math.random() <= 0.01) {
                    ItemStack enchantedBook = new ItemStack(Material.ENCHANTED_BOOK);
                    EnchantmentStorageMeta meta = (EnchantmentStorageMeta) enchantedBook.getItemMeta();
                    meta.addStoredEnchant(Enchantment.SHARPNESS, 6, true);
                    enchantedBook.setItemMeta(meta);
                    player.getInventory().addItem(enchantedBook);
                    Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §a" + player.getName() + " hat ein Verzaubertes Buch erhalten");
                }
                if (damageMap.containsKey(player.getUniqueId()) && Math.random() <= 0.01) {
                    ItemStack enchantedBook = new ItemStack(Material.ENCHANTED_BOOK);
                    EnchantmentStorageMeta meta = (EnchantmentStorageMeta) enchantedBook.getItemMeta();
                    meta.addStoredEnchant(Enchantment.PROTECTION, 5, true);
                    enchantedBook.setItemMeta(meta);
                    player.getInventory().addItem(enchantedBook);
                    Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §a" + player.getName() + " hat ein Verzaubertes Buch erhalten");
                }
                if (damageMap.containsKey(player.getUniqueId()) && Math.random() <= 0.01) {
                    ItemStack enchantedBook = new ItemStack(Material.ENCHANTED_BOOK);
                    EnchantmentStorageMeta meta = (EnchantmentStorageMeta) enchantedBook.getItemMeta();
                    meta.addStoredEnchant(Enchantment.LOOTING, 5, true);
                    enchantedBook.setItemMeta(meta);
                    player.getInventory().addItem(enchantedBook);
                    Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §a" + player.getName() + " hat ein Verzaubertes Buch erhalten");
                }
                if (damageMap.containsKey(player.getUniqueId()) && Math.random() <= 0.01) {
                    ItemStack enchantedBook = new ItemStack(Material.ENCHANTED_BOOK);
                    EnchantmentStorageMeta meta = (EnchantmentStorageMeta) enchantedBook.getItemMeta();
                    meta.addStoredEnchant(Enchantment.FORTUNE, 5, true);
                    enchantedBook.setItemMeta(meta);
                    player.getInventory().addItem(enchantedBook);
                    Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §a" + player.getName() + " hat ein Verzaubertes Buch erhalten");
                }
                if (damageMap.containsKey(player.getUniqueId()) && Math.random() <= 0.01) {
                    ItemStack enchantedBook = new ItemStack(Material.ENCHANTED_BOOK);
                    EnchantmentStorageMeta meta = (EnchantmentStorageMeta) enchantedBook.getItemMeta();
                    meta.addStoredEnchant(Enchantment.UNBREAKING, 5, true);
                    enchantedBook.setItemMeta(meta);
                    player.getInventory().addItem(enchantedBook);
                    Bukkit.broadcastMessage("§f[§6GooDzAttack§f] §a" + player.getName() + " hat ein Verzaubertes Buch erhalten");
                }


            }
            damageMap.clear();
        }
    }

    // Methode, die den Zombieboss alle 10 Sekunden springen lässt und eine Schadenswelle erzeugt
    private void startJumpTask(Zombie zombie) {
        BukkitRunnable task = new BukkitRunnable() {
            @Override
            public void run() {
                // Der Zombieboss springt
                Vector jumpVelocity = new Vector(0, 2, 0); // Springt nach oben
                zombie.setVelocity(jumpVelocity);

                // Partikel anzeigen, wenn der Zombieboss landet
                Bukkit.getScheduler().runTask(GooDzAttack.getInstance(), () -> {
                    // Partikel über den gesamten Bereich der Schadenswelle
                    zombie.getWorld().spawnParticle(Particle.SOUL_FIRE_FLAME, zombie.getLocation(), 1000, 10, 1, 10);

                    // Spieler im Umkreis von 10 Blöcken Schaden zufügen
                    for (Player player : zombie.getWorld().getPlayers()) {
                        if (player.getLocation().distance(zombie.getLocation()) <= 10) {
                            player.damage(15);  // 10 Schaden
                            player.sendMessage("§f[§6GooDzAttack§f] §cDu wurdest von der Schadenswelle des Zombiebosses getroffen! Du hast 15 Schaden erhalten.");
                        }
                    }
                });
            }
        };
        task.runTaskTimer(GooDzAttack.getInstance(), 0, 200); // Alle 10 Sekunden (200 Ticks)
        jumpTasks.put(zombie.getUniqueId(), task);
    }

    // Methode zum Stoppen des Springtasks, wenn der Zombieboss mehr als die Hälfte seiner Gesundheit hat
    private void cancelJumpTask(Zombie zombie) {
        BukkitRunnable task = jumpTasks.remove(zombie.getUniqueId());
        if (task != null) {
            task.cancel();
        }
    }

    private void startSpinTask(Skeleton skeleton) {
        BukkitRunnable task = new BukkitRunnable() {
            private int ticks = 0;

            @Override
            public void run() {
                if (ticks < 100) { // 5 Sekunden (100 Ticks)
                    // Drehung des Skeletts
                    skeleton.setRotation(skeleton.getLocation().getYaw() + 36, skeleton.getLocation().getPitch());

                    // Erzeuge Partikel in Kegelform (Tornado-Effekt)
                    createTornadoParticles(skeleton);

                    // Spieler im Umkreis von 5 Blöcken nach hinten stoßen und Schaden zufügen
                    for (Player player : skeleton.getWorld().getPlayers()) {
                        if (player.getLocation().distance(skeleton.getLocation()) <= 5) {
                            Vector knockback = player.getLocation().toVector().subtract(skeleton.getLocation().toVector()).normalize().multiply(1.5);
                            knockback.setY(0.2); // Leichter vertikaler Stoß
                            player.setVelocity(knockback);
                            dealFakeDamage(player, 4); // 14 Schaden
                            player.sendMessage("§cDu wurdest vom Tornado des Skeletts getroffen und erleidest 4 Schaden!");
                        }
                    }
                    ticks++;
                } else {
                    this.cancel(); // Beendet den Spin nach 5 Sekunden
                    scheduleNextSpin(skeleton); // Plant den nächsten Tornado in 15 Sekunden
                }
            }
        };

        // Speichere die laufende SpinTask, um sie bei Bedarf abbrechen zu können
        spinTasks.put(skeleton.getUniqueId(), task);
        task.runTaskTimer(GooDzAttack.getInstance(), 0, 1); // Führt die Aufgabe alle 1 Ticks aus (schnelle Rotation)
    }

    // Methode zum Erstellen eines Tornado-Effekts in Kegelform
    private void createTornadoParticles(Skeleton skeleton) {
        Location location = skeleton.getLocation();
        World world = skeleton.getWorld();
        Random random = new Random();

        // Kegelform erzeugen (Öffnung nach oben, langsam breiter werdend)
        for (double y = 0; y <= 3; y += 0.1) { // Höhe des Tornados (3 Blöcke)
            double radius = Math.pow(y, 0.7); // Radius wächst langsamer mit der Höhe (Kontrolle durch Exponenten)
            int points = 30; // Anzahl der Partikel pro Ebene
            for (int i = 0; i < points; i++) {
                double angle = 2 * Math.PI * i / points + (random.nextDouble() * 0.2); // Versetzte Winkel
                double x = Math.cos(angle) * radius;
                double z = Math.sin(angle) * radius;
                Location particleLocation = location.clone().add(x, y, z);

                // Verschiedene Partikelarten
                Particle particleType = switch (random.nextInt(3)) {
                    case 0 -> Particle.SOUL;
                    case 1 -> Particle.SCRAPE;
                    default -> Particle.END_ROD;
                };

                // Dynamische Partikelplatzierung
                double offsetX = random.nextGaussian() * 0.1;
                double offsetY = random.nextGaussian() * 0.1;
                double offsetZ = random.nextGaussian() * 0.1;

                world.spawnParticle(particleType, particleLocation, 1, offsetX, offsetY, offsetZ, 0);
            }
        }
    }



    // Plant den nächsten SpinTask in 15 Sekunden
    private void scheduleNextSpin(Skeleton skeleton) {
        Bukkit.getScheduler().runTaskLater(GooDzAttack.getInstance(), () -> {
            if (!skeleton.isDead()) { // Überprüfen, ob das Skelett noch lebt
                startSpinTask(skeleton);
            }
        }, 300); // 300 Ticks = 15 Sekunden
    }

    private void cancelSpinTask(Skeleton skeleton) {
        BukkitRunnable task = spinTasks.remove(skeleton.getUniqueId());
        if (task != null) {
            task.cancel();
        }
    }

    @EventHandler
    public void onSkeletonShoot(EntityShootBowEvent event) {
        // Überprüfen, ob das Entity ein Skelett ist
        if (event.getEntity() instanceof Skeleton skeleton) {
            // Überprüfen, ob das Skelett das markierte Skelett ist
            if (skeleton.hasMetadata("Skelett")) {
                // Den geschossenen Pfeil erhalten
                if (event.getProjectile() instanceof Arrow arrow) {
                    // Schaden setzen (z. B. 20)

                    arrow.setDamage(30.0);

                    // Optional: Feuer-Effekt hinzufügen
                    arrow.setFireTicks(100); // Pfeil brennt für 5 Sekunden
                    arrow.addCustomEffect(new PotionEffect(PotionEffectType.WITHER, 100, 1), true);
                }
            }
        }
    }
    public void dealFakeDamage(Player player, double damage) {
        // Aktuelle Gesundheit verringern
        double newHealth = Math.max(0, player.getHealth() - damage);
        player.setHealth(newHealth);

        // Optional: visuelles Feedback
        player.playEffect(EntityEffect.HURT);
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_PLAYER_HURT, 1.0f, 1.0f);
    }

}
