
package me.ravex.rtp.manager;

import me.ravex.rtp.RavexRTP;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class WarmupManager {

    private final RavexRTP plugin;
    private final RTPManager rtpManager;
    private final Map<UUID, BukkitTask> tasks = new HashMap<>();

    public WarmupManager(RavexRTP plugin, RTPManager rtpManager) {
        this.plugin = plugin;
        this.rtpManager = rtpManager;
    }

    public void start(Player player, String worldKey) {
        cancel(player);

        if (player.hasPermission("skrtp.bypass-warmup")) {
            teleport(player, worldKey);
            return;
        }

        int seconds = plugin.getConfig().getInt("rtp.warmup", 5);

        Location startLocation = player.getLocation().clone();

        player.sendMessage("§bRavexRTP §7» §fTeleporting in " + seconds + " seconds. Don't move!");

        BukkitTask task = Bukkit.getScheduler().runTaskLater(plugin, () -> {
            tasks.remove(player.getUniqueId());

            if (!player.isOnline()) {
                return;
            }

            teleport(player, worldKey);
        }, seconds * 20L);

        tasks.put(player.getUniqueId(), task);
        startLocation.getWorld();
    }

    public void cancel(Player player) {
        BukkitTask task = tasks.remove(player.getUniqueId());

        if (task != null) {
            task.cancel();
            player.sendMessage("§cRTP cancelled.");
        }
    }

    private void teleport(Player player, String worldKey) {
        if (!rtpManager.teleport(player, worldKey)) {
            player.sendMessage("§cCould not find a safe location.");
            return;
        }

        player.sendMessage("§aRandom teleport started!");
    }

    public boolean isWarmingUp(Player player) {
        return tasks.containsKey(player.getUniqueId());
    }

    public void cancelAll() {
        tasks.values().forEach(BukkitTask::cancel);
        tasks.clear();
    }
}
