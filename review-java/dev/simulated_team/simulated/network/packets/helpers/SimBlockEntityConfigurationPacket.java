package dev.simulated_team.simulated.network.packets.helpers;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.SyncedBlockEntity;
import foundry.veil.api.network.handler.ServerPacketContext;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_3222;
import net.minecraft.class_8710;

public abstract class SimBlockEntityConfigurationPacket<T extends SmartBlockEntity> implements class_8710 {
   private final class_2338 pos;

   public SimBlockEntityConfigurationPacket(class_2338 pos) {
      this.pos = pos;
   }

   public class_2338 getPos() {
      return this.pos;
   }

   public void handle(ServerPacketContext context) {
      class_3222 player = context.player();
      if (player != null) {
         class_1937 world = player.method_37908();
         if (world.method_8477(this.pos) && player.method_5707(class_243.method_24955(this.pos)) <= this.maxRangeSqr()) {
            class_2586 blockEntity = world.method_8321(this.pos);
            if (blockEntity instanceof SyncedBlockEntity) {
               this.applySettings(player, (T)blockEntity);
               if (!this.causeUpdate()) {
                  return;
               }

               ((SyncedBlockEntity)blockEntity).sendData();
               blockEntity.method_5431();
            }
         }
      }
   }

   protected int maxRangeSqr() {
      return 20;
   }

   protected boolean causeUpdate() {
      return true;
   }

   protected abstract void applySettings(class_3222 var1, T var2);
}
