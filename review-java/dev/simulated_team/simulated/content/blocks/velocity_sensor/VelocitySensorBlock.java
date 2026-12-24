package dev.simulated_team.simulated.content.blocks.velocity_sensor;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.content.blocks.util.AbstractDirectionalAxisBlock;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.multiloader.CommonRedstoneBlock;
import net.minecraft.class_1750;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2318;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2758;
import net.minecraft.class_2769;
import net.minecraft.class_3726;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class VelocitySensorBlock extends AbstractDirectionalAxisBlock implements IBE<VelocitySensorBlockEntity>, CommonRedstoneBlock {
   public static final MapCodec<VelocitySensorBlock> CODEC = method_54094(VelocitySensorBlock::new);
   public static class_2758 POWERED = class_2758.method_11867("powered", 0, 2);
   private static final VelocitySensorShaper VELOCITY_SENSOR = VelocitySensorShaper.make();

   public VelocitySensorBlock(class_2251 properties) {
      super(properties);
   }

   protected MapCodec<? extends class_2318> method_53969() {
      return CODEC;
   }

   @Nullable
   @Override
   public class_2680 method_9605(class_1750 context) {
      return (class_2680)super.method_9605(context).method_11657(POWERED, 0);
   }

   protected int method_9524(@NotNull class_2680 blockState, class_1922 blockGetter, class_2338 blockPos, class_2350 direction) {
      int powered = (Integer)blockState.method_11654(POWERED);
      if (powered == 0) {
         return 0;
      } else {
         class_2350 positiveDir = getDirectionOfAxis(blockState);
         if (powered == 2) {
            positiveDir = positiveDir.method_10153();
         }

         if (direction != positiveDir) {
            return 0;
         } else {
            int power = 0;
            if (blockState.method_31709()) {
               power = ((VelocitySensorBlockEntity)blockGetter.method_8321(blockPos)).getRedstoneStrength();
            }

            return power;
         }
      }
   }

   protected int method_9603(class_2680 state, class_1922 level, class_2338 pos, class_2350 direction) {
      class_2350 facing = (class_2350)state.method_11654(field_10927);
      if (!facing.method_10166().method_10179()) {
         return 0;
      } else if (facing.method_10166() == class_2350.field_11034.method_10166() && !(Boolean)state.method_11654(AXIS_ALONG_FIRST_COORDINATE)) {
         return 0;
      } else {
         return facing.method_10166() == class_2350.field_11043.method_10166() && state.method_11654(AXIS_ALONG_FIRST_COORDINATE)
            ? 0
            : this.method_9524(state, level, pos, direction);
      }
   }

   @Override
   public boolean commonConnectRedstone(class_2680 state, class_1922 level, class_2338 pos, @Nullable class_2350 direction) {
      return direction != null && getAxis(state) == direction.method_10166();
   }

   protected boolean method_9506(class_2680 blockState) {
      return true;
   }

   @Override
   protected void method_9515(class_2690<class_2248, class_2680> pBuilder) {
      super.method_9515(pBuilder.method_11667(new class_2769[]{POWERED}));
   }

   public Class<VelocitySensorBlockEntity> getBlockEntityClass() {
      return VelocitySensorBlockEntity.class;
   }

   public class_2591<? extends VelocitySensorBlockEntity> getBlockEntityType() {
      return (class_2591<? extends VelocitySensorBlockEntity>)SimBlockEntityTypes.VELOCITY_SENSOR.get();
   }

   public class_265 method_9530(class_2680 state, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return VELOCITY_SENSOR.get((class_2350)state.method_11654(field_10927), (Boolean)state.method_11654(AXIS_ALONG_FIRST_COORDINATE));
   }
}
