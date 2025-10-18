package fr.alouchi.cl.locker;

import fr.alouchi.cl.Main;
import fr.alouchi.cl.command.CommandLock;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChatEvent;

public class Cancel implements Listener {

    @EventHandler
    public void onPlayerSendChatMessage(PlayerChatEvent event) {
        if(Main.watingPlayerLock.contains(event.getPlayer().getUniqueId())) {
            if(event.getMessage().equalsIgnoreCase("CANCEL")) {
                Main.watingPlayerLock.remove(event.getPlayer().getUniqueId());
                event.getPlayer().sendMessage("§7[§eChestLocker§7] §cVerrouillage annulé.");
                event.setCancelled(true);
            }
        }
    }
}
