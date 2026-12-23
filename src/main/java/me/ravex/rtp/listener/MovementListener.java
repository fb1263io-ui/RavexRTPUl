
package me.ravex.rtp.listener;

import me.ravex.rtp.manager.WarmupManager;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public final class MovementListener implements Listener {

    private final WarmupManager warmupManager;

    public MovementListener(WarmupManager warmupManager) {
        this.warmupManager = warmupManager;
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        if (!warmupManager.isWarmingUp(event.getPlayer())) {
            return;
        }

        Location from = event.getFrom();
        Location to = event.getTo();

        if (to == null) {
            return;
        }

        if (from.getBlockX() != to.getBlockX()
                || from.getBlockY() != to.getBlockY()
                || from.getBlockZ() != to.getBlockZ()) {
            warmupManager.cancel(event.getPlayer());
        }
    }
}
