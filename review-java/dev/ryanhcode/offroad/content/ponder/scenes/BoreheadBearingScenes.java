package dev.ryanhcode.offroad.content.ponder.scenes;

import com.simibubi.create.AllItems;
import com.simibubi.create.content.redstone.analogLever.AnalogLeverBlockEntity;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.EffectInstructions;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.WorldInstructions;
import dev.ryanhcode.offroad.content.blocks.borehead_bearing.BoreheadBearingBlockEntity;
import dev.ryanhcode.offroad.content.blocks.rock_cutting_wheel.RockCuttingWheelBlockEntity;
import dev.ryanhcode.offroad.content.ponder.instructions.ChangeBoreheadAndContraptionSpeedInstruction;
import dev.ryanhcode.offroad.content.ponder.instructions.StopBoreheadBearingAndContraptionInstruction;
import dev.simulated_team.simulated.content.blocks.analog_transmission.AnalogTransmissionBlockEntity;
import dev.simulated_team.simulated.ponder.SmoothMovementUtils;
import dev.simulated_team.simulated.ponder.instructions.CustomAnimateWorldSectionInstruction;
import dev.simulated_team.simulated.ponder.instructions.OffsetBreakParticlesInstruction;
import dev.simulated_team.simulated.ponder.instructions.PullTheAssemblerKronkInstruction;
import dev.simulated_team.simulated.ponder.instructions.TranslateYSceneInstruction;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.scene.OverlayInstructions;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.createmod.ponder.api.scene.SelectionUtil;
import net.createmod.ponder.api.scene.VectorUtil;
import net.createmod.ponder.foundation.instruction.FadeOutOfSceneInstruction;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2398;
import net.minecraft.class_243;

public class BoreheadBearingScenes {
   public static void boreheadIntro(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      VectorUtil vector = util.vector();
      EffectInstructions effects = scene.effects();
      scene.title("borehead_bearing_intro", "Using Borehead Bearings and Rock Cutting Wheels");
      scene.configureBasePlate(0, 0, 5);
      scene.showBasePlate();
      Selection borehead = select.fromTo(util.grid().at(1, 2, 2), util.grid().at(3, 2, 2));
      Selection boreheadCenter = select.position(util.grid().at(2, 2, 2));
      class_2338 boreheadBearing = util.grid().at(2, 2, 3);
      class_2338 funnel = util.grid().at(2, 2, 4);
      Selection positiveKinetics = select.fromTo(util.grid().at(0, 2, 3), util.grid().at(1, 4, 3));
      Selection negativeKinetics = select.fromTo(util.grid().at(5, 0, 3), util.grid().at(3, 4, 3));
      Selection gearboxKinetics = select.fromTo(util.grid().at(0, 4, 3), util.grid().at(4, 4, 3));
      Selection wallLocation = select.fromTo(util.grid().at(1, 1, 1), util.grid().at(3, 3, 1));
      world.showSection(select.position(boreheadBearing.method_10074()), class_2350.field_11036);
      scene.idle(15);
      world.showSection(select.position(boreheadBearing), class_2350.field_11033);
      scene.idle(5);
      world.showSection(select.position(util.grid().at(3, 2, 3)), class_2350.field_11033);
      scene.idle(3);
      world.showSection(select.position(util.grid().at(4, 2, 3)), class_2350.field_11033);
      scene.idle(3);
      ElementLink<WorldSectionElement> belt = world.showIndependentSection(
         select.fromTo(util.grid().at(5, 1, 3), util.grid().at(5, 4, 3)), class_2350.field_11033
      );
      world.moveSection(belt, vector.of(0.0, -2.0, 0.0), 0);
      scene.idle(20);
      scene.overlay()
         .showOutlineWithText(boreheadCenter, 60)
         .colored(PonderPalette.GREEN)
         .pointAt(util.vector().blockSurface(boreheadBearing, class_2350.field_11039))
         .attachKeyFrame()
         .placeNearTarget()
         .text("Borehead Bearings attach to the block in front of them");
      scene.idle(50);
      ElementLink<WorldSectionElement> boreheadLink = world.showIndependentSection(boreheadCenter, class_2350.field_11035);
      scene.idle(10);
      world.showSectionAndMerge(borehead.substract(boreheadCenter), class_2350.field_11035, boreheadLink);
      scene.idle(5);
      scene.effects().superGlue(boreheadBearing.method_10095(), class_2350.field_11035, true);
      scene.idle(25);
      scene.overlay()
         .showText(100)
         .pointAt(boreheadCenter.getCenter().method_1031(0.0, 0.5, 0.0))
         .attachKeyFrame()
         .placeNearTarget()
         .text("When a Storage Container and Rock Cutting Wheels are present, it can be used as a Drill");
      scene.idle(80);
      world.setKineticSpeed(positiveKinetics, 64.0F);
      world.setKineticSpeed(negativeKinetics, -64.0F);
      ChangeBoreheadAndContraptionSpeedInstruction vehicle32Instr = new ChangeBoreheadAndContraptionSpeedInstruction(
         boreheadBearing, boreheadLink, ChangeBoreheadAndContraptionSpeedInstruction.RotationAxis.Z, -64.0F
      );
      scene.addInstruction(vehicle32Instr);
      spinRockCutters(scene, util, util.grid().at(1, 2, 2), util.grid().at(3, 2, 2), 5, 1000);
      scene.idle(40);
      scene.overlay()
         .showText(100)
         .pointAt(boreheadCenter.getCenter().method_1031(-1.0, 0.0, 0.0))
         .colored(PonderPalette.GREEN)
         .placeNearTarget()
         .text("Rock Cutting Wheels will automatically attach to blocks and each other without need of Super Glue");
      scene.idle(120);
      scene.rotateCameraY(-90.0F);
      scene.idle(20);
      world.hideSection(select.fromTo(util.grid().at(3, 2, 3), util.grid().at(4, 2, 3)), class_2350.field_11033);
      scene.idle(10);
      ElementLink<WorldSectionElement> gearboxKineticsLink = world.showIndependentSection(gearboxKinetics, class_2350.field_11033);
      world.moveSection(gearboxKineticsLink, vector.of(0.0, -2.0, 0.0), 0);

      for (class_2338 rotatingKinetics : select.fromTo(0, 2, 3, 4, 2, 3).substract(select.position(boreheadBearing))) {
         effects.rotationDirectionIndicator(rotatingKinetics);
      }

      scene.idle(20);
      scene.overlay()
         .showText(80)
         .pointAt(vector.blockSurface(boreheadBearing, class_2350.field_11035))
         .attachKeyFrame()
         .placeNearTarget()
         .colored(PonderPalette.INPUT)
         .text("The Borehead Bearing reverses the direction of Rotation...");
      scene.idle(100);
      world.setKineticSpeed(positiveKinetics, 128.0F);
      world.setKineticSpeed(negativeKinetics.add(select.position(boreheadBearing)), -128.0F);
      spinRockCutters(scene, util, util.grid().at(1, 2, 2), util.grid().at(3, 2, 2), 15, 1000);

      for (class_2338 rotatingKinetics : select.fromTo(0, 2, 3, 4, 2, 3).substract(select.position(boreheadBearing))) {
         effects.rotationDirectionIndicator(rotatingKinetics);
      }

      scene.idle(20);
      scene.overlay()
         .showText(80)
         .pointAt(vector.topOf(boreheadBearing).method_1031(0.0, 0.0, -0.5))
         .attachKeyFrame()
         .placeNearTarget()
         .colored(PonderPalette.OUTPUT)
         .text("...and spins at 0.25x the provided Rotational Speed");
      scene.idle(100);
      scene.rotateCameraY(90.0F);
      scene.idle(40);
      scene.overlay()
         .showText(120)
         .pointAt(vector.centerOf(util.grid().at(2, 2, 1)))
         .attachKeyFrame()
         .placeNearTarget()
         .text("The mining speed depends on the Rotational Input...");

      for (int i = 0; i < 4; i++) {
         if (i == 2) {
            scene.overlay()
               .showText(100)
               .pointAt(vector.centerOf(util.grid().at(2, 2, 1)))
               .attachKeyFrame()
               .placeNearTarget()
               .text("...and drops are collected into the drill Storage automatically");
         }

         Selection stoneWall = select.fromTo(util.grid().at(1, 1 + 4 * i, 1), util.grid().at(3, 3 + 4 * i, 1));
         ElementLink<WorldSectionElement> stoneWallLink = world.showIndependentSection(stoneWall, class_2350.field_11035);
         world.moveSection(stoneWallLink, vector.of(0.0, -4 * i, 0.0), 0);
         scene.idle(5);

         for (int j = 0; j < (i < 3 ? 9 : 6); j++) {
            scene.idle(5);

            for (class_2338 stoneBlock : stoneWall) {
               world.incrementBlockBreakingProgress(stoneBlock.method_10062());
            }
         }

         scene.idle(5);
         if (i < 3) {
            world.replaceBlocks(stoneWall, class_2246.field_10124.method_9564(), false);

            for (class_2338 blockPos : wallLocation) {
               scene.addInstruction(new OffsetBreakParticlesInstruction(new class_238(blockPos), class_2246.field_10340.method_9564()));
            }

            scene.idle(20);
         }
      }

      spinRockCutters(scene, util, util.grid().at(1, 2, 2), util.grid().at(3, 2, 2), 0, 0);
      world.modifyBlockEntity(boreheadBearing, BoreheadBearingBlockEntity.class, be -> be.setStalled(true));

      for (class_2338 wallBlock : wallLocation) {
         effects.emitParticles(
            class_243.method_24954(wallBlock), effects.particleEmitterWithinBlockSpace(class_2398.field_11204, new class_243(0.0, 0.0, 0.0)), 5.0F, 2
         );
      }

      overlay.showOutline(PonderPalette.RED, "full", wallLocation, 60);
      scene.idle(20);
      scene.overlay()
         .showText(100)
         .pointAt(vector.centerOf(util.grid().at(2, 2, 1)))
         .colored(PonderPalette.RED)
         .attachKeyFrame()
         .placeNearTarget()
         .text("When the drill Storage is full, it will be unable to continue breaking blocks");
      scene.idle(120);
      scene.rotateCameraY(-90.0F);
      scene.idle(20);
      world.showSection(select.position(funnel), class_2350.field_11043);
      scene.idle(10);
      class_1792[] collectedItems = new class_1792[]{
         class_1802.field_20412, class_1802.field_20412, AllItems.RAW_ZINC.method_8389(), class_1802.field_33402, class_1802.field_8477
      };
      spinRockCutters(scene, util, util.grid().at(1, 2, 2), util.grid().at(3, 2, 2), 15, 1000);
      world.modifyBlockEntity(boreheadBearing, BoreheadBearingBlockEntity.class, be -> be.setStalled(false));
      scene.overlay()
         .showText(100)
         .pointAt(vector.centerOf(funnel))
         .attachKeyFrame()
         .placeNearTarget()
         .text("To remedy this, items can be extracted directly from the Borehead Bearing");
      Selection lastWall = select.fromTo(util.grid().at(1, 13, 1), util.grid().at(3, 15, 1));

      for (int i = 0; i < 5; i++) {
         if (i < 3) {
            for (class_2338 stoneBlock : lastWall) {
               world.incrementBlockBreakingProgress(stoneBlock.method_10062());
            }
         }

         if (i == 3) {
            world.replaceBlocks(lastWall, class_2246.field_10124.method_9564(), false);

            for (class_2338 blockPos : wallLocation) {
               scene.addInstruction(new OffsetBreakParticlesInstruction(new class_238(blockPos), class_2246.field_10340.method_9564()));
            }
         }

         world.flapFunnel(funnel, true);
         scene.world().createItemEntity(class_243.method_24955(funnel), vector.of(0.0, 0.0, 0.0), new class_1799(collectedItems[i]).method_46651(32));
         scene.idle(10);
      }
   }

   public static void boreheadExcavating(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      VectorUtil vector = util.vector();
      scene.title("borehead_bearing_excavating", "Excavating Using Rock Cutting Wheels");
      scene.setSceneOffsetY(-2.0F);
      scene.scaleSceneView(0.75F);
      class_2338 boreheadBearing = new class_2338(4, 3, 9);
      Selection lever = select.position(3, 2, 12);
      Selection borehead = select.fromTo(3, 2, 8, 5, 4, 8);
      Selection miningVehicle = select.fromTo(3, 1, 8, 5, 4, 12).substract(borehead);
      Selection positiveRockWheels = select.position(3, 3, 8).add(select.position(4, 2, 8));
      Selection negativeRockWheels = select.position(5, 3, 8).add(select.position(4, 5, 8));
      Selection vehicleBelts = select.fromTo(3, 1, 8, 5, 1, 12);
      Selection otherKinetics = select.fromTo(4, 1, 10, 4, 3, 12);
      Selection transPos = select.position(4, 2, 9);
      Selection tunnel = select.fromTo(0, 1, 6, 8, 8, 12).substract(miningVehicle).substract(borehead);
      Selection minedBlocks = select.fromTo(3, 1, 7, 5, 5, 7).add(select.fromTo(6, 2, 7, 2, 4, 7));
      scene.configureBasePlate(0, 0, 9);
      world.showSection(tunnel.add(select.layer(0)), class_2350.field_11036);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(new class_2338(4, 4, 10), true, true));
      world.toggleRedstonePower(lever);
      ElementLink<WorldSectionElement> bodyLink = world.showIndependentSectionImmediately(miningVehicle);
      ElementLink<WorldSectionElement> boreheadLink = world.showIndependentSectionImmediately(select.fromTo(3, 3, 8, 5, 3, 8));
      ElementLink<WorldSectionElement>[] vehicleLink = new ElementLink[]{bodyLink, boreheadLink};
      world.rotateSection(boreheadLink, 0.0, 0.0, 180.0, 0);
      ChangeBoreheadAndContraptionSpeedInstruction vehicle128Instr = new ChangeBoreheadAndContraptionSpeedInstruction(
         boreheadBearing, boreheadLink, ChangeBoreheadAndContraptionSpeedInstruction.RotationAxis.Z, -128.0F
      );
      scene.addInstruction(vehicle128Instr);
      scene.idle(20);

      for (int i = 0; i < 10; i++) {
         scene.idle(2);

         for (class_2338 minedBlock : minedBlocks) {
            world.incrementBlockBreakingProgress(minedBlock.method_10062());
         }
      }

      spinRockCutters(scene, positiveRockWheels, negativeRockWheels, 10, 48);

      for (ElementLink part : vehicleLink) {
         world.moveSection(part, vector.of(0.0, 0.0, -3.0), 48);
      }

      world.setKineticSpeed(vehicleBelts, -32.0F);
      world.setKineticSpeed(otherKinetics, 32.0F);
      world.modifyBlockEntityNBT(transPos, AnalogTransmissionBlockEntity.class, nbt -> nbt.method_10562("ExtraCogwheel").method_10548("Speed", -32.0F));
      scene.idle(48);
      world.setKineticSpeed(vehicleBelts, 0.0F);
      scene.world().modifyBlockEntityNBT(select.position(3, 2, 10), AnalogLeverBlockEntity.class, nbt -> nbt.method_10569("State", 15));
      world.toggleRedstonePower(lever);

      for (ElementLink part : vehicleLink) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(part, new class_243(0.0, 0.0, -0.25), 10, SmoothMovementUtils.quadraticRiseDual()));
      }

      scene.addInstruction(new StopBoreheadBearingAndContraptionInstruction(boreheadBearing, vehicle128Instr, false));
      scene.idle(30);
      overlay.showText(100)
         .text("Unlike regular Drills, Rock Cutting Wheels break blocks in a range around themselves")
         .pointAt(new class_243(4.5, 3.5, 5.0))
         .attachKeyFrame()
         .placeNearTarget();
      scene.idle(120);
   }

   public static void boreheadEfficiency(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      VectorUtil vector = util.vector();
      scene.title("borehead_bearing_efficiency", "Borehead Bearing Efficiency");
      scene.addInstruction(new TranslateYSceneInstruction(-1.0F, 0));
      scene.scaleSceneView(0.75F);
      Selection firstRock = select.fromTo(util.grid().at(1, 1, 3), util.grid().at(5, 5, 4));
      Selection secondRock = select.fromTo(util.grid().at(1, 1, 0), util.grid().at(5, 5, 1));
      Selection bigBore = select.fromTo(util.grid().at(0, 3, 6), util.grid().at(6, 5, 6));
      Selection rightBore = select.fromTo(util.grid().at(0, 3, 6), util.grid().at(2, 5, 6));
      Selection leftBore = select.fromTo(util.grid().at(4, 3, 6), util.grid().at(6, 5, 6));
      Selection bigBoreCenter = select.position(util.grid().at(3, 4, 6));
      Selection singleBelts = select.fromTo(util.grid().at(2, 6, 5), util.grid().at(4, 6, 7));
      Selection doubleBelts = select.fromTo(util.grid().at(0, 6, 7), util.grid().at(6, 6, 9)).substract(singleBelts);
      Selection positiveKinetics = select.fromTo(util.grid().at(2, 0, 7), util.grid().at(4, 3, 7))
         .add(select.fromTo(util.grid().at(5, 4, 9), util.grid().at(6, 4, 9)))
         .add(select.fromTo(util.grid().at(0, 0, 9), util.grid().at(0, 3, 9)))
         .add(select.fromTo(util.grid().at(0, 6, 7), util.grid().at(0, 6, 9)));
      Selection negativeKinetics = select.fromTo(util.grid().at(6, 0, 9), util.grid().at(6, 3, 9))
         .add(select.fromTo(util.grid().at(0, 4, 7), util.grid().at(4, 4, 9)))
         .add(select.fromTo(util.grid().at(6, 6, 7), util.grid().at(6, 6, 9)));
      Selection singleKinetics = select.fromTo(util.grid().at(2, 0, 7), util.grid().at(4, 4, 7));
      Selection doubleKinetics = select.fromTo(util.grid().at(0, 0, 9), util.grid().at(6, 4, 9));
      class_2338 singleBorehead = util.grid().at(3, 4, 7);
      class_2338[] doubleBorehead = new class_2338[]{util.grid().at(5, 4, 9), util.grid().at(1, 4, 9)};
      class_2338[] rockCutters = new class_2338[4];

      for (int i = 0; i < 4; i++) {
         rockCutters[i] = util.grid().at(2 * i, 4, 6);
      }

      scene.configureBasePlate(0, 0, 7);
      scene.showBasePlate();
      scene.idle(10);
      ElementLink<WorldSectionElement> singleKineticsLink = world.showIndependentSection(
         singleKinetics.substract(select.position(singleBorehead)), class_2350.field_11033
      );
      ElementLink<WorldSectionElement> singleBeltsLink = world.showIndependentSectionImmediately(singleBelts);
      world.moveSection(singleBeltsLink, vector.of(0.0, -7.0, 0.0), 0);
      scene.idle(7);
      world.showSectionAndMerge(select.position(singleBorehead), class_2350.field_11033, singleKineticsLink);
      scene.idle(7);
      ElementLink<WorldSectionElement> bigBearingLink = world.showIndependentSection(bigBore, class_2350.field_11035);
      scene.idle(10);
      world.setKineticSpeed(positiveKinetics, 64.0F);
      world.setKineticSpeed(negativeKinetics, -64.0F);
      ChangeBoreheadAndContraptionSpeedInstruction singleBoreInstr = new ChangeBoreheadAndContraptionSpeedInstruction(
         singleBorehead, bigBearingLink, ChangeBoreheadAndContraptionSpeedInstruction.RotationAxis.Z, -64.0F
      );
      scene.addInstruction(singleBoreInstr);

      for (int i = 1; i <= 8; i++) {
         scene.idle(4);
         spinRockCutters(
            scene,
            select.position(rockCutters[0]).add(select.position(rockCutters[1])),
            select.position(rockCutters[2]).add(select.position(rockCutters[3])),
            i,
            1000
         );
      }

      world.showSection(firstRock, class_2350.field_11035);

      for (int i = 0; i < 10; i++) {
         scene.idle(15);

         for (class_2338 stoneBlock : firstRock) {
            world.incrementBlockBreakingProgress(stoneBlock.method_10062());
         }

         if (i == 1) {
            overlay.showText(100)
               .text("The more blocks a Borehead Bearing attempts to break, the slower it will operate")
               .colored(PonderPalette.RED)
               .pointAt(vector.centerOf(util.grid().at(3, 3, 4)))
               .attachKeyFrame()
               .placeNearTarget();
         }
      }

      scene.idle(7);
      world.setKineticSpeed(positiveKinetics, 0.0F);
      world.setKineticSpeed(negativeKinetics, 0.0F);
      spinRockCutters(
         scene,
         select.position(rockCutters[0]).add(select.position(rockCutters[1])),
         select.position(rockCutters[2]).add(select.position(rockCutters[3])),
         0,
         0
      );
      scene.idle(30);
      scene.rotateCameraY(-90.0F);
      scene.idle(1);
      scene.addInstruction(new TranslateYSceneInstruction(1.0F, 20, SmoothMovementUtils.quadraticRiseDual()));
      scene.addInstruction(new FadeOutOfSceneInstruction(0, class_2350.field_11035, bigBearingLink));
      ElementLink<WorldSectionElement> boreCenterLink = world.showIndependentSectionImmediately(bigBoreCenter);
      ElementLink<WorldSectionElement> leftBoreLink = world.showIndependentSectionImmediately(leftBore);
      ElementLink<WorldSectionElement> rightBoreLink = world.showIndependentSectionImmediately(rightBore);
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(singleKineticsLink, new class_243(0.0, -1.0, 0.0), 19, SmoothMovementUtils.quadraticRiseDual())
      );
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(boreCenterLink, new class_243(0.0, -1.0, 0.0), 19, SmoothMovementUtils.quadraticRiseDual())
      );
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(leftBoreLink, new class_243(0.0, -1.0, 0.0), 19, SmoothMovementUtils.quadraticRiseDual()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(rightBoreLink, new class_243(0.0, -1.0, 0.0), 19, SmoothMovementUtils.quadraticRiseDual()));
      scene.idle(20);
      world.hideIndependentSection(singleBeltsLink, class_2350.field_11035);
      world.hideIndependentSection(singleKineticsLink, class_2350.field_11035);
      world.hideIndependentSection(boreCenterLink, class_2350.field_11035);
      scene.idle(20);
      ElementLink<WorldSectionElement> doubleKineticsLink = world.showIndependentSection(doubleKinetics, class_2350.field_11043);
      ElementLink<WorldSectionElement> doubleBeltLink = world.showIndependentSection(doubleBelts, class_2350.field_11043);
      world.moveSection(doubleKineticsLink, vector.of(0.0, -1.0, -2.0), 0);
      world.moveSection(doubleBeltLink, vector.of(0.0, -7.0, -2.0), 0);
      scene.idle(10);
      world.setKineticSpeed(positiveKinetics, 64.0F);
      world.setKineticSpeed(negativeKinetics, -64.0F);
      ChangeBoreheadAndContraptionSpeedInstruction leftBoreInstr = new ChangeBoreheadAndContraptionSpeedInstruction(
         doubleBorehead[0], leftBoreLink, ChangeBoreheadAndContraptionSpeedInstruction.RotationAxis.Z, 64.0F
      );
      scene.addInstruction(leftBoreInstr);
      ChangeBoreheadAndContraptionSpeedInstruction rightBoreInstr = new ChangeBoreheadAndContraptionSpeedInstruction(
         doubleBorehead[1], rightBoreLink, ChangeBoreheadAndContraptionSpeedInstruction.RotationAxis.Z, -64.0F
      );
      scene.addInstruction(rightBoreInstr);

      for (int i = 1; i <= 8; i++) {
         scene.idle(4);
         spinRockCutters(
            scene,
            select.position(rockCutters[1]).add(select.position(rockCutters[2])),
            select.position(rockCutters[0]).add(select.position(rockCutters[3])),
            -i,
            1000
         );
      }

      scene.rotateCameraY(90.0F);
      scene.idle(1);
      scene.addInstruction(new TranslateYSceneInstruction(-0.5F, 20, SmoothMovementUtils.quadraticRiseDual()));
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(doubleBeltLink, new class_243(0.62, 0.0, 0.18), 19, SmoothMovementUtils.quadraticRiseDual())
      );
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(doubleKineticsLink, new class_243(0.5, 0.0, 0.25), 19, SmoothMovementUtils.quadraticRiseDual())
      );
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(leftBoreLink, new class_243(0.5, 0.0, 0.25), 19, SmoothMovementUtils.quadraticRiseDual()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(rightBoreLink, new class_243(0.5, 0.0, 0.25), 19, SmoothMovementUtils.quadraticRiseDual()));
      scene.idle(30);
      ElementLink<WorldSectionElement> secondRockLink = world.showIndependentSection(secondRock, class_2350.field_11035);
      world.moveSection(secondRockLink, vector.of(0.0, 0.0, 3.0), 0);

      for (int i = 0; i < 9; i++) {
         scene.idle(5);

         for (class_2338 stoneBlock : secondRock) {
            world.incrementBlockBreakingProgress(stoneBlock.method_10062());
         }

         if (i == 1) {
            overlay.showText(80)
               .text("Using multiple Borehead Bearings can offset this")
               .colored(PonderPalette.GREEN)
               .pointAt(vector.centerOf(util.grid().at(3, 3, 4)))
               .attachKeyFrame()
               .placeNearTarget();
         }
      }

      scene.addInstruction(new FadeOutOfSceneInstruction(0, class_2350.field_11035, secondRockLink));

      for (class_2338 blockPos : firstRock) {
         scene.addInstruction(new OffsetBreakParticlesInstruction(new class_238(blockPos), class_2246.field_10340.method_9564()));
      }
   }

   public static void spinRockCutters(
      CreateSceneBuilder scene, SceneBuildingUtil util, class_2338 positiveWheel, class_2338 negativeWheel, int speed, int duration
   ) {
      spinRockCutters(scene, util.select().position(positiveWheel), util.select().position(negativeWheel), speed, duration);
   }

   public static void spinRockCutters(CreateSceneBuilder scene, Selection positiveWheels, Selection negativeWheels, int speed, int duration) {
      WorldInstructions world = scene.world();

      for (class_2338 rockWheel : positiveWheels) {
         world.modifyBlockEntity(rockWheel, RockCuttingWheelBlockEntity.class, be -> {
            be.setAnimatedSpeed(-speed);
            be.setMaxDuration(duration);
         });
      }

      for (class_2338 rockWheel : negativeWheels) {
         world.modifyBlockEntity(rockWheel, RockCuttingWheelBlockEntity.class, be -> {
            be.setAnimatedSpeed(speed);
            be.setMaxDuration(duration);
         });
      }
   }
}
