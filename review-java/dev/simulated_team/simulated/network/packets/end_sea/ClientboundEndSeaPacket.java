package dev.simulated_team.simulated.network.packets.end_sea;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.end_sea.EndSeaPhysics;
import dev.simulated_team.simulated.content.end_sea.EndSeaPhysicsData;
import foundry.veil.api.network.handler.ClientPacketContext;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_8710;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record ClientboundEndSeaPacket(List<EndSeaPhysics> physics) implements class_8710 {
   public static final class_9154<ClientboundEndSeaPacket> TYPE = new class_9154(Simulated.path("end_sea"));
   public static final class_9139<ByteBuf, ClientboundEndSeaPacket> CODEC = class_9139.method_56437(
      (buf, value) -> value.write(buf), ClientboundEndSeaPacket::read
   );

   private static ClientboundEndSeaPacket read(ByteBuf buf) {
      int entries = buf.readInt();
      if (entries >= 0 && entries <= 4096) {
         ArrayList<EndSeaPhysics> physics = new ArrayList<>(entries);

         for (int i = 0; i < entries; i++) {
            physics.add((EndSeaPhysics)EndSeaPhysics.STREAM_CODEC.decode(buf));
         }

         return new ClientboundEndSeaPacket(physics);
      } else {
         throw new DecoderException("Invalid end-sea entry count: " + entries);
      }
   }

   private void write(ByteBuf buf) {
      buf.writeInt(this.physics.size());

      for (EndSeaPhysics physics : this.physics) {
         EndSeaPhysics.STREAM_CODEC.encode(buf, physics);
      }
   }

   public void handle(ClientPacketContext context) {
      if (context.level() != null && context.level().field_9236) {
         EndSeaPhysicsData.handleDataPacket(this);
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
