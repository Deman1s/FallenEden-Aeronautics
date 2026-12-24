package dev.simulated_team.simulated.content.blocks.merging_glue;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2318;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2415;
import net.minecraft.class_2470;
import net.minecraft.class_259;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2769;
import net.minecraft.class_3726;
import net.minecraft.class_4538;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.NotNull;

public class MergingGlueBlock extends class_2318 implements IBE<MergingGlueBlockEntity> {
   public static final MapCodec<MergingGlueBlock> CODEC = method_54094(MergingGlueBlock::new);

   public MergingGlueBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)((class_2680)this.field_10647.method_11664()).method_11657(field_10927, class_2350.field_11043));
   }

   protected class_2680 method_9559(class_2680 state, class_2350 facing, class_2680 facingState, class_1936 level, class_2338 currentPos, class_2338 facingPos) {
      return getConnectedDirection(state) == facing && !state.method_26184(level, currentPos)
         ? class_2246.field_10124.method_9564()
         : super.method_9559(state, facing, facingState, level, currentPos, facingPos);
   }

   protected static class_2350 getConnectedDirection(class_2680 state) {
      return ((class_2350)state.method_11654(field_10927)).method_10153();
   }

   protected boolean method_9558(class_2680 state, class_4538 level, class_2338 pos) {
      return canAttach(level, pos, getConnectedDirection(state));
   }

   public static boolean canAttach(class_4538 reader, class_2338 pos, class_2350 direction) {
      class_2338 blockpos = pos.method_10093(direction);
      return reader.method_8320(blockpos).method_26206(reader, blockpos, direction.method_10153());
   }

   protected class_265 method_9549(class_2680 state, class_1922 level, class_2338 pos, class_3726 context) {
      return class_259.method_1073();
   }

   protected class_265 method_9530(class_2680 state, class_1922 level, class_2338 pos, class_3726 context) {
      return SimBlockShapes.MERGING_GlUE.get((class_2350)state.method_11654(field_10927));
   }

   @NotNull
   public class_2680 method_9598(class_2680 state, class_2470 rot) {
      return (class_2680)state.method_11657(field_10927, rot.method_10503((class_2350)state.method_11654(field_10927)));
   }

   @NotNull
   public class_2680 method_9569(class_2680 state, class_2415 mirrorIn) {
      return state.method_26186(mirrorIn.method_10345((class_2350)state.method_11654(field_10927)));
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder);
      builder.method_11667(new class_2769[]{field_10927});
   }

   @NotNull
   protected MapCodec<? extends class_2318> method_53969() {
      return CODEC;
   }

   public Class<MergingGlueBlockEntity> getBlockEntityClass() {
      return MergingGlueBlockEntity.class;
   }

   public class_2591<? extends MergingGlueBlockEntity> getBlockEntityType() {
      return (class_2591<? extends MergingGlueBlockEntity>)SimBlockEntityTypes.MERGING_GLUE.get();
   }
}
