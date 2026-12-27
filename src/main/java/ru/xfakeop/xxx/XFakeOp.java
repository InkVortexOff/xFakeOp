package ru.xfakeop.xxx;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class XFakeOp extends JavaPlugin implements CommandExecutor {

    @Override
    public void onEnable() {
        getLogger().info("xFakeOp включен");
        getLogger().info("Разработчик: xDev");
        getLogger().info("Специально для CoinsMC.");
        getCommand("fakeop").setExecutor(this);
        getCommand("fakedeop").setExecutor(this);
    }

    @Override
    public void onDisable() {
        getLogger().info("xFakeOp выключен");
        getLogger().info("Разработчик: xDev");
        getLogger().info("Специально для CoinsMC.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        
        if (!sender.hasPermission("xfakeop.use")) {
            sender.sendMessage(ChatColor.RED + "У вас нет прав.");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(ChatColor.RED + "Используй: /" + label + " <ник>");
            return true;
        }

        String targetName = args[0];
        String senderName = sender.getName();

        
        String message;
        if (label.equalsIgnoreCase("fakeop")) {
            message = "&7&o[" + senderName + ": " + targetName + " назначен оператором сервера]";
        } else if (label.equalsIgnoreCase("fakedeop")) {
            message = "&7&o[" + senderName + ": " + targetName + " больше не является оператором сервера]";
        } else {
            return false;
        }

        
        sender.sendMessage(ChatColor.translateAlternateColorCodes('&', message));

        
        Player target = Bukkit.getPlayerExact(targetName);
        if (target != null && target != sender) { 
            target.sendMessage(ChatColor.translateAlternateColorCodes('&', message));
        }

        return true;
    }
}



     
     
