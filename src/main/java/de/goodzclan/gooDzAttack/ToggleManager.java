package de.goodzclan.gooDzAttack;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ToggleManager {

    private final Map<String, Boolean> eventStates;

    public ToggleManager() {
        this.eventStates = new ConcurrentHashMap<>();
        initializeDefaults();
    }

    private void initializeDefaults() {
        eventStates.put("pvp", true);
        eventStates.put("mob-spawning", true);
        eventStates.put("block-breaking", true);
        eventStates.put("block-placing", true);
    }

    public boolean isEventEnabled(String event) {
        return eventStates.getOrDefault(event, false);
    }

    public void setEventState(String event, boolean state) {
        eventStates.put(event, state);
    }

    public List<String> getAvailableEvents() {
        return eventStates.keySet().stream().toList();
    }
}