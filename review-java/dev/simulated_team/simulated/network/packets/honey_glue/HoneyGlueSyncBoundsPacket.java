package dev.simulated_team.simulated.network.packets.honey_glue;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.entities.honey_glue.HoneyGlueEntity;
import foundry.veil.api.network.handler.ClientPacketContext;
import java.util.UUID;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record HoneyGlueSyncBoundsPacket(class_238 bounds, int honeyGlueId, UUID uuid) implements class_8710 {
   public static class_9154<HoneyGlueSyncBoundsPacket> TYPE = new class_9154(Simulated.path("honey_glue_sync"));
   public static class_9139<class_9129, HoneyGlueSyncBoundsPacket> CODEC = class_9139.method_56437(
      HoneyGlueSyncBoundsPacket::writeToBuf, HoneyGlueSyncBoundsPacket::readFromBuf
   );

   public static void writeToBuf(class_9129 buf, HoneyGlueSyncBoundsPacket packet) {
      writeAABB(buf, packet.bounds);
      buf.method_53002(packet.honeyGlueId());
      buf.method_52964(packet.uuid != null);
      if (packet.uuid != null) {
         buf.method_10797(packet.uuid);
      }
   }

   public static HoneyGlueSyncBoundsPacket readFromBuf(class_9129 buf) {
      class_238 serializedBounds = new class_238(buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble());
      int honeyGlueId = buf.readInt();
      UUID uuid = null;
      if (buf.readBoolean()) {
         uuid = buf.method_10790();
      }

      return new HoneyGlueSyncBoundsPacket(serializedBounds, honeyGlueId, uuid);
   }

   public static void writeAABB(class_9129 byteBuf, class_238 bb) {
      byteBuf.method_52940(bb.field_1323);
      byteBuf.method_52940(bb.field_1322);
      byteBuf.method_52940(bb.field_1321);
      byteBuf.method_52940(bb.field_1320);
      byteBuf.method_52940(bb.field_1325);
      byteBuf.method_52940(bb.field_1324);
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(ClientPacketContext context) {
      class_1937 level = context.level();
      if (level != null) {
         if ((this.uuid == null || context.player() == null || !this.uuid.equals(context.player().method_5667()))
            && level.method_8469(this.honeyGlueId) instanceof HoneyGlueEntity honeyGlue) {
            honeyGlue.setBounds(this.bounds);
         }
      }
   }
}
