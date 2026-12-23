package me.ravex.rtp.command;

import me.ravex.rtp.RavexRTP;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public final class AdminCommand implements CommandExecutor {

    private final RavexRTP plugin;

    public AdminCommand(RavexRTP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {
        if (!sender.hasPermission("ravexrtp.admin")) {
            sender.sendMessage("§cYou don't have permission.");
            return true;
        }

        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            plugin.reloadConfig();
            sender.sendMessage("§bRavexRTP §7» §aConfiguration reloaded.");
            return true;
        }

        sender.sendMessage("§bRavexRTP §7» §fAvailable commands:");
        sender.sendMessage("§7/skrtp reload");
        return true;
    }
}
