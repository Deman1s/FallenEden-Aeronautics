package dev.ryanhcode.offroad.content.entities;

import com.simibubi.create.api.behaviour.movement.MovementBehaviour;
import com.simibubi.create.content.contraptions.Contraption;
import com.simibubi.create.content.contraptions.ControlledContraptionEntity;
import com.simibubi.create.content.contraptions.IControlContraption;
import com.simibubi.create.content.contraptions.StructureTransform;
import com.simibubi.create.content.contraptions.actors.contraptionControls.ContraptionControlsMovement;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import dev.ryanhcode.offroad.content.blocks.borehead_bearing.BoreheadBearingBlockEntity;
import dev.ryanhcode.offroad.content.blocks.rock_cutting_wheel.RockCuttingWheelMovementBehaviour;
import dev.ryanhcode.offroad.content.contraptions.borehead_contraption.BoreheadBearingContraption;
import dev.ryanhcode.offroad.index.OffroadEntityTypes;
import net.createmod.catnip.math.AngleHelper;
import net.minecraft.class_1299;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2415;
import net.minecraft.class_243;
import net.minecraft.class_2470;
import net.minecraft.class_2487;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_3499.class_3501;

public class BoreheadContraptionEntity extends ControlledContraptionEntity {
   public BoreheadContraptionEntity(class_1299<?> type, class_1937 world) {
      super(type, world);
   }

   public static BoreheadContraptionEntity create(class_1937 world, IControlContraption controller, Contraption contraption) {
      BoreheadContraptionEntity entity = new BoreheadContraptionEntity((class_1299<?>)OffroadEntityTypes.BOREHEAD_CONTRAPTION_ENTITY.get(), world);
      entity.setControllerPos(controller.getBlockPosition());
      entity.setContraption(contraption);
      return entity;
   }

   protected boolean shouldActorTrigger(
      MovementContext context, class_3501 blockInfo, MovementBehaviour actor, class_243 actorPosition, class_2338 gridPosition
   ) {
      if (!(actor instanceof RockCuttingWheelMovementBehaviour) && !(actor instanceof ContraptionControlsMovement)) {
         context.disabled = true;
         return false;
      } else {
         return super.shouldActorTrigger(context, blockInfo, actor, actorPosition, gridPosition);
      }
   }

   protected boolean isActorActive(MovementContext context, MovementBehaviour actor) {
      if (!(actor instanceof RockCuttingWheelMovementBehaviour) && !(actor instanceof ContraptionControlsMovement)) {
         context.disabled = true;
         return false;
      } else {
         return super.isActorActive(context, actor);
      }
   }

   public void setControllerPos(class_2338 controllerPos) {
      this.controllerPos = controllerPos;
   }

   public class_2338 getControllerPos() {
      return this.controllerPos;
   }

   public void setContraption(Contraption contraption) {
      super.setContraption(contraption);
   }

   public float getAngle(float partialTicks) {
      if (this.getController() instanceof BoreheadBearingBlockEntity be && be.isSlowingDown()) {
         return be.getInterpolatedAngle(partialTicks - 1.0F);
      } else {
         return partialTicks == 1.0F ? this.angle : AngleHelper.angleLerp(partialTicks, this.prevAngle, this.angle);
      }
   }

   public float getAngleDelta() {
      return this.angleDelta;
   }

   protected void readAdditional(class_2487 compound, boolean spawnPacket) {
      if (compound.method_10545("Contraption")) {
         compound.method_10562("Contraption").method_10582("Type", "offroad:borehead_contraption");
      }

      super.readAdditional(compound, spawnPacket);
   }

   protected StructureTransform makeStructureTransform() {
      StructureTransform transform = super.makeStructureTransform();
      transform.angle = 0;
      transform.rotation = class_2470.field_11467;
      transform.mirror = class_2415.field_11302;
      transform.rotationAxis = class_2351.field_11048;
      return transform;
   }

   public BoreheadBearingContraption getContraption() {
      return (BoreheadBearingContraption)this.contraption;
   }
}
