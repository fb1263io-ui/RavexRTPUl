
package me.ravex.rtp.manager;

import me.ravex.rtp.RavexRTP;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class CooldownManager {

    private final RavexRTP plugin;

    private final Map<UUID, Long> rtpCooldowns = new HashMap<>();
    private final Map<UUID, Long> queueCooldowns = new HashMap<>();

    public CooldownManager(RavexRTP plugin) {
        this.plugin = plugin;
    }

    public boolean hasRtpCooldown(Player player) {
        if (player.hasPermission("skrtp.bypass-cooldown")) {
            return false;
        }

        return getRemaining(rtpCooldowns, player.getUniqueId()) > 0;
    }

    public boolean hasQueueCooldown(Player player) {
        if (player.hasPermission("skrtp.queue.bypass-cooldown")) {
            return false;
        }

        return getRemaining(queueCooldowns, player.getUniqueId()) > 0;
    }

    public long getRtpRemaining(Player player) {
        return getRemaining(rtpCooldowns, player.getUniqueId());
    }

    public long getQueueRemaining(Player player) {
        return getRemaining(queueCooldowns, player.getUniqueId());
    }

    public void setRtpCooldown(Player player) {
        if (player.hasPermission("skrtp.bypass-cooldown")) {
            return;
        }

        int seconds = plugin.getConfig().getInt("rtp.cooldown", 60);
        rtpCooldowns.put(
                player.getUniqueId(),
                System.currentTimeMillis() + seconds * 1000L
        );
    }

    public void setQueueCooldown(Player player) {
        if (player.hasPermission("skrtp.queue.bypass-cooldown")) {
            return;
        }

        int seconds = plugin.getConfig().getInt("queue.cooldown", 60);
        queueCooldowns.put(
                player.getUniqueId(),
                System.currentTimeMillis() + seconds * 1000L
        );
    }

    private long getRemaining(Map<UUID, Long> cooldowns, UUID uuid) {
        Long expiry = cooldowns.get(uuid);

        if (expiry == null) {
            return 0;
        }

        long remaining = (expiry - System.currentTimeMillis() + 999) / 1000;

        if (remaining <= 0) {
            cooldowns.remove(uuid);
            return 0;
        }

        return remaining;
    }

    public void clear(Player player) {
        UUID uuid = player.getUniqueId();
        rtpCooldowns.remove(uuid);
        queueCooldowns.remove(uuid);
    }

    public void clearAll() {
        rtpCooldowns.clear();
        queueCooldowns.clear();
    }
}
