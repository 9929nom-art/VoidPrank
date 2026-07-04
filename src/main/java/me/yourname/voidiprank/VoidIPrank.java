package me.yourname.voidiprank;

import org.bukkit.plugin.java.JavaPlugin;
import me.yourname.voidiprank.commands.*;
import me.yourname.voidiprank.scheduler.PrankScheduler;

public class VoidIPrank extends JavaPlugin {
    private PrankScheduler prankScheduler;

    @Override
    public void onEnable() {
        getLogger().info("VoidIPrank plugin has been enabled!");
        getCommand("voidi").setExecutor(new VoidICommand(this));
        getCommand("v1").setExecutor(new V1Command(this));
        getCommand("v2").setExecutor(new V2Command(this));
        getCommand("v3").setExecutor(new V3Command(this));
        getCommand("vstop").setExecutor(new VStopCommand(this));
        prankScheduler = new PrankScheduler(this);
        prankScheduler.startScheduler();
        getLogger().info("All systems operational. THE VOID awaits...");
    }

    @Override
    public void onDisable() {
        if (prankScheduler != null) {
            prankScheduler.stopScheduler();
        }
    }
}
