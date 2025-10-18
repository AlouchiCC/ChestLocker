package fr.alouchi.cl.locker;

import de.tr7zw.nbtapi.NBT;
import de.tr7zw.nbtapi.iface.NBTFileHandle;
import org.bukkit.GameMode;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;

import java.io.File;

public class Interaction implements Listener {

    @EventHandler
    public void interactionChest(PlayerInteractEvent event) {
        Player player = event.getPlayer();

        if(event.getHand() != EquipmentSlot.HAND) return;

        Block blockClicked = (Block) event.getClickedBlock();
        NBTFileHandle nbtFileHandle = null;
        try {
            nbtFileHandle = NBT.getFileHandle(new File("alouchi", "chest_locked.nbt"));

            String locationKey = String.valueOf(blockClicked.getLocation());
            if(nbtFileHandle.getKeys().contains(locationKey)) {
                if(player.getGameMode() == GameMode.CREATIVE) return;
                if (player.getUniqueId().toString().equals(nbtFileHandle.getString(locationKey))) return;

                event.setCancelled(true);
                player.sendMessage("§cCe coffre est verrouillé !");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}