package fr.alouchi.cl.locker;

import de.tr7zw.nbtapi.NBT;
import de.tr7zw.nbtapi.iface.NBTFileHandle;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.Hopper;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.inventory.InventoryHolder;

import java.io.File;

public class Blocked implements Listener {

    @EventHandler
    public void onHopperMove(InventoryMoveItemEvent event) {
        InventoryHolder holder = event.getDestination().getHolder();

        if(holder instanceof Hopper) {
            Hopper hopper = (Hopper) holder;
            Block hopperBlock = hopper.getBlock();
            Location destBlock = hopperBlock.getLocation().add(0, 1, 0);

            try {
                NBTFileHandle nbtFile = null;
                nbtFile = NBT.getFileHandle(new File("alouchi", "chest_locked.nbt"));

                String locationKey = destBlock.toString();

                if (nbtFile.getKeys().contains(locationKey)) {
                    event.setCancelled(true);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}