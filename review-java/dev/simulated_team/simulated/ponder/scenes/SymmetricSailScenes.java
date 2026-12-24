package dev.simulated_team.simulated.ponder.scenes;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.WorldInstructions;
import dev.ryanhcode.sable.api.physics.force.ForceGroup;
import dev.ryanhcode.sable.api.physics.force.ForceGroups;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.content.blocks.analog_transmission.AnalogTransmissionBlockEntity;
import dev.simulated_team.simulated.content.blocks.portable_engine.PortableEngineBlockEntity;
import dev.simulated_team.simulated.content.blocks.symmetric_sail.SymmetricSailBlock;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.mixin_interface.ponder.TextWindowElementExtension;
import dev.simulated_team.simulated.ponder.SmoothMovementUtils;
import dev.simulated_team.simulated.ponder.instructions.ChasingLineInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomAnimateParrotInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomAnimateWorldSectionInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomParrotFlappingInstruction;
import dev.simulated_team.simulated.ponder.instructions.OBBOutlineInstruction;
import dev.simulated_team.simulated.ponder.instructions.PullTheAssemblerKronkInstruction;
import dev.simulated_team.simulated.ponder.instructions.ScaleSceneInstruction;
import dev.simulated_team.simulated.ponder.instructions.ScrollingSceneInstruction;
import dev.simulated_team.simulated.ponder.instructions.SimAnimateBEInstruction;
import dev.simulated_team.simulated.ponder.instructions.TranslateYSceneInstruction;
import dev.simulated_team.simulated.ponder.instructions.WindstreamInstruction;
import dev.simulated_team.simulated.ponder.records.PonderLineRecord;
import dev.simulated_team.simulated.ponder.records.ScrollingSceneRecord;
import java.util.ArrayList;
import java.util.List;
import net.createmod.catnip.data.Iterate;
import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.ParrotElement;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.element.ParrotPose.FacePointOfInterestPose;
import net.createmod.ponder.api.scene.EffectInstructions;
import net.createmod.ponder.api.scene.OverlayInstructions;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.createmod.ponder.api.scene.SelectionUtil;
import net.createmod.ponder.api.scene.VectorUtil;
import net.createmod.ponder.foundation.element.TextWindowElement;
import net.createmod.ponder.foundation.instruction.RotateSceneInstruction;
import net.createmod.ponder.foundation.instruction.TextInstruction;
import net.minecraft.class_1767;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2363;
import net.minecraft.class_238;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2350.class_2351;
import org.joml.Matrix3d;
import org.joml.Vector3d;

public class SymmetricSailScenes {
   public static void symmetricSailMain(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      VectorUtil vector = util.vector();
      EffectInstructions effects = scene.effects();
      scene.title("symmetric_sail", "Using Sails and Symmetric Sails on Simulated Contraptions");
      int offset = 87;
      scene.configureBasePlate(87, 0, 9);
      scene.addInstruction(new TranslateYSceneInstruction(-1.0F, 0));
      scene.addInstruction(new ScaleSceneInstruction(0.66F, 1));
      scene.removeShadow();
      class_2338 assembler = new class_2338(88, 3, 4);
      class_2338 portableEngine = new class_2338(92, 3, 4);
      class_2338 steeringWheelPos = new class_2338(94, 4, 4);
      Selection steeringWheel = select.position(steeringWheelPos);
      class_2338 bearing = new class_2338(94, 3, 4);
      Selection planeRudderSelection = select.fromTo(95, 2, 4, 96, 4, 4).add(select.position(bearing.method_10074()));
      Selection planeBodySelection = select.fromTo(86, 1, 0, 97, 4, 8).substract(planeRudderSelection).substract(select.fromTo(95, 2, 3, 95, 2, 4));
      Selection baseplateStart = select.fromTo(87, 0, 0, 95, 0, 8);
      Selection baseplateLong = select.fromTo(0, 0, 0, 86, 0, 8);
      Selection baseplate2Long = select.fromTo(1, 1, 0, 80, 1, 7);
      ElementLink<WorldSectionElement> baseplate = scene.world().showIndependentSection(baseplateStart, class_2350.field_11036);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(assembler, true, true));
      scene.idle(10);
      ElementLink<WorldSectionElement> planeBody = world.showIndependentSection(planeBodySelection, class_2350.field_11033);
      ElementLink<WorldSectionElement> planeRudder = world.showIndependentSection(planeRudderSelection, class_2350.field_11033);
      scene.special().movePointOfInterest(new class_2338(0, 3, 4));
      ElementLink<ParrotElement> seatBirb = scene.special().createBirb(vector.of(86.5, 2.5, 4.5), FacePointOfInterestPose::new);
      List<ElementLink<WorldSectionElement>> planeParts = new ArrayList<>(List.of(planeBody, planeRudder));

      for (ElementLink<WorldSectionElement> planePart : planeParts) {
         world.configureCenterOfRotation(planePart, vector.centerOf(bearing));
      }

      scene.idle(1);
      scene.addInstruction(new CustomParrotFlappingInstruction(seatBirb));
      scene.idle(19);
      scene.overlay().showControls(vector.of(96.0, 3.5, 4.5), Pointing.UP, 70).withItem(SimBlocks.WHITE_SYMMETRIC_SAIL.asStack());
      scene.idle(2);
      overlay.showText(65).text("Symmetric Sail").pointAt(vector.of(96.0, 3.5, 4.5)).colored(PonderPalette.MEDIUM).placeNearTarget();
      scene.idle(20);
      scene.overlay().showControls(vector.centerOf(92, 2, 2), Pointing.DOWN, 48).withItem(AllBlocks.SAIL.asStack());
      scene.idle(2);
      overlay.showText(43).text("Regular Sail").pointAt(vector.centerOf(92, 2, 2)).colored(PonderPalette.MEDIUM).placeNearTarget();
      scene.idle(73);
      overlay.showText(90)
         .text("When moving on a Simulated Contraption, Regular Sails provide Lift")
         .pointAt(vector.topOf(91, 2, 4))
         .attachKeyFrame()
         .placeNearTarget();
      scene.idle(60);
      ElementLink<WorldSectionElement> groundClose = scene.world().showIndependentSection(baseplateLong, class_2350.field_11036);
      scene.idle(12);
      scene.overlay().showControls(vector.topOf(portableEngine), Pointing.DOWN, 20).withItem(AllItems.BLAZE_CAKE.asStack());
      scene.world().modifyBlockEntity(portableEngine, PortableEngineBlockEntity.class, be -> {
         be.openHatchOverride = true;
         be.hatchOpenTime = 1.0F;
         be.lastHatchOpenTime = 1.0F;
      });
      scene.idle(5);
      scene.world().modifyBlockEntity(portableEngine, PortableEngineBlockEntity.class, be -> {
         be.openHatchOverride = false;
         be.setCurrentBurnTime(1337);
         be.setSuperHeated(true);
      });
      world.cycleBlockProperty(portableEngine, class_2363.field_11105);
      effects.emitParticles(vector.of(91.9, 3.2, 4.5), effects.simpleParticleEmitter(class_2398.field_11239, class_243.field_1353), 3.0F, 1);
      setSymSailKinetics(scene, util, 64.0F);
      scene.idle(3);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(baseplate, new class_243(5.0, 0.0, 0.0), 60, SmoothMovementUtils.quadraticRise()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(groundClose, new class_243(5.0, 0.0, 0.0), 60, SmoothMovementUtils.quadraticRise()));
      scene.idle(20);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(baseplate, new class_243(15.0, 0.0, 0.0), 40, SmoothMovementUtils.quadraticRise()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(groundClose, new class_243(15.0, 0.0, 0.0), 40, SmoothMovementUtils.quadraticRise()));
      scene.idle(40);
      ElementLink<WorldSectionElement> groundFar = scene.world().showIndependentSectionImmediately(baseplateLong.add(baseplateStart));
      List<ElementLink<WorldSectionElement>> groundParts = new ArrayList<>(List.of(groundClose, groundFar));
      world.moveSection(groundFar, new class_243(-76.0, 0.0, 0.0), 0);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(baseplate, new class_243(96.0, 0.0, 0.0), 120, SmoothMovementUtils.linear()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(groundClose, new class_243(96.0, 0.0, 0.0), 120, SmoothMovementUtils.linear()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(groundFar, new class_243(96.0, 0.0, 0.0), 120, SmoothMovementUtils.linear()));

      for (ElementLink<WorldSectionElement> planePart : planeParts) {
         scene.addInstruction(
            CustomAnimateWorldSectionInstruction.rotate(planePart, new class_243(0.0, 0.0, -12.0), 40, SmoothMovementUtils.quadraticRiseInOut())
         );
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(planePart, new class_243(0.5, 0.5, 0.0), 120, SmoothMovementUtils.quadraticRiseInOut()));
      }

      scene.addInstruction(CustomAnimateParrotInstruction.move(seatBirb, new class_243(0.0, 1.75, 0.0), 40, SmoothMovementUtils.quadraticRiseInOut()));

      for (ElementLink<WorldSectionElement> groundPart : groundParts) {
         scene.addInstruction(
            CustomAnimateWorldSectionInstruction.move(groundPart, new class_243(0.0, -1.0, 0.0), 80, SmoothMovementUtils.quadraticRiseInOut())
         );
      }

      scene.idle(20);
      scene.addInstruction(new RotateSceneInstruction(35.0F, 35.0F, true));
      scene.addInstruction(new TranslateYSceneInstruction(-2.0F, 20));
      scene.addInstruction(CustomAnimateParrotInstruction.move(seatBirb, new class_243(0.4, 0.0, 0.0), 80, SmoothMovementUtils.cubicSmoothing()));
      scene.idle(20);
      scene.addInstruction(CustomAnimateParrotInstruction.move(seatBirb, new class_243(0.1, -0.4, 0.0), 80, SmoothMovementUtils.quadraticRiseInOut()));

      for (ElementLink<WorldSectionElement> planePart : planeParts) {
         scene.addInstruction(
            CustomAnimateWorldSectionInstruction.rotate(planePart, new class_243(0.0, 0.0, 5.0), 80, SmoothMovementUtils.quadraticRiseInOut())
         );
      }

      scene.idle(60);
      overlay.showText(210)
         .text("Lift is generated relative to the speed of the Sail, and is applied perpendicular to its surface")
         .independent()
         .attachKeyFrame();
      scene.idle(20);
      world.hideIndependentSection(baseplate, class_2350.field_11033);
      world.showSectionAndMerge(baseplateStart, class_2350.field_11036, groundClose);
      ScrollingSceneRecord scrollingScene = new ScrollingSceneRecord(scene, groundClose, groundFar, class_2350.field_11034, 96, 140);
      scene.addInstruction(new ScrollingSceneInstruction(scrollingScene, true));
      scene.idle(60);
      int arrowHoldTicks = 200;
      class_243 arrowBase = vector.of(4.0, 3.5, 0.0);
      PonderLineRecord[] thrustArrow = createArrow(arrowBase, 8.0F, 7.0F);
      int thrustArrowColor = ((ForceGroup)ForceGroups.PROPULSION.get()).color();
      drawArrow(scene, thrustArrow, thrustArrowColor, 3, 20, 200);
      linelessTextbox(scene, "Thrust", vector.of(1.0, 3.25, 3.0), PonderPalette.INPUT, 120);
      scene.idle(20);
      PonderLineRecord[] liftArrow = createArrow(arrowBase, 3.0F, 97.0F);
      int liftArrowColor = ((ForceGroup)ForceGroups.LIFT.get()).color();
      drawArrow(scene, liftArrow, liftArrowColor, 3, 20, 170);
      linelessTextbox(scene, "Lift", vector.of(3.1, 5.25, 3.0), PonderPalette.INPUT, 90);
      scene.idle(20);
      PonderLineRecord[] gravityArrow = createArrow(arrowBase, 3.0F, -90.0F);
      int gravityArrowColor = ((ForceGroup)ForceGroups.GRAVITY.get()).color();
      drawArrow(scene, gravityArrow, gravityArrowColor, 3, 20, 140);
      linelessTextbox(scene, "Gravity", vector.of(6.0, 2.5, 3.0), PonderPalette.GREEN, 60);
      scene.idle(10);
      scene.addInstruction(new ScrollingSceneInstruction(scrollingScene, false));
      scene.idle(60);
      overlay.showText(60)
         .text("When enough Lift is generated...")
         .placeNearTarget()
         .colored(PonderPalette.GREEN)
         .pointAt(arrowBase.method_1031(87.0, 0.0, 0.0))
         .attachKeyFrame();
      scene.idle(60);
      PonderLineRecord[] netForceArrow = createArrow(arrowBase, 7.0F, 0.0F);
      lerpArrow(scene, liftArrow, netForceArrow, liftArrowColor, 20);
      lerpArrow(scene, thrustArrow, netForceArrow, thrustArrowColor, 20);
      lerpArrow(scene, gravityArrow, netForceArrow, gravityArrowColor, 20);
      scene.idle(15);
      drawArrow(scene, netForceArrow, PonderPalette.INPUT.getColor(), 5, 10, 95);
      linelessTextbox(scene, "Direction of Travel", vector.of(2.5, 3.0, 3.0), PonderPalette.INPUT, 100);
      scene.addInstruction(new ScrollingSceneInstruction(scrollingScene, true));
      scene.idle(20);
      linelessTextbox(scene, "...Flight can be achieved", vector.of(3.05, 5.0, 3.0), PonderPalette.GREEN, 80);
      scene.idle(90);
      scene.addInstruction(new CustomParrotFlappingInstruction(seatBirb, 40.0F, 40));
      scene.addInstruction(CustomAnimateParrotInstruction.move(seatBirb, vector.of(-3.0, 2.0, 0.0), 40, SmoothMovementUtils.quadraticRise()));
      scene.idle(20);
      scene.addInstruction(CustomAnimateParrotInstruction.move(seatBirb, vector.of(0.0, 0.5, 0.0), 10, SmoothMovementUtils.quadraticRise()));
      scene.idle(10);
      scene.addInstruction(CustomAnimateParrotInstruction.move(seatBirb, vector.of(0.0, 50.0, 0.0), 0, SmoothMovementUtils.quadraticRise()));
      scene.addInstruction(new RotateSceneInstruction(-35.0F, 35.0F, true));
      scene.addInstruction(new TranslateYSceneInstruction(-1.0F, 20));
      scene.addInstruction(new ScrollingSceneInstruction(scrollingScene, false));
      scene.idle(20);
      class_238 bb1 = new class_238(95.5, 2.35, 4.35, 97.5, 5.35, 4.65);
      scene.addInstruction(new OBBOutlineInstruction(bb1, new class_243(0.0, 0.0, 7.0), false, PonderPalette.RED, "rudderOutline", 80));
      overlay.showText(80)
         .text("Unlike Regular Sails, Symmetric Sails only produce Drag")
         .placeNearTarget()
         .colored(PonderPalette.RED)
         .pointAt(vector.centerOf(96, 4, 4))
         .attachKeyFrame();
      scene.idle(100);
      overlay.showText(80)
         .text("Note that when moving parallel to the direction of motion, they have no effect")
         .colored(PonderPalette.BLUE)
         .placeNearTarget()
         .pointAt(vector.centerOf(95, 4, 4));
      class_238 bb2 = new class_238(7.5, 3.0, 3.0, 8.5, 6.0, 5.0);
      class_243 windDir = vector.of(3.0, 0.0, 0.0);

      for (int i = 0; i < 20; i++) {
         scene.addInstruction(new WindstreamInstruction(bb2, windDir, 1, PonderPalette.BLUE, String.valueOf(i), 10, 0));
         if (i == 5) {
            scene.addInstruction(new ScrollingSceneInstruction(scrollingScene, true));
         }

         scene.idle(4);
      }

      scene.idle(30);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(planeRudder, new class_243(0.0, 30.0, 0.0), 50, SmoothMovementUtils.linear()));
      world.rotateBearing(bearing, 30.0F, 50);
      world.setKineticSpeed(steeringWheel, 8.0F);
      scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, -30.0F, 50));

      for (ElementLink<WorldSectionElement> planePart : planeParts) {
         scene.addInstruction(
            CustomAnimateWorldSectionInstruction.rotate(planePart, new class_243(0.0, -35.0, 7.0), 80, SmoothMovementUtils.quadraticRiseInOut())
         );
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(planePart, new class_243(-0.5, 0.0, 0.5), 80, SmoothMovementUtils.quadraticRiseInOut()));
      }

      for (ElementLink<WorldSectionElement> groundPart : groundParts) {
         scene.addInstruction(
            CustomAnimateWorldSectionInstruction.move(groundPart, new class_243(0.0, 0.0, 40.0), 180, SmoothMovementUtils.quadraticRiseInOut())
         );
      }

      scene.idle(50);
      scene.addInstruction(new ScrollingSceneInstruction(scrollingScene, false));
      world.setKineticSpeed(steeringWheel, 0.0F);
      class_238 bbWindBackground = new class_238(20.0, 0.0, 20.0, -20.0, -5.0, -20.0);
      class_238 bbWindDrag = new class_238(8.0, 3.5, 3.0, 9.0, 5.5, 5.0);
      class_243 angledWindDir = vector.of(2.0, 0.0, 1.4);
      Matrix3d windRotationMatrix = new Matrix3d().rotateY(-0.03490658503988659);
      PonderPalette dragColor = PonderPalette.RED;
      ElementLink<WorldSectionElement> ground2Close = scene.world().showIndependentSection(baseplate2Long, class_2350.field_11036);
      ElementLink<WorldSectionElement> ground2Far = scene.world().showIndependentSection(baseplate2Long, class_2350.field_11036);
      world.moveSection(ground2Close, vector.of(30.0, -2.0, -40.0), 0);
      world.moveSection(ground2Far, vector.of(100.0, -2.0, -40.0), 0);
      ScrollingSceneRecord scrollingScene2 = new ScrollingSceneRecord(scene, ground2Close, ground2Far, class_2350.field_11034, 70, 100);
      List<ElementLink<WorldSectionElement>> ground2Parts = new ArrayList<>(List.of(ground2Close, ground2Far));

      for (int i = 0; i < 270; i++) {
         if (i % 2 == 0) {
            scene.addInstruction(new WindstreamInstruction(bbWindBackground, angledWindDir.method_1021(5.0), 1, PonderPalette.INPUT, String.valueOf(i), 10, 0));
         }

         if (i == 10) {
            scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(planeRudder, new class_243(0.0, -30.0, 0.0), 20, SmoothMovementUtils.linear()));
            world.rotateBearing(bearing, -30.0F, 20);
            world.setKineticSpeed(steeringWheel, -16.0F);
            scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, 30.0F, 20));
         }

         if (i == 20) {
            world.setKineticSpeed(steeringWheel, 0.0F);
            world.hideIndependentSection(groundClose, class_2350.field_11036);
            world.hideIndependentSection(groundFar, class_2350.field_11036);
         }

         if (i == 30) {
            scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(planeRudder, new class_243(0.0, 30.0, 0.0), 20, SmoothMovementUtils.linear()));
            world.rotateBearing(bearing, 30.0F, 20);
            world.setKineticSpeed(steeringWheel, 16.0F);
            scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, -30.0F, 20));
         }

         if ((i > 30 && i < 100 || i > 150 && i < 210) && i % 2 == 0) {
            scene.addInstruction(new WindstreamInstruction(bbWindDrag, windDir, 1, dragColor, i + "b", 10, 0));
         }

         if (i == 40) {
            world.setKineticSpeed(steeringWheel, 0.0F);
            overlay.showText(120)
               .text("When angled away from the direction of motion, Drag is applied")
               .colored(PonderPalette.RED)
               .placeNearTarget()
               .attachKeyFrame()
               .pointAt(vector.centerOf(95, 4, 4));
         }

         if (i == 100) {
            for (ElementLink<WorldSectionElement> planePart : planeParts) {
               scene.addInstruction(
                  CustomAnimateWorldSectionInstruction.rotate(planePart, new class_243(0.0, -55.0, 0.0), 110, SmoothMovementUtils.quadraticRiseDual())
               );
               scene.addInstruction(
                  CustomAnimateWorldSectionInstruction.move(planePart, new class_243(-2.0, 0.0, 0.0), 80, SmoothMovementUtils.cubicSmoothing())
               );
            }
         }

         if (145 > i && i >= 100) {
            windDir = JOMLConversion.toMojang(windRotationMatrix.transform(JOMLConversion.toJOML(windDir)));
            bbWindDrag = bbWindDrag.method_997(vector.of(-0.05, 0.0, 0.0));
         }

         if (i == 115) {
            dragColor = PonderPalette.BLUE;
         }

         if (128 > i && i >= 100) {
            angledWindDir = JOMLConversion.toMojang(windRotationMatrix.transform(JOMLConversion.toJOML(angledWindDir)));
         }

         if (i == 140) {
            scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(planeRudder, new class_243(0.0, -30.0, 0.0), 20, SmoothMovementUtils.linear()));
            world.rotateBearing(bearing, -30.0F, 20);
            world.setKineticSpeed(steeringWheel, -16.0F);
            scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, 30.0F, 20));
         }

         if (i == 150) {
            world.setKineticSpeed(steeringWheel, 0.0F);
         }

         if (i == 160) {
            overlay.showText(100)
               .text("This can be used for turning or stabilization surfaces")
               .colored(PonderPalette.BLUE)
               .placeNearTarget()
               .attachKeyFrame()
               .pointAt(vector.centerOf(92, 4, 6));
         }

         if (i >= 215 && i <= 260) {
            angledWindDir = JOMLConversion.toMojang(windRotationMatrix.transform(JOMLConversion.toJOML(angledWindDir)));
         }

         if (i == 220) {
            windRotationMatrix = new Matrix3d().rotateY(0.05235987755982988);
            scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(planeRudder, new class_243(0.0, -30.0, 0.0), 20, SmoothMovementUtils.linear()));
            world.rotateBearing(bearing, -30.0F, 20);
            world.setKineticSpeed(steeringWheel, -16.0F);
            scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, 30.0F, 20));

            for (ElementLink<WorldSectionElement> planePart : planeParts) {
               scene.addInstruction(
                  CustomAnimateWorldSectionInstruction.rotate(planePart, new class_243(0.0, 90.0, -7.0), 110, SmoothMovementUtils.cubicSmoothing())
               );
               scene.addInstruction(
                  CustomAnimateWorldSectionInstruction.move(planePart, new class_243(2.5, 0.0, -0.5), 110, SmoothMovementUtils.cubicSmoothing())
               );
            }

            for (ElementLink<WorldSectionElement> groundPart : ground2Parts) {
               scene.addInstruction(
                  CustomAnimateWorldSectionInstruction.move(groundPart, new class_243(0.0, 0.0, 40.0), 140, SmoothMovementUtils.quadraticRiseInOut())
               );
            }

            scene.addInstruction(new ScrollingSceneInstruction(scrollingScene2, false));
         }

         if (i == 230) {
            world.setKineticSpeed(steeringWheel, 0.0F);
         }

         if (i == 260) {
            scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(planeRudder, new class_243(0.0, 30.0, 0.0), 20, SmoothMovementUtils.linear()));
            world.rotateBearing(bearing, 30.0F, 20);
            world.setKineticSpeed(steeringWheel, 16.0F);
            scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, -30.0F, 20));
         }

         scene.idle(2);
      }

      scene.addInstruction(new ScrollingSceneInstruction(scrollingScene2, true));
      world.setKineticSpeed(steeringWheel, 0.0F);
      scene.addInstruction(new RotateSceneInstruction(0.0F, -70.0F, true));
      world.cycleBlockProperty(portableEngine, class_2363.field_11105);
      setSymSailKinetics(scene, util, 0.0F);
      scene.idle(30);

      for (ElementLink<WorldSectionElement> planePart : planeParts) {
         scene.addInstruction(
            CustomAnimateWorldSectionInstruction.rotate(planePart, new class_243(0.0, 0.0, -7.0), 50, SmoothMovementUtils.quadraticRiseInOut())
         );
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(planePart, new class_243(0.0, -2.0, 0.0), 80, SmoothMovementUtils.quadraticRise()));
      }

      scene.idle(70);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(ground2Far, new class_243(140.0, 0.0, 0.0), 0, SmoothMovementUtils.linear()));

      for (ElementLink<WorldSectionElement> groundPart : ground2Parts) {
         scene.addInstruction(
            CustomAnimateWorldSectionInstruction.move(groundPart, new class_243(55.5, 0.0, 0.0), 160, SmoothMovementUtils.quadraticRiseDual())
         );
      }

      for (ElementLink<WorldSectionElement> planePart : planeParts) {
         scene.addInstruction(
            CustomAnimateWorldSectionInstruction.rotate(planePart, new class_243(0.0, 0.0, 14.0), 30, SmoothMovementUtils.quadraticRiseDual())
         );
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(planePart, new class_243(0.0, 0.5, 0.0), 30, SmoothMovementUtils.quadraticRiseDual()));
      }

      scene.special().movePointOfInterest(new class_2338(86, 2, -5));
      scene.idle(160);
      scene.markAsFinished();
      scene.addInstruction(new CustomParrotFlappingInstruction(seatBirb, 5.0F, 60));
      scene.addInstruction(CustomAnimateParrotInstruction.move(seatBirb, vector.of(3.0, -50.0, 15.0), 0, SmoothMovementUtils.linear()));
      scene.addInstruction(CustomAnimateParrotInstruction.move(seatBirb, vector.of(0.0, -5.0, -15.0), 60, SmoothMovementUtils.quadraticRiseDual()));
      scene.idle(60);
      scene.addInstruction(new CustomParrotFlappingInstruction(seatBirb));
   }

   public static void setSymSailKinetics(CreateSceneBuilder scene, SceneBuildingUtil util, float rpm) {
      for (int i = 0; i < 2; i++) {
         scene.world()
            .modifyBlockEntityNBT(
               util.select().position(93, 2, 3 + 2 * i),
               AnalogTransmissionBlockEntity.class,
               nbt -> nbt.method_10562("ExtraCogwheel").method_10548("Speed", rpm)
            );
      }

      Selection inverseKinetics = util.select().position(93, 2, 4);
      Selection kinetics = util.select().fromTo(92, 3, 4, 93, 3, 4).add(util.select().fromTo(93, 2, 5, 94, 2, 7)).substract(inverseKinetics);
      scene.world().setKineticSpeed(kinetics, rpm);
      scene.world().setKineticSpeed(inverseKinetics, -rpm);
   }

   public static PonderLineRecord[] createArrow(class_243 origin, float length, float angle) {
      Vector3d jomlOrigin = JOMLConversion.toJOML(origin.method_1031(87.0, 0.0, 0.0));
      double radAngle = Math.toRadians(180.0F - angle);
      Matrix3d rotMatrix = new Matrix3d().rotateZ(radAngle);
      Vector3d shaftStart = new Vector3d().add(jomlOrigin);
      Vector3d shaftEnd = rotMatrix.transform(new Vector3d(length, 0.0, 0.0)).add(jomlOrigin);
      Vector3d pointStart = rotMatrix.transform(new Vector3d(length + 0.2, 0.0, 0.0)).add(jomlOrigin);
      Vector3d p1End = rotMatrix.transform(new Vector3d(length - 0.3, 0.5, 0.0)).add(jomlOrigin);
      Vector3d p2End = rotMatrix.transform(new Vector3d(length - 0.3, -0.5, 0.0)).add(jomlOrigin);
      return new PonderLineRecord[]{
         new PonderLineRecord(JOMLConversion.toMojang(shaftStart), JOMLConversion.toMojang(shaftEnd)),
         new PonderLineRecord(JOMLConversion.toMojang(pointStart), JOMLConversion.toMojang(p1End)),
         new PonderLineRecord(JOMLConversion.toMojang(pointStart), JOMLConversion.toMojang(p2End))
      };
   }

   public static void drawArrow(CreateSceneBuilder scene, PonderLineRecord[] arrowSet, int color, int size, int lerpTicks, int holdTicks) {
      int lerpEach = lerpTicks / 2;
      scene.addInstruction(
         new ChasingLineInstruction(arrowSet[0], size, color, arrowSet[0].toString(), lerpEach, holdTicks + lerpEach, SmoothMovementUtils.quadraticRise())
      );
      scene.idle(lerpEach);
      scene.addInstruction(
         new ChasingLineInstruction(arrowSet[1], size, color, arrowSet[1].toString(), lerpEach, holdTicks, SmoothMovementUtils.quadraticRiseDual())
      );
      scene.addInstruction(
         new ChasingLineInstruction(arrowSet[2], size, color, arrowSet[2].toString(), lerpEach, holdTicks, SmoothMovementUtils.quadraticRiseDual())
      );
   }

   public static void lerpArrow(CreateSceneBuilder scene, PonderLineRecord[] arrowSetOld, PonderLineRecord[] arrowSetNew, int color, int lerpTicks) {
      for (int i = 0; i < 3; i++) {
         scene.addInstruction(
            new ChasingLineInstruction(arrowSetOld[i], arrowSetNew[i], 3, color, arrowSetOld[i].toString(), lerpTicks, 0, SmoothMovementUtils.cubicSmoothing())
         );
      }
   }

   public static void linelessTextbox(CreateSceneBuilder scene, String text, class_243 position, PonderPalette color, int ticks) {
      TextWindowElement textWindowElement = new TextWindowElement();
      scene.addInstruction(new TextInstruction(textWindowElement, ticks));
      ((TextWindowElementExtension)textWindowElement).simulated$hidePointer();
      textWindowElement.builder(scene.getScene()).text(text).colored(color).pointAt(position.method_1031(87.0, 0.0, 0.0)).placeNearTarget();
   }

   public static void symmetricSailWindmill(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      scene.title("symmetric_sail_windmill", "Assembling Windmills using Symmetric Sails");
      scene.configureBasePlate(0, 0, 5);
      scene.scaleSceneView(0.9F);
      scene.world().showSection(util.select().layer(0), class_2350.field_11036);
      scene.idle(5);
      class_2338 bearingPos = util.grid().at(2, 1, 2);
      scene.world().showSection(util.select().position(bearingPos), class_2350.field_11033);
      scene.idle(5);
      ElementLink<WorldSectionElement> plank = scene.world().showIndependentSection(util.select().position(bearingPos.method_10084()), class_2350.field_11033);
      scene.idle(10);

      for (int i = 0; i < 3; i++) {
         for (class_2350 d : Iterate.horizontalDirections) {
            class_2338 location = bearingPos.method_10086(i + 1).method_10093(d);
            scene.world().showSectionAndMerge(util.select().position(location), d.method_10153(), plank);
            scene.idle(2);
         }
      }

      scene.overlay()
         .showText(70)
         .text("Symmetric Sails are handy blocks to create Windmills with")
         .pointAt(util.vector().blockSurface(util.grid().at(1, 3, 2), class_2350.field_11039))
         .placeNearTarget()
         .attachKeyFrame();
      scene.idle(80);
      scene.overlay()
         .showOutlineWithText(util.select().position(bearingPos.method_10084()), 80)
         .colored(PonderPalette.GREEN)
         .text("They will attach to blocks and each other without the need of Super Glue or Chassis Blocks")
         .attachKeyFrame()
         .placeNearTarget();
      scene.idle(40);
      scene.world().configureCenterOfRotation(plank, util.vector().centerOf(bearingPos));
      scene.world().rotateBearing(bearingPos, 180.0F, 75);
      scene.world().rotateSection(plank, 0.0, 180.0, 0.0, 75);
      scene.idle(76);
      scene.rotateCameraY(-30.0F);
      scene.idle(10);
      scene.overlay()
         .showControls(util.vector().blockSurface(util.grid().at(2, 3, 1), class_2350.field_11043), Pointing.RIGHT, 30)
         .withItem(new class_1799(class_1802.field_8345));
      scene.idle(7);
      scene.world()
         .setBlock(
            util.grid().at(2, 3, 3),
            (class_2680)SimBlocks.DYED_SYMMETRIC_SAILS
               .get(class_1767.field_7966)
               .getDefaultState()
               .method_11657(SymmetricSailBlock.field_11459, class_2351.field_11048),
            false
         );
      scene.idle(10);
      scene.overlay()
         .showText(40)
         .colored(PonderPalette.BLUE)
         .text("Right-Click with Dye to paint them")
         .attachKeyFrame()
         .pointAt(util.vector().blockSurface(util.grid().at(2, 3, 1), class_2350.field_11039))
         .placeNearTarget();
      scene.idle(20);
      scene.overlay()
         .showControls(util.vector().blockSurface(util.grid().at(2, 3, 1), class_2350.field_11043), Pointing.RIGHT, 30)
         .withItem(new class_1799(class_1802.field_8345));
      scene.idle(7);
      scene.world()
         .replaceBlocks(
            util.select().fromTo(2, 2, 3, 2, 4, 3),
            (class_2680)SimBlocks.DYED_SYMMETRIC_SAILS
               .get(class_1767.field_7966)
               .getDefaultState()
               .method_11657(SymmetricSailBlock.field_11459, class_2351.field_11048),
            false
         );
      scene.idle(20);
      scene.world().rotateBearing(bearingPos, 720.0F, 300);
      scene.world().rotateSection(plank, 0.0, 720.0, 0.0, 300);
   }
}
