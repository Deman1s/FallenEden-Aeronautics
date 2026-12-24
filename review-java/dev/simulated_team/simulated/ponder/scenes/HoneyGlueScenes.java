package dev.simulated_team.simulated.ponder.scenes;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.contraptions.piston.MechanicalPistonBlock;
import com.simibubi.create.content.contraptions.piston.PistonExtensionPoleBlock;
import com.simibubi.create.content.contraptions.piston.MechanicalPistonBlock.PistonState;
import com.simibubi.create.content.kinetics.transmission.ClutchBlock;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.EffectInstructions;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.WorldInstructions;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.ponder.SmoothMovementUtils;
import dev.simulated_team.simulated.ponder.elements.KeybindWindowElement;
import dev.simulated_team.simulated.ponder.instructions.CustomAnimateWorldSectionInstruction;
import dev.simulated_team.simulated.ponder.instructions.PullTheAssemblerKronkInstruction;
import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
import net.createmod.catnip.math.Pointing;
import net.createmod.catnip.theme.Color;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.scene.OverlayInstructions;
import net.createmod.ponder.api.scene.PositionUtil;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.createmod.ponder.api.scene.SelectionUtil;
import net.createmod.ponder.api.scene.VectorUtil;
import net.createmod.ponder.foundation.instruction.AnimateWorldSectionInstruction;
import net.createmod.ponder.foundation.instruction.FadeOutOfSceneInstruction;
import net.createmod.ponder.foundation.instruction.ShowInputInstruction;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2390;
import net.minecraft.class_2398;
import net.minecraft.class_2401;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3341;

public class HoneyGlueScenes {
   private static KeybindWindowElement.Builder showControls(SceneBuilder builder, class_243 sceneSpace, Pointing direction, int duration) {
      KeybindWindowElement inputWindowElement = new KeybindWindowElement(sceneSpace, direction);
      builder.addInstruction(new ShowInputInstruction(inputWindowElement, duration));
      return inputWindowElement.builder();
   }

   public static void honeyGlueIntro(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SelectionUtil select = util.select();
      OverlayInstructions overlay = scene.overlay();
      EffectInstructions effects = scene.effects();
      VectorUtil vector = util.vector();
      PositionUtil grid = util.grid();
      scene.title("honey_glue_intro", "Attaching blocks using Honey Glue");
      scene.configureBasePlate(0, 0, 5);
      scene.showBasePlate();
      class_2338 assembler = grid.at(3, 2, 1);
      Selection structure1 = select.fromTo(3, 1, 1, 3, 1, 3);
      Selection structure2 = select.fromTo(1, 2, 3, 3, 3, 3);
      Selection assembledStructure = select.fromTo(3, 1, 1, 1, 3, 3);
      class_2338 largeCog = grid.at(2, 0, 5);
      Selection kineticShafts = select.fromTo(1, 1, 2, 1, 1, 5);
      class_2338 pistonBase = grid.at(1, 1, 2);
      class_2338 movedBlock = grid.at(3, 1, 2);
      class_2338 movedBlockElement = grid.at(3, 2, 2);
      Selection pistonPole = select.fromTo(1, 2, 2, 3, 2, 2);
      world.showSection(structure1, class_2350.field_11033);
      world.showSection(structure2, class_2350.field_11033);
      scene.idle(15);
      overlay.showText(70)
         .attachKeyFrame()
         .text("Honey Glue is a convenient alternative to Super Glue for Simulated Contraptions")
         .placeNearTarget()
         .pointAt(vector.blockSurface(new class_2338(3, 2, 2), class_2350.field_11039));
      scene.idle(80);
      overlay.showText(65)
         .attachKeyFrame()
         .colored(PonderPalette.OUTPUT)
         .text("Clicking two endpoints creates a new 'glued' area...")
         .placeNearTarget()
         .pointAt(vector.blockSurface(new class_2338(3, 2, 2), class_2350.field_11039));
      overlay.showControls(vector.centerOf(3, 1, 1), Pointing.RIGHT, 20).withItem(SimItems.HONEY_GLUE.asStack()).rightClick();
      scene.idle(6);
      effects.emitParticles(
         new class_243(3.0, 1.0, 1.0),
         effects.particleEmitterWithinBlockSpace(new class_2390(new Color(255, 232, 142).asVectorF(), 1.0F), class_243.field_1353),
         10.0F,
         2
      );
      scene.idle(24);
      overlay.showControls(vector.centerOf(3, 3, 3), Pointing.RIGHT, 20).withItem(SimItems.HONEY_GLUE.asStack()).rightClick();
      scene.idle(6);
      class_238 bb = class_238.method_29968(new class_243(3.0, 1.0, 1.0));
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, bb, bb, 0);
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, bb, bb.method_1012(0.0, 2.0, 2.0), 100);
      scene.idle(40);
      overlay.showControls(vector.centerOf(2, 2, 2), Pointing.LEFT, 20).withItem(SimItems.HONEY_GLUE.asStack()).scroll().whileCTRL();
      scene.idle(10);
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, bb, bb.method_1012(-1.0, 2.0, 2.0), 15);
      scene.idle(15);
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, bb, bb.method_1012(-2.0, 2.0, 2.0), 190);
      scene.idle(20);
      overlay.showText(50)
         .colored(PonderPalette.OUTPUT)
         .text("...which can be expanded or retracted via Ctrl-Scrolling")
         .placeNearTarget()
         .pointAt(new class_243(2.0, 3.0, 2.0));
      scene.idle(70);
      world.hideSection(structure2, class_2350.field_11036);
      scene.idle(20);
      scene.addKeyframe();
      showControls(builder, vector.blockSurface(new class_2338(1, 3, 3), class_2350.field_11043), Pointing.RIGHT, 80)
         .withItem(SimItems.HONEY_GLUE.asStack())
         .rightClick()
         .keybind("simulated.key.alt");
      class_238 whitebb = new class_238(new class_243(1.05, 3.95, 3.05), new class_243(1.05, 3.95, 3.05));
      overlay.chaseBoundingBoxOutline(PonderPalette.WHITE, whitebb, whitebb, 0);
      overlay.chaseBoundingBoxOutline(PonderPalette.WHITE, whitebb, whitebb.method_1012(0.9, -0.9, 0.9), 80);
      overlay.showText(80)
         .colored(PonderPalette.WHITE)
         .text("Alternatively, hold ALT to place an endpoint midair")
         .placeNearTarget()
         .pointAt(vector.blockSurface(new class_2338(1, 3, 3), class_2350.field_11039));
      scene.idle(100);
      world.showSection(structure2, class_2350.field_11033);
      world.showSection(select.position(largeCog), class_2350.field_11033);
      world.showSection(select.position(new class_2338(2, 1, 2)), class_2350.field_11033);
      world.showSection(kineticShafts, class_2350.field_11033);
      ElementLink<WorldSectionElement> pistonPoleElement = world.showIndependentSection(pistonPole, class_2350.field_11033);
      world.moveSection(pistonPoleElement, vector.of(0.0, -1.0, 0.0), 0);
      scene.idle(20);
      overlay.showText(40).attachKeyFrame().colored(PonderPalette.GREEN).text("Unlike Super Glue...").placeNearTarget().pointAt(vector.topOf(3, 1, 2));
      scene.idle(60);
      world.setBlock(movedBlock, class_2246.field_10499.method_9564(), false);
      world.setBlock(movedBlockElement, class_2246.field_9975.method_9564(), false);
      world.modifyBlock(pistonBase, s -> (class_2680)s.method_11657(MechanicalPistonBlock.STATE, PistonState.MOVING), false);
      world.setBlock(
         new class_2338(1, 2, 2),
         (class_2680)AllBlocks.PISTON_EXTENSION_POLE.getDefaultState().method_11657(PistonExtensionPoleBlock.field_10927, class_2350.field_11039),
         false
      );
      world.setKineticSpeed(kineticShafts, 32.0F);
      world.setKineticSpeed(select.position(largeCog), -16.0F);
      world.moveSection(pistonPoleElement, vector.of(-1.0, 0.0, 0.0), 20);
      scene.idle(10);
      overlay.showText(70)
         .colored(PonderPalette.OUTPUT)
         .text("...Honey Glue does not attach to animated Contraptions")
         .placeNearTarget()
         .pointAt(vector.topOf(1, 1, 2));
      scene.idle(70);
      world.setKineticSpeed(kineticShafts, -32.0F);
      world.setKineticSpeed(select.position(largeCog), 16.0F);
      world.moveSection(pistonPoleElement, vector.of(1.0, 0.0, 0.0), 20);
      scene.idle(20);
      world.setBlock(movedBlock, class_2246.field_9975.method_9564(), false);
      world.setBlock(movedBlockElement, class_2246.field_10124.method_9564(), false);
      world.setBlock(new class_2338(1, 2, 2), class_2246.field_10124.method_9564(), false);
      world.modifyBlock(pistonBase, s -> (class_2680)s.method_11657(MechanicalPistonBlock.STATE, PistonState.EXTENDED), false);
      scene.idle(20);
      world.hideIndependentSection(pistonPoleElement, class_2350.field_11036);
      world.hideSection(kineticShafts, class_2350.field_11036);
      world.hideSection(select.position(largeCog), class_2350.field_11036);
      scene.idle(20);
      world.showSection(select.position(assembler), class_2350.field_11033);
      scene.idle(20);
      overlay.showText(50)
         .attachKeyFrame()
         .text("Instead, it exclusively attaches to Simulated Contraptions")
         .placeNearTarget()
         .pointAt(vector.centerOf(assembler));
      scene.idle(60);
      overlay.showControls(vector.topOf(assembler), Pointing.DOWN, 25).rightClick();
      scene.idle(5);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(assembler, true, false));
      scene.idle(5);
      world.setBlock(new class_2338(2, 2, 2), class_2246.field_10124.method_9564(), false);
      world.setBlocks(kineticShafts, class_2246.field_10124.method_9564(), false);
      ElementLink<WorldSectionElement> assembledElement = world.makeSectionIndependent(assembledStructure);
      world.configureCenterOfRotation(assembledElement, new class_243(3.0, 1.0, 2.0));
      scene.idle(5);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(assembledElement, new class_243(0.0, 0.0, 45.0), 30, SmoothMovementUtils.cubicRise()));
      scene.idle(30);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(assembledElement, new class_243(0.0, 0.0, -3.0), 7, SmoothMovementUtils.quadraticJump()));
   }

   public static void honeyGlueSuperGlue(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SelectionUtil select = util.select();
      OverlayInstructions overlay = scene.overlay();
      EffectInstructions effects = scene.effects();
      VectorUtil vector = util.vector();
      PositionUtil grid = util.grid();
      scene.title("honey_glue_super_glue", "Using Honey Glue with Super Glue");
      scene.configureBasePlate(0, 0, 9);
      scene.setSceneOffsetY(-1.0F);
      scene.scaleSceneView(0.7F);
      scene.showBasePlate();
      class_2338 carAssembler = grid.at(4, 4, 2);
      class_2338 carLever = grid.at(4, 5, 5);
      class_2338 carPortable = grid.at(4, 4, 6);
      class_2338 carClutch = grid.at(4, 4, 5);
      class_2338 carGearbox = grid.at(4, 4, 4);
      Selection carChassis = select.fromTo(3, 3, 1, 5, 5, 7);
      class_3341 carFull = new class_3341(2, 2, 1, 6, 5, 7);
      class_2338 carMinCorner = new class_2338(carFull.method_35415(), carFull.method_35416(), carFull.method_35417());
      class_2338 carMaxCorner = new class_2338(carFull.method_35418(), carFull.method_35419() - 1, carFull.method_35420());
      class_3341 wheel1 = new class_3341(2, 2, 1, 2, 4, 3);
      class_3341 wheel2 = new class_3341(2, 2, 5, 2, 4, 7);
      class_3341 wheel3 = new class_3341(6, 2, 1, 6, 4, 3);
      class_3341 wheel4 = new class_3341(6, 2, 5, 6, 4, 7);
      Selection platformLeft = select.fromTo(5, 6, 2, 7, 7, 4);
      Selection platformLeftStatic = select.fromTo(5, 6, 5, 7, 6, 6);
      Selection platformLeftFull = select.fromTo(5, 6, 2, 7, 7, 6);
      Selection platformRight = select.fromTo(1, 6, 2, 3, 7, 6);
      world.setKineticSpeed(select.position(carPortable), -32.0F);
      world.showSection(
         util.select()
            .fromTo(
               carFull.method_35415(), carFull.method_35416(), carFull.method_35417(), carFull.method_35418(), carFull.method_35419(), carFull.method_35420()
            ),
         class_2350.field_11033
      );
      scene.idle(10);
      class_3341[] wheels = new class_3341[]{wheel1, wheel2, wheel3, wheel4};

      for (int i = 0; i < wheels.length; i++) {
         class_3341 wheel = wheels[i];
         class_238 bb = new class_238(new class_2338(wheel.method_35415(), wheel.method_35416(), wheel.method_35417()));
         overlay.chaseBoundingBoxOutline(PonderPalette.GREEN, bb, bb, 5);
         overlay.chaseBoundingBoxOutline(PonderPalette.GREEN, bb, bb.method_1012(0.0, 2.0, 2.0), 105 - i * 5);
         scene.idle(5);
      }

      scene.idle(10);
      overlay.showControls(vector.centerOf(carMinCorner), Pointing.RIGHT, 10).withItem(AllItems.SUPER_GLUE.asStack()).rightClick();
      effects.indicateSuccess(carMinCorner);
      scene.idle(15);
      overlay.showControls(vector.centerOf(carMaxCorner), Pointing.RIGHT, 10).withItem(AllItems.SUPER_GLUE.asStack()).rightClick();
      class_238 carGlueCorner = new class_238(
         vector.centerOf(carMinCorner).method_1023(0.55, 0.55, 0.55), vector.centerOf(carMinCorner).method_1031(0.55, 0.55, 0.55)
      );
      class_238 carGlueFull = new class_238(vector.centerOf(carMinCorner).method_1023(0.5, 0.5, 0.5), vector.centerOf(carMaxCorner).method_1031(0.5, 0.5, 0.5));
      overlay.chaseBoundingBoxOutline(PonderPalette.GREEN, carGlueCorner, carGlueCorner, 5);
      overlay.chaseBoundingBoxOutline(PonderPalette.GREEN, carGlueCorner, carGlueCorner.method_1012(4.0, 2.0, 6.0), 60);
      scene.idle(20);
      overlay.showText(50).attachKeyFrame().text("For more complex Simulated Contraptions...").placeNearTarget().pointAt(carFull.method_22874().method_46558());
      scene.idle(40);
      overlay.showControls(vector.centerOf(carAssembler), Pointing.DOWN, 10).rightClick();
      scene.idle(5);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(carAssembler, true, false));
      scene.idle(5);
      ElementLink<WorldSectionElement> failureCar = world.makeSectionIndependent(
         util.select()
            .fromTo(
               carFull.method_35415(), carFull.method_35416(), carFull.method_35417(), carFull.method_35418(), carFull.method_35419(), carFull.method_35420()
            )
      );
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(failureCar, new class_243(0.0, -1.0, 0.0), 15, SmoothMovementUtils.cubicRise()));
      scene.idle(15);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(failureCar, new class_243(0.0, 0.05, 0.0), 4, SmoothMovementUtils.quadraticJump()));
      scene.idle(10);
      overlay.showControls(vector.centerOf(new class_2338(4, 4, 5)), Pointing.DOWN, 10).rightClick();
      scene.idle(6);
      effects.indicateRedstone(new class_2338(4, 3, 5));
      world.modifyBlock(carLever, s -> (class_2680)s.method_11657(class_2401.field_11265, Boolean.FALSE), false);
      world.modifyBlock(carClutch, s -> (class_2680)s.method_11657(ClutchBlock.POWERED, Boolean.FALSE), false);
      world.setKineticSpeed(select.position(carGearbox), -32.0F);
      class_243[] bearings = new class_243[]{
         new class_243(3.0, 2.0, 2.0), new class_243(5.0, 2.0, 2.0), new class_243(3.0, 2.0, 6.0), new class_243(5.0, 2.0, 6.0)
      };

      for (class_243 bearing : bearings) {
         effects.emitParticles(bearing, effects.particleEmitterWithinBlockSpace(class_2398.field_11204, new class_243(0.0, 0.0, 0.0)), 10.0F, 1);
         class_238 bb = new class_238(bearing, bearing.method_1019(new class_243(1.0, 1.0, 1.0)));
         overlay.chaseBoundingBoxOutline(PonderPalette.RED, bb, bb, 80);
      }

      scene.idle(20);
      overlay.showText(60)
         .attachKeyFrame()
         .text("...Super Glue may form undesired connections")
         .placeNearTarget()
         .pointAt(vector.blockSurface(new class_2338(5, 2, 2), class_2350.field_11035));
      scene.idle(70);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(failureCar, new class_243(0.0, 1.0, 0.0), 10, SmoothMovementUtils.linear()));
      world.modifyBlock(carLever, s -> (class_2680)s.method_11657(class_2401.field_11265, Boolean.TRUE), false);
      world.modifyBlock(carClutch, s -> (class_2680)s.method_11657(ClutchBlock.POWERED, Boolean.TRUE), false);
      world.setKineticSpeed(select.position(carGearbox), 0.0F);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(carAssembler, false, true));
      scene.idle(10);

      for (class_3341 wheel : wheels) {
         class_238 bb = new class_238(new class_2338(wheel.method_35415(), wheel.method_35416(), wheel.method_35417()));
         overlay.chaseBoundingBoxOutline(PonderPalette.GREEN, bb, bb.method_1012(0.0, 2.0, 2.0), 125);
      }

      overlay.chaseBoundingBoxOutline(PonderPalette.GREEN, carGlueFull, carGlueFull, 16);
      scene.idle(10);
      overlay.showControls(carFull.method_22874().method_46558(), Pointing.DOWN, 10).withItem(AllItems.SUPER_GLUE.asStack()).leftClick();
      scene.idle(30);
      overlay.showText(75)
         .attachKeyFrame()
         .text("Honey Glue may be preferable in this scenario")
         .placeNearTarget()
         .pointAt(carFull.method_22874().method_46558());
      scene.idle(20);
      overlay.showControls(vector.centerOf(carMinCorner), Pointing.RIGHT, 10).withItem(SimItems.HONEY_GLUE.asStack()).rightClick();
      effects.emitParticles(
         vector.centerOf(carMinCorner),
         effects.particleEmitterWithinBlockSpace(new class_2390(new Color(255, 232, 142).asVectorF(), 1.0F), class_243.field_1353),
         10.0F,
         2
      );
      scene.idle(25);
      overlay.showControls(vector.centerOf(carMaxCorner), Pointing.RIGHT, 10).withItem(SimItems.HONEY_GLUE.asStack()).rightClick();
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, carGlueCorner, carGlueCorner, 5);
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, carGlueCorner, carGlueCorner.method_1012(4.0, 2.0, 6.0), 40);
      scene.idle(45);
      overlay.showControls(vector.centerOf(carAssembler), Pointing.DOWN, 10).rightClick();
      scene.idle(5);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(carAssembler, true, false));
      scene.idle(5);
      scene.addInstruction(new FadeOutOfSceneInstruction(0, null, failureCar));
      ElementLink<WorldSectionElement> assembledChassis = world.showIndependentSectionImmediately(carChassis);
      ElementLink<WorldSectionElement> assembledWheel1 = world.showIndependentSectionImmediately(
         select.fromTo(wheel1.method_35415(), wheel1.method_35416(), wheel1.method_35417(), wheel1.method_35418(), wheel1.method_35419(), wheel1.method_35420())
      );
      ElementLink<WorldSectionElement> assembledWheel2 = world.showIndependentSectionImmediately(
         select.fromTo(wheel2.method_35415(), wheel2.method_35416(), wheel2.method_35417(), wheel2.method_35418(), wheel2.method_35419(), wheel2.method_35420())
      );
      ElementLink<WorldSectionElement> assembledWheel3 = world.showIndependentSectionImmediately(
         select.fromTo(wheel3.method_35415(), wheel3.method_35416(), wheel3.method_35417(), wheel3.method_35418(), wheel3.method_35419(), wheel3.method_35420())
      );
      ElementLink<WorldSectionElement> assembledWheel4 = world.showIndependentSectionImmediately(
         select.fromTo(wheel4.method_35415(), wheel4.method_35416(), wheel4.method_35417(), wheel4.method_35418(), wheel4.method_35419(), wheel4.method_35420())
      );
      ElementLink[] assembledWheels = new ElementLink[]{assembledWheel1, assembledWheel2, assembledWheel3, assembledWheel4};
      ElementLink[] assembledCarParts = new ElementLink[]{assembledChassis, assembledWheel1, assembledWheel2, assembledWheel3, assembledWheel4};

      for (ElementLink carPart : assembledCarParts) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(carPart, new class_243(0.0, -1.0, 0.0), 15, SmoothMovementUtils.cubicRise()));
      }

      scene.idle(15);

      for (ElementLink carPart : assembledCarParts) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(carPart, new class_243(0.0, 0.05, 0.0), 4, SmoothMovementUtils.quadraticJump()));
         scene.addInstruction(AnimateWorldSectionInstruction.move(carPart, new class_243(-0.2, 0.25, -0.28), 0));
      }

      scene.idle(10);
      overlay.showControls(vector.centerOf(new class_2338(4, 4, 5)), Pointing.DOWN, 10).rightClick();
      scene.idle(6);
      effects.indicateRedstone(new class_2338(4, 3, 5));
      world.modifyBlock(carLever, s -> (class_2680)s.method_11657(class_2401.field_11265, Boolean.FALSE), false);
      world.modifyBlock(carClutch, s -> (class_2680)s.method_11657(ClutchBlock.POWERED, Boolean.FALSE), false);
      world.setKineticSpeed(select.position(carGearbox), -32.0F);

      for (class_243 bearing : bearings) {
         world.rotateBearing(new class_2338((int)bearing.field_1352, (int)bearing.field_1351 + 1, (int)bearing.field_1350), -360.0F, 75);
      }

      for (ElementLink wheel : assembledWheels) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(wheel, new class_243(-360.0, 0.0, 0.0), 75, SmoothMovementUtils.linear()));
      }

      for (ElementLink carPart : assembledCarParts) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(carPart, new class_243(0.0, 0.0, -4.0), 30, SmoothMovementUtils.quadraticRise()));
      }

      scene.idle(30);
      float n = 0.5F;
      FloatUnaryOperator angleFunctionDown = t -> (float)Math.sin((Math.PI / 2) * SmoothMovementUtils.cubicRise().apply(t));
      FloatUnaryOperator angleFunctionHorizontal = t -> (float)Math.sin((Math.PI / 2) * SmoothMovementUtils.linear().apply(t));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(assembledChassis, new class_243(0.0, 0.0, -3.0), 30, angleFunctionHorizontal));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(assembledChassis, new class_243(0.0, -3.0, 0.0), 30, angleFunctionDown));

      for (ElementLink carPart : assembledCarParts) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(carPart, new class_243(0.0, 0.0, -4.0), 30, SmoothMovementUtils.linear()));
         scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(carPart, new class_243(-45.0, 0.0, 0.0), 30, SmoothMovementUtils.quadraticRise()));
      }

      ElementLink[] frontWheels = new ElementLink[]{assembledWheel1, assembledWheel3};
      ElementLink[] backWheels = new ElementLink[]{assembledWheel2, assembledWheel4};

      for (ElementLink wheel : frontWheels) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(wheel, new class_243(0.0, 0.0, -2.65), 30, angleFunctionHorizontal));
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(wheel, new class_243(0.0, -4.3, 0.0), 30, angleFunctionDown));
      }

      for (ElementLink wheel : backWheels) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(wheel, new class_243(0.0, 0.0, -2.75), 30, angleFunctionHorizontal));
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(wheel, new class_243(0.0, -1.45, 0.0), 30, angleFunctionDown));
      }

      scene.idle(5);

      for (ElementLink carPart : assembledCarParts) {
         world.hideIndependentSection(carPart, class_2350.field_11033);
      }

      scene.idle(30);
      ElementLink<WorldSectionElement> assembledPlatformLeftFull = world.showIndependentSection(platformLeftFull, class_2350.field_11033);
      ElementLink<WorldSectionElement> assembledPlatformRight = world.showIndependentSection(platformRight, class_2350.field_11033);
      scene.addInstruction(AnimateWorldSectionInstruction.move(assembledPlatformRight, new class_243(0.0, -3.0, 0.0), 0));
      scene.addInstruction(AnimateWorldSectionInstruction.move(assembledPlatformLeftFull, new class_243(0.0, -3.0, 0.0), 0));
      scene.idle(20);
      overlay.showText(75)
         .attachKeyFrame()
         .text("When assembled, Honey Glue will attach to overlapping Super Glue")
         .placeNearTarget()
         .pointAt(vector.topOf(new class_2338(2, 3, 4)));
      scene.idle(40);
      class_238 honey1 = new class_238(3.0, 3.0, 6.0, 4.0, 4.0, 7.0);
      class_238 slime1 = new class_238(3.0, 3.0, 4.0, 4.0, 4.0, 5.0);
      class_238 honey2 = new class_238(7.0, 3.0, 4.0, 8.0, 4.0, 5.0);
      class_238 slime2 = new class_238(7.0, 3.0, 6.0, 8.0, 4.0, 7.0);
      overlay.chaseBoundingBoxOutline(PonderPalette.GREEN, honey1, honey1, 0);
      overlay.chaseBoundingBoxOutline(PonderPalette.GREEN, honey1, honey1.method_1012(-2.0, 0.0, -2.0), 40);
      scene.idle(20);
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, slime1, slime1, 0);
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, slime1, slime1.method_1012(-2.0, 0.0, -2.0), 20);
      scene.idle(20);
      overlay.showControls(vector.topOf(2, 4, 3), Pointing.DOWN, 10).rightClick();
      scene.idle(5);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(new class_2338(2, 7, 3), true, false));
      scene.idle(5);
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(assembledPlatformRight, new class_243(0.0, -2.0, 0.0), 20, SmoothMovementUtils.quadraticRise())
      );
      scene.idle(20);
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(assembledPlatformRight, new class_243(0.0, 0.05, 0.0), 4, SmoothMovementUtils.quadraticJump())
      );
      scene.idle(30);
      overlay.showText(75)
         .colored(PonderPalette.RED)
         .text("However, Super Glue will not attach to overlapping Honey Glue")
         .placeNearTarget()
         .pointAt(vector.topOf(new class_2338(6, 3, 4)));
      scene.idle(40);
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, slime2, slime2, 0);
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, slime2, slime2.method_1012(-2.0, 0.0, -2.0), 40);
      scene.idle(20);
      overlay.chaseBoundingBoxOutline(PonderPalette.GREEN, honey2, honey2, 0);
      overlay.chaseBoundingBoxOutline(PonderPalette.GREEN, honey2, honey2.method_1012(-2.0, 0.0, -2.0), 20);
      scene.idle(20);
      overlay.showControls(vector.topOf(6, 4, 3), Pointing.DOWN, 10).rightClick();
      scene.idle(5);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(new class_2338(6, 7, 3), true, false));
      scene.idle(5);
      scene.addInstruction(new FadeOutOfSceneInstruction(0, null, assembledPlatformLeftFull));
      ElementLink<WorldSectionElement> assembledPlatformLeft = world.showIndependentSectionImmediately(platformLeft);
      ElementLink<WorldSectionElement> staticPlatformLeft = world.showIndependentSectionImmediately(platformLeftStatic);
      scene.addInstruction(AnimateWorldSectionInstruction.move(assembledPlatformLeft, new class_243(0.0, -3.0, 0.0), 0));
      scene.addInstruction(AnimateWorldSectionInstruction.move(staticPlatformLeft, new class_243(0.0, -3.0, 0.0), 0));
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(assembledPlatformLeft, new class_243(0.0, -2.0, 0.0), 20, SmoothMovementUtils.quadraticRise())
      );
      scene.idle(20);
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(assembledPlatformLeft, new class_243(0.0, 0.05, 0.0), 4, SmoothMovementUtils.quadraticJump())
      );
   }
}
