package listener;

import org.bukkit.entity.Minecart;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.vehicle.VehicleUpdateEvent;
import org.bukkit.util.Vector;

public class MinecartListener implements Listener {

    @EventHandler
    public void onVehicleUpdate(VehicleUpdateEvent event) {
        if (event.getVehicle() instanceof Minecart) {
            if("U-Bahn".equals(event.getVehicle().getCustomName())) {
                Minecart minecart = (Minecart) event.getVehicle();
                Vector velocity = minecart.getVelocity();

                // Geschwindigkeit erhöhen
                double speedMultiplier = 2.0;
                Vector boosted = velocity.clone().multiply(speedMultiplier);
                minecart.setVelocity(boosted);

            }

        }
    }
}
