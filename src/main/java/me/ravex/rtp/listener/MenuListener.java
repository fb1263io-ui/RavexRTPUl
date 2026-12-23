
package me.ravex.rtp.listener;

import me.ravex.rtp.RavexRTP;
import me.ravex.rtp.menu.MenuManager;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public final class MenuListener implements Listener {

    private final RavexRTP plugin;
    private final MenuManager menuManager;

    public MenuListener(RavexRTP plugin, MenuManager menuManager) {
        this.plugin = plugin;
        this.menuManager = menuManager;
    }

    @EventHandler
    public void onMenuClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        String title = event.getView().getTitle();

        boolean rtpMenu = title.equals("Random Teleport | Menu");
        boolean queueMenu = title.equals("Duel Queue | Menu");

        if (!rtpMenu && !queueMenu) {
            return;
        }

        event.setCancelled(true);

        if (event.getRawSlot() < 0 ||
                event.getRawSlot() >= event.getView().getTopInventory().getSize()) {
            return;
        }

        ItemStack item = event.getCurrentItem();

        if (item == null || item.getType() == Material.AIR) {
            return;
        }

        if (rtpMenu) {
            handleRtpMenu(player, item.getType());
        } else {
            handleQueueMenu(player, item.getType());
        }
    }

    private void handleRtpMenu(Player player, Material material) {
        switch (material) {
            case GRASS_BLOCK -> teleport(player, "overworld");
            case NETHERRACK -> teleport(player, "nether");
            case END_STONE -> teleport(player, "end");
            case SHIELD -> menuManager.openQueueMenu(player);
            default -> {
            }
        }
    }

    private void teleport(Player player, String worldKey) {
        player.closeInventory();

        boolean success = plugin.getRtpManager().teleport(player, worldKey);

        if (success) {
            player.sendMessage("§bRavexRTP §7» §fFinding a safe location...");
        } else {
            player.sendMessage("§bRavexRTP §7» §cCould not find a safe location. Try again.");
        }
    }

    private void handleQueueMenu(Player player, Material material) {
        switch (material) {
            case GRASS_BLOCK -> joinQueue(player, "overworld");
            case NETHERRACK -> joinQueue(player, "nether");
            case END_STONE -> joinQueue(player, "end");
            case OAK_DOOR -> leaveQueue(player);
            default -> {
            }
        }
    }

    private void joinQueue(Player player, String worldKey) {
        String worldName = plugin.getConfig()
                .getString("worlds." + worldKey + ".world");

        if (worldName == null || worldName.isBlank()) {
            player.sendMessage("§bRavexRTP §7» §cThis world is not configured.");
            return;
        }

        player.closeInventory();

        boolean joined = plugin.getQueueManager().join(player, worldName);

        if (joined) {
            player.sendMessage("§bRavexRTP §7» §fYou joined the "
                    + worldKey + " queue.");
        } else {
            player.sendMessage("§bRavexRTP §7» §cYou are already in this queue.");
        }
    }

    private void leaveQueue(Player player) {
        player.closeInventory();

        boolean left = plugin.getQueueManager().leave(player);

        if (left) {
            player.sendMessage("§bRavexRTP §7» §fYou left the queue.");
        } else {
            player.sendMessage("§bRavexRTP §7» §cYou are not in a queue.");
        }
    }
}
