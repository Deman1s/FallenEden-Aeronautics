package dev.simulated_team.simulated.content.blocks.torsion_spring;

import com.simibubi.create.content.kinetics.base.DirectionalKineticBlock;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.api.IDirectionalAnalogOutput;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import net.minecraft.class_1750;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_4538;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class TorsionSpringBlock
   extends DirectionalKineticBlock
   implements IBE<TorsionSpringBlockEntity>,
   ExtraKinetics.ExtraKineticsBlock,
   IDirectionalAnalogOutput {
   public static final class_2746 POWERED = class_2741.field_12484;

   public TorsionSpringBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)this.method_9564().method_11657(POWERED, false));
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder.method_11667(new class_2769[]{POWERED}));
   }

   public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
      return face.method_10153() == state.method_11654(FACING);
   }

   public class_2680 method_9605(class_1750 context) {
      return (class_2680)super.method_9605(context).method_11657(POWERED, context.method_8045().method_49803(context.method_8037()));
   }

   protected class_265 method_9530(class_2680 blockState, class_1922 blockGetter, class_2338 blockPos, class_3726 collisionContext) {
      return SimBlockShapes.TORSION_SPRING.get((class_2350)blockState.method_11654(FACING));
   }

   protected void method_9612(class_2680 blockState, class_1937 level, class_2338 blockPos, class_2248 block, class_2338 blockPos2, boolean bl) {
      super.method_9612(blockState, level, blockPos, block, blockPos2, bl);
      boolean signal = level.method_49803(blockPos);
      if (signal != (Boolean)blockState.method_11654(POWERED)) {
         level.method_8652(blockPos, (class_2680)blockState.method_11657(POWERED, signal), 2);
         this.withBlockEntityDo(level, blockPos, TorsionSpringBlockEntity::onSignalChanged);
      }
   }

   protected boolean method_9498(class_2680 blockState) {
      return ((class_2350)blockState.method_11654(FACING)).method_10166().method_10179();
   }

   @Override
   public int getAnalogOutputSignalFrom(class_2680 blockState, class_1937 level, class_2338 blockPos, class_2350 dir) {
      class_2350 facing = (class_2350)blockState.method_11654(FACING);
      TorsionSpringBlockEntity be = (TorsionSpringBlockEntity)this.getBlockEntity(level, blockPos);
      float frac = class_3532.method_15363(be.getAngle() / be.angleInput.getValue(), -1.0F, 1.0F);
      if (Math.abs(be.getAngle()) < 0.99) {
         return 0;
      } else {
         int value = (int)(
            (frac < 0.0F ? Math.floor(frac * 15.0F) : Math.ceil(frac * 15.0F)) * (facing.method_10148() != 1 && facing.method_10165() != 1 ? 1 : -1)
         );
         if (facing.method_10170() == dir && value > 0) {
            return value;
         } else {
            return facing.method_10160() == dir && value < 0 ? -value : 0;
         }
      }
   }

   public class_2351 getRotationAxis(class_2680 state) {
      return ((class_2350)state.method_11654(FACING)).method_10166();
   }

   public Class<TorsionSpringBlockEntity> getBlockEntityClass() {
      return TorsionSpringBlockEntity.class;
   }

   public class_2591<? extends TorsionSpringBlockEntity> getBlockEntityType() {
      return (class_2591<? extends TorsionSpringBlockEntity>)SimBlockEntityTypes.TORSION_SPRING.get();
   }

   @Override
   public IRotate getExtraKineticsRotationConfiguration() {
      return TorsionSpringBlockEntity.Output.CONFIG;
   }
}
