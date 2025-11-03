package ru.dercec.plugin.elysiselytraswap;

import lombok.Getter;
import org.bukkit.Color;
import org.bukkit.plugin.java.JavaPlugin;
import ru.dercec.plugin.elysiselytraswap.commands.eeaCommand;
import ru.dercec.plugin.elysiselytraswap.config.Config;
import ru.dercec.plugin.elysiselytraswap.listeners.PlayerInteractListener;
import ru.dercec.plugin.elysiselytraswap.util.HexColorize;

public final class PluginCore extends JavaPlugin {

    @Getter
    private Config configur;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        configur = new Config(this);
        configur.init();
        getCommand("elysiselytraswap").setExecutor(new eeaCommand(this));
        getServer().getPluginManager().registerEvents(new PlayerInteractListener(this), this);
        getLogger().info(HexColorize.colorize("&7========={&#8750D1ElysisProduct&7}========="));
        getLogger().info(HexColorize.colorize("&#8750D1ElysisElytraSwap &f- Version&#8750D1 " + getDescription().getVersion()));
        getLogger().info(HexColorize.colorize("&fБольше интересных плагинов тут:"));
        getLogger().info(HexColorize.colorize("&#8750D1https://t.me/elysisproduct"));
        getLogger().info(HexColorize.colorize(""));
        getLogger().info(HexColorize.colorize("&fКонфиг &#8750D1успешно &fзагружен."));
        getLogger().info(HexColorize.colorize("&fПлагин &#8750D1готов&f к работе!"));
        getLogger().info(HexColorize.colorize("&7========={&#8750D1ElysisProduct&7}========="));

    }

    @Override
    public void onDisable() {
        getLogger().info(HexColorize.colorize("&7========={&#8750D1ElysisProduct&7}========="));
        getLogger().info(HexColorize.colorize("&#8750D1ElysisElytraSwap &f- Version&#8750D1 " + getDescription().getVersion()));
        getLogger().info(HexColorize.colorize("&fБольше интересных плагинов тут:"));
        getLogger().info(HexColorize.colorize("&#8750D1https://t.me/elysisproduct"));
        getLogger().info(HexColorize.colorize(""));
        getLogger().info(HexColorize.colorize("&fПлагин &#8750D1успешно &fвыключился."));
        getLogger().info(HexColorize.colorize("&7========={&#8750D1ElysisProduct&7}========="));
    }
}
