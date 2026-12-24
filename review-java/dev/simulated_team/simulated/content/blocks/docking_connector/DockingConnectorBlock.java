package dev.simulated_team.simulated.content.blocks.docking_connector;

import com.google.common.collect.Maps;
import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.block.WrenchableDirectionalBlock;
import dev.ryanhcode.sable.api.block.BlockSubLevelAssemblyListener;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlocks;
import java.util.Map;
import net.minecraft.class_1264;
import net.minecraft.class_156;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2586;
import net.minecraft.class_259;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_3726;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.NotNull;

public class DockingConnectorBlock extends WrenchableDirectionalBlock implements IBE<DockingConnectorBlockEntity>, BlockSubLevelAssemblyListener {
   public static final class_2746 POWERED = class_2741.field_12484;
   public static final class_2746 EXTENDED = class_2741.field_12552;
   private static final class_265 UP_OPEN_AABB = class_2248.method_9541(0.0, 15.0, 0.0, 16.0, 16.0, 16.0);
   private static final class_265 DOWN_OPEN_AABB = class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 1.0, 16.0);
   private static final class_265 WEST_OPEN_AABB = class_2248.method_9541(0.0, 0.0, 0.0, 1.0, 16.0, 16.0);
   private static final class_265 EAST_OPEN_AABB = class_2248.method_9541(15.0, 0.0, 0.0, 16.0, 16.0, 16.0);
   private static final class_265 NORTH_OPEN_AABB = class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 16.0, 1.0);
   private static final class_265 SOUTH_OPEN_AABB = class_2248.method_9541(0.0, 0.0, 15.0, 16.0, 16.0, 16.0);
   private static final Map<class_2350, class_265> OPEN_SHAPE_BY_DIRECTION = (Map<class_2350, class_265>)class_156.method_654(
      Maps.newEnumMap(class_2350.class), enumMap -> {
         enumMap.put(class_2350.field_11043, NORTH_OPEN_AABB);
         enumMap.put(class_2350.field_11034, EAST_OPEN_AABB);
         enumMap.put(class_2350.field_11035, SOUTH_OPEN_AABB);
         enumMap.put(class_2350.field_11039, WEST_OPEN_AABB);
         enumMap.put(class_2350.field_11036, UP_OPEN_AABB);
         enumMap.put(class_2350.field_11033, DOWN_OPEN_AABB);
      }
   );

   public DockingConnectorBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)((class_2680)this.method_9564().method_11657(POWERED, false)).method_11657(EXTENDED, false));
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{POWERED, EXTENDED});
      super.method_9515(builder);
   }

   public class_2680 method_9605(class_1750 context) {
      class_2350 nearestLookingDirection = context.method_7715();
      class_1657 player = context.method_8036();
      if (player != null && player.method_5715()) {
         nearestLookingDirection = nearestLookingDirection.method_10153();
      }

      return (class_2680)((class_2680)super.method_9605(context).method_11657(POWERED, context.method_8045().method_49803(context.method_8037())))
         .method_11657(field_10927, nearestLookingDirection.method_10153());
   }

   public void method_9536(@NotNull class_2680 state, @NotNull class_1937 level, @NotNull class_2338 pos, @NotNull class_2680 newState, boolean isMoving) {
      boolean blockChanged = !state.method_27852(newState.method_26204());
      if ((Boolean)state.method_11654(POWERED) && (blockChanged || state.method_11654(field_10927) != newState.method_11654(field_10927))) {
         class_2338 pairedConnectorPos = pos.method_10093((class_2350)state.method_11654(field_10927));
         if (level.method_8320(pairedConnectorPos).method_27852((class_2248)SimBlocks.PAIRED_DOCKING_CONNECTOR.get())) {
            level.method_8650(pairedConnectorPos, isMoving);
         }
      }

      if (blockChanged) {
         level.method_35230(pos, (class_2591)SimBlockEntityTypes.DOCKING_CONNECTOR.get())
            .ifPresent(connector -> class_1264.method_5451(level, pos, connector.inventory));
         super.method_9536(state, level, pos, newState, isMoving);
      }
   }

   public void method_9612(
      @NotNull class_2680 state, class_1937 level, @NotNull class_2338 pos, @NotNull class_2248 block, @NotNull class_2338 fromPos, boolean isMoving
   ) {
      if (!level.method_8608()) {
         this.withBlockEntityDo(level, pos, DockingConnectorBlockEntity::updateSignal);
         boolean previouslyPowered = (Boolean)state.method_11654(POWERED);
         if (previouslyPowered != level.method_49803(pos)) {
            level.method_8652(pos, (class_2680)state.method_28493(POWERED), 2);
         }
      }
   }

   @NotNull
   public class_265 method_9530(@NotNull class_2680 state, class_1922 level, @NotNull class_2338 pos, @NotNull class_3726 context) {
      return level.method_8321(pos) instanceof DockingConnectorBlockEntity be && !be.isRetracted()
         ? class_259.method_1078(be.getBoundingBox(state))
         : class_259.method_1077();
   }

   @NotNull
   public class_265 method_25959(@NotNull class_2680 state, class_1922 level, @NotNull class_2338 pos) {
      return class_259.method_1077();
   }

   public Class<DockingConnectorBlockEntity> getBlockEntityClass() {
      return DockingConnectorBlockEntity.class;
   }

   public class_2591<? extends DockingConnectorBlockEntity> getBlockEntityType() {
      return (class_2591<? extends DockingConnectorBlockEntity>)SimBlockEntityTypes.DOCKING_CONNECTOR.get();
   }

   protected boolean method_9592(@NotNull class_2680 state, @NotNull class_1937 level, @NotNull class_2338 pos, int id, int param) {
      super.method_9592(state, level, pos, id, param);
      class_2586 be = level.method_8321(pos);
      return be != null && be.method_11004(id, param);
   }

   public boolean method_9498(class_2680 pState) {
      return true;
   }

   public int method_9572(class_2680 pState, class_1937 pLevel, class_2338 pPos) {
      DockingConnectorBlockEntity be = (DockingConnectorBlockEntity)this.getBlockEntity(pLevel, pPos);
      if (!be.isExtended()) {
         return 0;
      } else {
         return be.hasOtherConnector() ? 15 : Math.min(14, Math.max(0, 14 - (int)(14.0 * be.closestPairDistance / 4.0)));
      }
   }

   public void afterMove(class_3218 originLevel, class_3218 resultingLevel, class_2680 newState, class_2338 oldPos, class_2338 newPos) {
      if (originLevel.method_8321(oldPos) instanceof DockingConnectorBlockEntity be
         && be.hasOtherConnector()
         && originLevel.method_8321(be.otherConnectorPosition) instanceof DockingConnectorBlockEntity connected
         && connected.otherConnectorPosition.equals(oldPos)
         && resultingLevel.method_8321(newPos) instanceof DockingConnectorBlockEntity newBe) {
         be.unDock();
         connected.unDock();
         newBe.unDock();
         newBe.pairTo(connected);
         resultingLevel.method_8427(newPos, this, 1, 0);
      }
   }
}
