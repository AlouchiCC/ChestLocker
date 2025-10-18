package fr.alouchi.cl.locker;

import de.tr7zw.nbtapi.NBT;
import de.tr7zw.nbtapi.iface.NBTFileHandle;
import fr.alouchi.cl.Main;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.metadata.FixedMetadataValue;

import java.io.File;

public class Lock implements Listener {

    @EventHandler
    public void lockChest(PlayerInteractEvent event) {

        if(event.getHand() != EquipmentSlot.HAND) return;
        if(!event.getAction().equals(Action.RIGHT_CLICK_BLOCK)) return;
        Player player = event.getPlayer();

        Block blockClicked = (Block) event.getClickedBlock();

        if (Main.watingPlayerLock.contains(player.getUniqueId())) {
            player.sendMessage("§7[§6ChestLocker§7] §aVous avez verrouillage du coffre.");
            Main.watingPlayerLock.remove(player.getUniqueId());

            if(blockClicked.getType() == Material.CHEST) {
                NBTFileHandle nbtFile = null;
                try {
                    String location = String.valueOf(blockClicked.getLocation());

                    nbtFile = NBT.getFileHandle(new File("alouchi", "chest_locked.nbt"));
                    nbtFile.setString(location, String.valueOf(player.getUniqueId()));

                    for (Block relative : getAdjacentChests(blockClicked)) {
                        String locKey2 = relative.getLocation().toString();
                        nbtFile.setString(locKey2, player.getUniqueId().toString());
                    }

                    nbtFile.save();
                    event.setCancelled(true);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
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
