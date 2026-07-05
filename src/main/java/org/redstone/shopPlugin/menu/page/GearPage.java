package org.redstone.shopPlugin.menu.page;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import static org.redstone.shopPlugin.Util.createTranslatableItem;

public class GearPage {

    public void open(Player p) {
        Gui gui = Gui.gui()
                .title(Component.text("SHOP - GEAR"))
                .rows(3)
                .disableAllInteractions()
                .create();

        gui.setItem(9, createTranslatableItem(p, gui, Material.OBSIDIAN, 100.0));
        gui.setItem(10, createTranslatableItem(p, gui, Material.END_CRYSTAL, 350.0));
        gui.setItem(11, createTranslatableItem(p, gui, Material.RESPAWN_ANCHOR, 1000.0));
        gui.setItem(12, createTranslatableItem(p, gui, Material.GLOWSTONE, 100.0));
        gui.setItem(13, createTranslatableItem(p, gui, Material.TOTEM_OF_UNDYING, 1500.0));
        gui.setItem(14, createTranslatableItem(p, gui, Material.ENDER_PEARL, 75.0)); // Наценка за категорию :)
        gui.setItem(15, createTranslatableItem(p, gui, Material.GOLDEN_APPLE, 250.0));
        gui.setItem(16, createTranslatableItem(p, gui, Material.EXPERIENCE_BOTTLE, 100.0)); // В Bukkit это EXPERIENCE_BOTTLE
        gui.setItem(17, createTranslatableItem(p, gui, Material.ARROW, 500.0));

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