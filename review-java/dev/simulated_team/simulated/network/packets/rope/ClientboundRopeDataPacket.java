package dev.simulated_team.simulated.network.packets.rope;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import dev.ryanhcode.sable.util.SableBufferUtils;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.rope.RopeStrandHolderBehavior;
import foundry.veil.api.network.handler.ClientPacketContext;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public record ClientboundRopeDataPacket(
   int interpolationTick, class_2338 ownerPos, UUID uuid, List<Vector3d> points, @Nullable class_2338 startAttachmentPos, @Nullable class_2338 endAttachmentPos
) implements class_8710 {
   public static final class_9139<class_9129, ClientboundRopeDataPacket> CODEC = class_9139.method_56437(
      (buf, value) -> value.write(buf), ClientboundRopeDataPacket::read
   );
   public static class_9154<ClientboundRopeDataPacket> TYPE = new class_9154(Simulated.path("rope_data"));

   private static ClientboundRopeDataPacket read(class_9129 buf) {
      int interpolationTick = buf.readInt();
      class_2338 ownerPos = buf.method_10811();
      UUID uuid = buf.method_10790();
      int size = buf.readInt();
      List<Vector3d> points = new ObjectArrayList(size);

      for (int i = 0; i < size; i++) {
         points.add(SableBufferUtils.read(buf, new Vector3d()));
      }

      class_2338 startAttachment = buf.readBoolean() ? buf.method_10811() : null;
      class_2338 endAttachment = buf.readBoolean() ? buf.method_10811() : null;
      return new ClientboundRopeDataPacket(interpolationTick, ownerPos, uuid, points, startAttachment, endAttachment);
   }

   private void write(class_9129 buf) {
      buf.method_53002(this.interpolationTick);
      buf.method_10807(this.ownerPos);
      buf.method_10797(this.uuid);
      buf.method_53002(this.points.size());

      for (Vector3dc point : this.points) {
         SableBufferUtils.write(buf, point);
      }

      buf.method_52964(this.startAttachmentPos != null);
      if (this.startAttachmentPos != null) {
         buf.method_10807(this.startAttachmentPos);
      }

      buf.method_52964(this.endAttachmentPos != null);
      if (this.endAttachmentPos != null) {
         buf.method_10807(this.endAttachmentPos);
      }
   }

   public void handle(ClientPacketContext context) {
      class_1937 level = context.level();
      if (level != null && level.method_8321(this.ownerPos) instanceof SmartBlockEntity smartBlockEntity) {
         RopeStrandHolderBehavior ropeHolder = (RopeStrandHolderBehavior)smartBlockEntity.getBehaviour(RopeStrandHolderBehavior.TYPE);
         if (ropeHolder != null) {
            ropeHolder.receiveClientStrand(this.interpolationTick, this.points, this.uuid, this.startAttachmentPos, this.endAttachmentPos);
         }
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
