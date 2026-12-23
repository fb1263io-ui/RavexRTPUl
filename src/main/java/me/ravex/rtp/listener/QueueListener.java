
package me.ravex.rtp.listener;

import me.ravex.rtp.manager.QueueManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public final class QueueListener implements Listener {

    private final QueueManager queueManager;

    public QueueListener(QueueManager queueManager) {
        this.queueManager = queueManager;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        queueManager.removePlayer(event.getPlayer().getUniqueId());
    }
}
