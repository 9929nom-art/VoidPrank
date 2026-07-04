package me.yourname.voidiprank.utils;

import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.TitlePart;

public class PrankUtils {
    public static final String SKIPPED_PLAYER = "Gamemeneer_Lars";
    public static final String ADMIN_PLAYER = "SKULLKNIGHT2003";

    public static boolean shouldSkip(Player player) {
        return player.getName().equalsIgnoreCase(SKIPPED_PLAYER);
    }

    public static boolean isAdmin(Player player) {
        return player.getName().equalsIgnoreCase(ADMIN_PLAYER);
    }

    public static void triggerPhase1(Player player) {
        if (shouldSkip(player)) return;
        Component title = Component.text("VOID I").color(NamedTextColor.RED).decorate(TextDecoration.BOLD);
        Component subtitle = Component.text("הוא הגיע בשבילך...").color(NamedTextColor.DARK_RED).decorate(TextDecoration.ITALIC);
        player.sendTitlePart(TitlePart.TITLE, title);
        player.sendTitlePart(TitlePart.SUBTITLE, subtitle);
        player.sendMessage(Component.text("[VOID I] RUN").color(NamedTextColor.DARK_PURPLE));
        player.playSound(player.getLocation(), Sound.AMBIENT_SUBMERGED, 1.0f, 1.0f);
        player.addPotionEffect(new PotionEffect(PotionEffectType.DARKNESS, 80, 0, false, false));
    }

    public static void triggerPhase2(Player player) {
        if (shouldSkip(player)) return;
        Component title = Component.text("VOID II").color(NamedTextColor.DARK_PURPLE);
        Component subtitle = Component.text("אין לאן לברוח").color(NamedTextColor.DARK_PURPLE).decorate(TextDecoration.OBFUSCATED);
        player.sendTitlePart(TitlePart.TITLE, title);
        player.sendTitlePart(TitlePart.SUBTITLE, subtitle);
        player.sendMessage(Component.text("Error: Internal Exception: java.io.IOException: Connection reset by VOID_II. Core files corrupted.").color(NamedTextColor.DARK_RED));
        player.getWorld().strikeLightningEffect(player.getLocation());
        player.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 80, 0, false, false));
        player.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 80, 6, false, false));
        for (int i = 0; i < 8; i++) {
            int tick = i * 10;
            player.getServer().getScheduler().scheduleSyncDelayedTask(
                player.getServer().getPluginManager().getPlugin("VoidIPrank"),
                () -> player.playSound(player.getLocation(), Sound.ENTITY_WARDEN_HEARTBEAT, 1.0f, 1.0f),
                tick
            );
        }
    }

    public static void triggerPhase3(Player player) {
        if (shouldSkip(player)) return;
        Component title = Component.text("VOID III").color(NamedTextColor.RED).decorate(TextDecoration.BOLD);
        Component subtitle = Component.text("הסוף הגיע.").color(NamedTextColor.RED);
        player.sendTitlePart(TitlePart.TITLE, title);
        player.sendTitlePart(TitlePart.SUBTITLE, subtitle);
        player.sendMessage(Component.text("[VOID III] YOU BELONG TO THE VOID NOW.").color(NamedTextColor.RED).decorate(TextDecoration.BOLD));
        player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 2.0f, 1.0f);
        player.playSound(player.getLocation(), Sound.BLOCK_WOODEN_DOOR_OPEN, 1.0f, 1.0f);
        player.playSound(player.getLocation(), Sound.BLOCK_STONE_BREAK, 1.0f, 0.8f);
    }

    public static void removeAllEffects(Player player) {
        player.removePotionEffect(PotionEffectType.DARKNESS);
        player.removePotionEffect(PotionEffectType.BLINDNESS);
        player.removePotionEffect(PotionEffectType.SLOWNESS);
    }
}
