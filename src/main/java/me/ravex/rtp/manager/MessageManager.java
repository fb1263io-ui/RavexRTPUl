
package me.ravex.rtp.manager;

import me.ravex.rtp.RavexRTP;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;

public final class MessageManager {

    private final RavexRTP plugin;

    public MessageManager(RavexRTP plugin) {
        this.plugin = plugin;
    }

    public String get(String path) {
        String prefix = plugin.getConfig().getString(
                "settings.prefix", "&bRavexRTP &8»"
        );

        String message = plugin.getConfig().getString(
                "messages." + path, "&cMessage not configured."
        );

        return color(prefix + " " + message);
    }

    public String get(String path, String placeholder, String value) {
        return get(path).replace("%" + placeholder + "%", value);
    }

    public void send(CommandSender sender, String path) {
        sender.sendMessage(get(path));
    }

    public void send(
            CommandSender sender,
            String path,
            String placeholder,
            String value
    ) {
        sender.sendMessage(get(path, placeholder, value));
    }

    public String color(String text) {
        return ChatColor.translateAlternateColorCodes('&', text);
    }
}
