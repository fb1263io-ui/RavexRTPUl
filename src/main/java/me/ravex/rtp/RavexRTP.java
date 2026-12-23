
package me.ravex.rtp;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

import me.ravex.rtp.command.RTPCommand;
import me.ravex.rtp.command.QueueCommand;
import me.ravex.rtp.command.AdminCommand;

public final class RavexRTP extends JavaPlugin {

    private static RavexRTP instance;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();
        registerCommands();

        getLogger().info("RavexRTP has been enabled!");
        getLogger().info("Random Teleport and Duel Queue are ready.");
    }

    @Override
    public void onDisable() {
        getLogger().info("RavexRTP has been disabled.");
        instance = null;
    }

    private void registerCommands() {
        registerCommand("rtp", new RTPCommand(this));
        registerCommand("rtpq", new QueueCommand(this));
        registerCommand("skrtp", new AdminCommand(this));
    }

    private void registerCommand(String name,
                                 org.bukkit.command.CommandExecutor executor) {
        PluginCommand command = getCommand(name);

        if (command == null) {
            getLogger().severe("Command not found in plugin.yml: " + name);
            return;
        }

        command.setExecutor(executor);
    }

    public static RavexRTP getInstance() {
        return instance;
    }
}
