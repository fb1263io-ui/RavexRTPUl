
package me.ravex.rtp.listener;

import me.ravex.rtp.RavexRTP;
import me.ravex.rtp.manager.CooldownManager;
import me.ravex.rtp.manager.QueueManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public final class RTPListener implements Listener {

    private final QueueManager queueManager;
    private final CooldownManager cooldownManager;

    public RTPListener(
            RavexRTP plugin,
            QueueManager queueManager,
            CooldownManager cooldownManager
    ) {
        this.queueManager = queueManager;
        this.cooldownManager = cooldownManager;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        queueManager.removePlayer(event.getPlayer().getUniqueId());
        cooldownManager.clear(event.getPlayer());
    }
}
