package org.redstone.shopPlugin;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.redstone.shopPlugin.menu.BuyMenu;

public class Util {
    public static String formatPrice(double price) {
        if (price >= 1000) {
            return String.format("%.2fk", price / 1000).replace(",", ".");
        }
        return String.format("%.0f", price);
    }

    public static dev.triumphteam.gui.guis.GuiItem createTranslatableItem(Player p, Gui currentGui, Material mat, double pricePerOne) {
        String translationKey = mat.isBlock() ? "block.minecraft." + mat.name().toLowerCase() : "item.minecraft." + mat.name().toLowerCase();

        return ItemBuilder.from(mat)
                .name(Component.translatable(translationKey))
                .lore(Component.text("§a$§f" + formatPrice(pricePerOne)))
                .asGuiItem(event -> {
                    p.playSound(p.getLocation(), Sound.UI_BUTTON_CLICK, 1.0f, 1.0f);

                    new BuyMenu().open(p, mat, pricePerOne, currentGui);
                });
    }
}
