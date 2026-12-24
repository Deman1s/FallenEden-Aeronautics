package dev.simulated_team.simulated.content.blocks.gimbal_sensor;

import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.multiloader.CommonRedstoneBlock;
import net.minecraft.class_1269;
import net.minecraft.class_1750;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2415;
import net.minecraft.class_2470;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2769;
import net.minecraft.class_3726;
import net.minecraft.class_8235;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;

public class GimbalSensorBlock extends class_2248 implements IBE<GimbalSensorBlockEntity>, IWrenchable, CommonRedstoneBlock {
   public static final class_2769<class_2351> HORIZONTAL_AXIS = class_2741.field_12529;

   public GimbalSensorBlock(class_2251 pProperties) {
      super(pProperties);
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{HORIZONTAL_AXIS});
      super.method_9515(builder);
   }

   public class_2680 method_9605(class_1750 context) {
      return (class_2680)this.method_9564().method_11657(HORIZONTAL_AXIS, context.method_8042().method_10170().method_10166());
   }

   public boolean method_9506(class_2680 state) {
      return true;
   }

   public int method_9524(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_2350 side) {
      GimbalSensorBlockEntity be = (GimbalSensorBlockEntity)this.getBlockEntity(pLevel, pPos);
      return be == null ? 0 : be.getPower(side.method_10153());
   }

   @Override
   public boolean commonCheckWeakPower(class_2680 state, class_8235 level, class_2338 pos, class_2350 side) {
      return false;
   }

   @Override
   public boolean commonConnectRedstone(class_2680 state, class_1922 level, class_2338 pos, @Nullable class_2350 direction) {
      return direction != null;
   }

   public Class<GimbalSensorBlockEntity> getBlockEntityClass() {
      return GimbalSensorBlockEntity.class;
   }

   public class_2591<? extends GimbalSensorBlockEntity> getBlockEntityType() {
      return (class_2591<? extends GimbalSensorBlockEntity>)SimBlockEntityTypes.GIMBAL_SENSOR.get();
   }

   public class_2680 method_9598(class_2680 state, class_2470 rot) {
      class_2351 axis = (class_2351)state.method_11654(HORIZONTAL_AXIS);
      return (class_2680)state.method_11657(HORIZONTAL_AXIS, rot.method_10503(class_2350.method_10156(class_2352.field_11056, axis)).method_10166());
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 ctx) {
      return SimBlockShapes.GIMBAL_SENSOR;
   }

   public class_2680 method_9569(class_2680 state, class_2415 mirrorIn) {
      return state;
   }

   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      class_1269 result = super.onWrenched(state, context);
      if (result == class_1269.field_5812 && context.method_8045().method_8321(context.method_8037()) instanceof GimbalSensorBlockEntity be) {
         be.randomNudge();
      }

      return result;
   }
}
