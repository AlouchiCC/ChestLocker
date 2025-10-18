package fr.alouchi.cl.command;

import fr.alouchi.cl.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CommandLock implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(!(sender instanceof Player)) {
            sender.sendMessage("This command can only be executed by a player.");
            return false;
        }

        if(!label.equalsIgnoreCase("lock")) {
            return false;
        }

        Player player = (Player) sender;

        player.sendMessage("§7[§eChestLocker§7] §7Pour verrouiller un coffre, cliquez simplement dessus. Pour une porte cliquer sur le bas de celle-ci.\n§7Ecrivez : §cCANCEL §7 pour annuler le verrouillage.");
        Main.watingPlayerLock.add(player.getUniqueId());
        return false;
    }
}