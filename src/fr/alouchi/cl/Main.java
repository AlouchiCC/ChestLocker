package fr.alouchi.cl;

import fr.alouchi.cl.command.CommandLock;
import fr.alouchi.cl.locker.*;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Main extends JavaPlugin {

    private static Main instance;
    public static List<UUID> watingPlayerLock = new ArrayList<>();

    @Override
    public void onEnable() {
        instance = this;

        getServer().getPluginManager().registerEvents(new Cancel(), this);
        getServer().getPluginManager().registerEvents(new Destroy(), this);
        getServer().getPluginManager().registerEvents(new Interaction(), this);
        getServer().getPluginManager().registerEvents(new Lock(), this);
        getServer().getPluginManager().registerEvents(new Place(), this);
        getServer().getPluginManager().registerEvents(new Blocked(), this);

        getCommand("lock").setExecutor(new CommandLock());

        getLogger().info("ChestLocker Plugin Enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("ChestLocker Plugin Disabled!");
    }

    public static Main getInstance() {
        return instance;
    }
}