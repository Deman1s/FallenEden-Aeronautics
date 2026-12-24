package dev.ryanhcode.offroad.content.blocks.rock_cutting_wheel;

import com.simibubi.create.api.behaviour.movement.MovementBehaviour;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.content.contraptions.render.ContraptionMatrices;
import com.simibubi.create.foundation.virtualWorld.VirtualRenderWorld;
import dev.ryanhcode.offroad.content.blocks.borehead_bearing.BoreheadBearingBlockEntity;
import dev.ryanhcode.offroad.content.entities.BoreheadContraptionEntity;
import dev.ryanhcode.sable.Sable;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_4597;
import net.minecraft.class_2350.class_2351;

public class RockCuttingWheelMovementBehaviour implements MovementBehaviour {
   public static final double SEARCH_ORIGIN_OFFSET = 1.0;

   private static boolean reverseRotation(class_2351 bearingAxis, float bearingSpeed, class_2350 localDir, boolean axisAlongFirst, class_2338 localPos) {
      class_2351 rotationAxis;
      if (localDir.method_10166().method_10178()) {
         rotationAxis = axisAlongFirst ? class_2351.field_11051 : class_2351.field_11048;
      } else {
         boolean facingUp = axisAlongFirst == (localDir.method_10148() == 0);
         rotationAxis = facingUp ? class_2351.field_11052 : localDir.method_10170().method_10166();
      }

      if (localDir.method_10166() != bearingAxis) {
         return false;
      } else {
         return switch (rotationAxis) {
            case field_11051 -> localPos.method_10260() == 0
               ? (
                  localDir.method_10166() == class_2351.field_11048
                     ? localPos.method_10264() > 0 == bearingSpeed > 0.0F
                     : localPos.method_10263() > 0 != bearingSpeed > 0.0F
               )
               : localPos.method_10260() <= 0;
            case field_11052 -> localPos.method_10264() == 0
               ? (
                  localDir.method_10166() == class_2351.field_11051
                     ? localDir.method_10165() > 0 == localPos.method_10263() > 0 != bearingSpeed > 0.0F
                     : localDir.method_10148() > 0 == localPos.method_10260() > 0 == bearingSpeed > 0.0F
               )
               : localPos.method_10264() > 0 != (localDir.method_10148() < 0 || localDir.method_10165() < 0);
            case field_11048 -> localPos.method_10263() == 0
               ? (
                  localDir.method_10166() == class_2351.field_11052
                     ? localDir.method_10164() > 0 == localPos.method_10260() > 0 != bearingSpeed > 0.0F
                     : localPos.method_10264() > 0 == bearingSpeed > 0.0F
               )
               : localPos.method_10263() > 0 != (localDir == class_2350.field_11033);
            default -> throw new MatchException(null, null);
         };
      }
   }

   public void startMoving(MovementContext context) {
   }

   public void tick(MovementContext context) {
      if (context.contraption.entity instanceof BoreheadContraptionEntity contraptionEntity) {
         if (context.world.field_9236 && context.temporaryData == null) {
            context.temporaryData = LerpedFloat.angular();
         }

         class_2338 controllerPos = contraptionEntity.getControllerPos();
         if (context.world.method_8321(controllerPos) instanceof BoreheadBearingBlockEntity bhbe) {
            boolean meetsSpeed = Math.abs(bhbe.getSpeed()) > 0.1;
            if (!context.world.field_9236) {
               if (!context.data.method_10545("Initialized")) {
                  int newIndex = bhbe.requestNewIndexAndIncrement(context);
                  if (newIndex != -1) {
                     context.data.method_10569("Index", newIndex);
                  }

                  context.data.method_10556("Initialized", true);
               }

               if (meetsSpeed && !bhbe.isStalled()) {
                  class_2338 pos = context.localPos;
                  class_2680 state = context.state;
                  class_243 centerPos = pos.method_46558();
                  class_2382 facingNormal = ((class_2350)state.method_11654(class_2741.field_12525)).method_10163();
                  centerPos = centerPos.method_1031(facingNormal.method_10263() * 1.0, facingNormal.method_10264() * 1.0, facingNormal.method_10260() * 1.0);
                  class_243 contraptionProjectedPos = context.contraption.entity.toGlobalVector(centerPos, 1.0F);
                  class_243 sublevelProjected = Sable.HELPER.projectOutOfSubLevel(context.world, contraptionProjectedPos);
                  bhbe.updatePosition(context.data.method_10550("Index"), sublevelProjected);
               }
            } else if (context.temporaryData instanceof LerpedFloat lerpingObject) {
               float clientRotationSpeed = bhbe.getRotationSpeed() * 8.0F;
               class_2680 state = context.state;
               boolean reversed = reverseRotation(
                  contraptionEntity.getRotationAxis(),
                  contraptionEntity.getAngleDelta(),
                  (class_2350)state.method_11654(class_2741.field_12525),
                  (Boolean)state.method_11654(RockCuttingWheelBlock.AXIS_ALONG_FIRST_COORDINATE),
                  context.localPos
               );
               if (reversed) {
                  clientRotationSpeed *= -1.0F;
               }

               if (!bhbe.isStalled() && meetsSpeed && !bhbe.isSlowingDown()) {
                  lerpingObject.chase(lerpingObject.getValue() + clientRotationSpeed, 0.3, Chaser.EXP);
               }

               lerpingObject.tickChaser();
            }
         }
      }
   }

   public void renderInContraption(MovementContext context, VirtualRenderWorld renderWorld, ContraptionMatrices matrices, class_4597 buffer) {
      if (context.temporaryData == null) {
         context.temporaryData = LerpedFloat.angular();
      }

      RockCuttingWheelRenderer.renderInContraption(context, renderWorld, matrices, buffer);
   }

   public boolean isActive(MovementContext context) {
      return context.contraption.entity instanceof BoreheadContraptionEntity;
   }
}
