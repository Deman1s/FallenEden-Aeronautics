package dev.simulated_team.simulated.content.blocks.spring;

import com.simibubi.create.AllSoundEvents;
import com.simibubi.create.Create;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.block.WrenchableDirectionalBlock;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.block.BlockSubLevelAssemblyListener;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.util.SimColors;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2754;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_3542;
import net.minecraft.class_3726;
import net.minecraft.class_4538;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class SpringBlock extends WrenchableDirectionalBlock implements IBE<SpringBlockEntity>, BlockSubLevelAssemblyListener, IWrenchable {
   public static final class_2754<SpringBlock.Size> SIZE = class_2754.method_11850("size", SpringBlock.Size.class);

   public SpringBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)this.method_9564().method_11657(SIZE, SpringBlock.Size.MEDIUM));
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder.method_11667(new class_2769[]{SIZE}));
   }

   public class_1799 method_9574(class_4538 levelReader, class_2338 blockPos, class_2680 blockState) {
      return SimItems.SPRING.asStack();
   }

   public void method_9536(class_2680 pState, class_1937 pLevel, class_2338 pPos, class_2680 pNewState, boolean pMovedByPiston) {
      IBE.onRemove(pState, pLevel, pPos, pNewState);
   }

   public boolean method_9558(class_2680 pState, class_4538 pLevel, class_2338 pPos) {
      return canAttach(pLevel, pPos, ((class_2350)pState.method_11654(field_10927)).method_10153());
   }

   public class_2680 method_9559(
      class_2680 pState, class_2350 pFacing, class_2680 pFacingState, class_1936 pLevel, class_2338 pCurrentPos, class_2338 pFacingPos
   ) {
      return ((class_2350)pState.method_11654(field_10927)).method_10153() == pFacing && !pState.method_26184(pLevel, pCurrentPos)
         ? class_2246.field_10124.method_9564()
         : super.method_9559(pState, pFacing, pFacingState, pLevel, pCurrentPos, pFacingPos);
   }

   public static boolean canAttach(class_4538 pReader, class_2338 pPos, class_2350 pDirection) {
      class_2338 blockpos = pPos.method_10093(pDirection);
      return pReader.method_8320(blockpos).method_26206(pReader, blockpos, pDirection.method_10153());
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return switch ((SpringBlock.Size)pState.method_11654(SIZE)) {
         case SMALL -> SimBlockShapes.SMALL_SPRING.get((class_2350)pState.method_11654(field_10927));
         case MEDIUM -> SimBlockShapes.SPRING.get((class_2350)pState.method_11654(field_10927));
         case LARGE -> SimBlockShapes.LARGE_SPRING.get((class_2350)pState.method_11654(field_10927));
      };
   }

   public static boolean tryAdjustSpring(class_1937 level, class_2338 pos, class_1657 player) {
      if (level.method_8321(pos) instanceof SpringBlockEntity spring) {
         String error = spring.tryChangeLengthOrError(level, player.method_5715() ? -0.25 : 0.25);
         if (error == null) {
            sendLengthMessage("new_length", SimColors.SUCCESS_LIME, spring, player);
            return true;
         }

         sendLengthMessage(error, SimColors.NUH_UH_RED, spring, player);
      }

      return false;
   }

   private static void sendLengthMessage(String suffix, int color, SpringBlockEntity spring, class_1657 player) {
      SimLang.translate("spring." + suffix, String.format("%.2f", spring.desiredLength)).color(color).sendStatus(player);
   }

   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      class_1937 level = context.method_8045();
      class_2338 pos = context.method_8037();
      SpringBlockEntity be = (SpringBlockEntity)this.getBlockEntity(level, pos);
      if (be == null) {
         return class_1269.field_5812;
      } else {
         SpringBlockEntity partner = be.getPairedSpring();
         if (partner == null) {
            return class_1269.field_5812;
         } else {
            class_2680 partnerState = partner.method_11010();
            class_2338 partnerPos = partner.method_11016();
            SpringBlock.Size size = (SpringBlock.Size)state.method_11654(SIZE);
            SpringBlock.Size newSize = size.cycle();
            class_2680 newState = (class_2680)state.method_11657(SIZE, newSize);
            class_2680 newPartnerState = (class_2680)partnerState.method_11657(SIZE, newSize);
            level.method_8501(pos, newState);
            level.method_8501(partnerPos, newPartnerState);
            AllSoundEvents.WRENCH_ROTATE.playOnServer(level, pos, 1.0F, Create.RANDOM.nextFloat() + 0.5F);
            return class_1269.field_5812;
         }
      }
   }

   public Class<SpringBlockEntity> getBlockEntityClass() {
      return SpringBlockEntity.class;
   }

   public class_2591<? extends SpringBlockEntity> getBlockEntityType() {
      return (class_2591<? extends SpringBlockEntity>)SimBlockEntityTypes.SPRING.get();
   }

   protected void method_9565(class_2680 blockState, class_3218 serverLevel, class_2338 blockPos, class_1799 itemStack, boolean bl) {
      super.method_9565(blockState, serverLevel, blockPos, itemStack, bl);
   }

   public void beforeMove(class_3218 originLevel, class_3218 newLevel, class_2680 newState, class_2338 oldPos, class_2338 newPos) {
      if (newLevel.method_8321(oldPos) instanceof SpringBlockEntity spring) {
         spring.assembling = true;
      }
   }

   public void afterMove(class_3218 oldLevel, class_3218 newLevel, class_2680 state, class_2338 oldPos, class_2338 newPos) {
      if (newLevel.method_8321(newPos) instanceof SpringBlockEntity spring) {
         SpringBlockEntity partner = spring.getPairedSpring();
         if (partner != null) {
            SubLevel subLevel = Sable.HELPER.getContaining(newLevel, newPos);
            partner.setPartnerPos(newPos, subLevel != null ? subLevel.getUniqueId() : null);
         }
      }
   }

   public static enum Size implements class_3542 {
      SMALL("small"),
      MEDIUM("medium"),
      LARGE("large");

      private static final SpringBlock.Size[] VALUES = values();
      private final String name;

      private Size(final String name) {
         this.name = name;
      }

      @Override
      public String toString() {
         return this.name;
      }

      public String method_15434() {
         return this.name;
      }

      public SpringBlock.Size cycle() {
         return VALUES[(this.ordinal() + 1) % VALUES.length];
      }
   }
}
