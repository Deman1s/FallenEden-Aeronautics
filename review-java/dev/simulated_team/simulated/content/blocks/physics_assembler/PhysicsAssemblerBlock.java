package dev.simulated_team.simulated.content.blocks.physics_assembler;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.kinetics.deployer.DeployerFakePlayer;
import com.simibubi.create.foundation.block.IBE;
import dev.ryanhcode.sable.api.block.BlockSubLevelAssemblyListener;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimClickInteractions;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2341;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2738;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.NotNull;

public class PhysicsAssemblerBlock extends class_2341 implements IBE<PhysicsAssemblerBlockEntity>, IWrenchable, BlockSubLevelAssemblyListener {
   public static final MapCodec<PhysicsAssemblerBlock> CODEC = method_54094(PhysicsAssemblerBlock::new);

   public PhysicsAssemblerBlock(class_2251 properties) {
      super(properties);
   }

   protected boolean method_9558(class_2680 state, class_4538 level, class_2338 pos) {
      return canAttach(level, pos, method_10119(state).method_10153());
   }

   public static boolean canAttach(class_4538 reader, class_2338 pos, class_2350 direction) {
      class_2338 blockpos = pos.method_10093(direction);
      return !reader.method_8320(blockpos).method_26222(reader, pos).method_20538(direction.method_10153()).method_1110();
   }

   protected MapCodec<? extends class_2341> method_53969() {
      return CODEC;
   }

   public Class<PhysicsAssemblerBlockEntity> getBlockEntityClass() {
      return PhysicsAssemblerBlockEntity.class;
   }

   public class_2591<? extends PhysicsAssemblerBlockEntity> getBlockEntityType() {
      return (class_2591<? extends PhysicsAssemblerBlockEntity>)SimBlockEntityTypes.PHYSICS_ASSEMBLER.get();
   }

   @NotNull
   public class_265 method_9530(class_2680 state, @NotNull class_1922 pLevel, @NotNull class_2338 pPos, @NotNull class_3726 pContext) {
      class_2350 facing = (class_2350)state.method_11654(field_11177);

      return switch ((class_2738)state.method_11654(field_11007)) {
         case field_12473 -> SimBlockShapes.PHYSICS_ASSEMBLER_CEILING_OUTLINE.get(facing);
         case field_12475 -> SimBlockShapes.PHYSICS_ASSEMBLER_OUTLINE.get(facing);
         default -> SimBlockShapes.PHYSICS_ASSEMBLER_WALL_OUTLINE.get(facing.method_10153());
      };
   }

   protected class_265 method_9549(class_2680 state, class_1922 level, class_2338 pos, class_3726 context) {
      class_2350 facing = (class_2350)state.method_11654(field_11177);

      return switch ((class_2738)state.method_11654(field_11007)) {
         case field_12473 -> SimBlockShapes.PHYSICS_ASSEMBLER_CEILING_COLLISION.get(facing);
         case field_12475 -> SimBlockShapes.PHYSICS_ASSEMBLER_COLLISION.get(facing);
         default -> SimBlockShapes.PHYSICS_ASSEMBLER_WALL_COLLISION.get(facing.method_10153());
      };
   }

   protected class_1269 method_55766(class_2680 state, class_1937 level, class_2338 pos, class_1657 player, class_3965 hitResult) {
      if (player instanceof DeployerFakePlayer) {
         if (!level.field_9236) {
            this.withBlockEntityDo(level, pos, PhysicsAssemblerBlockEntity::assembleOrDisassemble);
         }

         return class_1269.field_5812;
      } else if (level.field_9236 && player.method_7340()) {
         SimClickInteractions.PHYSICS_ASSEMBLER_MANAGER.startHold(level, player, pos);
         return class_1269.field_5812;
      } else {
         return class_1269.field_21466;
      }
   }

   public static class_2350 getStickyFacing(class_2680 state) {
      return switch ((class_2738)state.method_11654(field_11007)) {
         case field_12473 -> class_2350.field_11036;
         case field_12475 -> class_2350.field_11033;
         case field_12471 -> ((class_2350)state.method_11654(field_11177)).method_10153();
         default -> throw new MatchException(null, null);
      };
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder.method_11667(new class_2769[]{field_11177, field_11007}));
   }

   public void afterMove(class_3218 serverLevel, class_3218 serverLevel1, class_2680 blockState, class_2338 blockPos, class_2338 blockPos1) {
      if (serverLevel1.method_8321(blockPos1) instanceof PhysicsAssemblerBlockEntity pabe) {
         pabe.setParent(serverLevel1);
      }
   }
}
