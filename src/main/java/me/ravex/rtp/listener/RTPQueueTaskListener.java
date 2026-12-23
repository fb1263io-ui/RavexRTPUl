package me.ravex.rtp.listener;

import me.ravex.rtp.manager.RTPQueueTask;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public final class RTPQueueTaskListener implements Listener {

    private final RTPQueueTask queueTask;

    public RTPQueueTaskListener(RTPQueueTask queueTask) {
        this.queueTask = queueTask;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        queueTask.stop(event.getPlayer().getUniqueId());
    }
}
