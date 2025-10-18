package fr.alouchi.cl.locker;

import de.tr7zw.nbtapi.NBT;
import de.tr7zw.nbtapi.iface.NBTFileHandle;
import fr.alouchi.cl.Main;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerChatEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;

import java.io.File;

public class Place implements Listener {

    @EventHandler
    public void placeBlock(BlockPlaceEvent event) {
        Player player = event.getPlayer();

        if(event.getHand() != EquipmentSlot.HAND) return;

        Block blockClicked = (Block) event.getBlockPlaced();
        try {
            NBTFileHandle nbtFile = null;
            nbtFile = NBT.getFileHandle(new File("alouchi", "chest_locked.nbt"));

            for (Block adjacent : getAdjacentChests(blockClicked)) {
                if(adjacent.getType() == Material.CHEST) {
                    String locKey = adjacent.getLocation().toString();

                    if(nbtFile.getKeys().contains(locKey)) {
                        event.setCancelled(true);
                        player.sendMessage("§cVous ne pouvez pas placer un coffre à côté d'un coffre verrouillé.");
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Block[] getAdjacentChests(Block chest) {
        Block[] result = new Block[0];

        Block[] adjacentBlocks = new Block[]{
                chest.getRelative(1, 0, 0),
                chest.getRelative(-1, 0, 0),
                chest.getRelative(0, 0, 1),
                chest.getRelative(0, 0, -1)
        };

        for (Block block : adjacentBlocks) {
            if (block.getType() == Material.CHEST) {
                return new Block[]{block};
            }
        }

        return result;
    }
}