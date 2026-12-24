package dev.eriksonn.aeronautics.content.ponder.scenes;

import com.simibubi.create.AllItems;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.EffectInstructions;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.SpecialInstructions;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.WorldInstructions;
import dev.eriksonn.aeronautics.content.blocks.propeller.small.BasePropellerBlock;
import dev.eriksonn.aeronautics.content.ponder.instructions.ChangePropellerRotateInstruction;
import dev.eriksonn.aeronautics.content.ponder.instructions.CustomGyroBearingTiltInstruction;
import dev.eriksonn.aeronautics.content.ponder.instructions.PropellerParticleSpawningInstruction;
import dev.eriksonn.aeronautics.content.ponder.instructions.PropellerRotateInstruction;
import dev.eriksonn.aeronautics.content.ponder.instructions.RedstoneSignalInstruction;
import dev.eriksonn.aeronautics.content.ponder.instructions.SetPropellerSailsInstruction;
import dev.eriksonn.aeronautics.content.ponder.instructions.TickingStoppingInstruction;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.ponder.SceneScheduler;
import dev.simulated_team.simulated.ponder.SmoothMovementUtils;
import dev.simulated_team.simulated.ponder.instructions.AirflowAABBInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomAnimateWorldSectionInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomParrotFlappingInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomParrotSectionLockInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomToggleBaseShadowInstruction;
import dev.simulated_team.simulated.ponder.instructions.PullTheAssemblerKronkInstruction;
import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.ParrotElement;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.element.ParrotPose.FacePointOfInterestPose;
import net.createmod.ponder.api.element.ParrotPose.FlappyPose;
import net.createmod.ponder.api.scene.OverlayInstructions;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.createmod.ponder.api.scene.SelectionUtil;
import net.createmod.ponder.api.scene.VectorUtil;
import net.createmod.ponder.foundation.instruction.AnimateParrotInstruction;
import net.createmod.ponder.foundation.instruction.DisplayWorldSectionInstruction;
import net.createmod.ponder.foundation.instruction.RotateSceneInstruction;
import net.createmod.ponder.foundation.instruction.TickingInstruction;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import org.joml.Matrix3d;
import org.joml.Vector3d;

public class PropellerScenes {
   public static void propellerBearingSize(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SpecialInstructions special = scene.special();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      VectorUtil vector = util.vector();
      scene.title("propeller_bearing_size", "Constructing Propellers using Propeller Bearings");
      scene.configureBasePlate(1, 1, 5);
      scene.setSceneOffsetY(-3.0F);
      scene.scaleSceneView(0.8F);
      world.showSection(select.layer(0), class_2350.field_11036);
      scene.idle(10);
      class_2338 propellerPos = new class_2338(3, 2, 3);
      Selection shafts1 = select.fromTo(6, 1, 3, 3, 1, 3);
      world.showSection(shafts1, class_2350.field_11033);
      scene.idle(10);
      world.showSection(select.position(propellerPos), class_2350.field_11033);
      scene.idle(5);
      ElementLink<WorldSectionElement> propellerCenterSection = world.showIndependentSection(
         select.position(propellerPos.method_10084()), class_2350.field_11033
      );
      scene.idle(5);
      List<ElementLink<WorldSectionElement>> sails = new ArrayList<>();

      for (int i = 0; i < 4; i++) {
         class_2350 dir = class_2350.method_10150(i * 90);
         class_2382 pos = dir.method_10163().method_34592(0, 2, 0);
         ElementLink<WorldSectionElement> currentSail = world.showIndependentSection(select.position(propellerPos.method_10081(pos)), dir.method_10153());
         sails.add(currentSail);
         world.moveSection(currentSail, new class_243(0.0, -1.0, 0.0), 0);
         world.configureCenterOfRotation(currentSail, class_243.method_24953(propellerPos));
         scene.idle(2);
      }

      scene.idle(5);
      overlay.showOutlineWithText(select.position(propellerPos.method_10084()), 60)
         .colored(PonderPalette.GREEN)
         .pointAt(vector.blockSurface(propellerPos.method_10084(), class_2350.field_11036))
         .placeNearTarget()
         .attachKeyFrame()
         .text("Propeller Bearings attach to the block in front of them");
      scene.idle(65);
      PropellerRotateInstruction propellerRotation = new PropellerRotateInstruction(propellerPos, propellerCenterSection, class_2350.field_11036, -32.0F, 4.0F);
      scene.addInstruction(propellerRotation);

      for (ElementLink<WorldSectionElement> sail : sails) {
         scene.addInstruction(new ChangePropellerRotateInstruction.AddSection(propellerRotation, sail));
      }

      scene.addInstruction(new ChangePropellerRotateInstruction.SetParticles(propellerRotation, null, 1.5F, -5.0F, 1.5F, false));
      scene.idle(10);
      ElementLink<ParrotElement> flappyBirb = special.createBirb(vector.topOf(propellerPos.method_10084()), FlappyPose::new);
      scene.idle(2);
      TickingInstruction[] parrotInstructions = new TickingInstruction[]{
         AnimateParrotInstruction.rotate(flappyBirb, new class_243(0.0, -4300.0, 0.0), 1000), new CustomParrotFlappingInstruction(flappyBirb, 1.0F, 1000)
      };

      for (int i = 0; i < 2; i++) {
         scene.addInstruction(parrotInstructions[i]);
      }

      special.moveParrot(flappyBirb, vector.of(0.0, 1.0, 0.0), 30);
      class_243 propellerCenter = new class_243(3.5, 3.5, 3.5);
      scene.idle(50);
      int i = 0;

      for (ElementLink<WorldSectionElement> sail : sails) {
         class_2350 dir = class_2350.method_10150(i * 90);
         world.hideIndependentSection(sail, dir);
         i++;
      }

      scene.idle(15);
      sails.clear();

      for (int var30 = 0; var30 < 4; var30++) {
         class_2350 dir = class_2350.method_10150(var30 * 90);
         class_2338 base = propellerPos.method_10069(0, 1, 0);
         class_2382 pos1 = dir.method_10163();
         class_2382 pos2 = dir.method_10163().method_10259(new class_2382(0, -1, 0));
         ElementLink<WorldSectionElement> currentSupport = world.showIndependentSection(
            select.fromTo(base.method_10081(pos1), base.method_10081(pos1.method_35862(2))), dir.method_10153()
         );
         ElementLink<WorldSectionElement> currentSail = world.showIndependentSection(
            select.fromTo(base.method_10081(pos1.method_35853(pos2)), base.method_10081(pos1.method_35862(3).method_35853(pos2))), dir.method_10153()
         );
         sails.add(currentSail);
         world.configureCenterOfRotation(currentSail, class_243.method_24953(propellerPos));
         world.configureCenterOfRotation(currentSupport, class_243.method_24953(propellerPos));
         scene.addInstruction(new ChangePropellerRotateInstruction.AddSection(propellerRotation, currentSail));
         scene.addInstruction(new ChangePropellerRotateInstruction.AddSection(propellerRotation, currentSupport));
      }

      scene.idle(3);
      scene.addInstruction(new ChangePropellerRotateInstruction.SetParticles(propellerRotation, null, 5.0F, -5.0F, 3.5F, false));
      special.moveParrot(flappyBirb, vector.of(0.0, 2.0, 0.0), 30);
      scene.idle(5);
      class_238 bb = new class_238(propellerCenter, propellerCenter).method_1009(3.5, 0.0, 3.5);
      overlay.chaseBoundingBoxOutline(PonderPalette.WHITE, bb, bb, 3);
      scene.idle(3);
      overlay.chaseBoundingBoxOutline(PonderPalette.WHITE, bb, bb.method_1012(0.0, 6.0, 0.0), 70);
      scene.addInstruction(new AirflowAABBInstruction(PonderPalette.WHITE, bb.method_1012(0.0, 6.0, 0.0), 70, class_2350.field_11036, 5.0F, 3.0F));
      overlay.showText(65)
         .pointAt(new class_243(0.0, 4.0, 2.5))
         .attachKeyFrame()
         .placeNearTarget()
         .text("Propellers with more sails are more efficient at producing Thrust");
      scene.idle(75);
      i = 0;

      for (ElementLink<WorldSectionElement> sail : sails) {
         class_2350 dir = class_2350.method_10150(i * 90 + 180);
         world.hideIndependentSection(sail, dir);
         i++;
      }

      scene.idle(18);
      sails.clear();

      for (int var32 = 0; var32 < 4; var32++) {
         class_2350 dir = class_2350.method_10150(var32 * 90);
         class_2338 base = propellerPos.method_10069(0, 2, 0);
         class_2382 pos1 = dir.method_10163();
         class_2382 pos2 = dir.method_10163().method_10259(new class_2382(0, -1, 0));
         ElementLink<WorldSectionElement> currentSail = world.showIndependentSection(
            select.fromTo(base.method_10081(pos1.method_35853(pos2)), base.method_10081(pos1.method_35862(3).method_35853(pos2))), dir.method_10170()
         );
         sails.add(currentSail);
         world.moveSection(currentSail, new class_243(0.0, -1.0, 0.0), 0);
         world.configureCenterOfRotation(currentSail, class_243.method_24953(propellerPos));
         scene.addInstruction(new ChangePropellerRotateInstruction.AddSection(propellerRotation, currentSail));
      }

      scene.idle(10);
      overlay.showText(80)
         .pointAt(new class_243(0.0, 4.0, 2.5))
         .attachKeyFrame()
         .placeNearTarget()
         .colored(PonderPalette.BLUE)
         .text("Any structure can count as a valid Propeller, as long as it has at least 2 valid sail-like blocks");
      scene.idle(100);
      scene.addInstruction(new ChangePropellerRotateInstruction.StopRotation(propellerRotation, 30.0F));
      scene.idle(10);

      for (int var33 = 0; var33 < 2; var33++) {
         scene.addInstruction(new TickingStoppingInstruction(parrotInstructions[var33]));
      }

      special.moveParrot(flappyBirb, vector.of(0.0, -3.0, 0.0), 30);
   }

   public static void propellerBearingThrust(SceneBuilder builder, SceneBuildingUtil util, boolean smolPropeller) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SpecialInstructions special = scene.special();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      scene.title("propeller_bearing_thrust", "Moving Simulated Contraptions using Propellers");
      scene.configureBasePlate(0, 0, 12);
      world.multiplyKineticSpeed(select.everywhere(), 1.0F);
      scene.setSceneOffsetY(-2.0F);
      scene.scaleSceneView(0.6F);
      ElementLink<WorldSectionElement> ground = world.showIndependentSection(select.fromTo(0, 0, 0, 11, 0, 11), class_2350.field_11036);
      scene.idle(10);
      ElementLink<WorldSectionElement> airship = world.showIndependentSection(select.fromTo(3, 3, 7, 10, 3, 11), class_2350.field_11033);
      scene.idle(2);
      ElementLink<WorldSectionElement> airshipSmall = world.showIndependentSection(select.fromTo(4, 4, 2, 6, 4, 2), class_2350.field_11033);
      SceneScheduler sceneScheduler = new SceneScheduler(scene);
      SceneScheduler.Sequence seq1 = sceneScheduler.get(0);
      SceneScheduler.Sequence seq2 = sceneScheduler.get(1);
      Supplier<WorldSectionElement> airshipSupplier = () -> (WorldSectionElement)scene.getScene().resolve(airship);
      Supplier<WorldSectionElement> smallAirshipSupplier = () -> (WorldSectionElement)scene.getScene().resolve(airshipSmall);

      for (int x = 8; x >= 3; x--) {
         seq1.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11033, select.position(x, 4, 9), airshipSupplier));
         seq1.idle(2);
      }

      seq1.idle(3);
      seq1.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11033, select.fromTo(4, 4, 7, 9, 4, 8), airshipSupplier));
      seq1.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11033, select.fromTo(4, 4, 10, 9, 4, 11), airshipSupplier));
      seq1.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11033, select.position(9, 4, 9), airshipSupplier));
      seq1.idle(4);
      seq1.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11033, select.fromTo(4, 5, 7, 8, 7, 7), airshipSupplier));
      seq1.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11033, select.fromTo(4, 5, 11, 8, 7, 11), airshipSupplier));
      scene.idle(4);
      seq1.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11033, select.fromTo(4, 7, 8, 7, 7, 10), airshipSupplier));
      seq1.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11033, select.fromTo(3, 8, 7, 9, 11, 11), airshipSupplier));
      seq2.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11039, select.fromTo(7, 4, 1, 9, 4, 3), smallAirshipSupplier));
      seq2.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11039, select.fromTo(6, 4, 1, 5, 4, 1), smallAirshipSupplier));
      seq2.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11039, select.fromTo(6, 4, 3, 5, 4, 3), smallAirshipSupplier));
      seq2.idle(4);
      seq2.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11034, select.fromTo(2, 4, 1, 3, 4, 3), smallAirshipSupplier));
      seq2.idle(4);
      seq2.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11035, select.fromTo(3, 4, 0, 7, 4, 0), smallAirshipSupplier));
      seq2.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11043, select.fromTo(3, 4, 4, 7, 4, 4), smallAirshipSupplier));
      seq2.idle(4);
      seq2.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11033, select.fromTo(3, 5, 1, 7, 5, 3), smallAirshipSupplier));
      seq2.addInstruction(new DisplayWorldSectionInstruction(15, class_2350.field_11036, select.fromTo(3, 3, 1, 7, 3, 3), smallAirshipSupplier));
      sceneScheduler.run();
      scene.idle(2);
      ElementLink<WorldSectionElement> propeller = world.showIndependentSection(select.fromTo(2, 2, 7, 2, 6, 11), class_2350.field_11034);
      world.showSectionAndMerge(select.position(2, 4, 0).add(select.position(2, 4, 4)), class_2350.field_11034, airshipSmall);
      ElementLink<WorldSectionElement>[] shipPieces = smolPropeller ? new ElementLink[]{airshipSmall} : new ElementLink[]{airship, propeller};
      scene.idle(5);
      ElementLink<ParrotElement> flappyBird = special.createBirb(new class_243(7.5, 4.5, 9.5), FacePointOfInterestPose::new);
      special.movePointOfInterest(new class_243(1000.0, 0.0, 6.0));
      scene.addInstruction(new CustomParrotSectionLockInstruction(shipPieces[0], flappyBird, new class_243(9.5, 4.7, 12.5), 800));
      class_2338 propellerPos = new class_2338(3, 4, 9);
      scene.addInstruction(new SetPropellerSailsInstruction(propellerPos, 8.0F));
      PropellerRotateInstruction propellerRotation = new PropellerRotateInstruction(propellerPos, propeller, class_2350.field_11039, -32.0F, 8.0F);
      scene.addInstruction(propellerRotation);
      scene.addInstruction(new ChangePropellerRotateInstruction.SetParticles(propellerRotation, airship, 2.0F, -6.0F, 2.0F, false));
      scene.idle(10);
      class_238[] bbs = new class_238[]{
         new class_238(new class_243(2.5, 4.5, 0.5), new class_243(2.5, 4.5, 0.5)).method_1009(0.0, 1.0, 1.0),
         new class_238(new class_243(2.5, 4.5, 4.5), new class_243(2.5, 4.5, 4.5)).method_1009(0.0, 1.0, 1.0),
         new class_238(new class_243(2.5, 4.5, 9.5), new class_243(2.5, 4.5, 9.5)).method_1009(0.0, 2.5, 2.5)
      };
      class_238[] bbs2 = new class_238[]{
         new class_238(new class_243(2.5, 4.5, 4.0), new class_243(2.5, 4.5, 4.0)).method_1009(0.0, 1.0, 1.0),
         new class_238(new class_243(2.5, 4.5, 8.0), new class_243(2.5, 4.5, 8.0)).method_1009(0.0, 1.0, 1.0),
         new class_238(new class_243(2.5, 4.5, 6.0), new class_243(2.5, 4.5, 6.0)).method_1009(0.0, 2.5, 2.5)
      };
      class_243[] bbInfo = new class_243[]{new class_243(2.0, 4.0, 1.5), new class_243(2.0, 4.0, 1.5), new class_243(6.0, 5.0, 2.0)};

      for (int i = 0; i < bbs.length; i++) {
         class_238 bb = bbs[i];
         scene.addInstruction(
            new AirflowAABBInstruction(
               PonderPalette.WHITE,
               bb.method_1012(-bbInfo[i].field_1352, 0.0, 0.0),
               90,
               class_2350.field_11039,
               (float)bbInfo[i].field_1351,
               (float)bbInfo[i].field_1350
            )
         );
      }

      TickingInstruction propParticles1 = new PropellerParticleSpawningInstruction(
         airshipSmall, new class_2338(2, 4, 0), class_2350.field_11039, 1000, 1.0F, 5.0F, 1.0F, false
      );
      scene.addInstruction(propParticles1);
      TickingInstruction propParticles2 = new PropellerParticleSpawningInstruction(
         airshipSmall, new class_2338(2, 4, 4), class_2350.field_11039, 1000, 1.0F, 5.0F, 1.0F, false
      );
      scene.addInstruction(propParticles2);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(propellerPos.method_10089(5), true, false));
      scene.addInstruction(new RedstoneSignalInstruction(util.select().fromTo(propellerPos.method_10089(2), propellerPos.method_10089(3)), 8));
      scene.idle(15);
      overlay.showText(60).pointAt(new class_243(1.5, 4.0, 8.0)).attachKeyFrame().placeNearTarget().text("Several types of propellers can produce Thrust");
      scene.idle(70);
      if (smolPropeller) {
         world.hideIndependentSection(airship, class_2350.field_11036);
         world.hideIndependentSection(propeller, class_2350.field_11036);
         special.hideElement(flappyBird, class_2350.field_11036);
         scene.addInstruction(new ChangePropellerRotateInstruction.StopRotation(propellerRotation, 20.0F));
      } else {
         world.hideIndependentSection(airshipSmall, class_2350.field_11036);
         scene.addInstruction(new TickingStoppingInstruction(propParticles1));
         scene.addInstruction(new TickingStoppingInstruction(propParticles2));
      }

      scene.idle(10);

      for (ElementLink<WorldSectionElement> shipPiece : shipPieces) {
         scene.addInstruction(
            CustomAnimateWorldSectionInstruction.move(shipPiece, new class_243(0.0, 0.0, smolPropeller ? 3.5 : -3.5), 20, SmoothMovementUtils.cubicSmoothing())
         );
      }

      class_243 pointingPos = smolPropeller ? new class_243(2.5, 5.0, 8.0) : new class_243(3.5, 5.0, 6.0);
      scene.idle(25);
      overlay.showText(60).pointAt(pointingPos).attachKeyFrame().placeNearTarget().text("Thrust can move simulated contraptions");
      scene.idle(15);

      for (ElementLink<WorldSectionElement> shipPiece : shipPieces) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(shipPiece, new class_243(4.0, 0.0, 0.0), 70, SmoothMovementUtils.cubicSmoothing()));
      }

      scene.idle(60);
      scene.world().multiplyKineticSpeed(select.everywhere(), -1.0F);
      if (!smolPropeller) {
         scene.addInstruction(new ChangePropellerRotateInstruction.SetRotationRate(propellerRotation, 32.0F));
      } else {
         scene.addInstruction(new TickingStoppingInstruction(propParticles1));
         propParticles1 = new PropellerParticleSpawningInstruction(airshipSmall, new class_2338(2, 4, 0), class_2350.field_11034, 1000, 1.0F, 5.0F, 1.0F, false);
         scene.addInstruction(propParticles1);
         scene.addInstruction(new TickingStoppingInstruction(propParticles2));
         propParticles2 = new PropellerParticleSpawningInstruction(airshipSmall, new class_2338(2, 4, 4), class_2350.field_11034, 1000, 1.0F, 5.0F, 1.0F, false);
         scene.addInstruction(propParticles2);
      }

      scene.idle(10);
      overlay.showText(60)
         .placeNearTarget()
         .attachKeyFrame()
         .pointAt(pointingPos.method_1031(4.0, 0.0, 0.0))
         .text("Reversing the rotation direction reverses the Thrust");
      int[] currentBBSelection = smolPropeller ? new int[]{0, 1} : new int[]{2};

      for (int i : currentBBSelection) {
         scene.addInstruction(
            new AirflowAABBInstruction(
               PonderPalette.WHITE,
               bbs2[i].method_989(4.0, 0.0, 0.0).method_1012(bbInfo[i].field_1352, 0.0, 0.0),
               60,
               class_2350.field_11034,
               (float)bbInfo[i].field_1351,
               (float)bbInfo[i].field_1350,
               true,
               true
            )
         );
      }

      scene.idle(10);

      for (ElementLink<WorldSectionElement> shipPiece : shipPieces) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(shipPiece, new class_243(-3.0, 0.0, 0.0), 70, SmoothMovementUtils.cubicSmoothing()));
      }

      scene.idle(80);
      pointingPos = pointingPos.method_1031(1.0, 0.0, 0.0);
      if (smolPropeller) {
         overlay.showText(60).placeNearTarget().pointAt(pointingPos).attachKeyFrame().text("The Thrust can also be reversed using a wrench");
         scene.idle(20);
         overlay.showControls(pointingPos.method_1031(-0.5, -0.5, -4.0), Pointing.LEFT, 20).withItem(AllItems.WRENCH.asStack());
         scene.idle(10);
         scene.addInstruction(new TickingStoppingInstruction(propParticles1));
         propParticles1 = new PropellerParticleSpawningInstruction(airshipSmall, new class_2338(2, 4, 0), class_2350.field_11039, 1000, 1.0F, 5.0F, 1.0F, false);
         scene.addInstruction(propParticles1);
         scene.addInstruction(new TickingStoppingInstruction(propParticles2));
         propParticles2 = new PropellerParticleSpawningInstruction(airshipSmall, new class_2338(2, 4, 4), class_2350.field_11039, 1000, 1.0F, 5.0F, 1.0F, false);
         scene.addInstruction(propParticles2);
         scene.world()
            .modifyBlocks(
               select.fromTo(2, 4, 0, 2, 4, 4),
               state -> state.method_28498(BasePropellerBlock.REVERSED) ? (class_2680)state.method_11657(BasePropellerBlock.REVERSED, true) : state,
               false
            );
      } else {
         class_243 configBox = pointingPos.method_1031(0.1, 0.0, 0.0);
         class_238 bb = new class_238(
            configBox.field_1352 - 0.1,
            configBox.field_1351,
            configBox.field_1350 - 0.1,
            configBox.field_1352 + 0.1,
            configBox.field_1351,
            configBox.field_1350 + 0.1
         );
         overlay.chaseBoundingBoxOutline(PonderPalette.WHITE, bb, bb, 60);
         overlay.showText(60).placeNearTarget().pointAt(configBox).attachKeyFrame().text("The Thrust can also be reversed using the value box");
         scene.idle(20);
         overlay.showControls(configBox, Pointing.DOWN, 20).rightClick();
         scene.idle(10);
      }

      scene.addInstruction(new ChangePropellerRotateInstruction.SetParticles(propellerRotation, airship, 2.0F, 6.0F, 2.0F, false));

      for (int i : currentBBSelection) {
         scene.addInstruction(
            new AirflowAABBInstruction(
               PonderPalette.WHITE,
               bbs2[i].method_989(1.0, 0.0, 0.0).method_1012(-bbInfo[i].field_1352, 0.0, 0.0),
               60,
               class_2350.field_11039,
               (float)bbInfo[i].field_1351,
               (float)bbInfo[i].field_1350,
               true,
               true
            )
         );
      }

      scene.idle(30);
      float movementDistance = 53.0F;
      int movementDuration = 353;
      scene.addInstruction(new CustomToggleBaseShadowInstruction());
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(ground, new class_243(-53.0, 0.0, 0.0), movementDuration, SmoothMovementUtils.asymptoticAcceleration(15.0F))
      );
      ElementLink<WorldSectionElement> ground2 = world.showIndependentSection(select.fromTo(12, 0, 2, 55, 1, 9), class_2350.field_11039);
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(ground2, new class_243(-53.0, 0.0, 0.0), movementDuration, SmoothMovementUtils.asymptoticAcceleration(15.0F))
      );
      scene.idle(40);
      movementDuration -= 40;
      scene.rotateCameraY(35.0F);
      scene.idle(20);
      movementDuration -= 20;
      world.hideIndependentSection(ground, null);

      for (int i : currentBBSelection) {
         class_238 bb = bbs2[i].method_989(1.0, 0.0, 0.0);
         overlay.chaseBoundingBoxOutline(PonderPalette.WHITE, bb, bb, 3);
      }

      scene.idle(3);

      for (int i : currentBBSelection) {
         class_238 bb = bbs2[i].method_989(1.0, 0.0, 0.0);
         overlay.chaseBoundingBoxOutline(PonderPalette.WHITE, bb, bb.method_1012(-6.0, 0.0, 0.0), 210);
         scene.addInstruction(
            new AirflowAABBInstruction(PonderPalette.WHITE, bb.method_1012(-6.0, 0.0, 0.0), 120, class_2350.field_11039, 5.0F, 2.0F, true, true)
         );
      }

      scene.idle(10);
      movementDuration -= 13;
      class_238 bb1 = new class_238(new class_243(12.0, 1.5, 3.0), new class_243(12.0, 1.5, 10.5));
      class_238 bb2 = new class_238(new class_243(12.0, 1.5, 10.5), new class_243(12.0, 8.0, 10.5));
      overlay.chaseBoundingBoxOutline(PonderPalette.BLUE, bb1, bb1, 1);
      overlay.chaseBoundingBoxOutline(PonderPalette.BLUE, bb2, bb2, 1);
      scene.idle(1);
      overlay.chaseBoundingBoxOutline(PonderPalette.BLUE, bb1, bb1.method_1012(-15.0, 0.0, 0.0), 175);
      overlay.chaseBoundingBoxOutline(PonderPalette.BLUE, bb2, bb2.method_1012(-15.0, 0.0, 0.0), 175);
      scene.idle(5);
      scene.addInstruction(
         new AirflowAABBInstruction(PonderPalette.BLUE, bb1.method_1012(-15.0, 0.0, 0.0), 170, class_2350.field_11039, 3.15F, 3.0F, false, false)
      );
      scene.addInstruction(
         new AirflowAABBInstruction(PonderPalette.BLUE, bb2.method_1012(-15.0, 0.0, 0.0), 170, class_2350.field_11039, 3.15F, 3.0F, false, false)
      );
      scene.idle(10);
      movementDuration -= 16;
      class_243 pointingPos2 = smolPropeller ? pointingPos.method_1031(0.0, 0.75, 0.0) : pointingPos.method_1031(-1.0, 2.0, 0.0);
      overlay.showText(75)
         .pointAt(pointingPos2)
         .attachKeyFrame()
         .placeNearTarget()
         .text("If the Propeller is moving through the air, it cannot push as hard, as the air is already moving");
      scene.idle(50);
      scene.rotateCameraY(-35.0F);
      scene.idle(35);
      movementDuration -= 85;
      overlay.showText(60).pointAt(pointingPos2).attachKeyFrame().placeNearTarget().colored(PonderPalette.RED).text("...and hence its Thrust output decreases");
      scene.idle(5);

      for (int i : currentBBSelection) {
         class_238 bb = bbs2[i].method_989(1.0, 0.0, 0.0);
         scene.addInstruction(
            new AirflowAABBInstruction(PonderPalette.RED, bb.method_1012(-6.0, 0.0, 0.0), 90, class_2350.field_11039, 5.0F, 4.0F, true, false)
         );
      }

      scene.idle(65);
      movementDuration -= 70;
      overlay.showControls(pointingPos, Pointing.DOWN, 60).withItem(AllItems.GOGGLES.asStack());
      scene.idle(6);
      movementDuration -= 6;
      overlay.showText(80)
         .text("The Propeller's Thrust and Airflow can be inspected with Engineer's Goggles")
         .attachKeyFrame()
         .colored(PonderPalette.BLUE)
         .pointAt(pointingPos)
         .placeNearTarget();
      scene.idle(movementDuration - 40);
      ElementLink<WorldSectionElement> ground3 = world.showIndependentSection(select.fromTo(0, 0, 0, 11, 0, 11), null);
      world.moveSection(ground3, new class_243(9.4, 0.0, 0.0), 0);
      world.moveSection(ground3, new class_243(-6.4, 0.0, 0.0), 40);
      scene.idle(20);
      world.multiplyKineticSpeed(select.layer(4), 0.0F);
      if (smolPropeller) {
         scene.addInstruction(new TickingStoppingInstruction(propParticles1));
         scene.addInstruction(new TickingStoppingInstruction(propParticles2));
      } else {
         scene.addInstruction(new ChangePropellerRotateInstruction.StopRotation(propellerRotation, 30.0F));
      }

      world.hideIndependentSection(ground2, null);
      float slowdownSpeed = 3.0F;
      float slowdownDistance = 3.0F;
      int slowdownTime = 40;

      for (ElementLink<WorldSectionElement> shipPiece : shipPieces) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(shipPiece, new class_243(-2.0, 0.0, 0.0), 60, SmoothMovementUtils.cubicSmoothing()));
      }

      scene.idle(20);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(ground3, new class_243(-3.0, 0.0, 0.0), 40, SmoothMovementUtils.quadraticRiseDual()));
      scene.idle(25);
      scene.addInstruction(new CustomToggleBaseShadowInstruction());
   }

   public static void gyroBearingStabilize(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      EffectInstructions effects = scene.effects();
      scene.title("gyroscopic_propeller_bearing_stabilize", "Stabilizing helicopters using Gyroscopic Propeller Bearings");
      scene.configureBasePlate(0, 0, 9);
      scene.setSceneOffsetY(-2.0F);
      scene.scaleSceneView(0.8F);
      world.showSection(select.layer(0), class_2350.field_11036);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(new class_2338(4, 3, 3), true, true));
      world.multiplyKineticSpeed(select.everywhere(), 1.0F);
      ElementLink<WorldSectionElement> ship = world.showIndependentSection(select.fromTo(2, 1, 2, 6, 2, 6), class_2350.field_11033);
      scene.idle(5);
      world.showSectionAndMerge(select.fromTo(3, 3, 3, 4, 3, 3), class_2350.field_11033, ship);
      scene.idle(3);
      world.showSectionAndMerge(select.fromTo(3, 3, 4, 4, 3, 4), class_2350.field_11033, ship);
      scene.idle(3);
      world.showSectionAndMerge(select.position(3, 3, 5), class_2350.field_11033, ship);
      world.showSectionAndMerge(select.position(4, 3, 5), class_2350.field_11033, ship);
      scene.idle(3);
      class_2338 propellerPos = new class_2338(4, 4, 4);
      world.showSectionAndMerge(select.position(propellerPos), class_2350.field_11033, ship);
      scene.idle(3);
      ElementLink<WorldSectionElement> propellerSection = world.showIndependentSection(select.fromTo(1, 5, 1, 7, 5, 7), class_2350.field_11033);
      scene.idle(5);
      overlay.showOutlineWithText(select.position(propellerPos), 70)
         .text("Normal Propeller Bearings may be unsuitable for helicopters")
         .attachKeyFrame()
         .colored(PonderPalette.RED)
         .pointAt(class_243.method_24953(propellerPos).method_1031(0.0, 0.0, 0.5))
         .placeNearTarget();
      scene.idle(60);
      float revolutions = 2.5F;
      int duration = (int)(36.0F * revolutions);
      PropellerRotateInstruction propellerRotate = new PropellerRotateInstruction(propellerPos, propellerSection, class_2350.field_11036, 32.0F, 8.0F);
      scene.addInstruction(propellerRotate);
      scene.addInstruction(new ChangePropellerRotateInstruction.SetParticles(propellerRotate, propellerSection, 4.0F, -5.0F, 3.0F, false));
      world.configureCenterOfRotation(propellerSection, new class_243(4.5, 3.0, 4.5));
      world.configureCenterOfRotation(ship, new class_243(4.5, 3.0, 4.5));
      scene.idle(10);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(ship, new class_243(0.0, 0.0, 160.0), 70, SmoothMovementUtils.quadraticRise()));
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(propellerSection, new class_243(0.0, 0.0, 160.0), 70, SmoothMovementUtils.quadraticRise())
      );
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(ship, new class_243(0.0, 2.5, 0.0), 40, SmoothMovementUtils.cubicSmoothing()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(propellerSection, new class_243(0.0, 2.5, 0.0), 40, SmoothMovementUtils.cubicSmoothing()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(ship, new class_243(-12.0, 0.0, 0.0), 70, SmoothMovementUtils.cubicRise()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(propellerSection, new class_243(-12.0, 0.0, 0.0), 70, SmoothMovementUtils.cubicRise()));
      scene.idle(40);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(ship, new class_243(0.0, -3.0, 0.0), 30, SmoothMovementUtils.quadraticRise()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(propellerSection, new class_243(0.0, -3.0, 0.0), 30, SmoothMovementUtils.quadraticRise()));
      scene.idle(10);
      world.hideIndependentSection(ship, null);
      world.hideIndependentSection(propellerSection, null);
      scene.addInstruction(new ChangePropellerRotateInstruction.StopRotation(propellerRotate, 30.0F));
      scene.idle(30);
      ship = world.showIndependentSection(select.fromTo(2, 1, 2, 6, 2, 6).add(select.fromTo(3, 3, 3, 4, 3, 4)), class_2350.field_11033);
      world.showSection(select.position(propellerPos), class_2350.field_11033);
      ElementLink<WorldSectionElement> chainSection = world.showIndependentSection(select.fromTo(3, 3, 5, 4, 3, 5), class_2350.field_11033);
      propellerSection = world.showIndependentSection(select.fromTo(1, 5, 1, 7, 5, 7), class_2350.field_11033);
      scene.idle(10);
      world.moveSection(propellerSection, new class_243(0.0, 1.25, 0.0), 15);
      scene.idle(10);
      world.hideSection(select.position(propellerPos), class_2350.field_11036);
      scene.idle(20);
      propellerPos = propellerPos.method_10078();
      ElementLink<WorldSectionElement> bearingSection = world.showIndependentSection(select.position(propellerPos), class_2350.field_11033);
      world.moveSection(bearingSection, new class_243(-1.0, 0.0, 0.0), 0);
      scene.idle(15);
      world.moveSection(propellerSection, new class_243(0.0, -1.25, 0.0), 15);
      scene.idle(10);
      overlay.showOutlineWithText(select.position(propellerPos.method_10067()), 70)
         .text("Gyroscopic Propeller Bearings should be used in this situation")
         .attachKeyFrame()
         .colored(PonderPalette.GREEN)
         .pointAt(class_243.method_24953(propellerPos.method_10067()).method_1031(0.0, 0.0, 0.5))
         .placeNearTarget();
      scene.idle(60);
      revolutions = 7.0F;
      duration = (int)(36.0F * revolutions);
      propellerRotate = new PropellerRotateInstruction(propellerPos, propellerSection, class_2350.field_11036, 32.0F, 8.0F);
      scene.addInstruction(propellerRotate);
      scene.addInstruction(
         new ChangePropellerRotateInstruction.SetParticles(
            propellerRotate, propellerPos.method_10067().method_10084(), propellerSection, 4.0F, -5.0F, 3.0F, false
         )
      );
      scene.idle(10);
      ElementLink<WorldSectionElement>[] allSections = new ElementLink[]{ship, bearingSection, propellerSection, chainSection};
      ElementLink<WorldSectionElement>[] nonPropellerSections = new ElementLink[]{ship, bearingSection, chainSection};
      scene.idle(30);
      duration -= 40;
      class_243 totalMotion = new class_243(-0.5, 1.5, 0.0);

      for (ElementLink<WorldSectionElement> section : allSections) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(section, totalMotion, 40, SmoothMovementUtils.cubicSmoothing()));
      }

      class_243 pivotPoint = class_243.method_24953(propellerPos).method_1031(-1.0, 0.25, 0.0);

      for (ElementLink<WorldSectionElement> section : nonPropellerSections) {
         world.configureCenterOfRotation(section, pivotPoint);
         scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(section, new class_243(0.0, 0.0, 10.0), 40, SmoothMovementUtils.cubicSmoothing()));
      }

      scene.addInstruction(new CustomGyroBearingTiltInstruction(ship, propellerPos, 50, true));
      world.configureCenterOfRotation(bearingSection, class_243.method_24953(propellerPos).method_1031(0.0, 0.25, 0.0));
      scene.idle(45);
      duration -= 45;
      class_243 propellerCenter = pivotPoint.method_1019(totalMotion).method_1031(0.0, 0.75, 0.0);
      class_238 bb = new class_238(propellerCenter, propellerCenter).method_1009(0.5, 0.1, 0.5);
      overlay.chaseBoundingBoxOutline(PonderPalette.GREEN, bb, bb, 3);
      scene.idle(3);
      duration -= 3;
      overlay.chaseBoundingBoxOutline(PonderPalette.GREEN, bb, bb.method_1009(3.0, 0.0, 3.0), 100);
      double cos = Math.cos(Math.toRadians(12.0));
      double sin = Math.sin(Math.toRadians(12.0));
      Matrix3d m = new Matrix3d(cos, sin, 0.0, -sin, cos, 0.0, 0.0, 0.0, 1.0);
      double s = 1.5;
      double h1 = -0.25;
      double h2 = -0.35;
      double h3 = -2.5;
      Vector3d[] lines = new Vector3d[]{
         new Vector3d(-1.5, -0.25, -1.5),
         new Vector3d(-1.5, -0.25, 1.5),
         new Vector3d(-1.5, -0.25, 1.5),
         new Vector3d(1.5, -0.25, 1.5),
         new Vector3d(1.5, -0.25, 1.5),
         new Vector3d(1.5, -0.25, -1.5),
         new Vector3d(1.5, -0.25, -1.5),
         new Vector3d(-1.5, -0.25, -1.5),
         new Vector3d(-1.5, -0.35, -1.5),
         new Vector3d(-1.5, -2.5, -1.5),
         new Vector3d(-1.5, -0.35, 1.5),
         new Vector3d(-1.5, -2.5, 1.5),
         new Vector3d(1.5, -0.35, -1.5),
         new Vector3d(1.5, -2.5, -1.5),
         new Vector3d(1.5, -0.35, 1.5),
         new Vector3d(1.5, -2.5, 1.5)
      };

      for (Vector3d line : lines) {
         m.transform(line.add(-0.0625, 0.0, 0.0)).add(pivotPoint.field_1352, pivotPoint.field_1351, pivotPoint.field_1350).add(-0.5, 1.5, 0.0);
      }

      for (int i = 0; i < lines.length; i += 2) {
         overlay.showBigLine(PonderPalette.RED, JOMLConversion.toMojang(lines[i]), JOMLConversion.toMojang(lines[i + 1]), 100);
      }

      scene.idle(5);
      scene.addInstruction(new RotateSceneInstruction(35.0F, 35.0F, true));
      scene.idle(20);
      duration -= 25;
      overlay.showText(80)
         .text("The Gyroscopic Propeller Bearing attempts to keep the propeller upright")
         .attachKeyFrame()
         .colored(PonderPalette.WHITE)
         .pointAt(pivotPoint.method_1019(totalMotion).method_1031(-0.501, 0.75, 0.0))
         .placeNearTarget();
      scene.idle(60);
      scene.addInstruction(new RotateSceneInstruction(-35.0F, -35.0F, true));
      scene.idle(50);
      duration -= 90;
      scene.addInstruction(new ChangePropellerRotateInstruction.StopRotation(propellerRotate, 30.0F));

      for (ElementLink<WorldSectionElement> section : allSections) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(section, totalMotion.method_1021(-1.0), 40, SmoothMovementUtils.cubicSmoothing()));
      }

      for (ElementLink<WorldSectionElement> section : nonPropellerSections) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(section, new class_243(0.0, 0.0, -10.0), 40, SmoothMovementUtils.cubicSmoothing()));
      }

      scene.addInstruction(new CustomGyroBearingTiltInstruction(ship, propellerPos, 50, true));
   }

   public static void gyroBearingIsland(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SpecialInstructions special = scene.special();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      scene.title("gyroscopic_propeller_bearing_island", "Stabilizing using upside down Gyroscopic Propeller Bearings");
      scene.configureBasePlate(0, 0, 9);
      scene.setSceneOffsetY(-3.0F);
      scene.scaleSceneView(0.8F);
      world.showSection(select.layer(0), class_2350.field_11036);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(new class_2338(2, 8, 3), true, true));
      scene.idle(5);
      world.multiplyKineticSpeed(select.everywhere(), 1.0F);
      ElementLink<WorldSectionElement> propellerSection = world.showIndependentSection(select.layer(3), class_2350.field_11033);
      world.moveSection(propellerSection, new class_243(0.0, -1.0, 0.0), 0);
      class_2338 bearingPos = new class_2338(4, 4, 4);
      scene.idle(4);
      Selection engineSection = select.position(3, 5, 5)
         .add(select.fromTo(2, 6, 5, 6, 6, 6))
         .add(select.fromTo(3, 6, 3, 4, 6, 4))
         .add(select.fromTo(5, 6, 2, 6, 6, 7))
         .add(select.fromTo(2, 6, 7, 2, 7, 7));
      Selection carpet = select.fromTo(1, 6, 2, 2, 6, 4).add(select.fromTo(2, 6, 1, 3, 6, 2));
      Selection house = select.fromTo(5, 8, 1, 5, 9, 1).add(select.fromTo(4, 8, 2, 6, 9, 6).add(select.fromTo(2, 8, 4, 3, 9, 7)));
      world.setKineticSpeed(select.position(bearingPos), 0.0F);
      ElementLink<WorldSectionElement> islandSection = world.showIndependentSection(select.position(bearingPos), class_2350.field_11033);
      world.moveSection(islandSection, new class_243(0.0, -1.0, 0.0), 0);
      scene.idle(5);
      overlay.showText(60)
         .text("When Gyroscopic Propeller Bearings are facing downwards...")
         .attachKeyFrame()
         .colored(PonderPalette.WHITE)
         .pointAt(class_243.method_24953(bearingPos.method_10074()))
         .placeNearTarget();
      scene.idle(65);
      world.showSectionAndMerge(
         select.layers(4, 2).substract(select.position(bearingPos)).substract(engineSection).add(carpet), class_2350.field_11033, islandSection
      );
      scene.idle(5);
      world.showSectionAndMerge(engineSection, class_2350.field_11033, islandSection);
      world.multiplyKineticSpeed(engineSection, 1.0F);
      scene.idle(3);
      world.configureCenterOfRotation(propellerSection, new class_243(4.5, 4.25, 4.5));
      world.configureCenterOfRotation(islandSection, new class_243(4.5, 4.25, 4.5));
      PropellerRotateInstruction propellerRotate = new PropellerRotateInstruction(bearingPos, propellerSection, class_2350.field_11033, 32.0F, 16.0F);
      scene.addInstruction(propellerRotate);
      scene.addInstruction(
         new ChangePropellerRotateInstruction.SetParticles(propellerRotate, bearingPos.method_10074(), propellerSection, 4.0F, 5.0F, 4.0F, true)
      );
      scene.idle(3);
      world.showSectionAndMerge(select.layer(6).substract(engineSection).substract(carpet), class_2350.field_11033, islandSection);
      scene.idle(5);
      world.showSectionAndMerge(select.layers(7, 3).substract(house), class_2350.field_11033, islandSection);
      scene.idle(5);
      world.showSectionAndMerge(select.layer(10).add(house), class_2350.field_11033, islandSection);
      ElementLink<ParrotElement> flappyBird = special.createBirb(new class_243(1.5, 8.6, 1.5), FacePointOfInterestPose::new);
      special.movePointOfInterest(new class_243(1000.0, 0.0, 6.0));
      scene.addInstruction(new CustomParrotSectionLockInstruction(islandSection, flappyBird, new class_243(1.5, 8.6, 1.5), 200));
      scene.idle(15);
      scene.addInstruction(new RotateSceneInstruction(35.0F, 35.0F, true));
      scene.idle(40);
      scene.addInstruction(new CustomGyroBearingTiltInstruction(islandSection, bearingPos, 200, true));
      special.movePointOfInterest(class_243.method_24953(bearingPos));
      float n = 2.0F;
      FloatUnaryOperator angleFunction = t -> (float)Math.sin((Math.PI * 2) * SmoothMovementUtils.cubicSmoothing().apply(t));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(islandSection, new class_243(0.0, 0.0, 4.0), 150, angleFunction));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(propellerSection, new class_243(0.0, 0.0, 10.0), 150, angleFunction));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(islandSection, new class_243(0.2, 0.0, 0.0), 150, angleFunction));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(propellerSection, new class_243(0.2, 0.0, 0.0), 150, angleFunction));
      scene.idle(20);
      overlay.showText(60)
         .text("...they can stabilize a top-heavy Structure")
         .attachKeyFrame()
         .colored(PonderPalette.WHITE)
         .pointAt(class_243.method_24953(bearingPos.method_10074()).method_1031(0.001, 0.001, 0.001))
         .placeNearTarget();
      scene.idle(90);
      special.movePointOfInterest(new class_243(1000.0, 0.0, 6.0));
      scene.addInstruction(new RotateSceneInstruction(-35.0F, -35.0F, true));
      scene.idle(20);
      scene.markAsFinished();
   }

   public static void gyroBearingRedstone(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      EffectInstructions effects = scene.effects();
      OverlayInstructions overlay = scene.overlay();
      scene.title("gyroscopic_propeller_bearing_redstone", "Controlling Gyroscopic Propeller Bearings with Redstone");
      scene.configureBasePlate(0, 0, 9);
      scene.setSceneOffsetY(-2.5F);
      scene.scaleSceneView(0.8F);
      world.showSection(util.select().layer(0), class_2350.field_11036);
      world.multiplyKineticSpeed(util.select().everywhere(), 1.0F);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(new class_2338(4, 2, 5), true, true));
      scene.idle(5);
      class_2338 bearingPos = new class_2338(4, 3, 4);
      ElementLink<WorldSectionElement> airship = world.showIndependentSection(
         util.select().fromTo(2, 1, 1, 7, 1, 7).substract(util.select().position(3, 1, 4)), class_2350.field_11033
      );
      scene.idle(6);
      world.showSectionAndMerge(util.select().fromTo(7, 2, 4, 6, 2, 4), class_2350.field_11033, airship);
      scene.idle(2);
      world.showSectionAndMerge(util.select().position(5, 2, 4), class_2350.field_11033, airship);
      scene.idle(2);
      world.showSectionAndMerge(util.select().position(4, 2, 5), class_2350.field_11033, airship);
      ElementLink<WorldSectionElement> valve = world.showIndependentSection(util.select().position(4, 2, 3), class_2350.field_11033);
      scene.idle(4);
      world.showSectionAndMerge(
         util.select().fromTo(2, 2, 1, 6, 2, 7).substract(util.select().fromTo(3, 2, 2, 5, 2, 6)).substract(util.select().position(6, 2, 4)),
         class_2350.field_11033,
         airship
      );
      scene.idle(4);
      ElementLink<WorldSectionElement> pivotSection = world.showIndependentSection(
         util.select().fromTo(3, 1, 4, 3, 3, 4).add(util.select().position(4, 2, 4)), class_2350.field_11033
      );
      scene.idle(4);
      ElementLink<ParrotElement> flappyBird = scene.special().createBirb(new class_243(5.5, 2.6, 4.5), FacePointOfInterestPose::new);
      scene.special().movePointOfInterest(new class_243(30.0, 4.0, 4.0));
      scene.addInstruction(new CustomParrotSectionLockInstruction(airship, flappyBird, new class_243(5.5, 2.6, 4.5), 200));
      world.showSectionAndMerge(util.select().position(bearingPos), class_2350.field_11033, pivotSection);
      scene.idle(4);
      ElementLink<WorldSectionElement> propellerSection = world.showIndependentSection(util.select().layer(4), class_2350.field_11033);
      ElementLink<WorldSectionElement>[] allSections = new ElementLink[]{airship, valve, pivotSection, propellerSection};
      scene.idle(20);
      PropellerRotateInstruction propellerRotate = new PropellerRotateInstruction(bearingPos, propellerSection, class_2350.field_11036, 32.0F, 8.0F);
      scene.addInstruction(propellerRotate);
      scene.addInstruction(new ChangePropellerRotateInstruction.SetParticles(propellerRotate, propellerSection, 3.0F, -4.0F, 2.5F, false));
      scene.idle(5);

      for (ElementLink<WorldSectionElement> section : allSections) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(section, new class_243(0.0, 2.0, 0.0), 40, SmoothMovementUtils.cubicSmoothing()));
      }

      scene.idle(35);
      scene.special().movePointOfInterest(new class_243(4.5, 4.5, 3.5));
      scene.idle(15);
      world.configureCenterOfRotation(propellerSection, new class_243(4.5, 1.5, 4.5));
      world.configureCenterOfRotation(pivotSection, new class_243(3.5, 1.5, 4.5));
      world.setKineticSpeed(util.select().fromTo(4, 1, 3, 4, 1, 5), -16.0F);
      world.setKineticSpeed(util.select().position(3, 1, 5), 16.0F);
      world.modifyBlockEntityNBT(util.select().position(3, 1, 5), KineticBlockEntity.class, nbt -> nbt.method_10562("SwivelCog").method_10548("Speed", 16.0F));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(valve, new class_243(0.0, 90.0, 0.0), 30, SmoothMovementUtils.cubicSmoothing()));
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(propellerSection, new class_243(0.0, 0.0, 90.0), 30, SmoothMovementUtils.cubicSmoothing())
      );
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(propellerSection, new class_243(-1.0, 1.0, 0.0), 30, SmoothMovementUtils.cubicSmoothing()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(pivotSection, new class_243(0.0, 0.0, 90.0), 30, SmoothMovementUtils.cubicSmoothing()));
      scene.idle(30);
      world.setKineticSpeed(util.select().position(4, 2, 3), 0.0F);
      world.setKineticSpeed(util.select().fromTo(4, 1, 3, 4, 1, 5), 0.0F);
      world.setKineticSpeed(util.select().position(3, 1, 5), 0.0F);
      world.modifyBlockEntityNBT(util.select().position(3, 1, 5), KineticBlockEntity.class, nbt -> nbt.method_10562("SwivelCog").method_10548("Speed", 0.0F));
      scene.idle(20);
      scene.special().movePointOfInterest(new class_243(1.5, 4.5, 4.5));
      world.multiplyKineticSpeed(util.select().everywhere(), -1.0F);
      scene.addInstruction(new ChangePropellerRotateInstruction.SetRotationRate(propellerRotate, -32.0F));
      world.configureCenterOfRotation(propellerSection, new class_243(4.5, 3.75, 4.5));
      world.moveSection(propellerSection, new class_243(-2.25, -2.25, 0.0), 0);
      scene.addInstruction(new CustomGyroBearingTiltInstruction(pivotSection, bearingPos, 20, false));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(propellerSection, new class_243(0.0, 0.0, -12.0), 20, SmoothMovementUtils.linear()));
      scene.idle(10);
      scene.addInstruction(new RotateSceneInstruction(35.0F, 35.0F, true));
      scene.idle(10);
      overlay.showBigLine(
         PonderPalette.RED,
         new class_243(1.25, 4.5, 4.5),
         new class_243(1.25, 4.5, 4.5).method_1019(new class_243(-Math.cos(Math.toRadians(12.0)), Math.sin(Math.toRadians(12.0)), 0.0).method_1021(3.5)),
         135
      );
      scene.idle(10);
      overlay.showText(60)
         .text("Sometimes the upwards Tilt can be undesired")
         .attachKeyFrame()
         .colored(PonderPalette.WHITE)
         .pointAt(new class_243(1.251, 4.51, 4.51))
         .placeNearTarget();
      scene.idle(50);
      scene.addInstruction(new RotateSceneInstruction(-35.0F, -35.0F, true));
      scene.idle(30);
      world.showSectionAndMerge(util.select().fromTo(1, 1, 2, 1, 2, 3), class_2350.field_11033, airship);
      scene.special().movePointOfInterest(new class_243(1.5, 3.5, 1.5));
      scene.idle(25);
      world.toggleRedstonePower(util.select().fromTo(1, 2, 2, 1, 2, 3));
      effects.indicateRedstone(new class_2338(1, 4, 2));
      scene.addInstruction(new CustomGyroBearingTiltInstruction(pivotSection, bearingPos, 20, false, true));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(propellerSection, new class_243(0.0, 0.0, 12.0), 20, SmoothMovementUtils.linear()));
      scene.idle(20);
      overlay.showText(60)
         .text("Applying a Redstone signal will reset the Tilt to zero")
         .attachKeyFrame()
         .colored(PonderPalette.WHITE)
         .pointAt(new class_243(1.25, 4.5, 4.5))
         .placeNearTarget();
      overlay.showBigLine(PonderPalette.GREEN, new class_243(1.25, 4.5, 4.5).method_1019(new class_243(-3.5, 0.0, 0.0)), new class_243(1.25, 4.5, 4.5), 60);
      scene.idle(30);
   }
}
