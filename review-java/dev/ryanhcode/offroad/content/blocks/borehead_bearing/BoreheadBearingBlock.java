package dev.ryanhcode.offroad.content.blocks.borehead_bearing;

import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.kinetics.base.DirectionalAxisKineticBlock;
import com.simibubi.create.foundation.block.IBE;
import dev.ryanhcode.offroad.data.OffroadLang;
import dev.ryanhcode.offroad.index.OffroadBlockEntityTypes;
import dev.simulated_team.simulated.api.CustomStressImpactTooltipProvider;
import dev.simulated_team.simulated.index.SimBlockMovementChecks;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.createmod.catnip.lang.LangBuilder;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_9062;
import net.minecraft.class_4970.class_2251;

public class BoreheadBearingBlock extends DirectionalAxisKineticBlock implements IWrenchable, IBE<BoreheadBearingBlockEntity>, CustomStressImpactTooltipProvider {
   private static final ObjectList<class_2338> TEMP_POSITIONS = new ObjectArrayList();

   public BoreheadBearingBlock(class_2251 properties) {
      super(properties);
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
            this.withBlockEntityDo(level, pos, be -> {
               if (be.isRunning()) {
                  be.startDisassemblySlowdown();
               } else {
                  be.setAssembleNextTick(true);
               }
            });
            return class_9062.field_47728;
         }
      } else {
         return class_9062.field_47731;
      }
   }

   public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
      return super.hasShaftTowards(world, pos, state, face);
   }

   public Class<BoreheadBearingBlockEntity> getBlockEntityClass() {
      return BoreheadBearingBlockEntity.class;
   }

   public class_2591<? extends BoreheadBearingBlockEntity> getBlockEntityType() {
      return (class_2591<? extends BoreheadBearingBlockEntity>)OffroadBlockEntityTypes.BOREHEAD_BEARING.get();
   }

   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      class_1269 resultType = super.onWrenched(state, context);
      if (!context.method_8045().field_9236 && resultType.method_23665()) {
         class_2586 be = context.method_8045().method_8321(context.method_8037());
         if (be instanceof BoreheadBearingBlockEntity
            && context.method_8045().method_8320(context.method_8037()).method_11654(FACING) != state.method_11654(FACING)) {
            ((BoreheadBearingBlockEntity)be).disassemble();
         }
      }

      return resultType;
   }

   @Override
   public LangBuilder getCustomImpactLang() {
      return OffroadLang.translate("tooltip.borehead_bearing_stress");
   }

   @Override
   public int getBarLength() {
      return 4;
   }

   @Override
   public int getFilledBarLength() {
      return 4;
   }

   static {
      SimBlockMovementChecks.registerAdditionalBlocks((blockState, level, blockPos, set) -> {
         TEMP_POSITIONS.clear();
         if (blockState.method_26204() instanceof BoreheadBearingBlock) {
            TEMP_POSITIONS.addFirst(blockPos.method_10093((class_2350)blockState.method_11654(FACING)));
         }

         return TEMP_POSITIONS;
      });
   }
}
