package dev.eriksonn.aeronautics.content.ponder.instructions;

import dev.eriksonn.aeronautics.content.particle.PropellerAirParticleData;
import dev.simulated_team.simulated.mixin.accessor.WorldSectionElementAccessor;
import dev.simulated_team.simulated.util.SimMathUtils;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.level.PonderLevel;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.TickingInstruction;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_5819;
import net.minecraft.class_7833;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;

public class PropellerParticleSpawningInstruction extends TickingInstruction {
   PropellerParticleSpawningInstruction.ParticleSpawner spawner;

   public PropellerParticleSpawningInstruction(
      @Nullable ElementLink<WorldSectionElement> link,
      class_2338 location,
      class_2350 direction,
      int ticks,
      float particleAmount,
      float particleSpeed,
      float radius
   ) {
      this(link, location, direction, ticks, particleAmount, particleSpeed, radius, false);
   }

   public PropellerParticleSpawningInstruction(
      @Nullable ElementLink<WorldSectionElement> link,
      class_2338 location,
      class_2350 direction,
      int ticks,
      float particleAmount,
      float particleSpeed,
      float radius,
      boolean hasCollision
   ) {
      super(false, ticks);
      this.spawner = new PropellerParticleSpawningInstruction.ParticleSpawner(link, location, direction, particleAmount, particleSpeed, radius, hasCollision);
   }

   public void tick(PonderScene scene) {
      super.tick(scene);
      this.spawner.tick(scene);
   }

   public static class ParticleSpawner {
      protected final class_2338 location;
      protected ElementLink<WorldSectionElement> link;
      protected float radius;
      protected final Quaternionf rot = new Quaternionf();
      protected float particleAmount;
      protected float particleSpeed;
      protected boolean hasCollision;

      ParticleSpawner(
         @Nullable ElementLink<WorldSectionElement> link,
         class_2338 location,
         class_2350 direction,
         float particleAmount,
         float particleSpeed,
         float radius,
         boolean hasCollision
      ) {
         this.link = link;
         this.location = location;
         this.hasCollision = hasCollision;
         this.radius = radius;
         this.particleAmount = particleAmount;
         this.particleSpeed = particleSpeed / 20.0F;
         if (direction.method_10166().method_10179()) {
            this.rot.set(class_7833.field_40716.rotationDegrees(AngleHelper.horizontalAngle(direction.method_10153())));
         }

         this.rot.mul(class_7833.field_40714.rotationDegrees(-90.0F - AngleHelper.verticalAngle(direction)));
      }

      void tick(PonderScene scene) {
         PonderLevel level = scene.getWorld();
         float particleCount = this.particleAmount + level.field_9229.method_43057() - 1.0F;
         class_243 totalOffset = VecHelper.getCenterOf(this.location);
         Quaternionf elementRot = new Quaternionf();
         if (this.link != null) {
            WorldSectionElement element = (WorldSectionElement)scene.resolve(this.link);
            if (element != null) {
               class_243 elementOffset = element.getAnimatedOffset();
               class_243 rotation = new class_243(
                  Math.toRadians(element.getAnimatedRotation().field_1352),
                  Math.toRadians(element.getAnimatedRotation().field_1351),
                  Math.toRadians(element.getAnimatedRotation().field_1350)
               );
               elementRot.mul(new Quaternionf((float)Math.sin(rotation.field_1352 / 2.0), 0.0F, 0.0F, (float)Math.cos(rotation.field_1352 / 2.0)));
               elementRot.mul(new Quaternionf(0.0F, 0.0F, (float)Math.sin(rotation.field_1350 / 2.0), (float)Math.cos(rotation.field_1350 / 2.0)));
               elementRot.mul(new Quaternionf(0.0F, (float)Math.sin(rotation.field_1351 / 2.0), 0.0F, (float)Math.cos(rotation.field_1351 / 2.0)));
               totalOffset = totalOffset.method_1020(((WorldSectionElementAccessor)element).getCenterOfRotation());
               totalOffset = SimMathUtils.rotateQuatReverse(totalOffset, elementRot);
               totalOffset = totalOffset.method_1019(((WorldSectionElementAccessor)element).getCenterOfRotation());
               totalOffset = totalOffset.method_1019(elementOffset);
            }
         }

         for (int i = 0; i < particleCount; i++) {
            double R = this.radius * Math.sqrt(level.field_9229.method_43057());
            double angle = (Math.PI * 2) * level.field_9229.method_43057();
            class_243 randomOffset = VecHelper.offsetRandomly(class_243.field_1353, class_5819.method_43047(), 0.5F);
            randomOffset = new class_243(randomOffset.field_1352, 0.0, randomOffset.field_1350);
            class_243 particlePos = new class_243(Math.cos(angle) * R, 0.0, Math.sin(angle) * R).method_1019(randomOffset);
            class_243 speedVector = new class_243(0.0, this.particleSpeed, 0.0);
            particlePos = SimMathUtils.rotateQuatReverse(particlePos, this.rot);
            particlePos = SimMathUtils.rotateQuatReverse(particlePos, elementRot);
            speedVector = SimMathUtils.rotateQuatReverse(speedVector, this.rot);
            speedVector = SimMathUtils.rotateQuatReverse(speedVector, elementRot);
            particlePos = particlePos.method_1019(totalOffset);
            level.method_8406(
               new PropellerAirParticleData(this.hasCollision, true),
               particlePos.field_1352,
               particlePos.field_1351,
               particlePos.field_1350,
               speedVector.method_10216(),
               speedVector.method_10214(),
               speedVector.method_10215()
            );
         }
      }
   }
}
