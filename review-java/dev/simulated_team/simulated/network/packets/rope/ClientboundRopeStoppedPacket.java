package dev.simulated_team.simulated.network.packets.rope;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.rope.RopeStrandHolderBehavior;
import foundry.veil.api.network.handler.ClientPacketContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_8710;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record ClientboundRopeStoppedPacket(class_2338 ownerPos) implements class_8710 {
   public static final class_9139<ByteBuf, ClientboundRopeStoppedPacket> CODEC = class_2338.field_48404
      .method_56432(ClientboundRopeStoppedPacket::new, ClientboundRopeStoppedPacket::ownerPos);
   public static class_9154<ClientboundRopeStoppedPacket> TYPE = new class_9154(Simulated.path("rope_stopped"));

   public void handle(ClientPacketContext context) {
      class_1937 level = context.level();
      if (level != null && level.method_8321(this.ownerPos) instanceof SmartBlockEntity smartBlockEntity) {
         RopeStrandHolderBehavior ropeHolder = (RopeStrandHolderBehavior)smartBlockEntity.getBehaviour(RopeStrandHolderBehavior.TYPE);
         if (ropeHolder != null) {
            ropeHolder.receiveClientStrandStopped();
         }
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
