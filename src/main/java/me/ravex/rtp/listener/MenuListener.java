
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

        if (!title.equals("Random Teleport | Menu")
                && !title.equals("Duel Queue | Menu")) {
            return;
        }

        event.setCancelled(true);

        if (event.getRawSlot() < 0
                || event.getRawSlot() >= event.getView().getTopInventory().getSize()) {
            return;
        }

        ItemStack item = event.getCurrentItem();

        if (item == null || item.getType() == Material.AIR) {
            return;
        }

        Material material = item.getType();

        if (title.equals("Random Teleport | Menu")) {
            handleRtpMenu(player, material);
        } else {
            handleQueueMenu(player, material);
        }
    }

    private void handleRtpMenu(Player player, Material material) {
        switch (material) {
            case GRASS_BLOCK -> {
                player.closeInventory();
                player.sendMessage("§bRavexRTP §7» §fOverworld RTP selected.");
            }
            case NETHERRACK -> {
                player.closeInventory();
                player.sendMessage("§bRavexRTP §7» §fNether RTP selected.");
            }
            case END_STONE -> {
                player.closeInventory();
                player.sendMessage("§bRavexRTP §7» §fEnd RTP selected.");
            }
            case SHIELD -> menuManager.openQueueMenu(player);
            default -> {
            }
        }
    }

    private void handleQueueMenu(Player player, Material material) {
        switch (material) {
            case GRASS_BLOCK -> {
                player.closeInventory();
                player.sendMessage("§bRavexRTP §7» §fOverworld queue selected.");
            }
            case NETHERRACK -> {
                player.closeInventory();
                player.sendMessage("§bRavexRTP §7» §fNether queue selected.");
            }
            case END_STONE -> {
                player.closeInventory();
                player.sendMessage("§bRavexRTP §7» §fEnd queue selected.");
            }
            case OAK_DOOR -> {
                player.closeInventory();
                player.sendMessage("§cRavexRTP §7» §fQueue leave selected.");
            }
            default -> {
            }
        }
    }
}
