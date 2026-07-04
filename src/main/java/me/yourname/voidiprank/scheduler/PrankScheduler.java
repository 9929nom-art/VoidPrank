package me.yourname.voidiprank.scheduler;

import org.bukkit.Bukkit;
import me.yourname.voidiprank.VoidIPrank;
import me.yourname.voidiprank.utils.PrankUtils;
import java.util.Random;

public class PrankScheduler {
    private final VoidIPrank plugin;
    private final Random random = new Random();
    private int taskId = -1;

    public PrankScheduler(VoidIPrank plugin) {
        this.plugin = plugin;
    }

    public void startScheduler() {
        scheduleNextPrank();
    }

    private void scheduleNextPrank() {
        int delayInTicks = 18000 + random.nextInt(18001);
        taskId = Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, () -> {
            executePrankSequence();
            scheduleNextPrank();
        }, delayInTicks);
        int delayInMinutes = delayInTicks / 1200;
        plugin.getLogger().info("Next VOID prank in " + delayInMinutes + " minutes.");
    }

    private void executePrankSequence() {
        plugin.getLogger().info("Automated VOID prank triggered!");
        Bukkit.getOnlinePlayers().forEach(player -> {
            if (!PrankUtils.shouldSkip(player)) {
                PrankUtils.triggerPhase1(player);
                Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, () -> PrankUtils.triggerPhase2(player), 80L);
                Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, () -> PrankUtils.triggerPhase3(player), 160L);
            }
        });
    }

    public void stopScheduler() {
        if (taskId != -1) {
            Bukkit.getScheduler().cancelTask(taskId);
        }
    }
}
