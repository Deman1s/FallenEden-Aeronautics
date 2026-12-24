package dev.simulated_team.simulated.ponder.scenes;

import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.WorldInstructions;
import dev.simulated_team.simulated.content.blocks.rope.rope_connector.RopeConnectorBlockEntity;
import dev.simulated_team.simulated.content.blocks.rope.rope_winch.RopeWinchBlockEntity;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.ponder.SmoothMovementUtils;
import dev.simulated_team.simulated.ponder.elements.rope.RopeStrandElement;
import dev.simulated_team.simulated.ponder.instructions.ChasingLineInstruction;
import dev.simulated_team.simulated.ponder.instructions.CreateRopeStrandInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomAnimateParrotInstruction;
import dev.simulated_team.simulated.ponder.instructions.OffsetBreakParticlesInstruction;
import dev.simulated_team.simulated.ponder.instructions.RemoveRopeStrandInstruction;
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
import net.createmod.ponder.foundation.element.ElementLinkImpl;
import net.createmod.ponder.foundation.element.ParrotElementImpl;
import net.createmod.ponder.foundation.instruction.CreateParrotInstruction;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;

public class RopeScenes {
   public static void ropeIntro(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      VectorUtil vector = util.vector();
      EffectInstructions effects = scene.effects();
      scene.title("rope_intro", "Connecting Simulated Contraptions Using Ropes");
      scene.configureBasePlate(1, 3, 5);
      scene.setSceneOffsetY(-1.0F);
      scene.showBasePlate();
      class_2338 winch = new class_2338(4, 3, 5);
      Selection structure = select.fromTo(4, 1, 5, 5, 3, 5);
      Selection leftZipline = select.fromTo(6, 0, 0, 6, 15, 0);
      Selection rightZipline = select.fromTo(0, 0, 10, 0, 12, 10);
      class_2338 connector = new class_2338(1, 1, 5);
      Selection kinetics = select.fromTo(4, 3, 4, 4, 3, 5);
      double connectorRopeOffset = 0.25;
      scene.idle(10);
      world.showSection(structure, class_2350.field_11033);
      scene.idle(5);
      world.showSection(select.position(connector), class_2350.field_11033);
      scene.idle(15);
      overlay.showControls(vector.topOf(winch).method_1023(0.0, 0.25, 0.0), Pointing.DOWN, 60).withItem(SimItems.ROPE_COUPLING.asStack());
      scene.idle(6);
      scene.addInstruction(
         new ChasingLineInstruction(
            vector.centerOf(winch), vector.centerOf(winch), 7, PonderPalette.GREEN.getColor(), "winch", 0, 41, SmoothMovementUtils.linear()
         )
      );
      scene.idle(20);
      overlay.showControls(vector.centerOf(connector), Pointing.DOWN, 40).withItem(SimItems.ROPE_COUPLING.asStack());
      scene.idle(6);
      scene.addInstruction(
         new ChasingLineInstruction(
            vector.centerOf(connector).method_1023(0.0, 0.25, 0.0),
            vector.centerOf(connector).method_1023(0.0, 0.25, 0.0),
            6,
            PonderPalette.GREEN.getColor(),
            "connector",
            0,
            5,
            SmoothMovementUtils.linear()
         )
      );
      scene.addInstruction(
         new ChasingLineInstruction(
            vector.centerOf(winch),
            vector.centerOf(connector).method_1023(0.0, 0.25, 0.0),
            1,
            PonderPalette.BLACK.getColor(),
            5,
            5,
            SmoothMovementUtils.quadraticRise()
         )
      );
      scene.idle(15);
      RopeStrandElement initialRope = new RopeStrandElement(winch.method_46558(), connector.method_46558().method_1023(0.0, 0.25, 0.0), 4.0, 0.0, 1.0F);
      scene.addInstruction(new CreateRopeStrandInstruction(initialRope));
      scene.world().modifyBlockEntity(winch, RopeWinchBlockEntity.class, be -> be.getRopeHolder().renderAttached = true);
      scene.world().modifyBlockEntity(connector, RopeConnectorBlockEntity.class, be -> be.getRopeHolder().renderAttached = true);
      initialRope.modify(30).setSog(0.2).setInterpolator(SmoothMovementUtils.elasticOut()).start(scene);
      scene.idle(30);
      overlay.showText(80)
         .attachKeyFrame()
         .placeNearTarget()
         .pointAt(vector.centerOf(3, 2, 5))
         .text("Right-Clicking a Rope Winch and Connector with a Rope Coupling will attach them together");
      scene.idle(100);
      world.showSection(select.position(4, 3, 4), class_2350.field_11035);
      scene.idle(20);
      overlay.showText(120)
         .attachKeyFrame()
         .placeNearTarget()
         .pointAt(vector.centerOf(winch))
         .text("When given Rotational Force, Rope Winches reel in and out the attached rope");
      scene.idle(20);
      world.setKineticSpeed(kinetics, 32.0F);
      initialRope.modify(30).setSog(1.4).setInterpolator(SmoothMovementUtils.quadraticRiseOut()).setLength(6.0).start(scene);
      scene.idle(20);
      world.setKineticSpeed(kinetics, 0.0F);
      scene.idle(40);
      world.setKineticSpeed(kinetics, -32.0F);
      initialRope.modify(50).setSog(0.1).setInterpolator(SmoothMovementUtils.softElasticOut()).setLength(4.0).start(scene);
      scene.idle(30);
      world.setKineticSpeed(kinetics, 0.0F);
      scene.idle(30);
      overlay.showText(90).attachKeyFrame().placeNearTarget().pointAt(vector.topOf(2, 1, 5)).text("Shears can be used to remove the Rope");
      scene.idle(40);
      overlay.showControls(vector.of(3.0, 2.75, 5.5), Pointing.DOWN, 30).withItem(class_1802.field_8868.method_7854()).rightClick();
      scene.idle(5);

      for (int i = 0; i < 8; i++) {
         scene.addInstruction(
            new OffsetBreakParticlesInstruction(
               class_238.method_30048(vector.of(1.6 + i / 3.0, 1.5 + i / 3.5, 5.5), 0.5, 0.5, 0.5), class_2246.field_10113.method_9564()
            )
         );
      }

      scene.addInstruction(new RemoveRopeStrandInstruction(initialRope, scene));
      scene.world().modifyBlockEntity(winch, RopeWinchBlockEntity.class, be -> be.getRopeHolder().renderAttached = false);
      scene.world().modifyBlockEntity(connector, RopeConnectorBlockEntity.class, be -> be.getRopeHolder().renderAttached = false);
      scene.idle(65);
      world.hideSection(structure.add(select.position(connector)).add(select.position(4, 3, 4)), class_2350.field_11036);
      scene.idle(20);
      ElementLink<WorldSectionElement> leftZiplineSection = world.showIndependentSection(leftZipline, class_2350.field_11036);
      ElementLink<WorldSectionElement> rightZiplineSection = world.showIndependentSection(rightZipline, class_2350.field_11036);
      class_243 leftOffset = vector.of(-3.0, -9.5, 0.0);
      class_243 rightOffset = vector.of(2.5, -11.0, 0.0);
      world.moveSection(leftZiplineSection, leftOffset, 0);
      world.moveSection(rightZiplineSection, rightOffset, 0);
      class_2338 ziplineStartConnector = new class_2338(6, 15, 0);
      class_2338 ziplineEndConnector = new class_2338(0, 12, 10);
      class_243 ziplineStart = vector.centerOf(ziplineStartConnector).method_1019(leftOffset).method_1023(0.0, 0.25, 0.0);
      class_243 ziplineEnd = vector.centerOf(ziplineEndConnector).method_1019(rightOffset).method_1023(0.0, 0.25, 0.0);
      RopeStrandElement ziplineRope = new RopeStrandElement(ziplineStart, ziplineEnd, 10.0, 0.0, 1.0F);
      scene.idle(15);
      scene.addInstruction(new CreateRopeStrandInstruction(ziplineRope));
      scene.world().modifyBlockEntity(ziplineStartConnector, RopeConnectorBlockEntity.class, be -> be.getRopeHolder().renderAttached = true);
      scene.world().modifyBlockEntity(ziplineEndConnector, RopeConnectorBlockEntity.class, be -> be.getRopeHolder().renderAttached = true);
      ziplineRope.modify(30).setSog(0.1).setInterpolator(SmoothMovementUtils.elasticOut()).start(scene);
      scene.idle(20);
      overlay.showText(70).attachKeyFrame().text("Right-Click holding a wrench to slide down the Rope").independent(30);
      scene.idle(40);
      ElementLink<ParrotElement> parrot = new ElementLinkImpl(ParrotElement.class);
      class_243 parrotStart = vector.of(6.5, 13.7, 1.0).method_1019(leftOffset);
      ParrotElement element = ParrotElementImpl.create(parrotStart, FacePointOfInterestPose::new);
      scene.addInstruction(new CreateParrotInstruction(0, class_2350.field_11033, element));
      scene.addInstruction(s -> s.linkElement(element, parrot));
      scene.special().movePointOfInterest(vector.of(0.0, 11.0, 12.0).method_1019(rightOffset));
      scene.addInstruction(CustomAnimateParrotInstruction.move(parrot, vector.of(-0.5, -3.9, 8.7), 60, SmoothMovementUtils.cubicRise()));
      scene.idle(60);
      scene.addInstruction(CustomAnimateParrotInstruction.move(parrot, vector.of(0.0, 0.2, -0.4), 10, SmoothMovementUtils.quadraticJump()));
      scene.idle(10);
      world.moveSection(leftZiplineSection, vector.of(0.0, -3.0, 0.0), 30);
      world.moveSection(rightZiplineSection, vector.of(0.0, 3.0, 0.0), 30);
      ziplineRope.modify(30)
         .setInterpolator(SmoothMovementUtils.linear())
         .setStart(ziplineStart.method_1023(0.0, 3.0, 0.0))
         .setEnd(ziplineEnd.method_1031(0.0, 3.0, 0.0))
         .start(scene);
      scene.addInstruction(CustomAnimateParrotInstruction.move(parrot, vector.of(0.1, 2.55, 0.0), 30, SmoothMovementUtils.linear()));
      scene.idle(5);
      scene.addInstruction(CustomAnimateParrotInstruction.move(parrot, vector.of(0.4, -1.2, -8.5), 60, SmoothMovementUtils.cubicRise()));
      scene.idle(5);
      scene.special().movePointOfInterest(vector.of(6.0, 12.0, -2.0).method_1019(leftOffset));
      scene.idle(20);
      ziplineRope.modify(20).setInterpolator(SmoothMovementUtils.elasticOut()).setSog(0.0).start(scene);
      scene.idle(30);
      scene.special().hideElement(parrot, class_2350.field_11034);
      scene.idle(5);
      scene.addInstruction(CustomAnimateParrotInstruction.move(parrot, vector.of(-0.1, 0.2, 0.4), 10, SmoothMovementUtils.quadraticJump()));
      scene.idle(10);
   }

   public static void ropeConnections(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      VectorUtil vector = util.vector();
      scene.title("rope_connections", "Types of Rope Connections");
      scene.configureBasePlate(1, 3, 5);
      scene.setSceneOffsetY(-1.0F);
      scene.showBasePlate();
      class_2338 tallWinch = new class_2338(4, 2, 4);
      class_2338 tallConnector = new class_2338(4, 3, 6);
      Selection leftStructure = select.fromTo(4, 1, 4, 5, 2, 4);
      Selection rightStructure = select.fromTo(4, 1, 6, 5, 3, 6).add(select.position(tallConnector));
      Selection leftZipline = select.fromTo(6, 0, 0, 6, 15, 0);
      Selection rightZipline = select.fromTo(0, 0, 10, 0, 12, 10);
      class_2338 connector = new class_2338(1, 1, 5);
      class_2338 lowWinch = new class_2338(1, 1, 4);
      class_2338 lowConnector = new class_2338(1, 1, 6);
      world.showSection(rightStructure, class_2350.field_11033);
      world.showSection(select.position(lowConnector), class_2350.field_11033);
      world.showSection(leftStructure, class_2350.field_11033);
      world.showSection(select.position(lowWinch), class_2350.field_11033);
      scene.idle(20);
      overlay.showControls(vector.centerOf(tallConnector).method_1031(0.0, 0.0, 0.25), Pointing.LEFT, 40).withItem(SimItems.ROPE_COUPLING.asStack());
      overlay.showControls(vector.centerOf(lowConnector).method_1023(0.0, -0.25, 0.5), Pointing.RIGHT, 40).withItem(SimItems.ROPE_COUPLING.asStack());
      scene.idle(6);
      RopeStrandElement rightRope = new RopeStrandElement(
         tallConnector.method_46558().method_1031(0.15, 0.0, 0.0), lowConnector.method_46558().method_1023(0.0, 0.15, 0.0), 4.0, 0.0, 1.0F
      );
      scene.addInstruction(new CreateRopeStrandInstruction(rightRope));
      scene.world().modifyBlockEntity(connector, RopeConnectorBlockEntity.class, be -> be.getRopeHolder().renderAttached = true);
      rightRope.modify(30).setSog(0.2).setInterpolator(SmoothMovementUtils.elasticOut()).start(scene);
      scene.idle(20);
      overlay.showText(60)
         .attachKeyFrame()
         .placeNearTarget()
         .pointAt(vector.centerOf(3, 2, 6))
         .colored(PonderPalette.GREEN)
         .text("A pair of Rope Connectors can be attached with Rope");
      scene.idle(80);
      scene.idle(20);
      overlay.showControls(vector.centerOf(tallWinch).method_1031(0.0, 0.0, 0.25), Pointing.LEFT, 20).withItem(SimItems.ROPE_COUPLING.asStack());
      overlay.showControls(vector.centerOf(lowWinch).method_1023(0.0, -0.25, 0.5), Pointing.RIGHT, 20).withItem(SimItems.ROPE_COUPLING.asStack());
      scene.idle(6);
      overlay.showLine(PonderPalette.RED, vector.centerOf(tallWinch), vector.centerOf(lowWinch), 80);
      scene.idle(20);
      overlay.showText(60).placeNearTarget().pointAt(vector.of(3.0, 2.25, 4.5)).colored(PonderPalette.RED).text("A pair of Rope Winches cannot connect");
   }
}
