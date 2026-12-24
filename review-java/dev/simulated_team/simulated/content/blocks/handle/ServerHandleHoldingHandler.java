package dev.simulated_team.simulated.content.blocks.handle;

import dev.simulated_team.simulated.index.SimStats;
import dev.simulated_team.simulated.network.packets.handle.ClientboundPlayersHoldingHandlePacket;
import foundry.veil.api.network.VeilPacketManager;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_8710;
import net.minecraft.server.MinecraftServer;

public class ServerHandleHoldingHandler {
   public static Object2IntMap<UUID> holdingPlayers = new Object2IntOpenHashMap();
   public static int ticks;
   private static MinecraftServer lastServer;
   private static boolean dirty;

   public static void startHolding(class_1657 player) {
      lastServer = player.method_5682();
      int count = holdingPlayers.size();
      if (holdingPlayers.put(player.method_5667(), 20) <= 0) {
         SimStats.INTERACT_WITH_HANDLE.awardTo(player);
      }

      if (holdingPlayers.size() != count) {
         dirty = true;
         sync();
      }
   }

   public static void stopHolding(class_1657 player) {
      if (holdingPlayers.removeInt(player.method_5667()) != 0) {
         lastServer = player.method_5682();
         dirty = true;
         sync();
      }
   }

   public static void tick(MinecraftServer server) {
      lastServer = server;
      ticks++;
      int before = holdingPlayers.size();
      ObjectIterator<Entry<UUID>> iterator = holdingPlayers.object2IntEntrySet().iterator();

      while (iterator.hasNext()) {
         java.util.Map.Entry<UUID, Integer> entry = (java.util.Map.Entry<UUID, Integer>)iterator.next();
         int newTTL = entry.getValue() - 1;
         if (newTTL <= 0) {
            iterator.remove();
         } else {
            entry.setValue(newTTL);
         }
      }

      if (before != holdingPlayers.size()) {
         dirty = true;
      }

      if (ticks % 10 == 0 && !holdingPlayers.isEmpty() || dirty) {
         sync();
      }
   }

   public static void sync() {
      if (lastServer != null) {
         VeilPacketManager.all(lastServer).sendPacket(new class_8710[]{new ClientboundPlayersHoldingHandlePacket(holdingPlayers.keySet())});
         dirty = false;
      }
   }

   public static void fe$reset() {
      lastServer = null;
      ticks = 0;
      dirty = false;
      holdingPlayers.clear();
   }
}
