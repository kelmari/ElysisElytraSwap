package ru.dercec.plugin.elysiselytraswap.manager;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import ru.dercec.plugin.elysiselytraswap.PluginCore;

import java.util.List;

public class MessageManager {

    public static void sendMessage(Player player, List<String> text){
        if (text == null || text.isEmpty()) {
            return;
        }

        for(String line : text){
            player.sendMessage(line);
        }
    }
}
