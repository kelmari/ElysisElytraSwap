package ru.dercec.plugin.elysiselytraswap.listeners;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import ru.dercec.plugin.elysiselytraswap.PluginCore;
import ru.dercec.plugin.elysiselytraswap.config.Config;
import ru.dercec.plugin.elysiselytraswap.manager.MessageManager;

public class PlayerInteractListener implements Listener {

    private final PluginCore pluginCore;
    private Config config;

    public PlayerInteractListener(PluginCore pluginCore) {
        this.pluginCore = pluginCore;
        this.config = pluginCore.getConfigur();
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent e) {
        if (e.getAction() != Action.RIGHT_CLICK_AIR && e.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }

        if (e.getItem() == null) {
            return;
        }

        if (e.getHand() != EquipmentSlot.HAND) {
            return;
        }

        Player player = e.getPlayer();
        ItemStack itemInHand = e.getItem();
        ItemStack chestplate = player.getInventory().getChestplate();

        boolean isElytraInHand = itemInHand.getType() == Material.ELYTRA;
        boolean isChestplateInHand = itemInHand.getType().name().endsWith("_CHESTPLATE");

        if (!isElytraInHand && !isChestplateInHand) {
            return;
        }

        e.setCancelled(true);

        if (isElytraInHand && chestplate != null && chestplate.getType().name().endsWith("_CHESTPLATE")) {
            swapItems(player, itemInHand, chestplate, false);
        }
        else if (isChestplateInHand && chestplate != null && chestplate.getType() == Material.ELYTRA) {
            swapItems(player, itemInHand, chestplate, true);
        }
        else if (isElytraInHand && (chestplate == null || chestplate.getType() == Material.AIR)) {
            equipElytra(player, itemInHand);
        }
        else if (isChestplateInHand && (chestplate == null || chestplate.getType() == Material.AIR)) {
            equipChestplate(player, itemInHand);
        }
    }

    private void swapItems(Player player, ItemStack itemInHand, ItemStack chestplate, boolean isChestplateToElytra) {
        int handSlot = player.getInventory().getHeldItemSlot();

        ItemStack handItemClone = itemInHand.clone();
        ItemStack chestplateClone = chestplate.clone();

        player.getInventory().setItem(handSlot, chestplateClone);
        player.getInventory().setChestplate(handItemClone);

        if (isChestplateToElytra) {
            MessageManager.sendMessage(player, config.getChestplateToElytra());
        } else {
            MessageManager.sendMessage(player, config.getElytraToChestplate());
        }

        player.updateInventory();
    }

    private void equipElytra(Player player, ItemStack elytra) {
        int handSlot = player.getInventory().getHeldItemSlot();

        player.getInventory().setChestplate(elytra.clone());
        player.getInventory().setItem(handSlot, null);

        player.updateInventory();
    }

    private void equipChestplate(Player player, ItemStack chestplate) {
        int handSlot = player.getInventory().getHeldItemSlot();

        player.getInventory().setChestplate(chestplate.clone());
        player.getInventory().setItem(handSlot, null);

        player.updateInventory();
    }
}