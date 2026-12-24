package dev.simulated_team.simulated.content.blocks.redstone.directional_receiver;

import com.simibubi.create.infrastructure.config.AllConfigs;
import dev.simulated_team.simulated.content.blocks.redstone.AbstractLinkedReceiverBlockEntity;
import net.minecraft.class_2318;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3545;

public class DirectionalLinkedReceiverBlockEntity extends AbstractLinkedReceiverBlockEntity {
   private double angleToClosestLink;

   public DirectionalLinkedReceiverBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   @Override
   public class_3545<Integer, Double> getSignalFromLink(class_243 relativePosition, int transmittedStrength) {
      class_2350 dir = (class_2350)this.method_11010().method_11654(class_2318.field_10927);
      class_243 normal = new class_243(dir.method_10148(), dir.method_10164(), dir.method_10165());
      double length = relativePosition.method_1033();
      if (length > ((Integer)AllConfigs.server().logistics.linkRange.get()).intValue()) {
         return new class_3545(0, 0.0);
      } else {
         double dot = relativePosition.method_1026(normal) / length;
         if (dot < 0.0) {
            return new class_3545(0, 0.0);
         } else {
            double angle = Math.asin(dot);
            this.angleToClosestLink = Math.acos(dot);
            double strengthScalar = Math.clamp(angle / Math.PI * 2.0, 0.0, 1.0);
            return new class_3545((int)Math.ceil(strengthScalar * transmittedStrength), Math.toDegrees(angle));
         }
      }
   }

   public double getAngleToClosestLink() {
      return this.angleToClosestLink;
   }
}
