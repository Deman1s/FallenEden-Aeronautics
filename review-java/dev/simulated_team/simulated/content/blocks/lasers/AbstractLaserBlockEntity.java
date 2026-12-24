package dev.simulated_team.simulated.content.blocks.lasers;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import net.createmod.catnip.data.Couple;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2591;
import net.minecraft.class_2680;

public abstract class AbstractLaserBlockEntity extends SmartBlockEntity {
   public AbstractLaserBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   public abstract class_2350 getDirection();

   public class_2382 getNormal() {
      return this.getDirection().method_10163();
   }

   public abstract float getRaycastLength();

   public abstract boolean shouldCast();

   public Couple<class_243> gatherStartAndEnd() {
      class_2382 normal = this.getNormal();
      class_243 start = class_243.method_24953(this.field_11867).method_1019(class_243.method_24954(normal).method_1021(0.5));
      class_243 end = start.method_1019(class_243.method_24954(normal).method_1021(this.getRaycastLength()));
      return Couple.create(start, end);
   }

   public class_238 getRenderBoundingBox() {
      int range = (int)this.getRaycastLength();
      class_2382 normal = this.getNormal();
      return new class_238(this.method_11016()).method_18804(class_243.method_24954(normal.method_35862(range)));
   }
}
