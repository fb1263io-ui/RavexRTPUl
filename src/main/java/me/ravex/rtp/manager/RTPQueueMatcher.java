package me.ravex.rtp.manager;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.LinkedHashSet;
import java.util.UUID;
import java.util.function.BiConsumer;

public final class RTPQueueMatcher {

    private final RTPQueueManager queueManager;
    private final BiConsumer<Player, Player> matchHandler;

    public RTPQueueMatcher(
            RTPQueueManager queueManager,
            BiConsumer<Player, Player> matchHandler
    ) {
        this.queueManager = queueManager;
        this.matchHandler = matchHandler;
    }

    public boolean matchNext(String worldName) {
        if (worldName == null || worldName.isBlank()) {
            return false;
        }

        LinkedHashSet<UUID> available = new LinkedHashSet<>();

        // QueueManager exposes queue size only, so matching is delegated
        // through the public match method added in the next integration step.
        return false;
    }

    public void match(Player first, Player second) {
        if (first == null || second == null || first.equals(second)) {
            return;
        }

        if (!first.isOnline() || !second.isOnline()) {
            return;
        }

        matchHandler.accept(first, second);
    }
}
