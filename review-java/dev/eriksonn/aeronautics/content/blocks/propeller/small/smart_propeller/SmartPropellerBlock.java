package dev.eriksonn.aeronautics.content.blocks.propeller.small.smart_propeller;

import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.kinetics.base.HorizontalAxisKineticBlock;
import com.simibubi.create.foundation.block.IBE;
import dev.eriksonn.aeronautics.content.blocks.propeller.small.BasePropellerBlock;
import dev.eriksonn.aeronautics.index.AeroBlockEntityTypes;
import dev.eriksonn.aeronautics.index.AeroBlockShapes;
import net.minecraft.class_1269;
import net.minecraft.class_1750;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3726;
import net.minecraft.class_4538;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class SmartPropellerBlock extends HorizontalAxisKineticBlock implements IWrenchable, IBE<SmartPropellerBlockEntity> {
   public static final class_2746 REVERSED = BasePropellerBlock.REVERSED;
   public static final class_2746 CEILING = class_2746.method_11825("ceiling");

   public SmartPropellerBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)((class_2680)((class_2680)this.method_9595().method_11664()).method_11657(REVERSED, false)).method_11657(CEILING, false));
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{REVERSED});
      builder.method_11667(new class_2769[]{CEILING});
      super.method_9515(builder);
   }

   public class_2680 method_9605(class_1750 context) {
      class_2680 state = super.method_9605(context);
      class_2351 axis = (class_2351)state.method_11654(HorizontalAxisKineticBlock.HORIZONTAL_AXIS);
      return (class_2680)((class_2680)state.method_11657(
            HorizontalAxisKineticBlock.HORIZONTAL_AXIS, axis == class_2351.field_11048 ? class_2351.field_11051 : class_2351.field_11048
         ))
         .method_11657(CEILING, context.method_8038() == class_2350.field_11033);
   }

   public class_2351 getRotationAxis(class_2680 state) {
      return class_2351.field_11052;
   }

   public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
      return state.method_11654(CEILING) ? face == class_2350.field_11036 : face == class_2350.field_11033;
   }

   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      if (context.method_8038() == (state.method_11654(CEILING) ? class_2350.field_11033 : class_2350.field_11036)) {
         state = (class_2680)state.method_28493(REVERSED);
         context.method_8045().method_8652(context.method_8037(), state, 3);
         this.playRotateSound(context.method_8045(), context.method_8037());
         return class_1269.field_5812;
      } else {
         return super.onWrenched(state, context);
      }
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return pState.method_11654(CEILING)
         ? AeroBlockShapes.SMART_PROPELLER_CEILING.get((class_2351)pState.method_11654(HORIZONTAL_AXIS))
         : AeroBlockShapes.SMART_PROPELLER.get((class_2351)pState.method_11654(HORIZONTAL_AXIS));
   }

   public Class<SmartPropellerBlockEntity> getBlockEntityClass() {
      return SmartPropellerBlockEntity.class;
   }

   public class_2591<? extends SmartPropellerBlockEntity> getBlockEntityType() {
      return (class_2591<? extends SmartPropellerBlockEntity>)AeroBlockEntityTypes.SMART_PROPELLER.get();
   }
}
