package org.redstone.shopPlugin;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.redstone.shopPlugin.menu.page.MainPage;

public class OpenShop implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String labal, String[] args) {
        if (sender instanceof Player) { // Checking is it a player
            Player p = (Player) sender;

            MainPage mainPage = new MainPage();
            mainPage.open(p);

            return true;
        } else { // haha stupid console (joke)
            sender.sendMessage("§cThis command can use only players!");
            return true;
        }
    }
}
