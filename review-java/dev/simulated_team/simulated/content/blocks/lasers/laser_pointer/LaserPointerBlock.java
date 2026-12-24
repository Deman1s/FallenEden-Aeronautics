package dev.simulated_team.simulated.content.blocks.lasers.laser_pointer;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimTags;
import dev.simulated_team.simulated.util.SimColors;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1767;
import net.minecraft.class_1769;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2318;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2415;
import net.minecraft.class_2470;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_9062;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.NotNull;

public class LaserPointerBlock extends class_2318 implements IBE<LaserPointerBlockEntity>, IWrenchable {
   public static final MapCodec<LaserPointerBlock> CODEC = method_54094(LaserPointerBlock::new);
   public static final class_2746 POWERED = class_2741.field_12484;
   public static final class_2746 INVERTED = class_2741.field_12501;

   public LaserPointerBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)((class_2680)this.method_9564().method_11657(POWERED, false)).method_11657(INVERTED, false));
   }

   protected MapCodec<? extends class_2318> method_53969() {
      return CODEC;
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder);
      builder.method_11667(new class_2769[]{POWERED}).method_11667(new class_2769[]{INVERTED}).method_11667(new class_2769[]{field_10927});
   }

   public class_2680 method_9605(class_1750 context) {
      class_2350 nearestLookingDirection = context.method_7715();
      if (!context.method_8036().method_5715()) {
         nearestLookingDirection = nearestLookingDirection.method_10153();
      }

      return (class_2680)((class_2680)((class_2680)super.method_9605(context).method_11657(field_10927, nearestLookingDirection))
            .method_11657(POWERED, context.method_8045().method_49803(context.method_8037())))
         .method_11657(INVERTED, false);
   }

   public void method_9612(class_2680 state, class_1937 world, class_2338 pos, class_2248 neighborBlock, class_2338 fromPos, boolean moving) {
      super.method_9612(state, world, pos, neighborBlock, fromPos, moving);
      if (!world.field_9236) {
         boolean powered = world.method_49803(pos);
         world.method_8652(pos, (class_2680)state.method_11657(POWERED, powered), 7);
      }

      if ((Boolean)state.method_11654(POWERED)) {
         SimAdvancements.BIG_BEAM.awardToNearby(pos, world);
      }
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return SimBlockShapes.LASER_POINTER.get((class_2350)pState.method_11654(field_10927));
   }

   @NotNull
   public class_2680 method_9598(class_2680 state, class_2470 rot) {
      return (class_2680)state.method_11657(field_10927, rot.method_10503((class_2350)state.method_11654(field_10927)));
   }

   @NotNull
   public class_2680 method_9569(class_2680 state, class_2415 mirrorIn) {
      return state.method_26186(mirrorIn.method_10345((class_2350)state.method_11654(field_10927)));
   }

   public Class<LaserPointerBlockEntity> getBlockEntityClass() {
      return LaserPointerBlockEntity.class;
   }

   public class_2591<? extends LaserPointerBlockEntity> getBlockEntityType() {
      return (class_2591<? extends LaserPointerBlockEntity>)SimBlockEntityTypes.LASER_POINTER.get();
   }

   protected class_9062 method_55765(
      @NotNull class_1799 itemStack,
      @NotNull class_2680 blockState,
      @NotNull class_1937 level,
      @NotNull class_2338 blockPos,
      @NotNull class_1657 player,
      @NotNull class_1268 interactionHand,
      @NotNull class_3965 blockHitResult
   ) {
      LaserPointerBlockEntity be = (LaserPointerBlockEntity)level.method_8321(blockPos);

      assert be != null;

      int newColor = -1;
      boolean newRainbow = be.isRainbow();
      if (itemStack.method_7909() instanceof class_1769 dyeItem) {
         class_1767 gatheredColor = dyeItem.method_7802();
         newColor = gatheredColor.method_16357();
      } else if (itemStack.method_31573(SimTags.Items.LASER_POINTER_LENS)) {
         newColor = SimColors.MEDIA_OURPLE;
         newRainbow = false;
      } else if (itemStack.method_31573(SimTags.Items.LASER_POINTER_RAINBOW)) {
         newRainbow = true;
      }

      boolean updatedColor = newColor != -1 && be.laserColor != newColor;
      if (!updatedColor && newRainbow == be.isRainbow()) {
         return class_9062.field_47731;
      } else {
         if (updatedColor) {
            be.setLaserColor(newColor);
         }

         be.setRainbow(newRainbow);
         level.method_8486(
            blockPos.method_10263(), blockPos.method_10264(), blockPos.method_10260(), class_3417.field_28391, class_3419.field_15248, 0.3F, 1.0F, false
         );
         return class_9062.field_47728;
      }
   }

   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      if (context.method_8038().method_10166() == ((class_2350)state.method_11654(field_10927)).method_10166()) {
         KineticBlockEntity.switchToBlockState(context.method_8045(), context.method_8037(), (class_2680)state.method_28493(INVERTED));
         return class_1269.field_5812;
      } else {
         return super.onWrenched(state, context);
      }
   }
}
