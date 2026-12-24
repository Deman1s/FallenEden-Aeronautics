package dev.simulated_team.simulated.content.blocks.rope;

import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.block.BlockSubLevelAssemblyListener;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.RopeAttachment;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.RopeAttachmentPoint;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.ServerRopeStrand;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_9062;

public interface RopeHolderBlock<T extends SmartBlockEntity> extends BlockSubLevelAssemblyListener, IBE<T> {
   static <T extends SmartBlockEntity> class_9062 shearRope(RopeHolderBlock<T> block, class_1937 level, class_2338 pos, class_3222 player) {
      return block.onBlockEntityUseItemOn(level, pos, be -> {
         RopeStrandHolderBehavior ropeHolder = block.getHolder((T)be);
         ServerRopeStrand strand = ropeHolder.getAttachedStrand();
         if (strand == null) {
            return class_9062.field_47733;
         } else {
            RopeAttachment ropeAttachment = strand.getAttachment(RopeAttachmentPoint.START);
            if (ropeAttachment == null) {
               return class_9062.field_47733;
            } else {
               class_2338 attachment = ropeAttachment.blockAttachment();
               if (level.method_8321(attachment) instanceof SmartBlockEntity smartBlockEntity) {
                  RopeStrandHolderBehavior otherHolder = (RopeStrandHolderBehavior)smartBlockEntity.getBehaviour(RopeStrandHolderBehavior.TYPE);
                  if (otherHolder == null) {
                     return class_9062.field_47733;
                  } else {
                     otherHolder.destroyRope(player, pos.method_46558(), !player.method_56992());
                     return class_9062.field_47728;
                  }
               } else {
                  return class_9062.field_47733;
               }
            }
         }
      });
   }

   default RopeStrandHolderBehavior getHolder(T blockEntity) {
      return (RopeStrandHolderBehavior)blockEntity.getBehaviour(RopeStrandHolderBehavior.TYPE);
   }

   default void afterMove(class_3218 originLevel, class_3218 serverLevel, class_2680 blockState, class_2338 oldPos, class_2338 newPos) {
      AtomicReference<ServerRopeStrand> ownedStrand = new AtomicReference<>();
      this.withBlockEntityDo(originLevel, oldPos, be -> {
         RopeStrandHolderBehavior holder = this.getHolder((T)be);
         ownedStrand.set(holder.getOwnedStrand());
         holder.detachRope();
      });
      this.withBlockEntityDo(serverLevel, newPos, be -> {
         RopeStrandHolderBehavior holder = this.getHolder((T)be);
         if (ownedStrand.get() != null && holder.ownsRope()) {
            holder.takeOwnedStrand(ownedStrand.get());
         }

         ServerRopeStrand strand = holder.getAttachedStrand();
         if (strand != null) {
            strand.getTrackingPlayers().clear();
            SubLevel newSubLevel = Sable.HELPER.getContaining(serverLevel, newPos);
            UUID newSubLevelId = newSubLevel != null ? newSubLevel.getUniqueId() : null;
            RopeAttachmentPoint point = holder.ownsRope() ? RopeAttachmentPoint.START : RopeAttachmentPoint.END;
            RopeAttachment attachment = new RopeAttachment(point, newSubLevelId, newPos);
            strand.addAttachment(serverLevel, point, attachment);
         }
      });
   }
}
