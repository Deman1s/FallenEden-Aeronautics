package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.redstone.link.controller.LinkedControllerClientHandler;
import com.simibubi.create.content.redstone.link.controller.LinkedControllerClientHandler.Mode;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.LinkedTypewriterClientBridge;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.service.SimMenuService;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_1264;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_181;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2383;
import net.minecraft.class_2480;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2753;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_9062;
import net.minecraft.class_9334;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import net.minecraft.class_8567.class_8568;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.NotNull;

public class LinkedTypewriterBlock extends class_2383 implements IBE<LinkedTypewriterBlockEntity>, IWrenchable {
   public static final class_2746 POWERED = class_2741.field_12484;
   public static final MapCodec<LinkedTypewriterBlock> CODEC = method_54094(LinkedTypewriterBlock::new);
   public static final class_2753 HORIZONTAL_FACING = class_2741.field_12481;

   public LinkedTypewriterBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)this.method_9564().method_11657(POWERED, false));
   }

   protected MapCodec<? extends class_2383> method_53969() {
      return CODEC;
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{POWERED}).method_11667(new class_2769[]{field_11177});
      super.method_9515(builder);
   }

   public class_2680 method_9605(class_1750 pContext) {
      class_2350 dir = pContext.method_8042().method_10153();

      assert pContext.method_8036() != null;

      return (class_2680)this.method_9564().method_11657(HORIZONTAL_FACING, pContext.method_8036().method_5715() ? dir.method_10153() : dir);
   }

   public Class<LinkedTypewriterBlockEntity> getBlockEntityClass() {
      return LinkedTypewriterBlockEntity.class;
   }

   public class_2591<? extends LinkedTypewriterBlockEntity> getBlockEntityType() {
      return (class_2591<? extends LinkedTypewriterBlockEntity>)SimBlockEntityTypes.LINKED_TYPEWRITER.get();
   }

   public class_265 method_9530(class_2680 state, class_1922 blockGetter, class_2338 pos, class_3726 context) {
      return SimBlockShapes.LINKED_TYPEWRITER.get((class_2350)state.method_11654(HORIZONTAL_FACING));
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
      class_1799 heldItem = player.method_5998(interactionHand);
      class_1792 linkedControllerItem = AllItems.LINKED_CONTROLLER.method_8389();
      if (!player.method_6047().method_31574(linkedControllerItem) && !player.method_6079().method_31574(linkedControllerItem)) {
         if (heldItem.method_7960() && interactionHand == class_1268.field_5808) {
            MutableBoolean success = new MutableBoolean(false);
            this.withBlockEntityDo(level, blockPos, be -> {
               UUID uuid = player.method_5667();
               if (player.method_5715() && be.checkAndStartUsing(uuid)) {
                  if (!level.field_9236) {
                     this.displayScreen(be, player);
                  } else {
                     LinkedTypewriterClientBridge.setPending(be.method_11016());
                     LinkedTypewriterInteractionHandler.setMode(LinkedTypewriterInteractionHandler.Mode.SCREEN_BINDING);
                  }

                  success.setTrue();
               } else if (be.checkAndStartUsing(uuid)) {
                  success.setTrue();
               } else if (be.checkUser(uuid)) {
                  be.disconnectUser();
                  success.setTrue();
               }
            });
            if (success.getValue()) {
               return class_9062.field_47728;
            }
         }

         return super.method_55765(itemStack, blockState, level, blockPos, player, interactionHand, blockHitResult);
      } else {
         if (level.field_9236) {
            class_1799 item = player.method_6047().method_31574(linkedControllerItem) ? player.method_6047() : player.method_6079();
            player.method_7353(SimLang.translate("linked_typewriter.linked_controller_copy").component(), true);
            LinkedTypewriterInteractionHandler.sendLinkedControllerData(level, blockPos, item);
            LinkedControllerClientHandler.MODE = Mode.IDLE;
         }

         return class_9062.method_55644(level.field_9236);
      }
   }

   public boolean method_9498(class_2680 state) {
      return true;
   }

   protected int method_9572(class_2680 state, class_1937 level, class_2338 pos) {
      if (level.method_8321(pos) instanceof LinkedTypewriterBlockEntity typewriter) {
         return typewriter.isInUse() ? 15 : 0;
      } else {
         return 0;
      }
   }

   public class_1269 onSneakWrenched(class_2680 state, class_1838 context) {
      class_1937 world = context.method_8045();
      class_2338 pos = context.method_8037();
      class_1657 player = context.method_8036();
      if (world instanceof class_3218 && player != null && player.method_7337()) {
         class_2248.method_9609(state, (class_3218)world, pos, world.method_8321(pos), player, context.method_8041())
            .forEach(itemStack -> player.method_31548().method_7398(itemStack));
      }

      return super.onSneakWrenched(state, context);
   }

   public class_1799 method_9574(class_4538 level, class_2338 pos, class_2680 state) {
      class_1799 itemStack = super.method_9574(level, pos, state);
      class_2586 blockEntity = level.method_8321(pos);
      if (blockEntity != null) {
         class_1747.method_57338(itemStack, blockEntity.method_11017(), blockEntity.method_38244(level.method_30349()));
         if (blockEntity.method_58693().method_57832(class_9334.field_49631)) {
            itemStack.method_57379(class_9334.field_49631, (class_2561)blockEntity.method_58693().method_57829(class_9334.field_49631));
         }
      }

      return itemStack;
   }

   public class_2680 method_9576(class_1937 level, class_2338 pos, class_2680 state, class_1657 player) {
      assert level != null;

      class_2586 blockEntity = level.method_8321(pos);
      if (blockEntity != null
         && !level.field_9236
         && player.method_7337()
         && blockEntity instanceof LinkedTypewriterBlockEntity linkedTypewriterBlockEntity
         && (
            !linkedTypewriterBlockEntity.getTypewriterEntries().getKeyMap().isEmpty()
               || linkedTypewriterBlockEntity.method_58693().method_57832(class_9334.field_49631)
         )) {
         class_1264.method_5449(level, pos.method_10263(), pos.method_10264(), pos.method_10260(), this.method_9574(level, pos, state));
      }

      return super.method_9576(level, pos, state, player);
   }

   @NotNull
   public List<class_1799> method_9560(@NotNull class_2680 state, class_8568 params) {
      class_2586 blockEntity = (class_2586)params.method_51876(class_181.field_1228);
      if (blockEntity instanceof LinkedTypewriterBlockEntity typewriter) {
         class_1799 itemStack = new class_1799(this);
         typewriter.method_38240(itemStack, params.method_51870().method_30349());
         params.method_51872(class_2480.field_11495, consumer -> itemStack.method_7972());
         return ImmutableList.of(itemStack);
      } else {
         return super.method_9560(state, params);
      }
   }

   protected void displayScreen(LinkedTypewriterBlockEntity be, class_1657 player) {
      SimMenuService.INSTANCE.openScreen((class_3222)player, be, be::sendToMenu);
   }
}
