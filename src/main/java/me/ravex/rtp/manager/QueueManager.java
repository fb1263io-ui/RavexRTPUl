
package me.ravex.rtp.manager;

import me.ravex.rtp.RavexRTP;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.*;

public final class QueueManager {

    private final RavexRTP plugin;
    private final Map<String, LinkedHashSet<UUID>> queues = new HashMap<>();

    public QueueManager(RavexRTP plugin) {
        this.plugin = plugin;

        queues.put("overworld", new LinkedHashSet<>());
        queues.put("nether", new LinkedHashSet<>());
        queues.put("end", new LinkedHashSet<>());
    }

    public boolean joinQueue(Player player, String worldKey) {
        LinkedHashSet<UUID> queue = queues.get(worldKey.toLowerCase());

        if (queue == null || isInQueue(player)) {
            return false;
        }

        queue.add(player.getUniqueId());

        player.sendMessage("§bRavexRTP §7» §aYou joined the "
                + worldKey + " Duel Queue.");

        matchPlayers(worldKey);
        return true;
    }

    public boolean leaveQueue(Player player) {
        UUID uuid = player.getUniqueId();

        for (LinkedHashSet<UUID> queue : queues.values()) {
            if (queue.remove(uuid)) {
                player.sendMessage("§bRavexRTP §7» §cYou left the Duel Queue.");
                return true;
            }
        }

        player.sendMessage("§cYou are not in a queue.");
        return false;
    }

    public boolean isInQueue(Player player) {
        UUID uuid = player.getUniqueId();

        return queues.values().stream()
                .anyMatch(queue -> queue.contains(uuid));
    }

    public int getQueueSize(String worldKey) {
        LinkedHashSet<UUID> queue = queues.get(worldKey.toLowerCase());
        return queue == null ? 0 : queue.size();
    }

    private void matchPlayers(String worldKey) {
        LinkedHashSet<UUID> queue = queues.get(worldKey.toLowerCase());

        if (queue == null || queue.size() < 2) {
            return;
        }

        Iterator<UUID> iterator = queue.iterator();

        UUID firstId = iterator.next();
        UUID secondId = iterator.next();

        queue.remove(firstId);
        queue.remove(secondId);

        Player first = Bukkit.getPlayer(firstId);
        Player second = Bukkit.getPlayer(secondId);

        if (first == null || second == null) {
            if (first != null) {
                queue.add(firstId);
            }
            if (second != null) {
                queue.add(secondId);
            }
            return;
        }

        first.sendMessage("§bRavexRTP §7» §aOpponent found!");
        second.sendMessage("§bRavexRTP §7» §aOpponent found!");

        int countdown = plugin.getConfig().getInt("queue.countdown", 3);

        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            first.sendMessage("§bRavexRTP §7» §eDuel is ready!");
            second.sendMessage("§bRavexRTP §7» §eDuel is ready!");
        }, countdown * 20L);
    }

    public void removePlayer(UUID uuid) {
        for (LinkedHashSet<UUID> queue : queues.values()) {
            queue.remove(uuid);
        }
    }

    public void clearAll() {
        queues.values().forEach(Set::clear);
    }
}
