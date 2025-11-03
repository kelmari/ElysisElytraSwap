package ru.dercec.plugin.elysiselytraswap.config;

import lombok.Getter;
import org.bukkit.configuration.ConfigurationSection;
import ru.dercec.plugin.elysiselytraswap.PluginCore;
import ru.dercec.plugin.elysiselytraswap.util.HexColorize;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Config {

    private PluginCore pluginCore;

    public Config(PluginCore pluginCore){
        this.pluginCore = pluginCore;
    }

    private boolean checkUpdates;
    private List<String> noPermission;
    private List<String> chestplateToElytra;
    private List<String> elytraToChestplate;

    public void init(){
        checkUpdates = pluginCore.getConfig().getBoolean("check-updates");

        ConfigurationSection messages = pluginCore.getConfig().getConfigurationSection("messages");
        noPermission = colorizeList(messages.getStringList("no-permission"));
        chestplateToElytra = colorizeList(messages.getStringList("chestplate-to-elytra"));
        elytraToChestplate = colorizeList(messages.getStringList("elytra-to-chestplate"));
    }

    public void reload(){
        pluginCore.reloadConfig();
        init();
    }

    protected List<String> colorizeList(List<String> nonFormatted){
        List<String> formatted = new ArrayList<>();

        for(String line : nonFormatted){
            formatted.add(HexColorize.colorize(line));
        }

        return formatted;
    }
}
