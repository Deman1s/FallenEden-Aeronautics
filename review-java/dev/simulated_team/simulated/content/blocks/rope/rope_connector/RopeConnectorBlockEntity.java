package dev.simulated_team.simulated.content.blocks.rope.rope_connector;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.simulated_team.simulated.content.blocks.rope.RopeStrandHolderBehavior;
import dev.simulated_team.simulated.content.blocks.rope.RopeStrandHolderBlockEntity;
import dev.simulated_team.simulated.content.blocks.rope.strand.client.ClientRopeStrand;
import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2591;
import net.minecraft.class_2680;

public class RopeConnectorBlockEntity extends SmartBlockEntity implements RopeStrandHolderBlockEntity {
   public static final double RENDER_BOUNDING_BOX_INFLATION = 3.0;
   private RopeStrandHolderBehavior ropeHolder;

   public RopeConnectorBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   public RopeStrandHolderBehavior getRopeHolder() {
      return this.ropeHolder;
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      behaviours.add(this.ropeHolder = new RopeStrandHolderBehavior(this));
   }

   public void tick() {
      super.tick();
      if (this.field_11863.field_9236) {
         this.invalidateRenderBoundingBox();
      }
   }

   public class_238 getRenderBoundingBox() {
      ClientRopeStrand rope = this.ropeHolder.getClientStrand();
      if (rope != null && this.ropeHolder.ownsRope()) {
         class_238 bounds = rope.getBounds();
         return bounds == null ? super.getRenderBoundingBox() : bounds.method_1014(3.0);
      } else {
         return super.getRenderBoundingBox();
      }
   }

   @Override
   public RopeStrandHolderBehavior getBehavior() {
      return this.ropeHolder;
   }

   @Override
   public class_243 getAttachmentPoint(class_2338 pos, class_2680 state) {
      class_2350 facing = (class_2350)state.method_11654(RopeConnectorBlock.field_10927);
      double offset = -0.1875;
      return pos.method_46558().method_1031(facing.method_10148() * -0.1875, facing.method_10164() * -0.1875, facing.method_10165() * -0.1875);
   }

   @Override
   public class_243 getVisualAttachmentPoint(class_2338 pos, class_2680 state) {
      class_2350 facing = (class_2350)state.method_11654(RopeConnectorBlock.field_10927);
      double offset = -0.25;
      return pos.method_46558().method_1031(facing.method_10148() * -0.25, facing.method_10164() * -0.25, facing.method_10165() * -0.25);
   }
}
