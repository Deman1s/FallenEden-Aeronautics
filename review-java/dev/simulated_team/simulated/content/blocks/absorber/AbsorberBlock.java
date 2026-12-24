package dev.simulated_team.simulated.content.blocks.absorber;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimSoundEvents;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2383;
import net.minecraft.class_2392;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2753;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_9062;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class AbsorberBlock extends class_2383 implements IBE<AbsorberBlockEntity>, IWrenchable {
   public static final class_2746 POWERED = class_2741.field_12484;
   public static final class_2746 WET = class_2746.method_11825("wet");
   public static final class_2753 HORIZONTAL_FACING = class_2741.field_12481;
   public static final MapCodec<AbsorberBlock> CODEC = method_54094(AbsorberBlock::new);

   public AbsorberBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)((class_2680)this.method_9564().method_11657(POWERED, false)).method_11657(WET, false));
   }

   protected MapCodec<? extends class_2383> method_53969() {
      return CODEC;
   }

   protected void method_9612(class_2680 state, class_1937 level, class_2338 pos, class_2248 block, class_2338 fromPos, boolean isMoving) {
      if (!level.field_9236) {
         boolean flag = (Boolean)state.method_11654(POWERED);
         if (flag != level.method_49803(pos)) {
            level.method_8652(pos, (class_2680)state.method_28493(POWERED), 2);
         }
      }
   }

   protected class_265 method_9530(class_2680 state, class_1922 level, class_2338 pos, class_3726 context) {
      return SimBlockShapes.EVAPORATOR;
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{HORIZONTAL_FACING, POWERED, WET});
      super.method_9515(builder);
   }

   protected class_9062 method_55765(
      class_1799 stack, class_2680 state, class_1937 level, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hitResult
   ) {
      if (stack.method_31574(class_1802.field_8179) && (Boolean)state.method_11654(POWERED)) {
         level.method_45446(pos, class_3417.field_20614, class_3419.field_15245, 0.8F, 0.9F + 0.2F * level.field_9229.method_43057(), false);
         level.method_45446(pos, SimSoundEvents.ABSORBER_EATS.event(), class_3419.field_15245, 0.33F, 0.8F + 0.2F * level.field_9229.method_43057(), false);
         if (level instanceof class_3218 serverLevel) {
            class_243 mouthPos = pos.method_46558()
               .method_1019(class_243.method_24954(((class_2350)state.method_11654(field_11177)).method_10163()).method_1021(0.5));
            serverLevel.method_14199(
               new class_2392(class_2398.field_11218, stack), mouthPos.field_1352, mouthPos.field_1351, mouthPos.field_1350, 5, 0.0, 0.1, 0.0, 0.01
            );
         }

         stack.method_57008(1, player);
         return class_9062.field_47729;
      } else {
         return super.method_55765(stack, state, level, pos, player, hand, hitResult);
      }
   }

   public class_2680 method_9605(class_1750 pContext) {
      class_2350 dir = pContext.method_8042().method_10153();

      assert pContext.method_8036() != null;

      return (class_2680)this.method_9564().method_11657(HORIZONTAL_FACING, pContext.method_8036().method_5715() ? dir.method_10153() : dir);
   }

   public Class<AbsorberBlockEntity> getBlockEntityClass() {
      return AbsorberBlockEntity.class;
   }

   public class_2591<? extends AbsorberBlockEntity> getBlockEntityType() {
      return null;
   }
}
