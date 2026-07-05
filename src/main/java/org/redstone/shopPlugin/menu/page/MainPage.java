package org.redstone.shopPlugin.menu.page;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class MainPage {

    public void open(Player p) {
        // Creating a new 3 rows menu
        Gui gui = Gui.gui()
                .title(Component.text("§aShop"))
                .rows(3)
                .disableAllInteractions()
                .create();

        // End category
        gui.setItem(11, ItemBuilder.from(Material.END_STONE)
                .name(Component.text("§aEnd"))
                .lore(Component.text("§fClick to view"))
                .asGuiItem(event -> {
                    p.playSound(p.getLocation(), Sound.UI_BUTTON_CLICK, 1.0f, 1.0f);

                    new EndPage().open(p); // Open the end page
                })
        );

        // Nether category
        gui.setItem(12, ItemBuilder.from(Material.NETHERRACK)
                .name(Component.text("§aNether"))
                .lore(Component.text("§fClick to view"))
                .asGuiItem(event -> {
                    p.playSound(p.getLocation(), Sound.UI_BUTTON_CLICK, 1.0f, 1.0f);

                    new NetherPage().open(p);
                })
        );

        // Gear category
        gui.setItem(13, ItemBuilder.from(Material.TOTEM_OF_UNDYING)
                .name(Component.text("§aGear"))
                .lore(Component.text("§fClick to view"))
                .asGuiItem(event -> {
                    p.playSound(p.getLocation(), Sound.UI_BUTTON_CLICK, 1.0f, 1.0f);

                    new GearPage().open(p);
                })
        );

        // Food category
        gui.setItem(14, ItemBuilder.from(Material.COOKED_BEEF)
                .name(Component.text("§aFood"))
                .lore(Component.text("§fClick to view"))
                .asGuiItem(event -> {
                    p.playSound(p.getLocation(), Sound.UI_BUTTON_CLICK, 1.0f, 1.0f);

                    new FoodPage().open(p);
                })
        );

        // Close button (because idk what to put here)
        gui.setItem(15, ItemBuilder.from(Material.RED_STAINED_GLASS_PANE)
                .name(Component.text("§cClose"))
                .asGuiItem(event -> {
                    p.closeInventory();
                    p.playSound(p.getLocation(), Sound.BLOCK_BARREL_CLOSE, 1.0f, 1.0f);
                })
        );

        // Open shop menu to player
        gui.open(p);
    }
}