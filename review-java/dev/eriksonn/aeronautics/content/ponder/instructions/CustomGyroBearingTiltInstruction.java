package dev.eriksonn.aeronautics.content.ponder.instructions;

import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.gyroscopic_propeller_bearing.GyroscopicPropellerBearingBlockEntity;
import java.util.Objects;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.level.PonderLevel;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.TickingInstruction;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2741;
import net.minecraft.class_7833;
import org.joml.Quaternionf;
import org.joml.Vector3d;

public class CustomGyroBearingTiltInstruction extends TickingInstruction {
   protected final class_2338 location;
   protected final int ticks;
   protected final ElementLink<WorldSectionElement> link;
   protected final boolean directMotion;
   protected final boolean reversed;
   protected WorldSectionElement element;
   protected Quaternionf blockRot;
   protected class_243 blockNormal;

   public CustomGyroBearingTiltInstruction(ElementLink<WorldSectionElement> link, class_2338 location, int ticks, boolean directMotion) {
      this(link, location, ticks, directMotion, false);
   }

   public CustomGyroBearingTiltInstruction(ElementLink<WorldSectionElement> link, class_2338 location, int ticks, boolean directMotion, boolean reversed) {
      super(false, ticks);
      this.location = location;
      this.ticks = ticks;
      this.link = link;
      this.directMotion = directMotion;
      this.reversed = reversed;
   }

   static Quaternionf getBlockStateOrientation(class_2350 facing) {
      Quaternionf orientation;
      if (facing.method_10166().method_10179()) {
         orientation = class_7833.field_40716.rotationDegrees(AngleHelper.horizontalAngle(facing.method_10153()));
      } else {
         orientation = new Quaternionf();
      }

      orientation.mul(class_7833.field_40714.rotationDegrees(-90.0F - AngleHelper.verticalAngle(facing)));
      return orientation;
   }

   protected final void firstTick(PonderScene scene) {
      super.firstTick(scene);
      PonderLevel level = scene.getWorld();
      if (this.link != null) {
         this.element = Objects.requireNonNull((WorldSectionElement)scene.resolve(this.link), "element");
      }

      if (level.method_8320(this.location).method_28498(class_2741.field_12525)) {
         Quaternionf q = getBlockStateOrientation((class_2350)level.method_8320(this.location).method_11654(class_2741.field_12525));
         this.blockNormal = class_243.method_24954(((class_2350)level.method_8320(this.location).method_11654(class_2741.field_12525)).method_10163());
         this.blockRot = new Quaternionf(q);
      }
   }

   public void tick(PonderScene scene) {
      super.tick(scene);
      PonderLevel level = scene.getWorld();
      if (level.method_8321(this.location) instanceof GyroscopicPropellerBearingBlockEntity gbe) {
         Vector3d target = new Vector3d(0.0, 1.0, 0.0);
         if (this.element != null) {
            class_243 rot = this.element.getAnimatedRotation();
            target.set(0.0, 1.0, 0.0);
            target.rotateX((float) (Math.PI / 180.0) * -rot.field_1352)
               .rotateZ((float) (Math.PI / 180.0) * -rot.field_1350)
               .rotateY((float) (Math.PI / 180.0) * -rot.field_1351);
         }

         float lerpAmount = 1.0F;
         if (!this.directMotion) {
            lerpAmount = 1.0F - (float)super.remainingTicks / super.totalTicks;
         }

         if (this.reversed) {
            lerpAmount = 1.0F - lerpAmount;
         }

         gbe.setStrictTilt(target, lerpAmount, 1.0);
      }
   }
}
