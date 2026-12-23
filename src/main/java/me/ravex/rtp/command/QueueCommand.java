
package me.ravex.rtp.command;

import me.ravex.rtp.RavexRTP;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public final class QueueCommand implements CommandExecutor {

    private final RavexRTP plugin;

    public QueueCommand(RavexRTP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cThis command can only be used by players.");
            return true;
        }

        if (!player.hasPermission("skrtp.queue")) {
            player.sendMessage("§cYou don't have permission to use RTP Queue.");
            return true;
        }

        if (args.length > 0 && args[0].equalsIgnoreCase("leave")) {
            boolean left = plugin.getQueueManager().leave(player);

            if (left) {
                player.sendMessage("§bRavexRTP §7» §fYou left the queue.");
            } else {
                player.sendMessage("§cYou are not currently in a queue.");
            }

            return true;
        }

        plugin.getMenuManager().openQueueMenu(player);
        return true;
    }
}
