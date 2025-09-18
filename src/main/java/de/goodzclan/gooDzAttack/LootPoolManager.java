package de.goodzclan.gooDzAttack;
import org.bukkit.inventory.ItemStack;

import java.util.*;

public class LootPoolManager {

    // Eine Map, die die LootPools nach Namen speichert
    private final Map<String, LootPool> lootPools = new HashMap<>();

    // Fügt einen neuen LootPool hinzu
    public void createLootPool(String name) {
        lootPools.put(name, new LootPool());
    }

    // Fügt ein Item mit einer Wahrscheinlichkeit zu einem LootPool hinzu
    public void addItemToPool(String poolName, ItemStack item, double probability) {
        LootPool pool = lootPools.get(poolName);
        if (pool == null) {
            throw new IllegalArgumentException("LootPool with name '" + poolName + "' does not exist.");
        }
        pool.addItem(item, probability);
    }

    // Gibt ein zufälliges Item aus einem LootPool basierend auf den Wahrscheinlichkeiten zurück
    public ItemStack getItem(String poolName) {
        LootPool pool = lootPools.get(poolName);
        if (pool == null) {
            throw new IllegalArgumentException("LootPool with name '" + poolName + "' does not exist.");
        }
        return pool.getItem();
    }

    // Innere Klasse für einen LootPool
    private static class LootPool {
        private final List<LootEntry> entries = new ArrayList<>();
        private double totalProbability = 0;

        // Fügt ein Item und seine Wahrscheinlichkeit zum Pool hinzu
        public void addItem(ItemStack item, double probability) {
            if (probability <= 0) {
                throw new IllegalArgumentException("Probability must be greater than zero.");
            }
            entries.add(new LootEntry(item, probability));
            totalProbability += probability;
        }

        // Gibt ein zufälliges Item basierend auf den Wahrscheinlichkeiten zurück
        public ItemStack getItem() {
            if (entries.isEmpty()) {
                throw new IllegalStateException("LootPool is empty.");
            }

            double random = Math.random() * totalProbability;
            double cumulativeProbability = 0;

            for (LootEntry entry : entries) {
                cumulativeProbability += entry.probability;
                if (random <= cumulativeProbability) {
                    return entry.item.clone(); // Klonen, um zu vermeiden, dass Referenzen geteilt werden
                }
            }

            // Falls nichts gefunden wurde (sollte theoretisch nicht passieren)
            throw new IllegalStateException("Failed to retrieve item from LootPool.");
        }
    }

    // Innere Klasse für einen Eintrag im LootPool
    private static class LootEntry {
        private final ItemStack item;
        private final double probability;

        public LootEntry(ItemStack item, double probability) {
            this.item = item;
            this.probability = probability;
        }
    }
}
