package me.ravex.rtp.manager;

import me.ravex.rtp.RavexRTP;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class QueueCountdownManager {

    private final RavexRTP plugin;
    private final Map<UUID, BukkitTask> countdowns = new HashMap<>();

    public QueueCountdownManager(RavexRTP plugin) {
        this.plugin = plugin;
    }

    public void start(Player first, Player second, Runnable onComplete) {
        cancel(first);
        cancel(second);

        int seconds = plugin.getConfig().getInt("queue.countdown", 3);

        UUID firstId = first.getUniqueId();
        UUID secondId = second.getUniqueId();

        final int[] remaining = {seconds};

        BukkitTask task = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            Player playerOne = Bukkit.getPlayer(firstId);
            Player playerTwo = Bukkit.getPlayer(secondId);

            if (playerOne == null || playerTwo == null
                    || !playerOne.isOnline() || !playerTwo.isOnline()) {
                cancel(firstId);
                cancel(secondId);
                return;
            }

            if (remaining[0] <= 0) {
                cancel(firstId);
                cancel(secondId);
                onComplete.run();
                return;
            }

            playerOne.sendMessage("§bRavexRTP §7» §eDuel starts in " + remaining[0] + "...");
            playerTwo.sendMessage("§bRavexRTP §7» §eDuel starts in " + remaining[0] + "...");

            remaining[0]--;
        }, 0L, 20L);

        countdowns.put(firstId, task);
        countdowns.put(secondId, task);
    }

    public void cancel(Player player) {
        cancel(player.getUniqueId());
    }

    public void cancel(UUID uuid) {
        BukkitTask task = countdowns.remove(uuid);

        if (task != null) {
            task.cancel();
        }
    }

    public void cancelAll() {
        countdowns.values().stream().distinct().forEach(BukkitTask::cancel);
        countdowns.clear();
    }

    public boolean isCounting(UUID uuid) {
        return countdowns.containsKey(uuid);
    }
}
