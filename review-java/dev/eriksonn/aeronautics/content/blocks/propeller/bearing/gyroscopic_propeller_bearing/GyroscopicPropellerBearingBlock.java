package dev.eriksonn.aeronautics.content.blocks.propeller.bearing.gyroscopic_propeller_bearing;

import com.simibubi.create.content.contraptions.bearing.BearingBlock;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.IBE;
import dev.eriksonn.aeronautics.data.AeroLang;
import dev.eriksonn.aeronautics.index.AeroBlockEntityTypes;
import dev.eriksonn.aeronautics.index.AeroBlockShapes;
import dev.simulated_team.simulated.api.CustomStressImpactTooltipProvider;
import net.createmod.catnip.lang.LangBuilder;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_9062;
import net.minecraft.class_4970.class_2251;

public class GyroscopicPropellerBearingBlock
   extends BearingBlock
   implements IWrenchable,
   IBE<GyroscopicPropellerBearingBlockEntity>,
   CustomStressImpactTooltipProvider {
   public GyroscopicPropellerBearingBlock(class_2251 properties) {
      super(properties);
   }

   @Override
   public LangBuilder getCustomImpactLang() {
      return AeroLang.translate("propeller.sails");
   }

   @Override
   public int getBarLength() {
      return 3;
   }

   @Override
   public int getFilledBarLength() {
      return 3;
   }

   protected class_9062 method_55765(
      class_1799 stack, class_2680 state, class_1937 level, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hitResult
   ) {
      if (!player.method_7294()) {
         return class_9062.field_47733;
      } else if (player.method_5715()) {
         return class_9062.field_47733;
      } else if (stack.method_7960()) {
         if (level.field_9236) {
            return class_9062.field_47728;
         } else {
            this.withBlockEntityDo(level, pos, te -> {
               if (te.isRunning()) {
                  te.startDisassemblySlowdown();
               } else {
                  te.setAssembleNextTick(true);
               }
            });
            return class_9062.field_47728;
         }
      } else {
         return class_9062.field_47731;
      }
   }

   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      class_1269 result = super.onWrenched(state, context);
      class_1937 level = context.method_8045();
      if (level.field_9236 && result.method_23665()) {
         class_2680 newState = this.getRotatedBlockState(state, context.method_8038());
         level.method_8652(context.method_8037(), newState, 2);
         this.withBlockEntityDo(context.method_8045(), context.method_8037(), be -> be.forceTilt(newState));
      }

      return result;
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 ctx) {
      return AeroBlockShapes.PROPELLER_BEARING.get((class_2350)pState.method_11654(FACING));
   }

   public Class<GyroscopicPropellerBearingBlockEntity> getBlockEntityClass() {
      return GyroscopicPropellerBearingBlockEntity.class;
   }

   public class_2591<? extends GyroscopicPropellerBearingBlockEntity> getBlockEntityType() {
      return (class_2591<? extends GyroscopicPropellerBearingBlockEntity>)AeroBlockEntityTypes.GYROSCOPIC_PROPELLER_BEARING.get();
   }
}
