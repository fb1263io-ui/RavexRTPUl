
package me.ravex.rtp;

import me.ravex.rtp.command.AdminCommand;
import me.ravex.rtp.command.QueueCommand;
import me.ravex.rtp.command.RTPCommand;
import me.ravex.rtp.listener.MenuListener;
import me.ravex.rtp.listener.MovementListener;
import me.ravex.rtp.listener.RTPListener;
import me.ravex.rtp.listener.QueueListener;
import me.ravex.rtp.listener.RTPQueueTaskListener;
import me.ravex.rtp.manager.*;

import org.bukkit.command.CommandExecutor;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class RavexRTP extends JavaPlugin {

    private static RavexRTP instance;

    private RTPManager rtpManager;
    private CooldownManager cooldownManager;
    private QueueManager queueManager;
    private RTPQueueTask rtpQueueTask;
    private MenuManager menuManager;
    private MessageManager messageManager;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();

        messageManager = new MessageManager(this);
        rtpManager = new RTPManager(this);
        cooldownManager = new CooldownManager(this);
        queueManager = new QueueManager(this);
        rtpQueueTask = new RTPQueueTask(this);
        menuManager = new MenuManager(this);

        registerCommands();
        registerListeners();

        getLogger().info("RavexRTP enabled successfully!");
    }

    @Override
    public void onDisable() {
        if (rtpQueueTask != null) {
            rtpQueueTask.stopAll();
        }

        if (queueManager != null) {
            queueManager.clear();
        }

        instance = null;
        getLogger().info("RavexRTP disabled.");
    }

    private void registerCommands() {
        registerCommand("rtp", new RTPCommand(this));
        registerCommand("rtpq", new QueueCommand(this));
        registerCommand("skrtp", new AdminCommand(this));
    }

    private void registerListeners() {
        getServer().getPluginManager().registerEvents(
                new MenuListener(this, menuManager), this);

        getServer().getPluginManager().registerEvents(
                new MovementListener(this), this);

        getServer().getPluginManager().registerEvents(
                new RTPListener(this), this);

        getServer().getPluginManager().registerEvents(
                new QueueListener(queueManager), this);

        getServer().getPluginManager().registerEvents(
                new RTPQueueTaskListener(rtpQueueTask), this);
    }

    private void registerCommand(
            String name,
            CommandExecutor executor
    ) {
        PluginCommand command = getCommand(name);

        if (command == null) {
            getLogger().severe(
                    "Missing command in plugin.yml: " + name);
            return;
        }

        command.setExecutor(executor);
    }

    public static RavexRTP getInstance() {
        return instance;
    }

    public RTPManager getRtpManager() {
        return rtpManager;
    }

    public CooldownManager getCooldownManager() {
        return cooldownManager;
    }

    public QueueManager getQueueManager() {
        return queueManager;
    }

    public RTPQueueTask getRtpQueueTask() {
        return rtpQueueTask;
    }

    public MenuManager getMenuManager() {
        return menuManager;
    }

    public MessageManager getMessageManager() {
        return messageManager;
    }
}
