package de.goodzclan.gooDzAttack;

import listener.SnowEventListener;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;

public class EventManager {

    private boolean eventEnabled = false;
    private final SnowEventListener listener = new SnowEventListener();

    public void enableEvents() {
        if (!eventEnabled) {
            Bukkit.getPluginManager().registerEvents(listener, GooDzAttack.getInstance());
            eventEnabled = true;
        }
    }

    public void disableEvents() {
        if (eventEnabled) {
            listener.unregister();
            eventEnabled = false;
        }
    }

    public boolean isEventEnabled() {
        return eventEnabled;
    }
}

