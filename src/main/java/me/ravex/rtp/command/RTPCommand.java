package me.ravex.rtp.command;

import me.ravex.rtp.RavexRTP;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public final class RTPCommand implements CommandExecutor {

    private final RavexRTP plugin;

    public RTPCommand(RavexRTP plugin) {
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
            sender.sendMessage("This command can only be used by players.");
            return true;
        }

        if (!player.hasPermission("skrtp.use")) {
            player.sendMessage("§cYou don't have permission to use RTP.");
            return true;
        }

        player.sendMessage("§bRavexRTP §7» §fOpening Random Teleport menu...");

        // Menu integration will be connected to the finalized GUI manager.
        return true;
    }
}
