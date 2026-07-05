package org.redstone.shopPlugin.menu.page;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import static org.redstone.shopPlugin.Util.createTranslatableItem;

public class FoodPage {

    public void open(Player p) {
        Gui gui = Gui.gui()
                .title(Component.text("SHOP - FOOD"))
                .rows(3)
                .disableAllInteractions()
                .create();

        gui.setItem(9, createTranslatableItem(p, gui, Material.POTATO, 95.0));
        gui.setItem(10, createTranslatableItem(p, gui, Material.SWEET_BERRIES, 50.0));
        gui.setItem(11, createTranslatableItem(p, gui, Material.MELON_SLICE, 35.0)); // В Bukkit долька арбуза — это MELON_SLICE
        gui.setItem(12, createTranslatableItem(p, gui, Material.CARROT, 100.0));
        gui.setItem(13, createTranslatableItem(p, gui, Material.APPLE, 25.0));
        gui.setItem(14, createTranslatableItem(p, gui, Material.COOKED_CHICKEN, 50.0));
        gui.setItem(15, createTranslatableItem(p, gui, Material.COOKED_BEEF, 35.0)); // Стейк в Bukkit называется COOKED_BEEF
        gui.setItem(16, createTranslatableItem(p, gui, Material.GOLDEN_CARROT, 120.0));
        gui.setItem(17, createTranslatableItem(p, gui, Material.GOLDEN_APPLE, 250.0));

        gui.setItem(18, ItemBuilder.from(Material.RED_STAINED_GLASS_PANE)
                .name(Component.text("§cBack"))
                .asGuiItem(event -> {
                    new MainPage().open(p);
                    p.playSound(p.getLocation(), Sound.UI_BUTTON_CLICK, 1.0f, 1.2f);
                })
        );

        gui.open(p);
    }
}