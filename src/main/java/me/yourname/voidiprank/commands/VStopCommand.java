package me.yourname.voidiprank.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import me.yourname.voidiprank.VoidIPrank;
import me.yourname.voidiprank.utils.PrankUtils;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

public class VStopCommand implements CommandExecutor {
    private final VoidIPrank plugin;

    public VStopCommand(VoidIPrank plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("This command can only be executed by players!");
            return true;
        }

        Player player = (Player) sender;
        if (!PrankUtils.isAdmin(player)) {
            player.sendMessage(Component.text("You do not have permission!").color(NamedTextColor.RED));
            return true;
        }

        for (Player p : Bukkit.getOnlinePlayers()) {
            PrankUtils.removeAllEffects(p);
        }

        player.sendMessage(Component.text("All effects removed!").color(NamedTextColor.GREEN));
        return true;
    }
}
