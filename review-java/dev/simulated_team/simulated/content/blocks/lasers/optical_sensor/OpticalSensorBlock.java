package dev.simulated_team.simulated.content.blocks.lasers.optical_sensor;

import com.simibubi.create.content.redstone.DirectedDirectionalBlock;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.multiloader.CommonRedstoneBlock;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2738;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3965;
import net.minecraft.class_8235;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.NotNull;

public class OpticalSensorBlock extends DirectedDirectionalBlock implements IBE<OpticalSensorBlockEntity>, CommonRedstoneBlock {
   public static final class_2746 POWERED = class_2741.field_12484;

   public OpticalSensorBlock(class_2251 properties) {
      super(properties);
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{POWERED});
      super.method_9515(builder);
   }

   protected class_9062 method_55765(
      class_1799 stack, class_2680 state, class_1937 level, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hitResult
   ) {
      if (level.method_8321(pos) instanceof OpticalSensorBlockEntity be && be.tryApplyDye(stack)) {
         level.method_8486(pos.method_10263(), pos.method_10264(), pos.method_10260(), class_3417.field_28391, class_3419.field_15248, 0.3F, 1.0F, false);
         return class_9062.field_47728;
      } else {
         return super.method_55765(stack, state, level, pos, player, hand, hitResult);
      }
   }

   public class_2680 method_9605(class_1750 context) {
      class_2680 state = this.method_9564();
      class_2350 facing = context.method_7715();
      class_2350 preferredFacing = context.method_8036() != null && context.method_8036().method_21749() ? facing : facing.method_10153();
      if (preferredFacing.method_10166() == class_2351.field_11052) {
         state = (class_2680)state.method_11657(TARGET, preferredFacing == class_2350.field_11036 ? class_2738.field_12473 : class_2738.field_12475);
         preferredFacing = context.method_8042().method_10153();
      }

      return (class_2680)((class_2680)state.method_11657(field_11177, preferredFacing)).method_11657(POWERED, false);
   }

   @Override
   public boolean commonConnectRedstone(class_2680 state, class_1922 world, class_2338 pos, class_2350 side) {
      return side != ((class_2350)state.method_11654(field_11177)).method_10153();
   }

   public void method_9536(class_2680 state, @NotNull class_1937 level, @NotNull class_2338 pos, @NotNull class_2680 newState, boolean isMoving) {
      if (state.method_31709() && state.method_26204() != newState.method_26204()) {
         IBE.onRemove(state, level, pos, newState);
         level.method_8544(pos);
      }
   }

   public boolean method_9506(class_2680 state) {
      return (Boolean)state.method_11654(POWERED);
   }

   @Override
   public boolean commonCheckWeakPower(class_2680 state, class_8235 level, class_2338 pos, class_2350 side) {
      return false;
   }

   public int method_9524(@NotNull class_2680 blockState, class_1922 blockAccess, class_2338 pos, class_2350 side) {
      OpticalSensorBlockEntity be = (OpticalSensorBlockEntity)blockAccess.method_8321(pos);
      int power = 0;
      if (be != null && this.method_9506(blockState) && side != ((class_2350)blockState.method_11654(field_11177)).method_10153()) {
         power = Math.round((be.getRaycastLength() - be.getRayDistance()) * (15.0F / be.getRaycastLength()));
      }

      return power;
   }

   public Class<OpticalSensorBlockEntity> getBlockEntityClass() {
      return OpticalSensorBlockEntity.class;
   }

   public class_2591<? extends OpticalSensorBlockEntity> getBlockEntityType() {
      return (class_2591<? extends OpticalSensorBlockEntity>)SimBlockEntityTypes.OPTICAL_SENSOR.get();
   }
}
