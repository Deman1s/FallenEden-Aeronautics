package dev.ryanhcode.offroad.content.ponder.instructions;

import dev.ryanhcode.offroad.content.blocks.borehead_bearing.BoreheadBearingBlockEntity;
import dev.ryanhcode.offroad.index.OffroadBlockEntityTypes;
import java.util.Optional;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.PonderInstruction;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2591;

public class ChangeBoreheadAndContraptionSpeedInstruction extends PonderInstruction {
   private final class_2338 boreheadBearingPos;
   private final float targetSpeed;
   private final ElementLink<WorldSectionElement> contraption;
   private final ChangeBoreheadAndContraptionSpeedInstruction.RotationAxis axis;
   public boolean startSlowing;
   public boolean forcedStop;
   private boolean stopped;
   private boolean firstTick = true;

   public ChangeBoreheadAndContraptionSpeedInstruction(
      class_2338 boreheadBearingPos,
      ElementLink<WorldSectionElement> contraption,
      ChangeBoreheadAndContraptionSpeedInstruction.RotationAxis axis,
      float targetSpeed
   ) {
      this.boreheadBearingPos = boreheadBearingPos;
      this.targetSpeed = targetSpeed;
      this.contraption = contraption;
      this.axis = axis;
   }

   public boolean isComplete() {
      return this.forcedStop ? true : this.stopped;
   }

   public void tick(PonderScene scene) {
      Optional<BoreheadBearingBlockEntity> be = scene.getWorld()
         .method_35230(this.boreheadBearingPos, (class_2591)OffroadBlockEntityTypes.BOREHEAD_BEARING.get());
      if (be.isPresent()) {
         BoreheadBearingBlockEntity bhb = be.get();
         if (this.firstTick) {
            bhb.setSpeed(this.targetSpeed);
            this.firstTick = false;
         }

         WorldSectionElement resolve = (WorldSectionElement)scene.resolve(this.contraption);
         if (resolve != null) {
            float currentRotationRate = bhb.getRotationSpeed();
            class_243 vec3 = resolve.getAnimatedRotation();

            resolve.setAnimatedRotation(switch (this.axis) {
               case X -> vec3.method_1031(currentRotationRate, 0.0, 0.0);
               case Y -> vec3.method_1031(0.0, currentRotationRate, 0.0);
               case Z -> vec3.method_1031(0.0, 0.0, currentRotationRate);
               default -> null;
            }, false);
            if (this.startSlowing && resolve.getAnimatedRotation().method_1033() < 0.1) {
               this.stopped = true;
            }
         }
      }
   }

   public void reset(PonderScene scene) {
      super.reset(scene);
      this.firstTick = true;
      this.stopped = false;
      this.forcedStop = false;
      this.startSlowing = false;
   }

   public static enum RotationAxis {
      X,
      Y,
      Z;
   }
}
