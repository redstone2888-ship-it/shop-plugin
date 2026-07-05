package org.redstone.shopPlugin.menu;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class BuyMenu {
    public void open(Player p, Material mat, double pricePerOne, Gui parentGui) {
        String titleName = mat.name().replace("_", " ");

        Gui gui = Gui.gui()
                .title(Component.text("BUYING " + titleName))
                .rows(3)
                .disableAllInteractions()
                .create();

        // Item in the center
        gui.setItem(13, ItemBuilder.from(mat).asGuiItem());

        gui.setItem(21, ItemBuilder.from(Material.RED_STAINED_GLASS_PANE)
                .name(Component.text("§cCancel"))
                .asGuiItem(event -> {
                    parentGui.open(p); // Return player to parent menu
                    p.playSound(p.getLocation(), Sound.UI_BUTTON_CLICK, 1.0f, 1.2f);
                })
        );

        // Buy buttons
        gui.setItem(16, createBuyButton(p, mat, 16, pricePerOne * 16));
        gui.setItem(17, createBuyButton(p, mat,64, pricePerOne * 64));
        gui.setItem(23, createBuyButton(p, mat, 1, pricePerOne));

        gui.open(p);
    }

    private dev.triumphteam.gui.guis.GuiItem createBuyButton(Player p, Material mat, int amount, double totalPrice) {
        return ItemBuilder.from(Material.LIME_STAINED_GLASS_PANE)
                .amount(amount)
                .name(Component.text("§aBuy §f" + amount + "x"))
                .lore(Component.text("§a$§f" + totalPrice))
                .asGuiItem(event -> {

                    net.milkbowl.vault.economy.Economy econ = org.redstone.shopPlugin.Main.getEconomy();

                    // Checking player balance
                    if (econ.getBalance(p) < totalPrice) {
                        p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
                        p.sendMessage("§cYou don't have enough money");
                        p.sendActionBar("§cYou don't have enough money");
                        p.closeInventory();
                        return;
                    }

                    // Money withdraw
                    econ.withdrawPlayer(p, totalPrice);

                    // Give items to the player
                    int maxStack = mat.getMaxStackSize();
                    int leftToSend = amount;

                    while (leftToSend > 0) {
                        int currentPieces = Math.min(leftToSend, maxStack);
                        ItemStack goods = new ItemStack(mat, currentPieces);

                        java.util.HashMap<Integer, ItemStack> loseItems = p.getInventory().addItem(goods);

                        if (!loseItems.isEmpty()) {
                            for (ItemStack leftItem : loseItems.values()) {
                                p.getWorld().dropItemNaturally(p.getLocation(), leftItem);
                            }
                        }
                        leftToSend -= currentPieces;
                    }

                    // ahh cool sound
                    p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
                });
    }
}