package ru.dercec.plugin.elysiselytraswap.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import ru.dercec.plugin.elysiselytraswap.PluginCore;
import ru.dercec.plugin.elysiselytraswap.config.Config;
import ru.dercec.plugin.elysiselytraswap.manager.MessageManager;
import ru.dercec.plugin.elysiselytraswap.util.HexColorize;

public class eeaCommand implements CommandExecutor {

    private PluginCore pluginCore;
    private Config configur;

    public eeaCommand(PluginCore pluginCore){
        this.pluginCore = pluginCore;
        this.configur = pluginCore.getConfigur();
    }

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {
        if(commandSender instanceof Player player){
            if(player.hasPermission("elysiselytraswap.reload")){
                configur.reload();
                player.sendMessage(HexColorize.colorize("&7Конфигурация &#8750D1успешно &7перезагружена."));
            } else {
                MessageManager.sendMessage(player, configur.getNoPermission());
            }
            return true;
        }
        configur.reload();
        commandSender.sendMessage(HexColorize.colorize("&7Конфигурация &#8750D1успешно &7перезагружена."));

        return true;
    }
}
