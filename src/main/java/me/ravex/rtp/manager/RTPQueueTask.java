package me.ravex.rtp.manager;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;

public final class RTPQueueTask {

    private final Plugin plugin;
    private final Map<UUID, BukkitTask> tasks = new HashMap<>();

    public RTPQueueTask(Plugin plugin) {
        this.plugin = plugin;
    }

    public void start(
            UUID playerId,
            long delayTicks,
            long periodTicks,
            Consumer<UUID> action
    ) {
        if (playerId == null || action == null) {
            throw new IllegalArgumentException(
                    "Player UUID and action cannot be null."
            );
        }

        if (delayTicks < 0 || periodTicks < 1) {
            throw new IllegalArgumentException(
                    "Invalid task timing."
            );
        }

        stop(playerId);

        BukkitTask task = Bukkit.getScheduler().runTaskTimer(
                plugin,
                () -> {
                    if (!Bukkit.getPlayer(playerId).isOnline()) {
                        stop(playerId);
                        return;
                    }

                    action.accept(playerId);
                },
                delayTicks,
                periodTicks
        );

        tasks.put(playerId, task);
    }

    public void stop(UUID playerId) {
        BukkitTask task = tasks.remove(playerId);

        if (task != null) {
            task.cancel();
        }
    }

    public boolean isRunning(UUID playerId) {
        BukkitTask task = tasks.get(playerId);

        return task != null && !task.isCancelled();
    }

    public void stopAll() {
        for (BukkitTask task : tasks.values()) {
            task.cancel();
        }

        tasks.clear();
    }

    public int getRunningTasks() {
        return tasks.size();
    }
}
