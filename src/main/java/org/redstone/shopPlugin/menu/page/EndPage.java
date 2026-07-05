package org.redstone.shopPlugin.menu.page;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import static org.redstone.shopPlugin.Util.createTranslatableItem;

public class EndPage {

    // !!! The other category files will not be commented on, because they contain the same thing

    public void open(Player p) {
        // Menu creation
        Gui gui = Gui.gui()
                .title(Component.text("SHOP - END"))
                .rows(3)
                .disableAllInteractions()
                .create();

        // Place items to 2nd row
        gui.setItem(9, createTranslatableItem(p, gui, Material.ENDER_CHEST, 2500.0));
        gui.setItem(10, createTranslatableItem(p, gui, Material.ENDER_PEARL, 70.0));
        gui.setItem(11, createTranslatableItem(p, gui, Material.END_STONE, 128.0));
        gui.setItem(12, createTranslatableItem(p, gui, Material.DRAGON_BREATH, 1000.0));
        gui.setItem(13, createTranslatableItem(p, gui, Material.END_ROD, 100.0));
        gui.setItem(14, createTranslatableItem(p, gui, Material.CHORUS_FRUIT, 110.0));
        gui.setItem(15, createTranslatableItem(p, gui, Material.POPPED_CHORUS_FRUIT, 25.0));
        gui.setItem(16, createTranslatableItem(p, gui, Material.SHULKER_SHELL, 350.0));
        gui.setItem(17, createTranslatableItem(p, gui, Material.SHULKER_BOX, 800.0));

        // "Back" button
        gui.setItem(18, ItemBuilder.from(Material.RED_STAINED_GLASS_PANE)
                .name(Component.text("§cBack"))
                .asGuiItem(event -> {
                    new MainPage().open(p);
                    p.playSound(p.getLocation(), Sound.UI_BUTTON_CLICK, 1.0f, 1.2f);
                })
        );

        // Open menu
        gui.open(p);
    }
}