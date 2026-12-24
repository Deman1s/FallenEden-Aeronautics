package dev.simulated_team.simulated.network.packets.lodestone_compass;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.navigation_targets.lodestone_compass_compatability.ClientLodestonePositions;
import foundry.veil.api.network.handler.PacketContext;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.class_4844;
import net.minecraft.class_8710;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;
import org.joml.Vector3d;

public record UpdateClientLodestonePositionPacket(UUID id, Vector3d sentPosition) implements class_8710 {
   public static final class_9154<UpdateClientLodestonePositionPacket> TYPE = new class_9154(Simulated.path("update_client_lodestone"));
   public static final class_9139<ByteBuf, UpdateClientLodestonePositionPacket> STREAM_CODEC = class_9139.method_56435(
      class_4844.field_48453,
      UpdateClientLodestonePositionPacket::id,
      class_9139.method_56437((byteBuf, p) -> {
         byteBuf.writeDouble(p.x);
         byteBuf.writeDouble(p.y);
         byteBuf.writeDouble(p.z);
      }, byteBuf -> new Vector3d(byteBuf.readDouble(), byteBuf.readDouble(), byteBuf.readDouble())),
      UpdateClientLodestonePositionPacket::sentPosition,
      UpdateClientLodestonePositionPacket::new
   );

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(PacketContext context) {
      if (context.level() != null) {
         ClientLodestonePositions positions = (ClientLodestonePositions)ClientLodestonePositions.clientPositions.get(context.level());
         if (positions != null) {
            positions.CLIENT_LODESTONE_MAP.put(this.id, this.sentPosition);
         }
      }
   }
}
