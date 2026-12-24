package dev.simulated_team.simulated.content.blocks.lasers.laser_sensor;

import com.simibubi.create.content.redstone.DirectedDirectionalBlock;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.multiloader.CommonRedstoneBlock;
import net.minecraft.class_1750;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2738;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_8235;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;

public class LaserSensorBlock extends DirectedDirectionalBlock implements IBE<LaserSensorBlockEntity>, CommonRedstoneBlock {
   public static final class_2746 POWERED = class_2741.field_12484;

   public LaserSensorBlock(class_2251 props) {
      super(props);
   }

   protected void method_9515(class_2690<class_2248, class_2680> pBuilder) {
      super.method_9515(pBuilder.method_11667(new class_2769[]{POWERED}));
   }

   public class_2680 method_9605(class_1750 context) {
      class_2680 state = this.method_9564();
      class_2350 facing = context.method_7715();
      class_2350 preferredFacing = context.method_8036() != null && context.method_8036().method_21749() ? facing : facing.method_10153();
      if (preferredFacing.method_10166() == class_2351.field_11052) {
         state = (class_2680)state.method_11657(TARGET, preferredFacing == class_2350.field_11036 ? class_2738.field_12473 : class_2738.field_12475);
         preferredFacing = context.method_8042();
      }

      return (class_2680)((class_2680)state.method_11657(field_11177, preferredFacing)).method_11657(POWERED, false);
   }

   public int method_9524(class_2680 pState, class_1922 level, class_2338 pos, class_2350 pDirection) {
      int power = 0;
      LaserSensorBlockEntity blockEntity = (LaserSensorBlockEntity)this.getBlockEntity(level, pos);
      if (blockEntity != null) {
         power = Math.max(0, Math.min(15, blockEntity.currentPower));
      }

      return power;
   }

   public boolean method_9506(class_2680 state) {
      return true;
   }

   @Override
   public boolean commonCheckWeakPower(class_2680 state, class_8235 level, class_2338 pos, class_2350 side) {
      return false;
   }

   @Override
   public boolean commonConnectRedstone(class_2680 state, class_1922 level, class_2338 pos, @Nullable class_2350 direction) {
      return direction == null ? false : direction != ((class_2350)state.method_11654(field_11177)).method_10153();
   }

   public Class<LaserSensorBlockEntity> getBlockEntityClass() {
      return LaserSensorBlockEntity.class;
   }

   public class_2591<? extends LaserSensorBlockEntity> getBlockEntityType() {
      return (class_2591<? extends LaserSensorBlockEntity>)SimBlockEntityTypes.LASER_SENSOR.get();
   }
}
