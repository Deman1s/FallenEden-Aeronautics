package dev.simulated_team.simulated.content.blocks.nameplate;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.IBE;
import com.tterrag.registrate.util.entry.BlockEntry;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.block.BlockSubLevelAssemblyListener;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimBlocks;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import net.createmod.catnip.placement.IPlacementHelper;
import net.createmod.catnip.placement.PlacementHelpers;
import net.createmod.catnip.placement.PlacementOffset;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1767;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2383;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2625;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2754;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3542;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_8234;
import net.minecraft.class_8242;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class NameplateBlock extends class_2383 implements IBE<NameplateBlockEntity>, IWrenchable, BlockSubLevelAssemblyListener {
   public static final class_2754<NameplateBlock.Position> POSITION = class_2754.method_11850("position", NameplateBlock.Position.class);
   public static final MapCodec<NameplateBlock> CODEC = RecordCodecBuilder.mapCodec(
      instance -> instance.group(method_54096(), class_1767.field_41600.fieldOf("DyeColor").forGetter(NameplateBlock::getColor))
         .apply(instance, NameplateBlock::new)
   );
   private static final int placementHelperId = PlacementHelpers.register(new NameplateBlock.PlacementHelper());
   protected final class_1767 color;

   public NameplateBlock(class_2251 properties, class_1767 color) {
      super(properties);
      this.color = color;
   }

   protected void method_9515(class_2690<class_2248, class_2680> pBuilder) {
      super.method_9515(pBuilder);
      pBuilder.method_11667(new class_2769[]{POSITION});
      pBuilder.method_11667(new class_2769[]{field_11177});
   }

   public static boolean hasBackSupport(class_2350 facingDir, class_4538 level, class_2338 pos) {
      return !level.method_8320(pos.method_10079(facingDir, -1)).method_26215();
   }

   public boolean method_9558(class_2680 pState, class_4538 pLevel, class_2338 pPos) {
      class_2350 facing = (class_2350)pState.method_11654(field_11177);
      if (hasBackSupport(facing, pLevel, pPos)) {
         return true;
      } else {
         class_2680 leftState = pLevel.method_8320(pPos.method_10093(facing.method_10170()));
         if (leftState.method_26204().equals(pState.method_26204()) && leftState.method_11654(field_11177) == facing) {
            return true;
         } else {
            class_2680 rightState = pLevel.method_8320(pPos.method_10093(facing.method_10160()));
            return rightState.method_26204().equals(pState.method_26204()) && rightState.method_11654(field_11177) == facing;
         }
      }
   }

   @Nullable
   public class_2680 method_9605(class_1750 pContext) {
      class_2680 state = super.method_9605(pContext);
      class_2350 direction = pContext.method_8038();
      if (pContext.method_8038().method_10166().equals(class_2351.field_11052)) {
         direction = pContext.method_8042().method_10153();
      }

      class_2338 pos = pContext.method_8037();
      class_1937 level = pContext.method_8045();
      NameplateBlock.Position position = this.getPositionState(level, pos, direction);
      return (class_2680)((class_2680)state.method_11657(POSITION, position)).method_11657(field_11177, direction);
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return SimBlockShapes.NAMEPLATE.get((class_2350)pState.method_11654(field_11177));
   }

   public NameplateBlock.Position getPositionState(class_1936 level, class_2338 pos, class_2350 facing) {
      NameplateBlock.Position outPos = NameplateBlock.Position.SINGLE;
      class_2680 leftState = level.method_8320(pos.method_10081(facing.method_35833(class_2351.field_11052).method_10163()));
      class_2680 rightState = level.method_8320(pos.method_10081(facing.method_35834(class_2351.field_11052).method_10163()));
      boolean left = leftState.method_26204() instanceof NameplateBlock npb && npb.getColor() == this.getColor();
      boolean right = rightState.method_26204() instanceof NameplateBlock npbx && npbx.getColor() == this.getColor();
      if (left) {
         boolean leftBlock = ((class_2350)leftState.method_11654(field_11177)).equals(facing);
         if (leftBlock) {
            outPos = NameplateBlock.Position.RIGHT;
         }
      }

      if (right) {
         boolean rightBlock = ((class_2350)rightState.method_11654(field_11177)).equals(facing);
         if (rightBlock) {
            outPos = NameplateBlock.Position.LEFT;
         }
      }

      if (left && right) {
         boolean rightBlock = ((class_2350)rightState.method_11654(field_11177)).equals(facing);
         boolean leftBlock = ((class_2350)leftState.method_11654(field_11177)).equals(facing);
         if (leftBlock && rightBlock) {
            outPos = NameplateBlock.Position.MIDDLE;
         }
      }

      return outPos;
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
      if (!player.method_5715() && player.method_7294()) {
         IPlacementHelper placementHelper = PlacementHelpers.get(placementHelperId);
         if (itemStack.method_7909() instanceof class_1747 bi && blockState.method_27852(bi.method_7711()) && placementHelper.matchesItem(itemStack)) {
            class_9062 result = placementHelper.getOffset(player, level, blockState, blockPos, blockHitResult)
               .placeInWorld(level, (class_1747)itemStack.method_7909(), player, interactionHand, blockHitResult);
            if (result == class_9062.field_47728) {
               return class_9062.field_47728;
            }
         }
      }

      if (player.method_5715()) {
         return class_9062.field_47731;
      } else {
         class_1799 heldItem = player.method_5998(interactionHand);
         if (heldItem.method_7909() instanceof class_8234 signApplicator) {
            MutableBoolean success = new MutableBoolean(false);
            this.withBlockEntityDo(
               level,
               blockPos,
               nbe -> {
                  NameplateBlockEntity controller = nbe.findController();
                  if (controller.allowsEditing()) {
                     class_2625 dummySign = new class_2625(blockPos, class_2246.field_10121.method_9564());
                     dummySign.method_31662(controller.method_10997());
                     class_8242 text = dummySign.method_49853()
                        .method_49857(0, class_2561.method_43470(controller.getName()))
                        .method_49862(controller.getTextColor())
                        .method_49867(controller.glowing);
                     dummySign.method_49840(text, true);
                     dummySign.method_49849(controller.waxed);
                     if (signApplicator.method_49801(text, player) && signApplicator.method_49798(controller.method_10997(), dummySign, true, player)) {
                        text = dummySign.method_49853();
                        controller.setTextColor(text.method_49872(), true);
                        controller.glowing = text.method_49856();
                        controller.waxed = dummySign.method_49855();
                        controller.updateNameplates(this.getColor(), (class_2350)blockState.method_11654(field_11177));
                        success.setTrue();
                     }

                     nbe.sendData();
                  }
               }
            );
            return success.booleanValue() ? class_9062.field_47728 : class_9062.field_47731;
         } else {
            if (level.field_9236) {
               this.withBlockEntityDo(level, blockPos, nbe -> {
                  NameplateBlockEntity controller = nbe.findController();
                  if (!controller.waxed) {
                     NameplateScreen.setScreen(nbe);
                  } else {
                     level.method_45447(player, blockPos, class_3417.field_43167, class_3419.field_15245);
                  }
               });
            }

            return class_9062.field_47728;
         }
      }
   }

   public void method_9612(class_2680 state, class_1937 level, class_2338 selfPos, class_2248 neighborBlock, class_2338 neighborPos, boolean pMovedByPiston) {
      super.method_9612(state, level, selfPos, neighborBlock, neighborPos, pMovedByPiston);
      if (level.method_8321(selfPos) instanceof NameplateBlockEntity nbe) {
         if (neighborPos.equals(selfPos.method_10093(((class_2350)state.method_11654(field_11177)).method_35833(class_2351.field_11052)))) {
            nbe.checkAndUpdateController(this.color, (class_2350)state.method_11654(field_11177));
         } else {
            nbe.findController().checkAndUpdateController(this.color, (class_2350)state.method_11654(field_11177));
         }

         if (!NameplateBlockEntity.hasSupport(nbe)) {
            level.method_22352(selfPos, true);
         }
      }
   }

   public class_2680 method_9559(
      class_2680 pState, class_2350 pDirection, class_2680 pNeighborState, class_1936 pLevel, class_2338 pPos, class_2338 pNeighborPos
   ) {
      NameplateBlock.Position posState = this.getPositionState(pLevel, pPos, (class_2350)pState.method_11654(field_11177));
      return (class_2680)super.method_9559(pState, pDirection, pNeighborState, pLevel, pPos, pNeighborPos).method_11657(POSITION, posState);
   }

   public Class<NameplateBlockEntity> getBlockEntityClass() {
      return NameplateBlockEntity.class;
   }

   public class_2591<? extends NameplateBlockEntity> getBlockEntityType() {
      return (class_2591<? extends NameplateBlockEntity>)SimBlockEntityTypes.NAMEPLATE.get();
   }

   public class_1767 getColor() {
      return this.color;
   }

   protected MapCodec<? extends class_2383> method_53969() {
      return CODEC;
   }

   public void afterMove(class_3218 serverLevel, class_3218 resultingLevel, class_2680 blockState, class_2338 oldPos, class_2338 newPos) {
      SubLevel subLevel = Sable.HELPER.getContaining(resultingLevel, newPos);
      NameplateBlockEntity nameplate = (NameplateBlockEntity)this.getBlockEntity(resultingLevel, newPos);
      if (nameplate != null && nameplate.getName() != null && subLevel != null && subLevel.getName() == null) {
         subLevel.setName(nameplate.getName());
      }
   }

   private static class PlacementHelper implements IPlacementHelper {
      public Predicate<class_1799> getItemPredicate() {
         return stack -> {
            for (BlockEntry<NameplateBlock> nameplate : SimBlocks.NAMEPLATES) {
               if (nameplate.is(stack.method_7909())) {
                  return true;
               }
            }

            return false;
         };
      }

      public Predicate<class_2680> getStatePredicate() {
         return state -> {
            for (BlockEntry<NameplateBlock> nameplate : SimBlocks.NAMEPLATES) {
               if (nameplate.has(state)) {
                  return true;
               }
            }

            return false;
         };
      }

      public PlacementOffset getOffset(class_1657 player, class_1937 world, class_2680 state, class_2338 pos, class_3965 ray, class_1799 heldItem) {
         return heldItem.method_7909() instanceof class_1747 bi && state.method_27852(bi.method_7711())
            ? super.getOffset(player, world, state, pos, ray, heldItem)
            : PlacementOffset.fail();
      }

      public PlacementOffset getOffset(class_1657 player, class_1937 level, class_2680 blockState, class_2338 blockPos, class_3965 blockHitResult) {
         List<class_2350> directions = IPlacementHelper.orderedByDistance(blockPos, blockHitResult.method_17784(), dir -> {
            if (dir.method_10166() != ((class_2350)blockState.method_11654(class_2383.field_11177)).method_10170().method_10166()) {
               return false;
            } else {
               class_2338 relPos = blockPos.method_10093(dir);
               return level.method_8320(relPos).method_45474() && blockState.method_26184(level, relPos);
            }
         });
         return directions.isEmpty()
            ? PlacementOffset.fail()
            : PlacementOffset.success(
               blockPos.method_10093(directions.getFirst()),
               s -> (class_2680)s.method_11657(class_2383.field_11177, (class_2350)blockState.method_11654(class_2383.field_11177))
            );
      }
   }

   public static enum Position implements class_3542 {
      SINGLE,
      LEFT,
      RIGHT,
      MIDDLE;

      @NotNull
      public String method_15434() {
         return this.name().toLowerCase(Locale.ROOT);
      }
   }
}
