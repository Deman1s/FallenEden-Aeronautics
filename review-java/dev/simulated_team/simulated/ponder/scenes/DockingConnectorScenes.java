package dev.simulated_team.simulated.ponder.scenes;

import com.simibubi.create.content.fluids.tank.FluidTankBlockEntity;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.EffectInstructions;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.WorldInstructions;
import com.simibubi.create.foundation.transfer.fluid.FluidStack;
import dev.simulated_team.simulated.ponder.SmoothMovementUtils;
import dev.simulated_team.simulated.ponder.instructions.CustomAnimateWorldSectionInstruction;
import dev.simulated_team.simulated.ponder.instructions.LinkDockingConnectorsInstruction;
import dev.simulated_team.simulated.ponder.instructions.PullTheAssemblerKronkInstruction;
import dev.simulated_team.simulated.ponder.instructions.RedstoneSignalInstruction;
import dev.simulated_team.simulated.ponder.instructions.ToggleConnectorLockInstruction;
import java.util.ArrayList;
import java.util.List;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.scene.OverlayInstructions;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.createmod.ponder.api.scene.SelectionUtil;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_3612;

public class DockingConnectorScenes {
   public static void DockingConnector(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      EffectInstructions effects = scene.effects();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      scene.title("docking_connector", "Using Docking Connectors");
      scene.configureBasePlate(0, 0, 12);
      scene.setSceneOffsetY(-1.5F);
      scene.scaleSceneView(0.7F);
      world.showSection(select.fromTo(0, 0, 0, 11, 0, 11), class_2350.field_11036);
      scene.idle(10);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(new class_2338(2, 3, 5), true, true));
      class_2338 connector1 = new class_2338(8, 3, 5);
      class_2338 connector2 = new class_2338(5, 3, 5);
      world.showSection(select.fromTo(8, 1, 4, 8, 2, 6), class_2350.field_11033);
      scene.idle(5);
      world.showSection(select.position(8, 3, 5), class_2350.field_11033);
      scene.idle(7);
      ElementLink<WorldSectionElement> cartCenter = world.showIndependentSection(select.fromTo(2, 2, 5, 5, 2, 5), class_2350.field_11033);
      ElementLink<WorldSectionElement> cartLeft = world.showIndependentSection(select.fromTo(2, 1, 3, 5, 2, 3), class_2350.field_11033);
      ElementLink<WorldSectionElement> cartRight = world.showIndependentSection(select.fromTo(2, 1, 7, 5, 2, 7), class_2350.field_11033);
      List<ElementLink<WorldSectionElement>> cartSections = new ArrayList<>();
      cartSections.add(cartCenter);
      cartSections.add(cartLeft);
      cartSections.add(cartRight);
      world.configureCenterOfRotation(cartCenter, new class_243(4.0, 2.0, 5.5));
      world.configureCenterOfRotation(cartLeft, new class_243(4.0, 2.0, 4.5));
      world.configureCenterOfRotation(cartRight, new class_243(4.0, 2.0, 6.5));

      for (ElementLink<WorldSectionElement> section : cartSections) {
         world.rotateSection(section, 0.0, 60.0, 0.0, 0);
         world.moveSection(section, new class_243(-1.0, 0.0, 3.0), 0);
      }

      world.moveSection(cartLeft, new class_243(0.0, 0.0, 1.0), 0);
      world.moveSection(cartRight, new class_243(0.0, 0.0, -1.0), 0);
      scene.idle(5);

      for (int i = 5; i >= 2; i--) {
         world.showSectionAndMerge(select.position(i, 3, 5), class_2350.field_11033, cartCenter);
         scene.idle(3);
      }

      ElementLink<WorldSectionElement> cartFence = world.showIndependentSection(select.fromTo(2, 4, 4, 4, 4, 6), class_2350.field_11033);
      world.configureCenterOfRotation(cartFence, new class_243(4.0, 2.0, 5.5));
      world.rotateSection(cartFence, 0.0, 60.0, 0.0, 0);
      world.moveSection(cartFence, new class_243(-1.0, -1.0, 3.0), 0);
      cartSections.add(cartFence);
      scene.idle(15);
      overlay.showText(60)
         .pointAt(new class_243(3.0, 4.0, 6.0))
         .attachKeyFrame()
         .placeNearTarget()
         .text("Docking Connectors can create rigid connections in pairs");
      scene.idle(70);
      world.toggleRedstonePower(select.fromTo(connector1.method_10074().method_10095(), connector1));
      effects.indicateRedstone(new class_2338(connector1.method_10074().method_10095()));
      scene.idle(15);
      world.toggleRedstonePower(select.fromTo(connector2, connector2.method_10067()));
      effects.indicateRedstone(new class_2338(3, 3, 8));
      scene.idle(15);

      for (ElementLink<WorldSectionElement> section : cartSections) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(section, new class_243(0.0, 0.0, -3.0), 30, SmoothMovementUtils.cubicSmoothing()));
         scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(section, new class_243(0.0, -60.0, 0.0), 30, SmoothMovementUtils.cubicSmoothing()));
      }

      scene.idle(15);

      for (ElementLink<WorldSectionElement> section : cartSections) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(section, new class_243(1.0, 0.0, 0.0), 20, SmoothMovementUtils.quadraticRise()));
      }

      scene.idle(25);
      overlay.showText(55)
         .pointAt(new class_243(7.0, 3.5, 5.5))
         .attachKeyFrame()
         .placeNearTarget()
         .text("Extended Connectors attempt to align with each other");
      scene.idle(65);
      scene.addInstruction(new ToggleConnectorLockInstruction(connector1, true));
      scene.addInstruction(new ToggleConnectorLockInstruction(connector2, true));
      scene.addInstruction(new LinkDockingConnectorsInstruction(connector1, connector2));
      scene.idle(20);
      overlay.showText(60)
         .pointAt(new class_243(7.0, 3.5, 5.5))
         .attachKeyFrame()
         .placeNearTarget()
         .text("Once sufficiently aligned, the Connectors will lock together");
      scene.idle(70);
      world.showSection(select.fromTo(5, 1, 8, 6, 8, 8), class_2350.field_11033);
      ElementLink<WorldSectionElement> hammer = world.showIndependentSection(select.fromTo(3, 2, 9, 5, 8, 11), class_2350.field_11033);
      world.configureCenterOfRotation(hammer, new class_243(5.5, 7.5, 10.5));
      world.moveSection(hammer, new class_243(0.0, 0.0, -2.0), 0);
      world.rotateSection(hammer, -60.0, 0.0, 0.0, 0);
      scene.idle(10);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(hammer, new class_243(60.0, 0.0, 0.0), 20, SmoothMovementUtils.quadraticRise()));
      scene.idle(20);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(hammer, new class_243(-10.0, 0.0, 0.0), 10, SmoothMovementUtils.quadraticRiseDual()));
      scene.idle(10);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(hammer, new class_243(10.0, 0.0, 0.0), 20, SmoothMovementUtils.cubicSmoothing()));
      scene.idle(15);
      overlay.showText(60)
         .pointAt(new class_243(7.0, 3.5, 5.5))
         .attachKeyFrame()
         .placeNearTarget()
         .text("The Connection is rigid, but keeps the two sides independent");
      scene.idle(70);
      world.hideIndependentSection(hammer, class_2350.field_11036);
      world.hideSection(select.fromTo(5, 1, 8, 6, 8, 8), class_2350.field_11036);
      scene.idle(20);
      world.moveSection(cartRight, new class_243(0.0, 0.0, 1.0), 10);
      world.moveSection(cartLeft, new class_243(0.0, 0.0, -1.0), 10);
      world.hideIndependentSection(cartFence, class_2350.field_11036);
      scene.idle(15);
      Selection cartBeltSelection = select.fromTo(2, 2, 4, 5, 3, 4).add(select.fromTo(2, 2, 6, 6, 3, 6));
      Selection mainBeltSelection = select.fromTo(9, 1, 5, 11, 3, 6).add(select.position(8, 3, 6)).add(select.fromTo(11, 1, 4, 11, 3, 4));
      Selection cogwheelSelection = select.fromTo(9, 1, 7, 12, 1, 7).add(select.position(12, 0, 8));
      world.showSection(cartBeltSelection, class_2350.field_11033);
      scene.idle(10);
      world.showSection(cogwheelSelection, class_2350.field_11033);
      scene.idle(5);
      world.showSection(mainBeltSelection, class_2350.field_11033);
      scene.world()
         .modifyBlockEntity(
            new class_2338(11, 1, 4),
            FluidTankBlockEntity.class,
            be -> be.getTankInventory().setFluid(new FluidStack(class_3612.field_15908, Math.toIntExact(12000L)))
         );
      scene.idle(10);
      class_2338 entryBeltCart = new class_2338(3, 2, 4);
      class_2338 exitBeltCart = new class_2338(5, 2, 4);
      class_2338 entryBeltGround = new class_2338(9, 2, 5);
      class_1799 itemStack = class_2246.field_10511.method_8389().method_7854();
      itemStack.method_7939(16);
      int items = 11;
      int steps = items * 2;

      for (int i = 0; i < steps + 2; i++) {
         int j = i / 2;
         if ((i & 1) == 0) {
            if (j < items) {
               world.createItemOnBelt(entryBeltCart, class_2350.field_11039, itemStack);
            }

            if (j > 0) {
               world.removeItemsFromBelt(exitBeltCart);
               world.flapFunnel(exitBeltCart.method_10084(), false);
            }
         } else if (j > 0) {
            world.createItemOnBelt(entryBeltGround, class_2350.field_11039, itemStack);
         }

         scene.idle(8);
         if (i == 2) {
            overlay.showText(65)
               .pointAt(new class_243(5.5, 3.5, 4.5))
               .attachKeyFrame()
               .placeNearTarget()
               .text("Once locked, Items and Fluids can be transferred in either direction");
         }

         if (i == 13) {
            overlay.showOutline(PonderPalette.BLUE, 0, select.fromTo(9, 3, 5, 9, 3, 6).add(select.position(5, 3, 4)).add(select.position(4, 3, 6)), 90);
         }

         if (i == 14) {
            overlay.showText(80)
               .pointAt(new class_243(5.5, 3.5, 4.5))
               .attachKeyFrame()
               .placeNearTarget()
               .text("Insertion and Extraction must occur on both sides of the connection");
         }
      }

      scene.idle(15);
      world.hideSection(mainBeltSelection, class_2350.field_11036);
      scene.idle(5);
      world.hideSection(cogwheelSelection, class_2350.field_11036);
      scene.idle(5);
      world.hideSection(cartBeltSelection, class_2350.field_11036);
      scene.idle(15);
      world.moveSection(cartRight, new class_243(0.0, 0.0, -1.0), 10);
      world.moveSection(cartLeft, new class_243(0.0, 0.0, 1.0), 10);
      scene.idle(10);
      cartFence = world.showIndependentSection(select.fromTo(2, 4, 4, 4, 4, 6), class_2350.field_11033);
      world.configureCenterOfRotation(cartFence, new class_243(4.0, 2.0, 5.5));
      world.moveSection(cartFence, new class_243(0.0, -1.0, 0.0), 0);
      cartSections.add(cartFence);
      scene.idle(30);
      world.toggleRedstonePower(select.fromTo(connector2, connector2.method_10067()));
      effects.indicateRedstone(connector2.method_10067());
      scene.addInstruction(new ToggleConnectorLockInstruction(connector1, false));
      scene.addInstruction(new ToggleConnectorLockInstruction(connector2, false));
      scene.idle(20);
      overlay.showText(70).pointAt(connector2.method_46558()).attachKeyFrame().placeNearTarget().text("Either Connector can be retracted to undock");
      scene.idle(80);

      for (ElementLink<WorldSectionElement> section : cartSections) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(section, new class_243(-1.5, 0.0, 0.0), 20, SmoothMovementUtils.cubicSmoothing()));
      }

      scene.idle(20);
      Selection comparatorSelection = select.fromTo(9, 2, 4, 10, 3, 4);
      ElementLink<WorldSectionElement> comparatorSection = world.showIndependentSection(comparatorSelection, class_2350.field_11033);
      world.moveSection(comparatorSection, new class_243(0.0, 0.0, 1.0), 0);
      scene.idle(20);
      world.toggleRedstonePower(select.fromTo(connector2, connector2.method_10067()));
      scene.idle(10);
      scene.addInstruction(new RedstoneSignalInstruction(comparatorSelection, 8));
      effects.indicateRedstone(new class_2338(10, 3, 5));
      scene.idle(10);
      overlay.showText(80)
         .pointAt(new class_2338(9, 3, 5).method_46558())
         .attachKeyFrame()
         .placeNearTarget()
         .text("Redstone Comparators can be used to read the Docking progress");
      scene.idle(20);

      for (ElementLink<WorldSectionElement> section : cartSections) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(section, new class_243(1.5, 0.0, 0.0), 40, SmoothMovementUtils.cubicSmoothing()));
      }

      for (int i = 8; i < 15; i++) {
         scene.idle(4);
         scene.addInstruction(new RedstoneSignalInstruction(comparatorSelection, i));
      }

      scene.idle(10);
      scene.addInstruction(new ToggleConnectorLockInstruction(connector1, true));
      scene.addInstruction(new ToggleConnectorLockInstruction(connector2, true));
      scene.idle(10);
      scene.addInstruction(new RedstoneSignalInstruction(comparatorSelection, 15));
   }
}
