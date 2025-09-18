package listener;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;

import java.util.HashMap;
import java.util.Map;

public class AnvilUse implements Listener {

    @EventHandler
    public void onPrepareAnvil(final PrepareAnvilEvent event) {
        final AnvilInventory anvilInventory = event.getInventory();
        final ItemStack firstItem = anvilInventory.getItem(0);
        final ItemStack secondItem = anvilInventory.getItem(1);

        if (firstItem == null || secondItem == null) return;

        ItemStack resultItem;
        Map<Enchantment, Integer> combinedEnchants = new HashMap<>();

        // Fall 1: Item + Buch
        if (secondItem.getType() == Material.ENCHANTED_BOOK) {
            resultItem = firstItem.clone();
            EnchantmentStorageMeta bookMeta = (EnchantmentStorageMeta) secondItem.getItemMeta();

            if (bookMeta != null) {
                combinedEnchants.putAll(firstItem.getEnchantments());
                for (Map.Entry<Enchantment, Integer> entry : bookMeta.getStoredEnchants().entrySet()) {
                    Enchantment enchantment = entry.getKey();
                    int bookLevel = entry.getValue();
                    int currentLevel = combinedEnchants.getOrDefault(enchantment, 0);

                    // Kombiniere nach Vanilla-Logik (ohne Max-Level-Beschränkung)
                    combinedEnchants.put(enchantment, combineLevels(currentLevel, bookLevel, true, enchantment));
                }

                resultItem.setItemMeta(firstItem.getItemMeta());
                combinedEnchants.forEach((enchantment, level) -> {
                    resultItem.addUnsafeEnchantment(enchantment, level);
                });
            }
        }
        // Fall 2: Buch + Buch (neue Logik)
        else if (firstItem.getType() == Material.ENCHANTED_BOOK && secondItem.getType() == Material.ENCHANTED_BOOK) {
            // Erstelle ein neues Ergebnisbuch
            resultItem = new ItemStack(Material.ENCHANTED_BOOK);
            EnchantmentStorageMeta resultMeta = (EnchantmentStorageMeta) resultItem.getItemMeta();

            // Hole die Meta-Daten der beiden Bücher
            EnchantmentStorageMeta firstMeta = (EnchantmentStorageMeta) firstItem.getItemMeta();
            EnchantmentStorageMeta secondMeta = (EnchantmentStorageMeta) secondItem.getItemMeta();

            if (firstMeta != null && secondMeta != null && resultMeta != null) {
                // Kombiniere die Verzauberungen in einer Map

                // Verzauberungen aus dem ersten Buch hinzufügen
                firstMeta.getStoredEnchants().forEach((enchantment, level) -> {
                    combinedEnchants.put(enchantment, level);
                });

                // Verzauberungen aus dem zweiten Buch kombinieren
                secondMeta.getStoredEnchants().forEach((enchantment, level) -> {
                    int currentLevel = combinedEnchants.getOrDefault(enchantment, 0);
                    int combinedLevel = combineLevels(currentLevel, level, true, enchantment);
                    combinedEnchants.put(enchantment, combinedLevel);
                });

                // Kombinierte Verzauberungen in das Ergebnis-Buch schreiben
                combinedEnchants.forEach((enchantment, level) -> {
                    resultMeta.addStoredEnchant(enchantment, level, true);
                });

                // Setze die Meta-Daten ins Ergebnisbuch
                resultItem.setItemMeta(resultMeta);
            }
        }




        // Fall 3: Item + Item
        else {
            resultItem = firstItem.clone();
            Map<Enchantment, Integer> secondEnchants = secondItem.getEnchantments();
            combinedEnchants.putAll(firstItem.getEnchantments());

            for (Map.Entry<Enchantment, Integer> entry : secondEnchants.entrySet()) {
                Enchantment enchantment = entry.getKey();
                int secondLevel = entry.getValue();
                int currentLevel = combinedEnchants.getOrDefault(enchantment, 0);

                // Erlaube über Max-Level hinaus zu kombinieren
                combinedEnchants.put(enchantment, combineLevels(currentLevel, secondLevel, true, enchantment));
            }

            combinedEnchants.forEach((enchantment, level) -> resultItem.addUnsafeEnchantment(enchantment, level));
        }

        event.setResult(resultItem);
    }

    /**
     * Kombiniert zwei Verzauberungslevel nach Vanilla-Logik.
     *
     * @param currentLevel Das aktuelle Level der Verzauberung
     * @param newLevel     Das neue Level der Verzauberung
     * @param allowOverMax True, wenn über Max-Level erlaubt ist
     * @return Das kombinierte Level
     */
    private int combineLevels(int currentLevel, int newLevel, boolean allowOverMax, Enchantment enchantment) {
        int combinedLevel;

        if (currentLevel == newLevel && currentLevel > 0) {
            // Gleiches Level kombiniert sich zu +1
            combinedLevel = currentLevel + 1;
        } else {
            // Wähle das höhere Level
            combinedLevel = Math.max(currentLevel, newLevel);
        }

        // Erlaube über Max-Level hinaus, wenn erlaubt
        return allowOverMax ? combinedLevel : Math.min(combinedLevel, enchantment.getMaxLevel());
    }
}
