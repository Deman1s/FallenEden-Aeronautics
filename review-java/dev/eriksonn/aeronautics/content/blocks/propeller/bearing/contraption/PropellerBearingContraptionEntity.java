package dev.eriksonn.aeronautics.content.blocks.propeller.bearing.contraption;

import com.simibubi.create.content.contraptions.Contraption;
import com.simibubi.create.content.contraptions.ControlledContraptionEntity;
import com.simibubi.create.content.contraptions.IControlContraption;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.propeller_bearing.PropellerBearingBlockEntity;
import dev.eriksonn.aeronautics.index.AeroEntityTypes;
import dev.simulated_team.simulated.util.SimMathUtils;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1299;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_4587;
import net.minecraft.class_2350.class_2351;
import org.joml.Quaternionf;

public class PropellerBearingContraptionEntity extends ControlledContraptionEntity {
   public Quaternionf tiltQuat = new Quaternionf();
   public Quaternionf previousTiltQuat = new Quaternionf();
   public class_2350 direction = class_2350.field_11036;
   Quaternionf interpolatedQuat = new Quaternionf();

   public PropellerBearingContraptionEntity(class_1299<?> type, class_1937 world) {
      super(type, world);
   }

   public static ControlledContraptionEntity create(class_1937 world, IControlContraption controller, Contraption contraption) {
      PropellerBearingContraptionEntity entity = new PropellerBearingContraptionEntity(
         (class_1299<?>)AeroEntityTypes.PROPELLER_CONTROLLED_CONTRAPTION.get(), world
      );
      entity.setControllerPos(controller.getBlockPosition());
      entity.setContraption(contraption);
      return entity;
   }

   public PropellerBearingBlockEntity getBearingEntity() {
      if (this.controllerPos == null) {
         return null;
      } else if (!this.method_37908().method_8477(this.controllerPos)) {
         return null;
      } else {
         class_2586 te = this.method_37908().method_8321(this.controllerPos);
         return !(te instanceof PropellerBearingBlockEntity) ? null : (PropellerBearingBlockEntity)te;
      }
   }

   Quaternionf getInterpolatedQuat(float partialTick) {
      return this.previousTiltQuat.slerp(this.tiltQuat, partialTick, this.interpolatedQuat);
   }

   public class_243 applyRotation(class_243 localPos, float partialTicks) {
      localPos = VecHelper.rotate(localPos, this.getAngle(partialTicks), this.rotationAxis);
      return SimMathUtils.rotateQuatReverse(localPos, this.getInterpolatedQuat(partialTicks));
   }

   public class_243 reverseRotation(class_243 localPos, float partialTicks) {
      localPos = SimMathUtils.rotateQuat(localPos, this.getInterpolatedQuat(partialTicks));
      return VecHelper.rotate(localPos, -this.getAngle(partialTicks), this.rotationAxis);
   }

   public float getAngle(float partialTicks) {
      if (this.getController() instanceof PropellerBearingBlockEntity tile && tile.disassemblySlowdown) {
         return tile.getInterpolatedAngle(partialTicks - 1.0F);
      } else {
         return partialTicks == 1.0F ? this.angle : AngleHelper.angleLerp(partialTicks, this.prevAngle, this.angle);
      }
   }

   @Environment(EnvType.CLIENT)
   public void applyLocalTransforms(class_4587 poseStack, float partialTicks) {
      float angle = this.getAngle(partialTicks);
      class_2351 axis = this.getRotationAxis();
      class_243 normal = new class_243(this.direction.method_10148(), this.direction.method_10164(), this.direction.method_10165());
      normal = normal.method_1021(0.75);
      ((PoseTransformStack)((PoseTransformStack)((PoseTransformStack)((PoseTransformStack)((PoseTransformStack)TransformStack.of(poseStack)
                        .nudge(this.method_5628()))
                     .center())
                  .translate(normal.method_1021(-1.0)))
               .rotate(this.getInterpolatedQuat(partialTicks))
               .translate(normal))
            .rotateDegrees(angle, axis))
         .uncenter();
   }

   public void setControllerPos(class_2338 controllerPos) {
      this.controllerPos = controllerPos;
   }

   public void setContraption(Contraption contraption) {
      super.setContraption(contraption);
   }
}
