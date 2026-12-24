package dev.simulated_team.simulated.content.blocks.throttle_lever;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimClickInteractions;
import dev.simulated_team.simulated.multiloader.CommonRedstoneBlock;
import net.minecraft.class_10;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2341;
import net.minecraft.class_2350;
import net.minecraft.class_2390;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2738;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_5819;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

public class ThrottleLeverBlock extends class_2341 implements IBE<ThrottleLeverBlockEntity>, IWrenchable, CommonRedstoneBlock {
   public static MapCodec<ThrottleLeverBlock> CODEC = method_54094(ThrottleLeverBlock::new);
   public static class_2746 INVERTED = class_2746.method_11825("inverted");

   public ThrottleLeverBlock(class_2251 builder) {
      super(builder);
      this.method_9590((class_2680)this.method_9564().method_11657(INVERTED, false));
   }

   private static void addParticles(class_2680 state, class_1936 level, class_2338 pos, float alpha) {
      class_2350 direction = ((class_2350)state.method_11654(field_11177)).method_10153();
      class_2350 direction1 = method_10119(state).method_10153();
      double d0 = pos.method_10263() + 0.5 + 0.1 * direction.method_10148() + 0.2 * direction1.method_10148();
      double d1 = pos.method_10264() + 0.5 + 0.1 * direction.method_10164() + 0.2 * direction1.method_10164();
      double d2 = pos.method_10260() + 0.5 + 0.1 * direction.method_10165() + 0.2 * direction1.method_10165();
      level.method_8406(new class_2390(new Vector3f(1.0F, 0.0F, 0.0F), alpha), d0, d1, d2, 0.0, 0.0, 0.0);
   }

   static void updateNeighbors(class_2680 state, class_1937 world, class_2338 pos) {
      world.method_8452(pos, state.method_26204());
      world.method_8452(pos.method_10093(method_10119(state).method_10153()), state.method_26204());
   }

   protected MapCodec<? extends class_2341> method_53969() {
      return CODEC;
   }

   protected class_1269 method_55766(class_2680 state, class_1937 level, class_2338 pos, class_1657 player, class_3965 hitResult) {
      if (AllItems.WRENCH.isIn(player.method_6047())) {
         return class_1269.field_5811;
      } else if (level.field_9236 && player.method_7340()) {
         addParticles(state, level, pos, 1.0F);
         return this.onBlockEntityUseItemOn(level, pos, be -> {
            if (!SimClickInteractions.THROTTLE_LEVER_MANAGER.isActive()) {
               SimClickInteractions.THROTTLE_LEVER_MANAGER.startHold(level, player, pos);
               return class_9062.field_47728;
            } else {
               return class_9062.field_47733;
            }
         }).method_55645();
      } else {
         return class_1269.field_21466;
      }
   }

   @Override
   public boolean commonConnectRedstone(class_2680 state, class_1922 level, class_2338 pos, @Nullable class_2350 direction) {
      return direction != null;
   }

   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      class_1937 level = context.method_8045();
      if (level.field_9236) {
         return class_1269.field_5812;
      } else {
         class_2338 pos = context.method_8037();
         int signal = this.method_9524(state, level, pos, context.method_8038());
         addParticles(state, level, pos, 1.0F);
         level.method_8652(pos, (class_2680)state.method_28493(INVERTED), 2);
         this.withBlockEntityDo(level, pos, be -> be.setSignal(state.method_11654(INVERTED) ? 15 - signal : signal));
         return class_1269.field_5812;
      }
   }

   public int method_9524(class_2680 blockState, class_1922 blockAccess, class_2338 pos, class_2350 side) {
      return this.getBlockEntityOptional(blockAccess, pos).map(al -> al.state).orElse(0);
   }

   public boolean method_9506(class_2680 state) {
      return true;
   }

   public int method_9603(class_2680 blockState, class_1922 blockAccess, class_2338 pos, class_2350 side) {
      return method_10119(blockState) == side ? this.method_9524(blockState, blockAccess, pos, side) : 0;
   }

   public void method_9496(class_2680 pState, class_1937 pLevel, class_2338 pPos, class_5819 pRandom) {
      this.withBlockEntityDo(pLevel, pPos, be -> {
         if (be.state != 0 && pRandom.method_43057() < 0.25F) {
            addParticles(pState, pLevel, pPos, 0.5F);
         }
      });
   }

   public void method_9536(class_2680 state, class_1937 level, class_2338 pos, class_2680 newState, boolean isMoving) {
      if (!isMoving && state.method_26204() != newState.method_26204()) {
         this.withBlockEntityDo(level, pos, be -> {
            if (be.state != 0) {
               updateNeighbors(state, level, pos);
            }

            level.method_8544(pos);
         });
      }
   }

   public class_265 method_9530(class_2680 state, class_1922 level, class_2338 pos, class_3726 context) {
      return state.method_11654(field_11007) != class_2738.field_12471
            && ((class_2350)state.method_11654(field_11177)).method_10166() == class_2351.field_11048
         ? SimBlockShapes.THROTTLE_LEVER_SWAP.get(method_10119(state))
         : SimBlockShapes.THROTTLE_LEVER.get(method_10119(state));
   }

   public class_265 getHandleShape(class_2680 state) {
      return state.method_11654(field_11007) != class_2738.field_12471
            && ((class_2350)state.method_11654(field_11177)).method_10166() == class_2351.field_11048
         ? SimBlockShapes.THROTTLE_LEVER_HANDLE_SWAP.get(method_10119(state))
         : SimBlockShapes.THROTTLE_LEVER_HANDLE.get(method_10119(state));
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder.method_11667(new class_2769[]{field_11177, field_11007, INVERTED}));
   }

   public Class<ThrottleLeverBlockEntity> getBlockEntityClass() {
      return ThrottleLeverBlockEntity.class;
   }

   public class_2591<? extends ThrottleLeverBlockEntity> getBlockEntityType() {
      return (class_2591<? extends ThrottleLeverBlockEntity>)SimBlockEntityTypes.THROTTLE_LEVER.get();
   }

   protected boolean method_9516(class_2680 blockState, class_10 pathComputationType) {
      return false;
   }
}
