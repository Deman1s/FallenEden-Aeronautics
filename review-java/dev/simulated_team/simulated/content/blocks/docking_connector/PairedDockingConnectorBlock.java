package dev.simulated_team.simulated.content.blocks.docking_connector;

import com.mojang.serialization.MapCodec;
import dev.simulated_team.simulated.index.SimBlocks;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2318;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2415;
import net.minecraft.class_2464;
import net.minecraft.class_2470;
import net.minecraft.class_2586;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2769;
import net.minecraft.class_3726;
import net.minecraft.class_4538;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PairedDockingConnectorBlock extends class_2318 {
   public static final MapCodec<PairedDockingConnectorBlock> CODEC = method_54094(PairedDockingConnectorBlock::new);
   private static final class_265[] SHAPES = new class_265[]{
      method_9541(0.0, -16.0, 0.0, 16.0, 16.0, 16.0),
      method_9541(0.0, 0.0, 0.0, 16.0, 32.0, 16.0),
      method_9541(0.0, 0.0, -16.0, 16.0, 16.0, 16.0),
      method_9541(0.0, 0.0, 0.0, 16.0, 16.0, 32.0),
      method_9541(-16.0, 0.0, 0.0, 16.0, 16.0, 16.0),
      method_9541(0.0, 0.0, 0.0, 32.0, 16.0, 16.0)
   };

   public PairedDockingConnectorBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)((class_2680)this.field_10647.method_11664()).method_11657(field_10927, class_2350.field_11043));
   }

   @NotNull
   protected class_265 method_9530(@NotNull class_2680 state, @NotNull class_1922 level, @NotNull class_2338 pos, @NotNull class_3726 context) {
      return SHAPES[((class_2350)state.method_11654(field_10927)).method_10146()];
   }

   protected class_265 method_25959(class_2680 state, class_1922 level, class_2338 pos) {
      return class_259.method_1073();
   }

   @NotNull
   protected class_2464 method_9604(@NotNull class_2680 state) {
      return class_2464.field_11455;
   }

   @NotNull
   protected class_2680 method_9559(
      class_2680 state,
      @NotNull class_2350 direction,
      @NotNull class_2680 neighborState,
      @NotNull class_1936 level,
      @NotNull class_2338 pos,
      @NotNull class_2338 neighborPos
   ) {
      class_2350 facing = (class_2350)state.method_11654(field_10927);
      if (facing != direction) {
         return super.method_9559(state, direction, neighborState, level, pos, neighborPos);
      } else {
         return neighborState.method_27852((class_2248)SimBlocks.DOCKING_CONNECTOR.get())
               && neighborState.method_11654(class_2741.field_12525) == facing.method_10153()
            ? super.method_9559(state, direction, neighborState, level, pos, neighborPos)
            : class_2246.field_10124.method_9564();
      }
   }

   @NotNull
   public class_2680 method_9576(@NotNull class_1937 level, @NotNull class_2338 pos, @NotNull class_2680 state, @NotNull class_1657 player) {
      if (!level.method_8608()) {
         if (player.method_56992()) {
            class_2338 connectorPos = pos.method_10093((class_2350)state.method_11654(field_10927));
            class_2680 connectorState = level.method_8320(connectorPos);
            if (connectorState.method_27852((class_2248)SimBlocks.DOCKING_CONNECTOR.get())) {
               level.method_8652(connectorPos, class_2246.field_10124.method_9564(), 3);
            }
         } else {
            method_9511(state, level, pos, null, player, player.method_6047());
         }
      }

      return super.method_9576(level, pos, state, player);
   }

   public void method_9556(
      @NotNull class_1937 level,
      @NotNull class_1657 player,
      @NotNull class_2338 pos,
      @NotNull class_2680 state,
      @Nullable class_2586 blockEntity,
      @NotNull class_1799 tool
   ) {
      super.method_9556(level, player, pos, class_2246.field_10124.method_9564(), blockEntity, tool);
   }

   protected boolean method_9558(class_2680 state, class_4538 level, class_2338 pos) {
      class_2350 facing = (class_2350)state.method_11654(field_10927);
      class_2680 connectorBlock = level.method_8320(pos.method_10093(facing));
      return connectorBlock.method_27852((class_2248)SimBlocks.DOCKING_CONNECTOR.get())
         && connectorBlock.method_11654(class_2741.field_12525) == facing.method_10153()
         && (Boolean)connectorBlock.method_11654(DockingConnectorBlock.POWERED);
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder.method_11667(new class_2769[]{field_10927}));
   }

   @Nullable
   public class_2680 method_9605(@NotNull class_1750 context) {
      return null;
   }

   @NotNull
   public class_2680 method_9598(class_2680 state, class_2470 rot) {
      return (class_2680)state.method_11657(field_10927, rot.method_10503((class_2350)state.method_11654(field_10927)));
   }

   @NotNull
   public class_2680 method_9569(class_2680 state, class_2415 mirrorIn) {
      return state.method_26186(mirrorIn.method_10345((class_2350)state.method_11654(field_10927)));
   }

   @NotNull
   public class_1799 method_9574(@NotNull class_4538 level, @NotNull class_2338 pos, @NotNull class_2680 state) {
      return SimBlocks.DOCKING_CONNECTOR.asStack();
   }

   @NotNull
   protected MapCodec<? extends class_2318> method_53969() {
      return CODEC;
   }
}
