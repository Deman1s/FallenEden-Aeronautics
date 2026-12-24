package dev.simulated_team.simulated.content.blocks.handle;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.contraption.BlockMovementChecks;
import com.simibubi.create.api.contraption.BlockMovementChecks.CheckResult;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.content.blocks.util.AbstractDirectionalAxisBlock;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimClickInteractions;
import java.util.Locale;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1767;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1856;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2318;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3542;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_6862;
import net.minecraft.class_7924;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;

public class HandleBlock extends AbstractDirectionalAxisBlock implements IBE<HandleBlockEntity>, IWrenchable {
   public static final MapCodec<HandleBlock> CODEC = RecordCodecBuilder.mapCodec(
      instance -> instance.group(
            method_54096(),
            class_1767.field_41600.fieldOf("color").forGetter(HandleBlock::getColor),
            class_3542.method_53955(HandleBlock.Variant::values).fieldOf("variant").forGetter(HandleBlock::getVariant)
         )
         .apply(instance, HandleBlock::new)
   );
   private static final HandleShaper SHAPER = HandleShaper.make();
   @Nullable
   private final class_1767 color;
   private final HandleBlock.Variant variant;

   public HandleBlock(class_2251 properties, @Nullable class_1767 dyeColor, HandleBlock.Variant variant) {
      super(properties);
      this.color = dyeColor;
      this.variant = variant;
   }

   public static boolean canInteractWithHandle(class_1657 player) {
      class_1799 mainHandItem = player.method_6047();
      return mainHandItem.method_7960() || mainHandItem.method_31574((class_1792)AllItems.EXTENDO_GRIP.get());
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
      if (AllItems.WRENCH.isIn(itemStack)) {
         return class_9062.field_47731;
      } else if (canInteractWithHandle(player)) {
         if (level.field_9236 && player.method_7340()) {
            SimClickInteractions.HANDLE_HANDLER.startHold(level, player, blockPos);
         }

         return class_9062.field_47728;
      } else {
         return class_9062.field_47731;
      }
   }

   public boolean method_9558(class_2680 state, class_4538 worldIn, class_2338 pos) {
      class_2350 facing = ((class_2350)state.method_11654(field_10927)).method_10153();
      class_2338 neighbourPos = pos.method_10093(facing);
      class_2680 neighbour = worldIn.method_8320(neighbourPos);
      return !neighbour.method_26220(worldIn, neighbourPos).method_1110();
   }

   public void method_9612(class_2680 state, class_1937 worldIn, class_2338 pos, class_2248 blockIn, class_2338 fromPos, boolean isMoving) {
      if (!worldIn.field_9236) {
         class_2350 blockFacing = (class_2350)state.method_11654(field_10927);
         if (fromPos.equals(pos.method_10093(blockFacing.method_10153())) && !this.method_9558(state, worldIn, pos)) {
            worldIn.method_22352(pos, true);
         }
      }
   }

   public class_265 method_9530(class_2680 state, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return SHAPER.get((class_2350)state.method_11654(field_10927), (Boolean)state.method_11654(AXIS_ALONG_FIRST_COORDINATE));
   }

   protected boolean method_9498(class_2680 state) {
      return true;
   }

   protected int method_9572(class_2680 state, class_1937 level, class_2338 pos) {
      if (level.method_8321(pos) instanceof HandleBlockEntity be) {
         return be.hasPlayer() ? 15 : 0;
      } else {
         return 0;
      }
   }

   public class_2591<? extends HandleBlockEntity> getBlockEntityType() {
      return (class_2591<? extends HandleBlockEntity>)SimBlockEntityTypes.HANDLE.get();
   }

   public Class<HandleBlockEntity> getBlockEntityClass() {
      return HandleBlockEntity.class;
   }

   protected MapCodec<? extends class_2318> method_53969() {
      return CODEC;
   }

   @Nullable
   public class_1767 getColor() {
      return this.color;
   }

   public HandleBlock.Variant getVariant() {
      return this.variant;
   }

   public static boolean isHorizontal(class_2680 state) {
      class_2351 axis = ((class_2350)state.method_11654(field_10927)).method_10166();
      return axis != class_2351.field_11052 && (Boolean)state.method_11654(AXIS_ALONG_FIRST_COORDINATE) ^ axis == class_2351.field_11048;
   }

   static {
      BlockMovementChecks.registerAttachedCheck(
         (state, world, pos, direction) -> {
            class_2680 relativeState = world.method_8320(pos.method_10093(direction));
            if (state.method_26204() instanceof HandleBlock && state.method_11654(field_10927) == direction.method_10153()) {
               return CheckResult.SUCCESS;
            } else {
               return relativeState.method_26204() instanceof HandleBlock && relativeState.method_11654(field_10927) == direction
                  ? CheckResult.SUCCESS
                  : CheckResult.PASS;
            }
         }
      );
   }

   public static enum Variant implements class_3542 {
      IRON(class_1856.method_8106(class_6862.method_40092(class_7924.field_41197, class_2960.method_60655("c", "nuggets/iron")))),
      COPPER(class_1856.method_8106(class_6862.method_40092(class_7924.field_41197, class_2960.method_60655("c", "nuggets/copper")))),
      DYED(null);

      @Nullable
      final class_1856 ingredient;

      private Variant(@Nullable final class_1856 ingredient) {
         this.ingredient = ingredient;
      }

      public String method_15434() {
         return this.name().toLowerCase(Locale.ROOT);
      }

      @Nullable
      public class_1856 getIngredient() {
         return this.ingredient;
      }
   }
}
