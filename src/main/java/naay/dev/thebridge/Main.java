package naay.dev.thebridge;

import naay.dev.core.Main;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
    public static Main instance;
    public static String currentServerName;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        currentServerName = getConfig().getString("lobby", "TheBridge-1");
        getLogger().info("NaayTheBridge ativado!");
    }

    @Override
    public void onDisable() {
        getLogger().info("NaayTheBridge desativado.");
    }
}