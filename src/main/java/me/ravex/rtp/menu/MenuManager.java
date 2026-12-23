
package me.ravex.rtp.menu;

import me.ravex.rtp.RavexRTP;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public final class MenuManager {

    private final RavexRTP plugin;

    public MenuManager(RavexRTP plugin) {
        this.plugin = plugin;
    }

    public void openRtpMenu(Player player) {
        Inventory inventory = Bukkit.createInventory(
                null, 27, "Random Teleport | Menu"
        );

        inventory.setItem(11, createItem(
                Material.GRASS_BLOCK,
                "§aOverworld",
                "§7Random teleport to the Overworld"
        ));

        inventory.setItem(13, createItem(
                Material.NETHERRACK,
                "§cNether",
                "§7Random teleport to the Nether"
        ));

        inventory.setItem(15, createItem(
                Material.END_STONE,
                "§eThe End",
                "§7Random teleport to The End"
        ));

        inventory.setItem(22, createItem(
                Material.SHIELD,
                "§bRTP Queue",
                "§7Open the Duel Queue menu"
        ));

        player.openInventory(inventory);
    }

    public void openQueueMenu(Player player) {
        Inventory inventory = Bukkit.createInventory(
                null, 27, "Duel Queue | Menu"
        );

        inventory.setItem(11, createItem(
                Material.GRASS_BLOCK,
                "§aOverworld Queue",
                "§7Join the Overworld Duel Queue"
        ));

        inventory.setItem(13, createItem(
                Material.NETHERRACK,
                "§cNether Queue",
                "§7Join the Nether Duel Queue"
        ));

        inventory.setItem(15, createItem(
                Material.END_STONE,
                "§eEnd Queue",
                "§7Join the End Duel Queue"
        ));

        inventory.setItem(22, createItem(
                Material.OAK_DOOR,
                "§cLeave Queue",
                "§7Leave your current Duel Queue"
        ));

        player.openInventory(inventory);
    }

    private ItemStack createItem(
            Material material,
            String name,
            String description
    ) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();

        if (meta != null) {
            meta.setDisplayName(name);
            meta.setLore(Arrays.asList(description));
            item.setItemMeta(meta);
        }

        return item;
    }
}
