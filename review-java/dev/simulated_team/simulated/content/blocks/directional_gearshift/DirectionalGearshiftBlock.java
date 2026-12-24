package dev.simulated_team.simulated.content.blocks.directional_gearshift;

import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.kinetics.RotationPropagator;
import com.simibubi.create.content.kinetics.base.DirectionalAxisKineticBlock;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.base.RotatedPillarKineticBlock;
import com.simibubi.create.content.kinetics.transmission.SplitShaftBlockEntity;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import net.minecraft.class_1269;
import net.minecraft.class_1750;
import net.minecraft.class_1838;
import net.minecraft.class_1937;
import net.minecraft.class_1953;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_5819;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;

public class DirectionalGearshiftBlock extends DirectionalAxisKineticBlock implements IBE<SplitShaftBlockEntity>, IRotate, IWrenchable {
   public static final class_2746 LEFT_POWERED = class_2746.method_11825("left_powered");
   public static final class_2746 RIGHT_POWERED = class_2746.method_11825("right_powered");

   public DirectionalGearshiftBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)this.method_9564().method_11657(LEFT_POWERED, false));
      this.method_9590((class_2680)this.method_9564().method_11657(RIGHT_POWERED, false));
   }

   public class_2680 updateAfterWrenched(class_2680 newState, class_1838 context) {
      return super.updateAfterWrenched(this.getPoweredState(context.method_8045(), newState, context.method_8037()), context);
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder.method_11667(new class_2769[]{LEFT_POWERED}).method_11667(new class_2769[]{RIGHT_POWERED}));
   }

   @Nullable
   public class_2680 method_9605(class_1750 pContext) {
      class_2350 lookingDirection = pContext.method_7715();
      boolean shiftKeyDown = pContext.method_8036().method_5715();
      class_2351 preferredAxis = RotatedPillarKineticBlock.getPreferredAxis(pContext);
      boolean axisAlongFirst = false;
      class_2350 darkDirection;
      if (preferredAxis != null && preferredAxis != lookingDirection.method_10166() && !shiftKeyDown) {
         darkDirection = lookingDirection;
         if (preferredAxis == class_2351.field_11048) {
            axisAlongFirst = true;
         } else if (preferredAxis == class_2351.field_11052 && lookingDirection.method_10166() == class_2351.field_11048) {
            axisAlongFirst = true;
         }
      } else if (lookingDirection.method_10166().method_10179()) {
         darkDirection = lookingDirection.method_10160();
         if (lookingDirection.method_10166() == class_2351.field_11048) {
            axisAlongFirst = true;
         }
      } else {
         darkDirection = pContext.method_8042().method_10160();
         if (pContext.method_8042().method_10166() == class_2351.field_11051) {
            axisAlongFirst = true;
         }
      }

      if (shiftKeyDown) {
         darkDirection = darkDirection.method_10153();
      }

      class_2680 state = (class_2680)((class_2680)this.method_9564().method_11657(FACING, darkDirection))
         .method_11657(AXIS_ALONG_FIRST_COORDINATE, axisAlongFirst);
      return this.getPoweredState(pContext.method_8045(), state, pContext.method_8037());
   }

   public void method_9612(class_2680 state, class_1937 level, class_2338 pos, class_2248 blockIn, class_2338 fromPos, boolean isMoving) {
      if (!level.field_9236) {
         boolean previouslyLeftPowered = (Boolean)state.method_11654(LEFT_POWERED);
         boolean previouslyRightPowered = (Boolean)state.method_11654(RIGHT_POWERED);
         class_2680 newState = this.getPoweredState(level, state, pos);
         if (previouslyLeftPowered != (Boolean)newState.method_11654(LEFT_POWERED) || previouslyRightPowered != (Boolean)newState.method_11654(RIGHT_POWERED)) {
            this.detachKinetics(level, pos, true);
            level.method_8652(pos, newState, 2);
         }
      }
   }

   public class_2680 getPoweredState(class_1937 level, class_2680 state, class_2338 pos) {
      class_2350 leftDirection = this.getLeftDirection(state);
      class_2350 rightDirection = this.getRightDirection(state);
      int leftSignal = level.method_49808(pos.method_10081(leftDirection.method_10163()), leftDirection);
      int rightSignal = level.method_49808(pos.method_10081(rightDirection.method_10163()), rightDirection);
      boolean previouslyLeftPowered = (Boolean)state.method_11654(LEFT_POWERED);
      if (previouslyLeftPowered != leftSignal > 0) {
         state = (class_2680)state.method_28493(LEFT_POWERED);
      }

      boolean previouslyRightPowered = (Boolean)state.method_11654(RIGHT_POWERED);
      if (previouslyRightPowered != rightSignal > 0) {
         state = (class_2680)state.method_28493(RIGHT_POWERED);
      }

      return state;
   }

   public void detachKinetics(class_1937 worldIn, class_2338 pos, boolean reAttachNextTick) {
      class_2586 be = worldIn.method_8321(pos);
      if (be instanceof KineticBlockEntity) {
         RotationPropagator.handleRemoved(worldIn, pos, (KineticBlockEntity)be);
         if (reAttachNextTick) {
            worldIn.method_39280(pos, this, 1, class_1953.field_9315);
         }
      }
   }

   public class_2350 getLeftDirection(class_2680 state) {
      return (class_2350)state.method_11654(FACING);
   }

   public class_2350 getRightDirection(class_2680 state) {
      return this.getLeftDirection(state).method_10153();
   }

   public Class<SplitShaftBlockEntity> getBlockEntityClass() {
      return SplitShaftBlockEntity.class;
   }

   public class_2591<? extends SplitShaftBlockEntity> getBlockEntityType() {
      return (class_2591<? extends SplitShaftBlockEntity>)SimBlockEntityTypes.DIRECTIONAL_GEARSHIFT.get();
   }

   public void method_9588(class_2680 state, class_3218 worldIn, class_2338 pos, class_5819 random) {
      if (worldIn.method_8321(pos) instanceof KineticBlockEntity kte) {
         RotationPropagator.handleAdded(worldIn, pos, kte);
      }
   }

   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      class_1269 interactionResult = super.onWrenched(state, context);
      if (interactionResult.method_23665() && !context.method_8045().field_9236) {
         this.detachKinetics(context.method_8045(), context.method_8037(), true);
      }

      return interactionResult;
   }
}
