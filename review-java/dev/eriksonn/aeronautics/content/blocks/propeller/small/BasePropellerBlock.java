package dev.eriksonn.aeronautics.content.blocks.propeller.small;

import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.kinetics.base.DirectionalKineticBlock;
import com.simibubi.create.foundation.block.IBE;
import dev.eriksonn.aeronautics.index.AeroBlockShapes;
import net.minecraft.class_1269;
import net.minecraft.class_1750;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3726;
import net.minecraft.class_4538;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public abstract class BasePropellerBlock extends DirectionalKineticBlock implements IWrenchable, IBE<BasePropellerBlockEntity> {
   public static final class_2746 REVERSED = class_2746.method_11825("reversed");

   public BasePropellerBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)((class_2680)this.method_9595().method_11664()).method_11657(REVERSED, false));
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{REVERSED});
      super.method_9515(builder);
   }

   public class_2680 method_9605(class_1750 context) {
      class_2350 preferredFacing = this.getPreferredFacing(context);
      if (preferredFacing == null) {
         preferredFacing = context.method_8038().method_10153();
      }

      return (class_2680)this.method_9564()
         .method_11657(FACING, context.method_8036() != null && context.method_8036().method_5715() ? preferredFacing : preferredFacing.method_10153());
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return AeroBlockShapes.PROPELLER.get((class_2350)pState.method_11654(FACING));
   }

   public class_2351 getRotationAxis(class_2680 state) {
      return ((class_2350)state.method_11654(FACING)).method_10166();
   }

   public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
      return face == ((class_2350)state.method_11654(FACING)).method_10153();
   }

   public Class<BasePropellerBlockEntity> getBlockEntityClass() {
      return BasePropellerBlockEntity.class;
   }

   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      class_243 diff = context.method_17698().method_1020(context.method_8037().method_46558());
      class_2350 facing = (class_2350)state.method_11654(FACING);
      class_2382 normal = facing.method_10163();
      if (context.method_8038() != facing && !(diff.method_1026(new class_243(normal.method_10263(), normal.method_10264(), normal.method_10260())) > 0.0)) {
         return super.onWrenched(state, context);
      } else {
         state = (class_2680)state.method_28493(REVERSED);
         context.method_8045().method_8652(context.method_8037(), state, 3);
         this.playRotateSound(context.method_8045(), context.method_8037());
         return class_1269.field_5812;
      }
   }
}
