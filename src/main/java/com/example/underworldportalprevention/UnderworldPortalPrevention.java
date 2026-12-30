package com.example.underworldportalprevention;

import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.PortalCreateEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class UnderworldPortalPrevention
        extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager()
                .registerEvents(this, this);
        getLogger().info("Underworld Portal Prevention enabled!");
    }

    @EventHandler
    public void onPortalCreate(PortalCreateEvent event) {

        if (event.getWorld().getEnvironment()
                != World.Environment.NETHER) return;

        if (event.getReason()
                != PortalCreateEvent.CreateReason.NETHER_PAIR) return;

        boolean belowZero = event.getBlocks().stream()
                .anyMatch(block ->
                        block.getY() < 0 &&
                        block.getType() == Material.NETHER_PORTAL);

        if (belowZero) {
            event.setCancelled(true);
        }
    }
}
