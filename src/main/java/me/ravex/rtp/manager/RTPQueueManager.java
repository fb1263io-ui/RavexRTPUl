package me.ravex.rtp.manager;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.*;

public final class RTPQueueManager {

    private final Plugin plugin;
    private final Map<String, LinkedHashSet<UUID>> queues = new HashMap<>();
    private final RTPQueueTask tasks;

    public RTPQueueManager(Plugin plugin, RTPQueueTask tasks) {
        this.plugin = plugin;
        this.tasks = tasks;
    }

    public boolean join(Player player, String world) {
        if (player == null || world == null || world.isBlank()) {
            return false;
        }

        LinkedHashSet<UUID> queue =
                queues.computeIfAbsent(world, key -> new LinkedHashSet<>());

        if (!queue.add(player.getUniqueId())) {
            return false;
        }

        return true;
    }

    public boolean leave(Player player) {
        if (player == null) {
            return false;
        }

        UUID uuid = player.getUniqueId();
        boolean removed = false;

        for (LinkedHashSet<UUID> queue : queues.values()) {
            removed |= queue.remove(uuid);
        }

        tasks.stop(uuid);
        return removed;
    }

    public int getQueueSize(String world) {
        return queues.getOrDefault(world, new LinkedHashSet<>()).size();
    }

    public boolean isQueued(Player player) {
        if (player == null) {
            return false;
        }

        UUID uuid = player.getUniqueId();

        return queues.values().stream()
                .anyMatch(queue -> queue.contains(uuid));
    }

    public void clear() {
        for (LinkedHashSet<UUID> queue : queues.values()) {
            queue.clear();
        }

        queues.clear();
        tasks.stopAll();
    }

    public void shutdown() {
        clear();
    }
}
