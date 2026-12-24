package dev.simulated_team.simulated.ponder.scenes;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.redstone.analogLever.AnalogLeverBlockEntity;
import com.simibubi.create.content.redstone.nixieTube.NixieTubeBlockEntity;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import dev.simulated_team.simulated.content.blocks.altitude_sensor.AltitudeSensorBlock;
import dev.simulated_team.simulated.content.blocks.gimbal_sensor.GimbalSensorBlockEntity;
import dev.simulated_team.simulated.content.blocks.lasers.laser_pointer.LaserPointerBlock;
import dev.simulated_team.simulated.content.blocks.lasers.laser_pointer.LaserPointerBlockEntity;
import dev.simulated_team.simulated.content.blocks.lasers.laser_sensor.LaserSensorBlockEntity;
import dev.simulated_team.simulated.content.blocks.lasers.optical_sensor.OpticalSensorBlockEntity;
import dev.simulated_team.simulated.content.blocks.nav_table.NavTableBlockEntity;
import dev.simulated_team.simulated.content.blocks.swivel_bearing.SwivelBearingBlockEntity;
import dev.simulated_team.simulated.content.blocks.velocity_sensor.VelocitySensorBlock;
import dev.simulated_team.simulated.content.blocks.velocity_sensor.VelocitySensorBlockEntity;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.ponder.SceneScheduler;
import dev.simulated_team.simulated.ponder.SmoothMovementUtils;
import dev.simulated_team.simulated.ponder.instructions.AirflowAABBInstruction;
import dev.simulated_team.simulated.ponder.instructions.AltitudeSensorVisualHeightInstruction;
import dev.simulated_team.simulated.ponder.instructions.ColoredValueSlotInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomAnimateParrotInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomAnimateWorldSectionInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomMoveBaseShadowInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomToggleBaseShadowInstruction;
import dev.simulated_team.simulated.ponder.instructions.GimbalSensorVisualRotationInstruction;
import dev.simulated_team.simulated.ponder.instructions.NavTableRotationInstruction;
import dev.simulated_team.simulated.ponder.instructions.ScaleSceneInstruction;
import dev.simulated_team.simulated.ponder.instructions.TranslateYSceneInstruction;
import java.util.Optional;
import java.util.function.UnaryOperator;
import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.ParrotElement;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.element.ParrotPose.DancePose;
import net.createmod.ponder.api.scene.EffectInstructions;
import net.createmod.ponder.api.scene.OverlayInstructions;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.createmod.ponder.api.scene.SelectionUtil;
import net.createmod.ponder.api.scene.WorldInstructions;
import net.createmod.ponder.foundation.element.ElementLinkImpl;
import net.createmod.ponder.foundation.element.ParrotElementImpl;
import net.createmod.ponder.foundation.instruction.CreateParrotInstruction;
import net.createmod.ponder.foundation.instruction.FadeOutOfSceneInstruction;
import net.createmod.ponder.foundation.instruction.RotateSceneInstruction;
import net.minecraft.class_1769;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2457;
import net.minecraft.class_2487;
import net.minecraft.class_2533;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3736;
import net.minecraft.class_4208;
import net.minecraft.class_9291;
import net.minecraft.class_9326;
import net.minecraft.class_9334;

public class SensorScenes {
   private static void setAltitudeSensorRedstone(SceneBuilder scene, Selection nixie, class_2338 redstone, int power, boolean particles) {
      scene.world().modifyBlockEntityNBT(nixie, NixieTubeBlockEntity.class, tag -> tag.method_10569("RedstoneStrength", power), true);
      scene.world().modifyBlock(redstone, s -> (class_2680)s.method_11657(class_2457.field_11432, power), false);
      if (particles) {
         scene.effects().indicateRedstone(redstone);
      }
   }

   public static void altitudeSensorIntro(SceneBuilder scene, SceneBuildingUtil util) {
      scene.title("altitude_sensor_into", "Using the Altitude Sensor");
      scene.configureBasePlate(1, 1, 5);
      Selection base = util.select().fromTo(2, 0, 2, 4, 1, 4);
      Selection outer = util.select().fromTo(1, 0, 1, 5, 0, 5).substract(util.select().fromTo(2, 0, 2, 4, 0, 4));
      Selection clouds = util.select().fromTo(0, 2, 0, 7, 5, 8);
      class_2338 sensorPos = util.grid().at(2, 1, 3);
      Selection sensorSelection = util.select().position(2, 1, 3);
      class_2338 redstonePos = util.grid().at(3, 1, 3);
      Selection nixieSelection = util.select().position(4, 1, 3);
      WorldInstructions world = scene.world();
      ElementLink<WorldSectionElement> outerSection = world.showIndependentSection(outer, class_2350.field_11036);
      world.showSection(base.substract(sensorSelection), class_2350.field_11036);
      scene.idle(10);
      world.showSection(sensorSelection, class_2350.field_11033);
      scene.addInstruction(new AltitudeSensorVisualHeightInstruction.Linear(sensorPos, 0, -0.5F, -0.5F, f -> f));
      scene.idle(5);
      setAltitudeSensorRedstone(scene, nixieSelection, redstonePos, 5, true);
      scene.idle(5);
      scene.overlay()
         .showText(90)
         .attachKeyFrame()
         .text("The Altitude Sensor outputs a redstone signal based on its elevation")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(sensorPos, class_2350.field_11039));
      scene.idle(100);
      scene.overlay()
         .showText(75)
         .attachKeyFrame()
         .text("By default, travelling upwards increases the signal strength")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(sensorPos, class_2350.field_11039));
      scene.idle(30);
      SceneScheduler scheduler = new SceneScheduler(scene);
      SceneScheduler.Sequence seqC = scheduler.get(0);
      seqC.addInstruction(CustomAnimateWorldSectionInstruction.move(outerSection, new class_243(0.0, -4.0, 0.0), 30, SmoothMovementUtils.quadraticRise()));
      seqC.addInstruction(CustomMoveBaseShadowInstruction.delta(new class_243(0.0, -4.0, 0.0), 30, SmoothMovementUtils.quadraticRise()));
      seqC.addInstruction(new AltitudeSensorVisualHeightInstruction.Linear(sensorPos, 60, -0.5F, 0.0F, SmoothMovementUtils.cubicSmoothing()));
      seqC.idle(15);
      seqC.world().hideIndependentSection(outerSection, class_2350.field_11033);
      seqC.addInstruction(new CustomToggleBaseShadowInstruction());
      seqC.idle(15);
      ElementLink<WorldSectionElement> cloudsSection = seqC.world().showIndependentSection(clouds, class_2350.field_11033);
      seqC.world().moveSection(cloudsSection, new class_243(0.0, 2.0, 0.0), 0);
      seqC.addInstruction(CustomAnimateWorldSectionInstruction.move(cloudsSection, new class_243(0.0, -4.0, 0.0), 30, SmoothMovementUtils.quadraticRiseDual()));
      seqC.idle(30);
      SceneScheduler.Sequence seqR = scheduler.get(1);

      for (int i = 6; i <= 10; i++) {
         seqR.idle(seqC.getDuration() / 5);
         setAltitudeSensorRedstone(seqR, nixieSelection, redstonePos, i, i == 10);
      }

      scheduler.run();
      scene.idle(35);
      scene.overlay().showControls(util.vector().topOf(sensorPos), Pointing.DOWN, 60).rightClick();
      scene.overlay()
         .showText(60)
         .attachKeyFrame()
         .text("The minimum and maximum altitudes can be changed in the UI")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(sensorPos, class_2350.field_11039));
      scene.idle(80);
      scene.overlay()
         .showText(80)
         .attachKeyFrame()
         .text("It can also be set to decrease in strength as it travels upwards")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(sensorPos, class_2350.field_11039));
      scene.idle(50);
      setAltitudeSensorRedstone(scene, nixieSelection, redstonePos, 5, true);
      scene.idle(50);
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(cloudsSection, new class_243(0.0, -1.0, 0.0), 30, SmoothMovementUtils.quadraticRiseInOut())
      );
      scene.addInstruction(new AltitudeSensorVisualHeightInstruction.Linear(sensorPos, 30, 0.0F, 0.33F, SmoothMovementUtils.quadraticRiseInOut()));
      scene.idle(30);
      setAltitudeSensorRedstone(scene, nixieSelection, redstonePos, 4, true);
      scene.idle(30);
      scene.overlay().showControls(util.vector().blockSurface(sensorPos, class_2350.field_11034), Pointing.RIGHT, 60).withItem(AllItems.GOGGLES.asStack());
      scene.overlay()
         .showText(110)
         .attachKeyFrame()
         .text("When wearing Engineers' Goggles, information about air pressure and exact altitude can be seen")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(sensorPos, class_2350.field_11039));
      scene.idle(130);
      scene.overlay()
         .showText(75)
         .attachKeyFrame()
         .text("A Wrench can also be used to see more precise changes in elevation")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(sensorPos, class_2350.field_11039));
      scene.overlay().showControls(util.vector().blockSurface(sensorPos, class_2350.field_11034), Pointing.RIGHT, 30).withItem(AllItems.WRENCH.asStack());
      scene.idle(20);
      world.modifyBlock(sensorPos, state -> (class_2680)state.method_11657(AltitudeSensorBlock.DIAL, AltitudeSensorBlock.FaceType.RADIAL), true);
      scene.addInstruction(new AltitudeSensorVisualHeightInstruction.Radial(sensorPos, 0, 10.0F, 10.0F, f -> f));
      scene.idle(75);
      scheduler = new SceneScheduler(scene);
      seqC = scheduler.get(0);
      seqC.addInstruction(CustomAnimateWorldSectionInstruction.move(cloudsSection, new class_243(0.0, 4.0, 0.0), 30, SmoothMovementUtils.quadraticRise()));
      seqC.idle(15);
      seqC.world().hideIndependentSection(cloudsSection, class_2350.field_11036);
      seqC.idle(15);
      outerSection = seqC.world().showIndependentSection(outer, class_2350.field_11036);
      seqC.world().moveSection(outerSection, new class_243(0.0, -4.0, 0.0), 0);
      seqC.addInstruction(CustomAnimateWorldSectionInstruction.move(outerSection, new class_243(0.0, 4.0, 0.0), 30, SmoothMovementUtils.quadraticRiseDual()));
      seqC.addInstruction(new CustomToggleBaseShadowInstruction());
      seqC.addInstruction(CustomMoveBaseShadowInstruction.delta(new class_243(0.0, 4.0, 0.0), 30, SmoothMovementUtils.quadraticRiseDual()));
      seqC.idle(20);
      seqC.idle(10);
      seqR = scheduler.get(1);
      seqR.addInstruction(new AltitudeSensorVisualHeightInstruction.Radial(sensorPos, 60, 10.0F, 1.0F, SmoothMovementUtils.quadraticRiseInOut()));
      setAltitudeSensorRedstone(seqR, nixieSelection, redstonePos, 5, false);

      for (int i = 6; i <= 10; i++) {
         seqR.idle(seqC.getDuration() / 5);
         setAltitudeSensorRedstone(seqR, nixieSelection, redstonePos, i, i == 10);
      }

      scheduler.run();
   }

   private static void opticalSensorSetHitPos(WorldInstructions world, class_2338 hitBlockPos, class_2338 lp, class_2350 laserDir, float scale) {
      class_243 newHit = class_243.method_24953(hitBlockPos).method_1019(class_243.method_24954(laserDir.method_10153().method_10163()).method_1021(scale));
      world.modifyBlockEntity(lp, OpticalSensorBlockEntity.class, laser -> laser.laser.setVirtualHitPos(newHit));
   }

   public static void opticalSensor(SceneBuilder scene, SceneBuildingUtil util) {
      scene.title("optical_sensor", "Using Optical Sensors");
      scene.configureBasePlate(0, 0, 5);
      WorldInstructions world = scene.world();
      world.showSection(util.select().layer(0), class_2350.field_11036);
      class_2338 sensor1Pos = new class_2338(3, 1, 1);
      class_2338 trapdoorPos = new class_2338(1, 1, 1);
      class_2338 nixieTubeL = new class_2338(3, 2, 3);
      class_2338 nixieTubeR = new class_2338(1, 2, 3);
      Selection sensor1 = util.select().fromTo(1, 1, 1, 3, 1, 1);
      Selection sensors2 = util.select().fromTo(1, 1, 3, 3, 1, 3);
      Selection sensorNixieTubes = util.select().fromTo(1, 2, 3, 3, 2, 3);
      Selection sensorTargets = util.select().fromTo(1, 1, 0, 3, 1, 1);
      Selection redstone = util.select().position(3, 1, 2);
      Selection redstoneLampSelection = util.select().position(3, 1, 0);
      class_243 leftSlot = new class_243(3.5, 2.0, 3.5);
      class_243 rightSlot = new class_243(1.5, 2.0, 3.5);
      world.showSection(util.select().position(3, 1, 1), class_2350.field_11033);
      world.showSection(util.select().position(1, 1, 1), class_2350.field_11033);
      scene.idle(10);
      world.showSection(redstone, class_2350.field_11033);
      ElementLink<WorldSectionElement> redstoneLamp = world.showIndependentSection(redstoneLampSelection, class_2350.field_11033);
      world.moveSection(redstoneLamp, new class_243(0.0, 0.0, 3.0), 0);
      scene.idle(20);
      scene.overlay()
         .showText(50)
         .attachKeyFrame()
         .text("Optical Sensors can detect blocks which obstruct its laser pointer")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(sensor1Pos, class_2350.field_11036));
      scene.idle(70);
      world.toggleRedstonePower(sensor1);
      world.toggleRedstonePower(redstone);
      world.toggleRedstonePower(redstoneLampSelection);
      world.modifyBlock(trapdoorPos, s -> (class_2680)s.method_11657(class_2533.field_11631, true), false);
      EffectInstructions effects = scene.effects();
      effects.indicateRedstone(new class_2338(3, 1, 1));
      class_2338 leftSensor = new class_2338(3, 1, 3);
      effects.indicateRedstone(leftSensor);
      opticalSensorSetHitPos(world, trapdoorPos, sensor1Pos, class_2350.field_11039, 0.1875F);
      scene.idle(20);
      scene.overlay()
         .showText(50)
         .text("When a block is detected, a Redstone signal is emitted")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(sensor1Pos, class_2350.field_11036));
      scene.idle(50);
      world.hideSection(sensor1, class_2350.field_11036);
      world.hideSection(redstone, class_2350.field_11036);
      world.hideIndependentSection(redstoneLamp, class_2350.field_11036);
      scene.idle(20);
      world.replaceBlocks(util.select().position(1, 1, 1), class_2246.field_10124.method_9564(), false);
      world.replaceBlocks(util.select().position(3, 1, 0), class_2246.field_10124.method_9564(), false);
      world.replaceBlocks(util.select().position(3, 1, 2), class_2246.field_10124.method_9564(), false);
      world.replaceBlocks(util.select().position(3, 1, 1), class_2246.field_10137.method_9564(), false);
      world.replaceBlocks(util.select().position(3, 1, 3), SimBlocks.OPTICAL_SENSOR.getDefaultState(), false);
      world.toggleRedstonePower(util.select().position(3, 1, 3));
      world.modifyBlockEntityNBT(util.select().position(nixieTubeL), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 0));
      world.showSection(sensors2, class_2350.field_11033);
      scene.idle(10);
      world.showSection(sensorNixieTubes, class_2350.field_11033);
      scene.idle(20);
      world.setBlock(new class_2338(3, 1, 1), class_2246.field_10085.method_9564(), false);
      opticalSensorSetHitPos(world, new class_2338(3, 1, 1), leftSensor, class_2350.field_11043, 0.5F);
      world.setBlock(new class_2338(1, 1, 0), class_2246.field_10085.method_9564(), false);
      class_2338 rightSensor = new class_2338(1, 1, 3);
      opticalSensorSetHitPos(world, new class_2338(1, 1, 0), rightSensor, class_2350.field_11043, 0.5F);
      world.showSection(sensorTargets.substract(redstoneLampSelection), class_2350.field_11033);
      world.toggleRedstonePower(sensors2);
      effects.indicateRedstone(leftSensor);
      effects.indicateRedstone(rightSensor);
      world.modifyBlockEntityNBT(util.select().position(nixieTubeL), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 14));
      world.modifyBlockEntityNBT(util.select().position(nixieTubeR), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 13));
      scene.idle(20);
      scene.overlay()
         .showText(70)
         .attachKeyFrame()
         .colored(PonderPalette.RED)
         .text("The Optical Sensor's signal strength is relative to its detected block's distance")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(nixieTubeR, class_2350.field_11039));
      scene.idle(100);
      scene.rotateCameraY(-100.0F);
      scene.idle(20);
      scene.overlay()
         .showText(80)
         .attachKeyFrame()
         .text("The maximum distance can be configured using the value panel")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(rightSensor, class_2350.field_11035));
      scene.idle(40);
      scene.overlay().showControls(util.vector().blockSurface(rightSensor, class_2350.field_11035), Pointing.DOWN, 20).rightClick();
      scene.overlay().showScrollInput(util.vector().blockSurface(rightSensor, class_2350.field_11035), class_2350.field_11035, 20);
      scene.idle(5);
      effects.indicateRedstone(nixieTubeR);
      world.modifyBlockEntityNBT(util.select().position(nixieTubeR), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 7));
      scene.idle(55);
      scene.rotateCameraY(100.0F);
      scene.idle(20);
      world.hideSection(util.select().position(nixieTubeL).add(util.select().position(nixieTubeR)), class_2350.field_11036);
      scene.idle(20);
      scene.overlay().showText(30).attachKeyFrame().text("When a filter is applied...").placeNearTarget().pointAt(rightSlot);
      scene.overlay().showFilterSlotInput(leftSlot, class_2350.field_11036, 100);
      scene.overlay().showFilterSlotInput(rightSlot, class_2350.field_11036, 100);
      class_1799 iron = new class_1799(class_1802.field_8773);
      class_1799 gold = new class_1799(class_1802.field_8494);
      scene.overlay().showControls(leftSlot, Pointing.DOWN, 40).withItem(gold);
      world.toggleRedstonePower(util.select().position(3, 1, 3));
      world.modifyBlockEntityNBT(
         util.select().position(3, 1, 3), OpticalSensorBlockEntity.class, nbt -> nbt.method_10566("Filter", gold.method_57375(world.getHolderLookupProvider()))
      );
      scene.idle(20);
      scene.overlay().showControls(rightSlot, Pointing.DOWN, 40).withItem(iron);
      world.modifyBlockEntityNBT(
         util.select().position(1, 1, 3), OpticalSensorBlockEntity.class, nbt -> nbt.method_10566("Filter", iron.method_57375(world.getHolderLookupProvider()))
      );
      scene.idle(60);
      scene.overlay().showText(50).text("...only matching blocks will emit a signal").pointAt(util.vector().blockSurface(nixieTubeL, class_2350.field_11033));
      scene.idle(70);
      world.replaceBlocks(util.select().position(3, 1, 1), class_2246.field_10205.method_9564(), true);
      world.toggleRedstonePower(util.select().position(3, 1, 3));
      effects.indicateRedstone(leftSensor);
   }

   private static void laserSetRedstone(int power, WorldInstructions world, class_2338 sensorNixiePos, class_2338 sensorRedstonePos) {
      world.modifyBlock(sensorRedstonePos, s -> (class_2680)s.method_11657(class_2457.field_11432, power), false);
      world.modifyBlockEntity(sensorNixiePos, NixieTubeBlockEntity.class, be -> {
         be.updateRedstoneStrength(power);
         be.updateDisplayedStrings();
      });
   }

   private static void laserSetHitPos(WorldInstructions world, class_2338 hitBlockPos, class_2338 lp, class_2350 laserDir) {
      class_243 newHit = class_243.method_24953(hitBlockPos).method_1019(class_243.method_24954(laserDir.method_10153().method_10163()).method_1021(0.5));
      world.modifyBlockEntity(lp, LaserPointerBlockEntity.class, laser -> laser.sensorInteraction.setVirtualHitPos(newHit));
   }

   public static void lasers(SceneBuilder scene, SceneBuildingUtil util) {
      scene.title("laser_pointer", "Using Laser Pointers and Laser Sensors");
      scene.configureBasePlate(0, 0, 5);
      SelectionUtil select = util.select();
      WorldInstructions world = scene.world();
      OverlayInstructions overlay = scene.overlay();
      scene.showBasePlate();
      class_2338 laserPointerPos = new class_2338(3, 1, 4);
      Selection laserPointer = select.position(laserPointerPos);
      class_2350 laserPointerDir = class_2350.field_11043;
      class_2338 analogLeverPos = new class_2338(1, 1, 4);
      class_2338 redstoneWirePos = new class_2338(2, 1, 4);
      class_2338 redstoneNixiePos = new class_2338(0, 1, 4);
      Selection redstone = select.fromTo(redstoneWirePos, redstoneNixiePos);
      class_2338 laserSensorPos = new class_2338(3, 1, 0);
      class_2338 laserNixiePos = new class_2338(1, 1, 0);
      class_2338 laserRedstonePos = new class_2338(2, 1, 0);
      Selection laserSensor = select.fromTo(laserSensorPos, laserNixiePos);
      class_243 sensorFilterPos = util.vector().blockSurface(laserSensorPos, class_2350.field_11036);
      class_2338 laserPos = new class_2338(3, 1, 2);
      world.showSection(laserPointer, class_2350.field_11033);
      scene.idle(10);
      world.showSection(redstone, class_2350.field_11034);
      scene.idle(20);
      world.toggleRedstonePower(redstone);
      world.toggleRedstonePower(laserPointer);

      for (int i = 0; i < 15; i++) {
         int state = i + 1;
         world.modifyBlockEntityNBT(select.position(analogLeverPos), AnalogLeverBlockEntity.class, nbt -> nbt.method_10569("State", state));
         laserSetRedstone(state, world, redstoneNixiePos, redstoneWirePos);
         scene.idle(3);
      }

      scene.idle(10);
      overlay.showText(50)
         .attachKeyFrame()
         .text("Laser pointers emit a laser when powered")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(laserPointerPos, class_2350.field_11036));
      scene.idle(60);
      Selection ironBlock = select.position(3, 1, 2);
      world.showSection(ironBlock, class_2350.field_11036);
      laserSetHitPos(world, new class_2338(3, 1, 2), laserPointerPos, laserPointerDir);
      scene.idle(30);
      overlay.showText(50)
         .attachKeyFrame()
         .text("The laser can be obstructed by blocks")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(new class_2338(3, 1, 2), class_2350.field_11036));
      scene.idle(60);
      world.showSection(laserSensor, class_2350.field_11039);
      scene.idle(20);
      world.replaceBlocks(ironBlock, class_2246.field_10124.method_9564(), true);
      laserSetHitPos(world, laserSensorPos, laserPointerPos, laserPointerDir);
      world.toggleRedstonePower(laserSensor);
      laserSetRedstone(15, world, laserNixiePos, laserRedstonePos);
      scene.idle(20);
      overlay.showText(50).attachKeyFrame().text("Laser Sensors can detect the laser when unobstructed").placeNearTarget().pointAt(sensorFilterPos);
      scene.idle(70);
      overlay.showText(50).text("They will emit a signal dependent on the laser power").attachKeyFrame().placeNearTarget().pointAt(sensorFilterPos);
      scene.idle(60);

      for (int i = 1; i < 10; i++) {
         int state = 15 - i;
         world.modifyBlockEntityNBT(select.position(analogLeverPos), AnalogLeverBlockEntity.class, nbt -> nbt.method_10569("State", state));
         laserSetRedstone(state, world, redstoneNixiePos, redstoneWirePos);
         laserSetRedstone(state, world, laserNixiePos, laserRedstonePos);
         scene.idle(3);
      }

      scene.idle(30);
      scene.overlay().showText(30).attachKeyFrame().text("When a filter is applied...").placeNearTarget().pointAt(sensorFilterPos);
      scene.overlay().showFilterSlotInput(sensorFilterPos, class_2350.field_11036, 45);
      class_1799 dye = new class_1799(class_1802.field_8264);
      scene.overlay().showControls(sensorFilterPos, Pointing.DOWN, 40).withItem(dye);
      world.modifyBlockEntityNBT(
         laserSensor, LaserSensorBlockEntity.class, nbt -> nbt.method_10566("Filter", dye.method_57375(world.getHolderLookupProvider()))
      );
      world.toggleRedstonePower(laserSensor);
      laserSetRedstone(0, world, laserNixiePos, laserRedstonePos);
      scene.idle(50);
      scene.overlay().showText(80).text("...only lasers with matching colors will activate the sensor").pointAt(util.vector().centerOf(laserPos));
      scene.idle(50);
      scene.overlay().showControls(util.vector().topOf(laserPointerPos), Pointing.DOWN, 20).withItem(dye);
      world.modifyBlockEntityNBT(
         laserPointer, LaserPointerBlockEntity.class, nbt -> nbt.method_10569("LaserColor", ((class_1769)dye.method_7909()).method_7802().method_16357())
      );
      world.toggleRedstonePower(laserSensor);
      laserSetRedstone(6, world, laserNixiePos, laserRedstonePos);
      scene.idle(50);
      scene.addKeyframe();
      scene.overlay().showControls(util.vector().blockSurface(laserPointerPos, class_2350.field_11043), Pointing.RIGHT, 20).withItem(AllItems.WRENCH.asStack());
      scene.idle(10);
      world.cycleBlockProperty(laserPointerPos, LaserPointerBlock.INVERTED);
      laserSetRedstone(9, world, laserNixiePos, laserRedstonePos);
      scene.idle(20);
      scene.overlay()
         .showText(80)
         .text("Right clicking the front or back face with a wrench inverts redstone power")
         .pointAt(util.vector().centerOf(laserPointerPos));
      scene.idle(100);

      for (int i = 5; i >= 0; i--) {
         int finalI = i;
         world.modifyBlockEntityNBT(select.position(analogLeverPos), AnalogLeverBlockEntity.class, nbt -> nbt.method_10569("State", finalI));
         laserSetRedstone(i, world, redstoneNixiePos, redstoneWirePos);
         laserSetRedstone(15 - i, world, laserNixiePos, laserRedstonePos);
         scene.idle(3);
      }

      scene.effects().indicateRedstone(laserNixiePos);
      scene.idle(40);
      world.hideSection(laserSensor, class_2350.field_11039);
      scene.overlay()
         .showText(80)
         .text("The max casting distance can be adjusted on the back")
         .attachKeyFrame()
         .pointAt(util.vector().centerOf(laserPointerPos));
      scene.idle(40);
      scene.overlay().showControls(util.vector().blockSurface(laserPointerPos, class_2350.field_11035), Pointing.DOWN, 20).rightClick();
      scene.idle(10);
      world.modifyBlockEntityNBT(laserPointer, LaserPointerBlockEntity.class, nbt -> nbt.method_10569("ScrollValue", 2));
      laserSetHitPos(world, new class_2338(3, 1, 2), laserPointerPos, laserPointerDir);
      scene.idle(30);
      scene.overlay().showControls(util.vector().blockSurface(laserPointerPos, class_2350.field_11035), Pointing.DOWN, 20).rightClick();
      scene.idle(10);
      world.modifyBlockEntityNBT(laserPointer, LaserPointerBlockEntity.class, nbt -> nbt.method_10569("ScrollValue", 8));
      laserSetHitPos(world, new class_2338(3, 1, -4), laserPointerPos, laserPointerDir);
      scene.markAsFinished();
      scene.idle(100);
      scene.overlay()
         .showControls(util.vector().blockSurface(laserPointerPos, class_2350.field_11043), Pointing.RIGHT, 20)
         .withItem(class_1802.field_8137.method_7854());
      scene.idle(10);
      world.modifyBlockEntityNBT(laserPointer, LaserPointerBlockEntity.class, nbt -> nbt.method_10556("Rainbow", true));
   }

   public static void gimbalSensorPowerRedstoneLamp(SceneBuilder scene, SceneBuildingUtil util, Integer index, Boolean power) {
      class_2338[] wireLocations = new class_2338[]{util.grid().at(1, 3, 2), util.grid().at(2, 3, 3), util.grid().at(3, 3, 2), util.grid().at(2, 3, 1)};
      class_2338[] lampLocations = new class_2338[]{util.grid().at(0, 2, 2), util.grid().at(2, 2, 4), util.grid().at(4, 2, 2), util.grid().at(2, 2, 0)};
      class_2350[] directions = new class_2350[]{class_2350.field_11039, class_2350.field_11035, class_2350.field_11034, class_2350.field_11043};
      class_2338 gimbalLocation = new class_2338(2, 3, 2);
      scene.world().modifyBlockEntityNBT(util.select().position(gimbalLocation), GimbalSensorBlockEntity.class, nbt -> {
         class_2487 powers = nbt.method_10562("Powers");
         powers.method_10569(directions[index].method_10151(), power ? 15 : 0);
         nbt.method_10566("Powers", powers);
      });
      scene.world().toggleRedstonePower(util.select().position(lampLocations[index]));
      scene.world().modifyBlock(wireLocations[index], s -> (class_2680)s.method_11657(class_2457.field_11432, power ? 5 : 0), false);
      if (power) {
         scene.effects().indicateRedstone(lampLocations[index]);
      }
   }

   public static void gimbalSensorRepositionSelection(SceneBuilder scene, ElementLink<WorldSectionElement> selection, class_243 position, class_243 rotation) {
      scene.world().moveSection(selection, position, 0);
      scene.world().configureCenterOfRotation(selection, new class_243(2.5, 2.5, 2.5));
      scene.world().rotateSection(selection, rotation.field_1352, rotation.field_1351, rotation.field_1350, 0);
   }

   public static void gimbalSensorModifyNixieTube(SceneBuilder scene, SceneBuildingUtil util, int index, Integer strength, boolean particles) {
      class_2338[] nixieTubeLocations = new class_2338[]{util.grid().at(0, 3, 2), util.grid().at(2, 3, 4), util.grid().at(4, 3, 2), util.grid().at(2, 3, 0)};
      class_2350[] directions = new class_2350[]{class_2350.field_11039, class_2350.field_11035, class_2350.field_11034, class_2350.field_11043};
      class_2338 gimbalLocation = new class_2338(2, 3, 2);
      scene.world()
         .modifyBlockEntityNBT(
            util.select().position(nixieTubeLocations[index]), NixieTubeBlockEntity.class, nixie -> nixie.method_10569("RedstoneStrength", strength)
         );
      scene.world().modifyBlockEntityNBT(util.select().position(gimbalLocation), GimbalSensorBlockEntity.class, nbt -> {
         class_2487 powers = nbt.method_10562("Powers");
         powers.method_10569(directions[index].method_10151(), strength == 0 ? 0 : 15);
         nbt.method_10566("Powers", powers);
      });
      if (particles) {
         scene.effects().indicateRedstone(nixieTubeLocations[index]);
      }
   }

   public static void gimbalSensorModifyRedstoneDust(SceneBuilder scene, class_2338 pos, Integer strength) {
      scene.world().modifyBlock(pos, s -> (class_2680)s.method_11657(class_2457.field_11432, strength), false);
   }

   public static void setGimbalAngle(SceneBuilder scene, SceneBuildingUtil util, class_2338 pos, Float angle1, Float angle2) {
      scene.world().modifyBlockEntityNBT(util.select().position(pos), GimbalSensorBlockEntity.class, nbt -> {
         nbt.method_10548("Angle1", angle1);
         nbt.method_10548("Angle2", angle2);
      });
   }

   public static void gimbalSensor(SceneBuilder scene, SceneBuildingUtil util) {
      scene.title("gimbal_sensor_intro", "Using the Gimbal Sensor");
      scene.configureBasePlate(0, 0, 5);
      scene.showBasePlate();
      WorldInstructions world = scene.world();
      class_2338 gimbalSensor = new class_2338(2, 3, 2);
      class_2338[] wireLocations = new class_2338[]{util.grid().at(1, 3, 2), util.grid().at(2, 3, 3), util.grid().at(3, 3, 2), util.grid().at(2, 3, 1)};
      class_2338[] lampLocations = new class_2338[]{util.grid().at(0, 2, 2), util.grid().at(2, 2, 4), util.grid().at(4, 2, 2), util.grid().at(2, 2, 0)};
      Selection redstoneLamps = util.select()
         .position(lampLocations[0])
         .add(util.select().position(lampLocations[1]))
         .add(util.select().position(lampLocations[2]))
         .add(util.select().position(lampLocations[3]));
      Selection centralRedstone = util.select().fromTo(1, 3, 1, 3, 3, 3);
      Selection fullPlatform = util.select().fromTo(0, 2, 0, 4, 2, 4).add(centralRedstone);
      Selection lamplessPlatform = util.select().fromTo(0, 2, 0, 4, 2, 4).add(centralRedstone).substract(redstoneLamps);
      Selection nixieTubesX = util.select().position(util.grid().at(0, 3, 2)).add(util.select().position(util.grid().at(4, 3, 2)));
      Selection nixieTubesZ = util.select().position(util.grid().at(2, 3, 4)).add(util.select().position(util.grid().at(2, 3, 0)));
      scene.idle(10);
      ElementLink<WorldSectionElement> platformSelection = world.showIndependentSection(fullPlatform, class_2350.field_11033);
      world.moveSection(platformSelection, new class_243(0.0, -1.0, 0.0), 0);
      scene.idle(30);
      scene.overlay()
         .showText(90)
         .text("The Gimbal Sensor outputs a redstone signal based on its orientation")
         .placeNearTarget()
         .pointAt(util.vector().centerOf(2, 2, 2));
      scene.idle(100);
      scene.addKeyframe();
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(platformSelection, new class_243(0.0, 0.5, 0.0), 30, SmoothMovementUtils.cubicSmoothing()));
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(platformSelection, new class_243(-5.0, 0.0, 0.0), 40, SmoothMovementUtils.cubicSmoothing())
      );
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(platformSelection, new class_243(0.0, 0.0, 4.0), 20, SmoothMovementUtils.cubicRise()));
      scene.idle(20);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(platformSelection, new class_243(0.0, 0.0, -4.0), 80, SmoothMovementUtils.cubicRise()));
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(platformSelection, new class_243(0.0, 0.0, -0.025), 80, SmoothMovementUtils.cubicSmoothing())
      );

      for (int i = 0; i < 80; i++) {
         world.rotateSection(platformSelection, Math.sin(Math.toRadians(4 * i)) / 2.0, 0.0, Math.cos(Math.toRadians(4 * i)) / 2.0, 1);
         scene.idle(1);
         setGimbalAngle(scene, util, gimbalSensor, (float)Math.sin(Math.toRadians(2 * i)) / 4.0F, (float)(-Math.sin(Math.toRadians(4 * i))) / 4.0F);
         if (i == 0) {
            gimbalSensorPowerRedstoneLamp(scene, util, 0, true);
         }

         if (i == 20) {
            gimbalSensorPowerRedstoneLamp(scene, util, 1, true);
            scene.overlay().showText(90).text("By default, the signal is emitted downhill").placeNearTarget().pointAt(util.vector().centerOf(1, 2, 2));
         }

         if (i == 50) {
            gimbalSensorPowerRedstoneLamp(scene, util, 0, false);
            gimbalSensorPowerRedstoneLamp(scene, util, 2, true);
         }
      }

      gimbalSensorPowerRedstoneLamp(scene, util, 1, false);
      gimbalSensorPowerRedstoneLamp(scene, util, 3, true);
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(platformSelection, new class_243(-2.0, 0.0, 4.5), 30, SmoothMovementUtils.quadraticRiseOut())
      );
      scene.addInstruction(new GimbalSensorVisualRotationInstruction(gimbalSensor, false));

      for (int i = 0; i < 30; i++) {
         scene.idle(1);
         int finalI = i / 3 + 80;
         if (i == 25) {
            gimbalSensorPowerRedstoneLamp(scene, util, 2, false);
         }

         setGimbalAngle(
            scene,
            util,
            gimbalSensor,
            -0.3F * i / 30.0F + (float)Math.cos(Math.toRadians(2 * finalI) - (Math.PI / 2)) / 4.0F,
            (float)(-Math.sin(Math.toRadians(4 * finalI))) / 4.0F
         );
      }

      scene.idle(20);
      scene.addInstruction(new FadeOutOfSceneInstruction(0, class_2350.field_11033, platformSelection));
      platformSelection = world.showIndependentSectionImmediately(lamplessPlatform);
      ElementLink<WorldSectionElement> redstoneLampSelection = world.showIndependentSectionImmediately(redstoneLamps);
      gimbalSensorRepositionSelection(scene, platformSelection, new class_243(0.0, -0.5, 0.0), new class_243(-5.0, 0.0, 0.0));
      gimbalSensorRepositionSelection(scene, redstoneLampSelection, new class_243(0.0, -0.5, 0.0), new class_243(-5.0, 0.0, 0.0));
      world.hideIndependentSection(redstoneLampSelection, class_2350.field_11036);
      scene.idle(10);
      scene.addInstruction(new RotateSceneInstruction(35.0F, -55.0F, true));
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(platformSelection, new class_243(-11.0, 0.0, 0.0), 30, SmoothMovementUtils.quadraticRiseInOut())
      );
      scene.idle(10);
      world.replaceBlocks(redstoneLamps, (class_2680)AllBlocks.ANDESITE_SCAFFOLD.getDefaultState().method_11657(class_3736.field_16547, true), false);
      redstoneLampSelection = world.showIndependentSection(redstoneLamps, class_2350.field_11033);
      ElementLink<WorldSectionElement> nixieTubesZSelection = world.showIndependentSection(nixieTubesZ, class_2350.field_11033);
      gimbalSensorRepositionSelection(scene, redstoneLampSelection, new class_243(0.0, -0.5, 0.0), new class_243(-15.0, 0.0, 0.0));
      gimbalSensorRepositionSelection(scene, nixieTubesZSelection, new class_243(0.0, -0.5, 0.0), new class_243(-15.0, 0.0, 0.0));
      gimbalSensorModifyNixieTube(scene, util, 3, 4, false);
      scene.idle(15);
      scene.addInstruction(new FadeOutOfSceneInstruction(0, class_2350.field_11033, platformSelection));
      scene.addInstruction(new FadeOutOfSceneInstruction(0, class_2350.field_11033, redstoneLampSelection));
      platformSelection = world.showIndependentSectionImmediately(fullPlatform);
      gimbalSensorRepositionSelection(scene, platformSelection, new class_243(0.0, -0.5, 0.0), new class_243(-15.0, 0.0, 0.0));
      scene.idle(20);
      class_243 valueSlotLeft = new class_243(2.0, 2.97, 2.245);
      scene.overlay()
         .showText(80)
         .text("The value boxes can configure the angle of maximum signal...")
         .colored(PonderPalette.BLUE)
         .placeNearTarget()
         .pointAt(valueSlotLeft)
         .attachKeyFrame();
      scene.idle(32);
      scene.overlay().showControls(valueSlotLeft.method_1031(0.0, 0.1, 0.0), Pointing.DOWN, 20).rightClick();
      scene.addInstruction(
         new ColoredValueSlotInstruction(scene, valueSlotLeft, class_2350.field_11039, new class_243(15.0, 0.0, 0.0), PonderPalette.INPUT, 20)
      );
      scene.idle(8);
      gimbalSensorModifyNixieTube(scene, util, 3, 8, true);
      scene.idle(50);
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(platformSelection, new class_243(30.0, 0.0, 0.0), 70, SmoothMovementUtils.quadraticRiseInOut())
      );
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(nixieTubesZSelection, new class_243(30.0, 0.0, 0.0), 70, SmoothMovementUtils.quadraticRiseInOut())
      );

      for (int i = 0; i < 70; i++) {
         setGimbalAngle(scene, util, gimbalSensor, (float)Math.toRadians(i - 35) * 0.42857143F, 0.0F);
         gimbalSensorModifyNixieTube(scene, util, 1, class_3532.method_15375(Math.max(0, (i - 30) * 8 / 35)), false);
         gimbalSensorModifyNixieTube(scene, util, 3, class_3532.method_15375(Math.max(0, (35 - i) * 8 / 35)), false);
         scene.idle(1);
      }

      scene.idle(12);
      class_243 valueSlotRight = valueSlotLeft.method_1031(0.0, 0.0, 0.51);
      scene.overlay().showControls(valueSlotRight.method_1031(0.0, 0.1, 0.0), Pointing.DOWN, 20).rightClick();
      scene.addInstruction(
         new ColoredValueSlotInstruction(scene, valueSlotRight, class_2350.field_11039, new class_243(-15.0, 0.0, 0.0), PonderPalette.INPUT, 20)
      );
      scene.idle(8);
      gimbalSensorModifyNixieTube(scene, util, 1, 0, true);
      gimbalSensorModifyNixieTube(scene, util, 3, 8, true);
      scene.idle(20);
      scene.overlay()
         .showText(60)
         .text("...and invert the output direction")
         .colored(PonderPalette.BLUE)
         .placeNearTarget()
         .pointAt(valueSlotRight)
         .attachKeyFrame();
      scene.idle(60);
      scene.addInstruction(new RotateSceneInstruction(-35.0F, 45.0F, true));
      scene.idle(10);
      ElementLink<WorldSectionElement> nixieTubesXSelection = world.showIndependentSection(nixieTubesX, class_2350.field_11033);
      gimbalSensorRepositionSelection(scene, nixieTubesXSelection, new class_243(0.0, -0.5, 0.0), new class_243(15.0, 0.0, 0.0));
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(platformSelection, new class_243(-15.0, 0.0, 0.0), 20, SmoothMovementUtils.quadraticRiseInOut())
      );
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(nixieTubesXSelection, new class_243(-15.0, 0.0, 0.0), 20, SmoothMovementUtils.quadraticRiseInOut())
      );
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(nixieTubesZSelection, new class_243(-15.0, 0.0, 0.0), 20, SmoothMovementUtils.quadraticRiseInOut())
      );
      scene.addInstruction(new GimbalSensorVisualRotationInstruction(gimbalSensor, true));

      for (int i = 0; i < 18; i++) {
         gimbalSensorModifyNixieTube(scene, util, 3, 8 - i / 2, false);
         gimbalSensorModifyRedstoneDust(scene, wireLocations[3], 8 - i / 2);
         scene.idle(1);
      }

      scene.idle(10);
      scene.addInstruction(new GimbalSensorVisualRotationInstruction(gimbalSensor, false));
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(platformSelection, new class_243(-7.0, 0.0, 7.0), 40, SmoothMovementUtils.quadraticRiseOut())
      );
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(nixieTubesXSelection, new class_243(-7.0, 0.0, 7.0), 40, SmoothMovementUtils.quadraticRiseOut())
      );
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(nixieTubesZSelection, new class_243(-7.0, 0.0, 7.0), 40, SmoothMovementUtils.quadraticRiseOut())
      );

      for (int i = 0; i < 41; i++) {
         setGimbalAngle(scene, util, gimbalSensor, -((float)Math.toRadians(i)) / 5.0F, -((float)Math.toRadians(i)) / 5.0F);
         gimbalSensorModifyNixieTube(scene, util, 1, i * 15 / 40, false);
         gimbalSensorModifyNixieTube(scene, util, 0, i * 7 / 40, false);
         gimbalSensorModifyRedstoneDust(scene, wireLocations[1], i * 15 / 40);
         gimbalSensorModifyRedstoneDust(scene, wireLocations[0], i * 7 / 40);
         scene.idle(1);
      }

      scene.idle(20);
      scene.addKeyframe();
      scene.overlay().showControls(new class_243(3.0, 2.4, 2.5), Pointing.DOWN, 20).rightClick();
      scene.addInstruction(
         new ColoredValueSlotInstruction(scene, new class_243(2.3, 3.0, 1.8), class_2350.field_11043, new class_243(0.0, 0.0, -5.0), PonderPalette.RED, 20)
      );
      scene.idle(8);
      gimbalSensorModifyNixieTube(scene, util, 0, 0, false);
      gimbalSensorModifyNixieTube(scene, util, 2, 7, true);
      gimbalSensorModifyRedstoneDust(scene, wireLocations[0], 0);
      gimbalSensorModifyRedstoneDust(scene, wireLocations[2], 7);
      scene.idle(40);
      scene.overlay()
         .showText(60)
         .text("Each axis operates independently of one another")
         .colored(PonderPalette.WHITE)
         .placeNearTarget()
         .pointAt(new class_243(2.9, 2.35, 2.5));
      scene.idle(40);
   }

   private static void setNavTableItem(
      com.simibubi.create.foundation.ponder.CreateSceneBuilder.WorldInstructions world, SceneBuildingUtil util, class_2338 blockPos, class_1799 stack
   ) {
      world.modifyBlockEntity(blockPos, NavTableBlockEntity.class, be -> {
         be.setHeldItem(stack);
         be.isPowering = true;
      });
   }

   public static void navigationTable(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      com.simibubi.create.foundation.ponder.CreateSceneBuilder.WorldInstructions world = scene.world();
      scene.title("navigation_table", "Using the Navigation Table");
      scene.configureBasePlate(0, 0, 7);
      scene.showBasePlate();
      scene.addInstruction(new TranslateYSceneInstruction(-0.5F, 1));
      scene.addInstruction(new ScaleSceneInstruction(0.9F, 1));
      class_2338 navigationTable1 = new class_2338(3, 3, 3);
      class_2338 swivelBearing = new class_2338(3, 1, 3);
      class_2338[] wireLocations = new class_2338[]{util.grid().at(3, 3, 2), util.grid().at(4, 3, 3), util.grid().at(3, 3, 4), util.grid().at(2, 3, 3)};
      class_2338[] lampLocations = new class_2338[]{util.grid().at(3, 2, 1), util.grid().at(5, 2, 3), util.grid().at(3, 2, 5), util.grid().at(1, 2, 3)};
      class_2338[] var10000 = new class_2338[]{util.grid().at(1, 3, 3), util.grid().at(3, 3, 5), util.grid().at(5, 3, 3), util.grid().at(3, 3, 1)};
      class_2338 navigationTable2 = new class_2338(1, 1, 1);
      class_2338 banner = new class_2338(4, 1, 4);
      Selection allKinetics = util.select().position(7, 0, 2).add(util.select().fromTo(6, 1, 2, 3, 1, 3));
      Selection inverseKinetics = util.select().position(6, 1, 2).add(util.select().position(4, 1, 3));
      Selection lodestonePillar = util.select().fromTo(3, 0, 7, 3, 4, 7);
      Selection centralRedstone = util.select().fromTo(2, 3, 2, 4, 3, 4);
      Selection nixieTubes = util.select().position(3, 3, 5).add(util.select().position(5, 3, 3));
      Selection navTableLamps2 = util.select().position(3, 1, 1).add(util.select().position(1, 1, 3));
      Selection navTableRedstone2 = util.select().position(2, 1, 1).add(util.select().position(1, 1, 2));
      Selection navTable2Left = util.select().position(2, 1, 1).add(util.select().position(3, 1, 1));
      Selection navTable2Right = util.select().position(1, 1, 2).add(util.select().position(1, 1, 3));
      Selection gravestone = util.select().fromTo(2, 1, 6, 3, 2, 6);
      Selection gravestoneBaseplate = util.select().fromTo(1, 0, 5, 2, 0, 5);
      Selection lodestone = util.select().fromTo(5, 1, 1, 5, 2, 1);
      Selection fullPlatform = util.select().fromTo(1, 2, 1, 5, 2, 5).add(centralRedstone).substract(lodestone);
      class_9326 lodestoneComponent = class_9326.method_57841()
         .method_57854(class_9334.field_49614, new class_9291(Optional.of(new class_4208(class_1937.field_25179, new class_2338(0, 0, 0))), true))
         .method_57852();
      class_1799 map = class_1802.field_8204.method_7854();
      class_1799 recoveryCompass = class_1802.field_38747.method_7854();
      class_1799 lodestoneCompass = class_1802.field_8251.method_7854();
      lodestoneCompass.method_57366(lodestoneComponent);
      scene.idle(20);
      world.showSection(allKinetics, class_2350.field_11033);
      scene.idle(10);
      ElementLink<WorldSectionElement> platformLink = world.showIndependentSection(fullPlatform, class_2350.field_11033);
      scene.idle(10);
      world.showSection(lodestonePillar, class_2350.field_11033);
      scene.idle(30);
      scene.overlay()
         .showText(90)
         .text("The Navigation Table provides redstone feedback for Navigation Items")
         .placeNearTarget()
         .pointAt(util.vector().centerOf(3, 3, 3));
      scene.idle(110);
      scene.addKeyframe();
      scene.overlay()
         .showText(90)
         .text("When a Navigation Item is provided...")
         .placeNearTarget()
         .colored(PonderPalette.INPUT)
         .pointAt(util.vector().topOf(3, 3, 3));
      scene.idle(10);
      scene.overlay().showControls(util.vector().blockSurface(new class_2338(3, 3, 7), class_2350.field_11043), Pointing.RIGHT, 15).withItem(lodestoneCompass);
      class_238 bb_pillar = new class_238(new class_243(3.0, 3.0, 7.0), new class_243(4.0, 4.0, 7.0));
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.BLUE, bb_pillar, bb_pillar, 5);
      scene.idle(5);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.BLUE, bb_pillar, bb_pillar.method_1012(0.0, 0.0, 1.0), 60);
      scene.idle(30);
      scene.overlay().showControls(util.vector().blockSurface(navigationTable1, class_2350.field_11036), Pointing.DOWN, 30).withItem(lodestoneCompass);
      scene.idle(5);
      setNavTableItem(world, util, navigationTable1, lodestoneCompass);
      scene.addInstruction(new NavTableRotationInstruction(navigationTable1, 90, 5));
      world.toggleRedstonePower(util.select().position(lampLocations[2]).add(util.select().position(wireLocations[2])));
      scene.effects().indicateRedstone(wireLocations[2]);
      scene.effects().indicateRedstone(lampLocations[2]);
      scene.idle(60);
      scene.addInstruction(new NavTableRotationInstruction(navigationTable1, 360, 160));
      scene.idle(2);
      world.setKineticSpeed(allKinetics, 8.0F);
      world.setKineticSpeed(inverseKinetics, -8.0F);
      world.modifyBlockEntityNBT(
         util.select().position(swivelBearing), SwivelBearingBlockEntity.class, nbt -> nbt.method_10562("SwivelCog").method_10548("Speed", 8.0F)
      );
      world.rotateSection(platformLink, 0.0, 360.0, 0.0, 160);

      for (int i = 0; i < 80; i++) {
         if (i % 20 == 0) {
            int quarter = i / 20;
            int quarterOn = (quarter + 3) % 4;
            world.toggleRedstonePower(util.select().position(lampLocations[quarterOn]));
            scene.effects().indicateRedstone(lampLocations[quarterOn]);
            if (quarter > 0) {
               int quarterOff = (quarter + 1) % 4;
               world.toggleRedstonePower(util.select().position(lampLocations[quarterOff]));
            }
         }

         for (int j = 0; j < 4; j++) {
            int quarter = (j + 2) % 4;
            world.modifyBlock(
               wireLocations[j],
               s -> (class_2680)s.method_11657(class_2457.field_11432, class_3532.method_15384(Math.max(0.0, 15.0 - Math.abs(0.75 * i - 15 * quarter)))),
               false
            );
            if (i > 60) {
               world.modifyBlock(wireLocations[2], s -> (class_2680)s.method_11657(class_2457.field_11432, class_3532.method_15384((i - 60) * 0.75)), false);
            }
         }

         if (i == 25) {
            scene.overlay()
               .showText(100)
               .text("...it will emit a Redstone signal towards the destination")
               .placeNearTarget()
               .colored(PonderPalette.OUTPUT)
               .pointAt(util.vector().topOf(3, 2, 5));
         }

         scene.idle(2);
      }

      world.toggleRedstonePower(util.select().position(lampLocations[1]));
      world.setKineticSpeed(allKinetics, 0.0F);
      world.setKineticSpeed(inverseKinetics, 0.0F);
      world.modifyBlockEntityNBT(
         util.select().position(swivelBearing), SwivelBearingBlockEntity.class, nbt -> nbt.method_10562("SwivelCog").method_10548("Speed", 0.0F)
      );
      scene.idle(20);
      world.showSectionAndMerge(nixieTubes, class_2350.field_11033, platformLink);
      scene.idle(15);
      scene.addInstruction(new NavTableRotationInstruction(navigationTable1, -45, 20));
      scene.idle(2);
      world.rotateSection(platformLink, 0.0, -45.0, 0.0, 20);
      world.toggleRedstonePower(util.select().position(lampLocations[1]));
      scene.effects().indicateRedstone(lampLocations[1]);
      world.setKineticSpeed(allKinetics, -8.0F);
      world.setKineticSpeed(inverseKinetics, 8.0F);
      world.modifyBlockEntityNBT(
         util.select().position(swivelBearing), SwivelBearingBlockEntity.class, nbt -> nbt.method_10562("SwivelCog").method_10548("Speed", -8.0F)
      );

      for (int i = 0; i < 20; i++) {
         int chargingPower = class_3532.method_15357(Math.max(0.0, 0.375 * i));
         int dechargingPowwer = class_3532.method_15384(Math.max(0.0, 15.0 - 0.375 * i));
         world.modifyBlock(wireLocations[1], s -> (class_2680)s.method_11657(class_2457.field_11432, chargingPower), false);
         world.modifyBlockEntityNBT(util.select().position(5, 3, 3), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", chargingPower));
         world.modifyBlock(wireLocations[2], s -> (class_2680)s.method_11657(class_2457.field_11432, dechargingPowwer), false);
         world.modifyBlockEntityNBT(util.select().position(3, 3, 5), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", dechargingPowwer));
         scene.idle(1);
      }

      world.setKineticSpeed(allKinetics, 0.0F);
      world.setKineticSpeed(inverseKinetics, 0.0F);
      world.modifyBlockEntityNBT(
         util.select().position(swivelBearing), SwivelBearingBlockEntity.class, nbt -> nbt.method_10562("SwivelCog").method_10548("Speed", 0.0F)
      );
      scene.overlay()
         .showText(90)
         .text("The Redstone signal is weaker when not directly facing the destination")
         .placeNearTarget()
         .pointAt(util.vector().topOf(0, 4, 3))
         .attachKeyFrame();
      scene.idle(100);
      world.hideIndependentSection(platformLink, class_2350.field_11036);
      world.hideSection(allKinetics, class_2350.field_11036);
      world.hideSection(lodestonePillar, class_2350.field_11036);
      scene.addInstruction(new ScaleSceneInstruction(1.0F, 25));
      scene.addInstruction(new TranslateYSceneInstruction(0.5F, 25, SmoothMovementUtils.cubicSmoothing()));
      scene.idle(20);
      world.showSection(util.select().position(navigationTable2), class_2350.field_11033);
      scene.idle(2);
      world.showSection(navTableRedstone2, class_2350.field_11033);
      scene.idle(2);
      world.showSection(navTableLamps2, class_2350.field_11033);
      scene.idle(20);
      scene.overlay().showControls(util.vector().blockSurface(navigationTable2, class_2350.field_11036), Pointing.DOWN, 50).withItem(lodestoneCompass);
      scene.idle(5);
      world.modifyBlockEntityNBT(
         util.select().position(navigationTable2),
         NavTableBlockEntity.class,
         tag -> tag.method_10566("CurrentStack", lodestoneCompass.method_57375(world.getHolderLookupProvider())),
         true
      );
      world.showSection(lodestone, class_2350.field_11035);
      world.toggleRedstonePower(navTable2Left);
      scene.effects().indicateRedstone(new class_2338(2, 1, 1));
      scene.overlay()
         .showText(210)
         .text("Different Navigation Items provide unique targets")
         .placeNearTarget()
         .pointAt(util.vector().topOf(1, 1, 1))
         .colored(PonderPalette.GREEN)
         .attachKeyFrame();
      scene.idle(15);
      class_238 bb1 = new class_238(new class_243(5.0, 1.0, 1.0), new class_243(6.0, 1.0, 2.0));
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.BLUE, bb1, bb1, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.BLUE, bb1, bb1.method_1012(0.0, 2.0, 0.0), 35);
      scene.idle(35);
      world.hideSection(lodestone, class_2350.field_11035);
      scene.idle(20);
      scene.world().hideSection(gravestoneBaseplate, class_2350.field_11033);
      scene.idle(5);
      ElementLink<WorldSectionElement> gravestoneSection = world.showIndependentSection(gravestone, class_2350.field_11033);
      scene.world().moveSection(gravestoneSection, new class_243(-1.0, -1.0, -1.0), 0);
      scene.overlay().showControls(util.vector().blockSurface(navigationTable2, class_2350.field_11036), Pointing.DOWN, 50).withItem(recoveryCompass);
      scene.idle(5);
      setNavTableItem(world, util, navigationTable2, recoveryCompass);
      scene.addInstruction(new NavTableRotationInstruction(navigationTable2, 90, 5));
      world.toggleRedstonePower(navTable2Left);
      world.toggleRedstonePower(navTable2Right);
      scene.effects().indicateRedstone(new class_2338(2, 1, 1));
      scene.idle(5);
      class_238 bb2 = new class_238(new class_243(1.0, 1.0, 5.0), new class_243(3.0, 1.0, 6.0));
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.BLUE, bb2, bb2, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.BLUE, bb2, bb2.method_1012(0.0, 1.0, 0.0), 35);
      scene.idle(45);
      world.hideIndependentSection(gravestoneSection, class_2350.field_11033);
      scene.idle(20);
      world.showSection(gravestoneBaseplate, class_2350.field_11036);
      scene.overlay().showControls(util.vector().blockSurface(navigationTable2, class_2350.field_11036), Pointing.DOWN, 50).withItem(map);
      world.showSection(util.select().position(banner), class_2350.field_11034);
      scene.idle(5);
      setNavTableItem(world, util, navigationTable2, map);
      world.toggleRedstonePower(navTable2Left);
      scene.addInstruction(new NavTableRotationInstruction(navigationTable2, -45, 5));
      scene.effects().indicateRedstone(new class_2338(2, 1, 1));
      scene.idle(10);
      class_238 bb3 = new class_238(new class_243(4.0, 1.0, 4.0), new class_243(5.0, 1.0, 5.0));
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.BLUE, bb3, bb3, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.BLUE, bb3, bb3.method_1012(0.0, 1.75, 0.0), 35);
   }

   private static void modifyKineticSpeed(SceneBuilder scene, Selection selection, UnaryOperator<Float> speedFunc) {
      scene.world().modifyBlockEntityNBT(selection, KineticBlockEntity.class, nbt -> {
         if (nbt.method_10545("SwivelCog")) {
            class_2487 innerTag = nbt.method_10562("SwivelCog");
            innerTag.method_10548("Speed", -speedFunc.apply(innerTag.method_10583("Speed")));
         } else {
            nbt.method_10548("Speed", speedFunc.apply(nbt.method_10583("Speed")));
         }
      });
   }

   private static void setVelocitySensor(SceneBuilder scene, Selection selection, float velocity, int config) {
      scene.world().modifyBlockEntityNBT(selection, VelocitySensorBlockEntity.class, tag -> {
         tag.method_10548("AdjustedVelocity", velocity);
         tag.method_10569("ScrollValue", config);
         tag.method_10569("SignedRedstoneStrength", (int)Math.clamp(15.0F * velocity / config, 0.0F, 15.0F));
      });
   }

   private static void setVeloNixie(SceneBuilder scene, Selection selection, int power) {
      scene.world().modifyBlockEntityNBT(selection, NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", power));
   }

   public static void velocitySensor(SceneBuilder scene, SceneBuildingUtil util) {
      scene.title("velocity_sensor", "Using the Velocity Sensor");
      scene.configureBasePlate(0, 2, 5);
      class_2338 sensorPos = new class_2338(2, 2, 4);
      Selection sensorSelect = util.select().position(sensorPos);
      Selection startingPlatformIceSelection = util.select().fromTo(1, 0, 3, 3, 0, 6);
      Selection startingPlatformSelection = util.select().fromTo(0, 0, 1, 4, 0, 6).substract(startingPlatformIceSelection);
      ElementLink<WorldSectionElement> startingPlatform = scene.world().showIndependentSection(startingPlatformSelection, class_2350.field_11036);
      scene.world().showSection(startingPlatformIceSelection, class_2350.field_11036);
      scene.idle(5);
      scene.world().showSection(util.select().fromTo(1, 1, 3, 3, 1, 5), class_2350.field_11033);
      scene.idle(5);
      scene.world().showSection(sensorSelect, class_2350.field_11033);
      scene.idle(5);
      scene.overlay()
         .showText(70)
         .text("The Velocity Sensor outputs a redstone signal based on its speed")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(sensorPos, class_2350.field_11039));
      scene.idle(80);
      scene.world().hideSection(startingPlatformIceSelection, class_2350.field_11033);
      scene.idle(20);

      for (int i = 0; i < 3; i++) {
         for (int j = 0; j < 4; j++) {
            scene.world().setBlock(new class_2338(i + 1, 0, j + 3), ((i + j) % 2 == 0 ? class_2246.field_10384 : class_2246.field_10225).method_9564(), false);
         }
      }

      Selection loopingPlatformSelection = util.select().fromTo(0, 0, 7, 4, 0, 42);
      ElementLink<WorldSectionElement> loopingPlatform1 = scene.world().showIndependentSection(loopingPlatformSelection, class_2350.field_11036);
      ElementLink<WorldSectionElement> loopingPlatform2 = scene.world().showIndependentSection(loopingPlatformSelection, class_2350.field_11036);
      scene.world().showSectionAndMerge(startingPlatformIceSelection, class_2350.field_11036, startingPlatform);
      scene.world().moveSection(loopingPlatform2, new class_243(0.0, 0.0, 36.0), 0);
      scene.idle(10);
      Selection hammerSelection = util.select().fromTo(0, 2, 1, 8, 4, 2);
      ElementLink<WorldSectionElement> hammer = scene.world().showIndependentSection(hammerSelection, class_2350.field_11035);
      scene.world().configureCenterOfRotation(hammer, new class_243(7.5, 2.0, 1.5));
      scene.world().rotateSection(hammer, 0.0, -30.0, 0.0, 0);
      scene.world().moveSection(hammer, new class_243(0.0, -1.0, 0.0), 0);
      Selection kineticSelection = util.select().fromTo(5, 0, 1, 7, 1, 2);
      ElementLink<WorldSectionElement> kinetics = scene.world().showIndependentSection(kineticSelection, class_2350.field_11035);
      scene.idle(20);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(hammer, new class_243(0.0, 30.0, 0.0), 8, SmoothMovementUtils.quadraticRise()));
      modifyKineticSpeed(scene, kineticSelection, f -> 16.0F);
      scene.idle(8);
      modifyKineticSpeed(scene, kineticSelection, f -> 0.0F);
      scene.addInstruction(new CustomToggleBaseShadowInstruction());
      setVelocitySensor(scene, sensorSelect, 4.0F, 8);
      scene.world().modifyBlock(sensorPos, state -> (class_2680)state.method_11657(VelocitySensorBlock.POWERED, 1), false);
      int dist = 60;
      int dur = 300;
      scene.world().moveSection(startingPlatform, new class_243(0.0, 0.0, -60.0), 300);
      scene.world().moveSection(loopingPlatform1, new class_243(0.0, 0.0, -60.0), 300);
      scene.world().moveSection(loopingPlatform2, new class_243(0.0, 0.0, -60.0), 300);
      scene.world().moveSection(hammer, new class_243(0.0, 0.0, -60.0), 300);
      scene.world().moveSection(kinetics, new class_243(0.0, 0.0, -60.0), 300);
      scene.idle(20);
      scene.world().hideIndependentSection(hammer, class_2350.field_11043);
      scene.world().hideIndependentSection(kinetics, class_2350.field_11043);
      scene.rotateCameraY(-25.0F);
      class_2338 tubeTowardsPos = new class_2338(2, 2, 5);
      Selection tubeTowardsSelect = util.select().position(tubeTowardsPos);
      SceneScheduler scheduler = new SceneScheduler(scene);
      SceneScheduler.Sequence seq = scheduler.get(0);
      seq.idle(280);
      seq.world().hideIndependentSection(startingPlatform, class_2350.field_11033);
      seq.world().moveSection(loopingPlatform1, new class_243(0.0, 0.0, 72.0), 0);
      seq.world().moveSection(loopingPlatform1, new class_243(0.0, 0.0, -36.0), 180);
      seq.world().moveSection(loopingPlatform2, new class_243(0.0, 0.0, -36.0), 180);
      seq.idle(180);
      seq.world().moveSection(loopingPlatform2, new class_243(0.0, 0.0, 72.0), 0);
      seq.world().moveSection(loopingPlatform1, new class_243(0.0, 0.0, -36.0), 180);
      seq.world().moveSection(loopingPlatform2, new class_243(0.0, 0.0, -36.0), 180);
      seq.idle(180);
      seq.world().moveSection(loopingPlatform1, new class_243(0.0, 0.0, 72.0), 0);
      seq.world().moveSection(loopingPlatform1, new class_243(0.0, 0.0, -28.0), 140);
      seq.world().moveSection(loopingPlatform2, new class_243(0.0, 0.0, -28.0), 140);
      seq = scheduler.get(1);
      seq.idle(20);
      seq.overlay()
         .showText(70)
         .text("By default, power is output away from the direction of motion")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(sensorPos, class_2350.field_11035));
      seq.addLazyKeyframe();
      seq.idle(80);
      class_2338 tubeAwayPos = new class_2338(2, 2, 3);
      Selection tubeAwaySelect = util.select().position(tubeAwayPos);
      seq.world().showSection(tubeAwaySelect, class_2350.field_11033);
      seq.world().showSection(tubeTowardsSelect, class_2350.field_11033);
      seq.idle(10);
      seq.effects().indicateRedstone(tubeAwayPos);
      setVeloNixie(seq, tubeAwaySelect, 7);
      seq.idle(10);
      class_238 bb = new class_238(sensorPos).method_1009(0.0, 0.0, 2.0);
      seq.addInstruction(new AirflowAABBInstruction(PonderPalette.WHITE, bb, 40, class_2350.field_11043, 4.0F, 2.0F));
      seq.idle(40);
      class_243 valueBoxBack = util.vector().centerOf(sensorPos).method_1031(0.0, 0.0, -0.25);
      seq.overlay().showText(60).text("The value box can configure the speed of maximum signal").placeNearTarget().pointAt(valueBoxBack);
      seq.addLazyKeyframe();
      seq.idle(70);
      seq.overlay().showControls(valueBoxBack.method_1031(0.0, 0.25, 0.0), Pointing.DOWN, 70).rightClick();
      seq.overlay().showScrollInput(valueBoxBack, class_2350.field_11043, 70);
      setVelocitySensor(seq, sensorSelect, 4.0F, 64);
      seq.effects().indicateRedstone(tubeAwayPos);
      setVeloNixie(seq, tubeAwaySelect, 3);
      seq.idle(50);
      setVelocitySensor(seq, sensorSelect, 4.0F, 4);
      seq.effects().indicateRedstone(tubeAwayPos);
      setVeloNixie(seq, tubeAwaySelect, 15);
      seq.idle(50);
      seq.rotateCameraY(-60.0F);
      seq.idle(20);
      seq.overlay()
         .showText(70)
         .text("It can also change the output side to be towards the direction of motion")
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(sensorPos, class_2350.field_11035));
      seq.addLazyKeyframe();
      seq.idle(80);
      seq.world().modifyBlock(sensorPos, state -> (class_2680)state.method_11657(VelocitySensorBlock.POWERED, 2), false);
      seq.world().modifyBlockEntityNBT(sensorSelect, VelocitySensorBlockEntity.class, tag -> tag.method_10569("ScrollValueTowards", 1));
      seq.effects().indicateRedstone(tubeTowardsPos);
      setVeloNixie(seq, tubeAwaySelect, 0);
      setVeloNixie(seq, tubeTowardsSelect, 15);
      seq.addInstruction(new AirflowAABBInstruction(PonderPalette.WHITE, bb, 40, class_2350.field_11043, 4.0F, 2.0F));
      seq.idle(60);
      ElementLink<WorldSectionElement> puck = seq.world().makeSectionIndependent(util.select().fromTo(1, 2, 3, 3, 2, 5));
      seq.world().moveSection(puck, new class_243(0.0, 1.0, 0.0), 10);
      seq.idle(15);
      seq.world().rotateSection(puck, 0.0, 90.0, 0.0, 30);

      for (int i = 14; i >= 0; i--) {
         setVelocitySensor(seq, sensorSelect, i, 15);
         setVeloNixie(seq, tubeTowardsSelect, i);
         seq.idle(2);
      }

      seq.idle(5);
      seq.world().moveSection(puck, new class_243(0.0, -1.0, 0.0), 10);
      seq.idle(30);
      seq.overlay()
         .showText(70)
         .text("Velocity is only measured through the facing axis")
         .colored(PonderPalette.RED)
         .placeNearTarget()
         .pointAt(util.vector().blockSurface(sensorPos, class_2350.field_11039));
      seq.addLazyKeyframe();
      seq.idle(80);
      class_238 bb2 = new class_238(sensorPos);
      seq.addInstruction(new AirflowAABBInstruction(PonderPalette.RED, bb2, 20, class_2350.field_11034, 1.0F, 2.0F));
      seq.idle(30);
      seq.addInstruction(new AirflowAABBInstruction(PonderPalette.RED, bb2, 20, class_2350.field_11039, 1.0F, 2.0F));
      seq.idle(30);
      seq.world().moveSection(puck, new class_243(0.0, 1.0, 0.0), 10);
      seq.idle(15);
      seq.world().rotateSection(puck, 0.0, -90.0, 0.0, 30);

      for (int i = 0; i <= 15; i++) {
         setVelocitySensor(seq, sensorSelect, i, 15);
         setVeloNixie(seq, tubeTowardsSelect, i);
         seq.idle(2);
      }

      seq.idle(5);
      seq.world().moveSection(puck, new class_243(0.0, -1.0, 0.0), 10);
      scheduler.run(false);
      scene.idle(18);
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(loopingPlatform1, new class_243(0.0, 0.0, -20.0), 200, SmoothMovementUtils.quadraticRiseOut())
      );
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(loopingPlatform2, new class_243(0.0, 0.0, -20.0), 200, SmoothMovementUtils.quadraticRiseOut())
      );

      for (int i = 0; i < 3; i++) {
         scene.world().setBlock(new class_2338(1 + i, 0, 42), (i == 1 ? class_2246.field_10107 : class_2246.field_10491).method_9564(), false);
      }

      ParrotElement dangerParrot = ParrotElementImpl.create(new class_243(2.5, 1.0, 26.5), DancePose::new);
      ElementLink<ParrotElement> dangerParrotLink = new ElementLinkImpl(ParrotElement.class);
      scene.addInstruction(new CreateParrotInstruction(0, class_2350.field_11033, dangerParrot));
      scene.addInstruction(s -> s.linkElement(dangerParrot, dangerParrotLink));
      scene.addInstruction(CustomAnimateParrotInstruction.move(dangerParrotLink, new class_243(0.0, 0.0, -20.0), 200, SmoothMovementUtils.quadraticRiseOut()));

      for (int i = 14; i >= 0; i--) {
         setVelocitySensor(scene, sensorSelect, i, 15);
         setVeloNixie(scene, tubeTowardsSelect, i);
         int prevTicks = (14 - i) * 200 / 15;
         int ticks = (15 - i) * 200 / 15;
         scene.idle(ticks - prevTicks);
      }
   }
}
