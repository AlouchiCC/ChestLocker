package fr.alouchi.cl.locker;

import de.tr7zw.nbtapi.NBT;
import de.tr7zw.nbtapi.iface.NBTFileHandle;
import org.bukkit.GameMode;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockDamageEvent;

import java.io.File;

public class Destroy implements Listener {

    @EventHandler
    public void destroyChest(BlockBreakEvent event) {
        Player player = event.getPlayer();
        Block block = event.getBlock();


        NBTFileHandle nbtFile = null;
        try {
            nbtFile = NBT.getFileHandle(new File("alouchi", "chest_locked.nbt"));

            String locationKey = String.valueOf(block.getLocation());
            if(nbtFile.getKeys().contains(locationKey)) {
                nbtFile.removeKey(String.valueOf(block.getLocation()));
                nbtFile.save();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
