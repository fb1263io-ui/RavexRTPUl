
package me.ravex.rtp.manager;

import me.ravex.rtp.RavexRTP;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

import java.util.concurrent.ThreadLocalRandom;

public final class RTPManager {

    private final RavexRTP plugin;

    public RTPManager(RavexRTP plugin) {
        this.plugin = plugin;
    }

    public Location findSafeLocation(String worldKey) {
        String path = "worlds." + worldKey;

        if (!plugin.getConfig().getBoolean(path + ".enabled", false)) {
            return null;
        }

        String worldName = plugin.getConfig().getString(path + ".world");
        World world = Bukkit.getWorld(worldName);

        if (world == null) {
            return null;
        }

        int min = plugin.getConfig().getInt(path + ".min-radius");
        int max = plugin.getConfig().getInt(path + ".max-radius");

        if (min < 0 || max <= min) {
            return null;
        }

        int centerX = plugin.getConfig().getInt(path + ".center-x");
        int centerZ = plugin.getConfig().getInt(path + ".center-z");

        for (int attempt = 0; attempt < plugin.getConfig().getInt("rtp.max-attempts", 10); attempt++) {
            double angle = ThreadLocalRandom.current().nextDouble(0, Math.PI * 2);
            double radius = ThreadLocalRandom.current().nextDouble(min, max);

            int x = centerX + (int) (Math.cos(angle) * radius);
            int z = centerZ + (int) (Math.sin(angle) * radius);

            int y = world.getHighestBlockYAt(x, z);

            Block ground = world.getBlockAt(x, y, z);
            Block feet = world.getBlockAt(x, y + 1, z);
            Block head = world.getBlockAt(x, y + 2, z);

            if (!isSafe(ground, feet, head)) {
                continue;
            }

            return new Location(world, x + 0.5, y + 1, z + 0.5);
        }

        return null;
    }

    private boolean isSafe(Block ground, Block feet, Block head) {
        Material groundType = ground.getType();

        if (!groundType.isSolid() || ground.isLiquid()) {
            return false;
        }

        if (groundType == Material.MAGMA_BLOCK ||
            groundType == Material.CACTUS ||
            groundType == Material.CAMPFIRE ||
            groundType == Material.SOUL_CAMPFIRE ||
            groundType == Material.FIRE ||
            groundType == Material.SOUL_FIRE) {
            return false;
        }

        return feet.isPassable() && head.isPassable()
                && !feet.isLiquid() && !head.isLiquid();
    }

    public boolean teleport(Player player, String worldKey) {
        Location location = findSafeLocation(worldKey);

        if (location == null) {
            return false;
        }

        player.teleportAsync(location);
        return true;
    }
}
