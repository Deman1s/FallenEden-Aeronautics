package dev.simulated_team.simulated.content.blocks.redstone.redstone_accumulator;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.content.redstone.diodes.AbstractDiodeBlock;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.multiloader.CommonRedstoneBlock;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2312;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2390;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_5819;
import net.minecraft.class_9062;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

public class RedstoneAccumulatorBlock extends AbstractDiodeBlock implements IBE<RedstoneAccumulatorBlockEntity>, CommonRedstoneBlock {
   public static final MapCodec<RedstoneAccumulatorBlock> CODEC = method_54094(RedstoneAccumulatorBlock::new);
   public static class_2746 POWERING = class_2746.method_11825("powering");
   public static class_2746 SIDE_POWERED = class_2746.method_11825("side_powered");
   public static class_2746 INVERTED = class_2741.field_12501;

   public RedstoneAccumulatorBlock(class_2251 builder) {
      super(builder);
      this.method_9590(
         (class_2680)((class_2680)((class_2680)((class_2680)this.method_9564().method_11657(field_10911, false)).method_11657(SIDE_POWERED, false))
               .method_11657(POWERING, false))
            .method_11657(INVERTED, false)
      );
   }

   protected MapCodec<? extends class_2312> method_53969() {
      return CODEC;
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{field_11177, field_10911, SIDE_POWERED, POWERING, INVERTED});
   }

   protected void method_9998(class_1937 level, class_2338 pos, class_2680 state) {
      super.method_9998(level, pos, state);
      level.method_8652(pos, this.getUpdatedBlockstate(pos, state, level), 2);
   }

   public void method_9588(class_2680 state, class_3218 level, class_2338 pos, class_5819 random) {
   }

   public Class<RedstoneAccumulatorBlockEntity> getBlockEntityClass() {
      return RedstoneAccumulatorBlockEntity.class;
   }

   public class_2591<? extends RedstoneAccumulatorBlockEntity> getBlockEntityType() {
      return (class_2591<? extends RedstoneAccumulatorBlockEntity>)SimBlockEntityTypes.REDSTONE_ACCUMULATOR.get();
   }

   public class_2680 getUpdatedBlockstate(class_2338 pos, class_2680 state, class_1937 level) {
      class_2350 facing = ((class_2350)state.method_11654(field_11177)).method_10153();
      class_2338 offset = pos.method_10093(facing.method_10153());
      class_2338 leftSide = pos.method_10081(facing.method_10160().method_10163());
      class_2338 rightSide = pos.method_10081(facing.method_10170().method_10163());
      boolean leftSignal = level.method_49808(leftSide, facing.method_10170().method_10153()) > 0;
      boolean rightSignal = level.method_49808(rightSide, facing.method_10160().method_10153()) > 0;
      boolean backSignal = level.method_49808(offset, facing.method_10153()) > 0;
      boolean sideSignal = leftSignal || rightSignal;
      boolean frontSignal = this.method_9993(level, pos, state) > 0;
      return (class_2680)((class_2680)((class_2680)state.method_11657(SIDE_POWERED, sideSignal)).method_11657(field_10911, backSignal))
         .method_11657(POWERING, frontSignal);
   }

   public int method_9524(class_2680 state, class_1922 level, class_2338 pos, class_2350 dir) {
      return state.method_11654(field_11177) == dir ? this.method_9993(level, pos, state) : 0;
   }

   protected class_9062 method_55765(
      class_1799 itemStack,
      class_2680 blockState,
      class_1937 level,
      class_2338 blockPos,
      class_1657 player,
      class_1268 interactionHand,
      class_3965 blockHitResult
   ) {
      level.method_8652(blockPos, this.getUpdatedBlockstate(blockPos, (class_2680)blockState.method_28493(INVERTED), level), 2);
      level.method_8452(blockPos, blockState.method_26204());
      float f = !blockState.method_11654(INVERTED) ? 0.6F : 0.5F;
      level.method_8396(null, blockPos, class_3417.field_14962, class_3419.field_15245, 0.3F, f);
      return class_9062.field_47728;
   }

   @Override
   public boolean commonConnectRedstone(class_2680 state, class_1922 level, class_2338 pos, @Nullable class_2350 direction) {
      return direction != null;
   }

   protected int method_9993(class_1922 pLevel, class_2338 pPos, class_2680 pState) {
      RedstoneAccumulatorBlockEntity be = (RedstoneAccumulatorBlockEntity)pLevel.method_8321(pPos);
      if (be != null) {
         return pState.method_11654(INVERTED) ? 15 - be.outputSignal : be.outputSignal;
      } else {
         return 0;
      }
   }

   protected int method_9992(class_2680 state) {
      return 0;
   }

   public void method_9496(class_2680 pState, class_1937 pLevel, class_2338 pPos, class_5819 pRandom) {
      this.withBlockEntityDo(pLevel, pPos, be -> {
         if (((Boolean)pState.method_11654(field_10911) || be.outputSignal > 0) && pRandom.method_43057() < 0.25F) {
            addParticles(pState, pLevel, pPos, 1.0F);
         }
      });
   }

   private static void addParticles(class_2680 state, class_1936 level, class_2338 pos, float alpha) {
      level.method_8406(
         new class_2390(new Vector3f(1.0F, 0.0F, 0.0F), alpha), pos.method_10263() + 0.5F, pos.method_10264() + 0.5F, pos.method_10260() + 0.5F, 0.0, 0.0, 0.0
      );
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return SimBlockShapes.REDSTONE_ACCUMULATOR;
   }
}
