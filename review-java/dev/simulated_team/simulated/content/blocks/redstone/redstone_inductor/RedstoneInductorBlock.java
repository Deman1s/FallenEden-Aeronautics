package dev.simulated_team.simulated.content.blocks.redstone.redstone_inductor;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.AllItems;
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
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2312;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2390;
import net.minecraft.class_2457;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_5819;
import net.minecraft.class_9062;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.joml.Vector3f;

public class RedstoneInductorBlock extends AbstractDiodeBlock implements IBE<RedstoneInductorBlockEntity>, CommonRedstoneBlock {
   public static final MapCodec<RedstoneInductorBlock> CODEC = method_54094(RedstoneInductorBlock::new);
   public static final class_2746 INVERTED = class_2746.method_11825("inverted");

   public RedstoneInductorBlock(class_2251 builder) {
      super(builder);
      this.method_9590((class_2680)((class_2680)this.method_9564().method_11657(INVERTED, false)).method_11657(field_10911, false));
   }

   protected MapCodec<? extends class_2312> method_53969() {
      return CODEC;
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
      return this.toggle(level, blockPos, blockState, player, interactionHand);
   }

   public class_9062 toggle(class_1937 pLevel, class_2338 pPos, class_2680 pState, class_1657 player, class_1268 pHand) {
      if (!player.method_7294()) {
         return class_9062.field_47731;
      } else if (player.method_5715()) {
         return class_9062.field_47731;
      } else if (AllItems.WRENCH.isIn(player.method_5998(pHand))) {
         return class_9062.field_47731;
      } else if (pLevel.field_9236) {
         addParticles(pState, pLevel, pPos, 1.0F);
         return class_9062.field_47728;
      } else {
         pLevel.method_8652(pPos, (class_2680)pState.method_28493(INVERTED), 3);
         if (pLevel.method_8321(pPos) instanceof RedstoneInductorBlockEntity be) {
            be.updateSignal();
         }

         pLevel.method_8396(null, pPos, class_3417.field_14962, class_3419.field_15245, 0.3F, !pState.method_11654(INVERTED) ? 0.6F : 0.5F);
         return class_9062.field_47728;
      }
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

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{field_10911, INVERTED, field_11177});
   }

   @Override
   public boolean commonConnectRedstone(class_2680 state, class_1922 world, class_2338 pos, class_2350 side) {
      return side == null ? false : side.method_10166() == ((class_2350)state.method_11654(field_11177)).method_10166();
   }

   protected int method_9992(class_2680 pState) {
      return 0;
   }

   public int getBackSignal(class_1937 level, class_2338 pos, class_2680 state) {
      class_2350 direction = (class_2350)state.method_11654(field_11177);
      class_2338 blockpos = pos.method_10093(direction);
      return Math.max(
         level.method_49808(blockpos, direction), state.method_27852(class_2246.field_10091) ? (Integer)state.method_11654(class_2457.field_11432) : 0
      );
   }

   protected int method_9993(class_1922 level, class_2338 pos, class_2680 state) {
      RedstoneInductorBlockEntity be = (RedstoneInductorBlockEntity)level.method_8321(pos);

      assert be != null;

      boolean inverted = (Boolean)state.method_11654(INVERTED);
      return inverted ? 15 - be.outputSignal : be.outputSignal;
   }

   public int method_9524(class_2680 state, class_1922 blockGetter, class_2338 pos, class_2350 side) {
      return state.method_11654(field_11177) == side ? this.method_9993(blockGetter, pos, state) : 0;
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return SimBlockShapes.REDSTONE_INDUCTOR.get((class_2350)pState.method_11654(field_11177));
   }

   public Class<RedstoneInductorBlockEntity> getBlockEntityClass() {
      return RedstoneInductorBlockEntity.class;
   }

   public class_2591<? extends RedstoneInductorBlockEntity> getBlockEntityType() {
      return (class_2591<? extends RedstoneInductorBlockEntity>)SimBlockEntityTypes.REDSTONE_INDUCTOR.get();
   }
}
