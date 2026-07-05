package org.redstone.shopPlugin.menu.page;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import static org.redstone.shopPlugin.Util.createTranslatableItem;

public class NetherPage {

    public void open(Player p) {
        Gui gui = Gui.gui()
                .title(Component.text("SHOP - NETHER"))
                .rows(3)
                .disableAllInteractions()
                .create();

        gui.setItem(9, createTranslatableItem(p, gui, Material.BLAZE_ROD, 150.0));
        gui.setItem(10, createTranslatableItem(p, gui, Material.GLOWSTONE_DUST, 15.0));
        gui.setItem(11, createTranslatableItem(p, gui, Material.MAGMA_CREAM, 100.0));
        gui.setItem(12, createTranslatableItem(p, gui, Material.GHAST_TEAR, 150.0));
        gui.setItem(13, createTranslatableItem(p, gui, Material.NETHER_QUARTZ_ORE, 30.0));
        gui.setItem(14, createTranslatableItem(p, gui, Material.SOUL_SAND, 50.0));
        gui.setItem(15, createTranslatableItem(p, gui, Material.MAGMA_BLOCK, 35.0));
        gui.setItem(16, createTranslatableItem(p, gui, Material.CRYING_OBSIDIAN, 150.0));

        // idk what should i put to last slot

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