package dev.eriksonn.aeronautics.content.ponder.scenes;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.kinetics.simpleRelays.encased.EncasedShaftBlock;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlock;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlockEntity;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlock.HeatLevel;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import com.tterrag.registrate.util.entry.BlockEntry;
import dev.eriksonn.aeronautics.content.blocks.hot_air.envelope.EnvelopeEncasedShaftBlock;
import dev.eriksonn.aeronautics.content.blocks.hot_air.hot_air_burner.HotAirBurnerBlock;
import dev.eriksonn.aeronautics.content.blocks.hot_air.steam_vent.SteamVentBlock;
import dev.eriksonn.aeronautics.content.ponder.instructions.RedstoneSignalInstruction;
import dev.eriksonn.aeronautics.index.AeroBlocks;
import dev.simulated_team.simulated.ponder.SmoothMovementUtils;
import dev.simulated_team.simulated.ponder.instructions.ChaseAABBWithLinkInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomAnimateWorldSectionInstruction;
import dev.simulated_team.simulated.ponder.instructions.PullTheAssemblerKronkInstruction;
import java.util.ArrayList;
import java.util.List;
import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.createmod.ponder.api.scene.WorldInstructions;
import net.createmod.ponder.foundation.instruction.RotateSceneInstruction;
import net.minecraft.class_1767;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2510;
import net.minecraft.class_2680;
import net.minecraft.class_2760;
import net.minecraft.class_2350.class_2351;

public class HotAirScenes {
   public static void hotAirBurner(SceneBuilder scene, SceneBuildingUtil util, boolean isVent) {
      String pluralTitle = isVent ? "Steam Vents" : "Hot Air Burners";
      String singularTitle = isVent ? "Steam Vent" : "Hot Air Burner";
      String gasTitle = isVent ? "Steam" : "Hot Air";
      if (isVent) {
         scene.title("steam_vent", "Generating Lift using the Steam Vent");
      } else {
         scene.title("hot_air_burner", "Generating Lift using the Hot Air Burner");
      }

      scene.scaleSceneView(0.7F);
      scene.setSceneOffsetY(-2.0F);
      scene.configureBasePlate(0, 0, 9);
      class_2338 burnerPos = new class_2338(4, 3, 4);
      class_2338 secondBurnerPos = new class_2338(5, 3, 4);
      class_2338 assemblerPos = new class_2338(6, 3, 4);
      Selection blazeSelection = util.select().fromTo(3, 1, 3, 5, 1, 3);
      WorldInstructions world = scene.world();
      scene.addInstruction(new PullTheAssemblerKronkInstruction(assemblerPos, true, true));
      world.showSection(util.select().layer(0), class_2350.field_11036);
      scene.addInstruction(new RotateSceneInstruction(9.0F, 0.0F, true));
      scene.idle(10);
      List<ElementLink<WorldSectionElement>> links = new ArrayList<>();
      ElementLink<WorldSectionElement> blazeLink = null;
      ElementLink<WorldSectionElement> shipLink;
      if (isVent) {
         blazeLink = world.showIndependentSection(blazeSelection, class_2350.field_11033);
         links.add(blazeLink);
         shipLink = world.showIndependentSection(util.select().fromTo(1, 1, 3, 8, 2, 6).substract(blazeSelection), class_2350.field_11033);
         links.add(shipLink);
         CreateSceneBuilder createScene = new CreateSceneBuilder(scene.getScene().builder());
         createScene.world().setKineticSpeed(util.select().position(7, 3, 5), -64.0F);
      } else {
         shipLink = world.showIndependentSection(util.select().fromTo(1, 1, 3, 8, 2, 6), class_2350.field_11033);
         links.add(shipLink);
      }

      scene.idle(5);
      world.showSectionAndMerge(util.select().position(burnerPos.method_10088(2)), class_2350.field_11033, shipLink);
      scene.idle(2);
      ElementLink<WorldSectionElement> leverLink = world.showIndependentSection(util.select().position(burnerPos.method_10067()), class_2350.field_11033);
      links.add(leverLink);
      scene.idle(2);
      ElementLink<WorldSectionElement> burnerLink = world.showIndependentSection(util.select().position(burnerPos), class_2350.field_11033);
      links.add(burnerLink);
      scene.idle(2);
      world.showSectionAndMerge(util.select().position(burnerPos.method_10089(2)), class_2350.field_11033, shipLink);
      world.showSectionAndMerge(util.select().position(burnerPos.method_10069(2, 0, 1)), class_2350.field_11033, shipLink);
      world.showSectionAndMerge(util.select().position(burnerPos.method_10069(3, 0, 1)), class_2350.field_11033, shipLink);
      scene.idle(2);
      world.showSectionAndMerge(util.select().fromTo(1, 3, 4, 1, 5, 4), class_2350.field_11033, shipLink);
      world.showSectionAndMerge(util.select().fromTo(7, 3, 4, 7, 5, 4), class_2350.field_11033, shipLink);
      scene.idle(3);

      for (int i = 0; i < 3; i++) {
         world.showSectionAndMerge(util.select().fromTo(1, 6 + i, 3, 7, 6 + i, 6), class_2350.field_11033, shipLink);
         world.showSection(util.select().fromTo(2, 6 + i, 2, 6, 6 + i, 2), class_2350.field_11033);
         scene.idle(4);
      }

      scene.idle(2);
      scene.overlay()
         .showText(80)
         .text(pluralTitle + " generate Lift by filling Balloons with " + gasTitle)
         .attachKeyFrame()
         .pointAt(class_243.method_24953(burnerPos).method_1031(0.0, 0.0, 0.5))
         .placeNearTarget();
      scene.idle(95);
      scene.addInstruction(new RedstoneSignalInstruction(util.select().fromTo(burnerPos, burnerPos.method_10067()), 8));
      scene.effects().indicateRedstone(burnerPos.method_10067());
      scene.idle(15);
      scene.overlay()
         .showText(70)
         .text("When Powered with Redstone, the " + singularTitle + " will gradually fill the Balloon above itself")
         .attachKeyFrame()
         .pointAt(class_243.method_24953(burnerPos).method_1031(-0.5, 0.0, 0.0))
         .placeNearTarget();
      scene.idle(30);
      world.hideSection(util.select().fromTo(2, 6, 2, 6, 7, 2), class_2350.field_11043);
      scene.idle(30);
      class_243 v = util.vector().blockSurface(burnerPos, class_2350.field_11036);
      class_238 bb = new class_238(v, v);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, bb, bb, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, bb, bb.method_1012(0.0, 3.5, 0.0), 30);
      scene.idle(10);
      v = util.vector().blockSurface(burnerPos.method_10069(0, 4, 0), class_2350.field_11033);
      class_238 bb2 = new class_238(v, v);
      class_238 bbFull = bb2.method_1009(2.5, 1.0, 1.5);
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb2, bb2, 1, 4.0));
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb2, bbFull, 160, 4.0));
      scene.idle(30);
      double shipOffset = 1.5;

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(0.0, 1.5, 0.0), 30, SmoothMovementUtils.cubicSmoothing()));
      }

      scene.idle(30);
      if (isVent) {
         scene.overlay()
            .showText(80)
            .text("Like Steam Engines, sufficient Heat, Water, and Boiler Space are required")
            .attachKeyFrame()
            .colored(PonderPalette.INPUT)
            .pointAt(util.vector().of(6.0, 3.0, 5.5).method_1031(0.0, shipOffset, 0.0))
            .placeNearTarget();
         scene.idle(100);
      }

      class_243 blockSurface = util.vector().blockSurface(burnerPos, class_2350.field_11043).method_1031(0.0, shipOffset - 0.1875, 0.0);
      scene.overlay().showFilterSlotInput(blockSurface, class_2350.field_11043, 75);
      scene.idle(5);
      scene.overlay()
         .showText(60)
         .pointAt(blockSurface)
         .placeNearTarget()
         .attachKeyFrame()
         .text("The input panel can be used to select the maximum " + gasTitle + " output");
      scene.idle(65);
      scene.overlay().showControls(blockSurface, Pointing.RIGHT, 10).rightClick();
      scene.idle(5);
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb2, bbFull.method_1002(0.0, -0.5, 0.0), 120, 4.0));
      scene.idle(10);

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(0.0, -0.5, 0.0), 20, SmoothMovementUtils.cubicSmoothing()));
      }

      shipOffset -= 0.5;
      scene.idle(20);
      scene.overlay()
         .showText(70)
         .text("Adjusting the Redstone Input will scale the selected output proportionally")
         .attachKeyFrame()
         .pointAt(class_243.method_24953(burnerPos).method_1031(-1.0, shipOffset, 0.0))
         .placeNearTarget();
      scene.idle(80);
      scene.addInstruction(new RedstoneSignalInstruction(util.select().fromTo(burnerPos, burnerPos.method_10067()), 4));
      scene.effects().indicateRedstone(burnerPos.method_10067().method_10069(0, 1, 0));
      scene.idle(10);
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb2, bbFull.method_1002(0.0, -1.0, 0.0), 80, 4.0));
      scene.idle(10);

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(0.0, -1.0, 0.0), 20, SmoothMovementUtils.cubicSmoothing()));
      }

      shipOffset--;
      scene.idle(30);
      scene.addInstruction(new RedstoneSignalInstruction(util.select().fromTo(burnerPos, burnerPos.method_10067()), 12));
      scene.effects().indicateRedstone(burnerPos.method_10067());
      scene.idle(10);
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb2, bbFull.method_1012(0.0, -1.0, 0.0), 80, 4.0));
      scene.idle(15);
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb2, bbFull, 120, 4.0));
      scene.idle(1);
      v = v.method_1031(0.0, -2.0, 0.0);
      class_238 bb3 = new class_238(v, v).method_1009(2.5, 0.0, 1.5);
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb3, bb3, 1, 4.0));
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.RED, bb3, bb3.method_1012(0.0, 1.0, 0.0), 90, 4.0));
      scene.idle(10);

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(0.0, 1.5, 0.0), 25, SmoothMovementUtils.cubicSmoothing()));
      }

      shipOffset++;
      scene.idle(20);
      scene.overlay()
         .showText(70)
         .text("The Lift Force is limited by the size of the Balloon")
         .attachKeyFrame()
         .colored(PonderPalette.RED)
         .pointAt(class_243.method_24953(burnerPos).method_1031(0.0, 2.0 + shipOffset, 0.0))
         .placeNearTarget();
      scene.idle(90);
      scene.addInstruction(new RedstoneSignalInstruction(util.select().fromTo(burnerPos, burnerPos.method_10067()), 0));
      scene.effects().indicateRedstone(burnerPos.method_10067().method_10069(0, 2, 0));
      scene.idle(10);

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(0.0, -1.5, 0.0), 15, SmoothMovementUtils.quadraticRise()));
      }

      scene.idle(15);

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(0.0, 0.2, 0.0), 5, SmoothMovementUtils.quadraticJump()));
      }

      scene.idle(15);
      world.moveSection(leverLink, new class_243(0.0, 0.0, -1.0), 10);
      world.moveSection(burnerLink, new class_243(-1.0, 0.0, 0.0), 10);
      scene.idle(10);
      world.showSectionAndMerge(util.select().fromTo(secondBurnerPos, secondBurnerPos.method_10095()), class_2350.field_11033, shipLink);
      scene.idle(15);
      if (isVent) {
         world.hideIndependentSection(blazeLink, class_2350.field_11034);
         scene.idle(20);
         Selection centerBlaze = util.select().position(4, 1, 3);
         world.setBlocks(
            blazeSelection.substract(centerBlaze),
            (class_2680)AllBlocks.BLAZE_BURNER.getDefaultState().method_11657(BlazeBurnerBlock.HEAT_LEVEL, HeatLevel.KINDLED),
            false
         );

         for (class_2338 blockPos : blazeSelection.substract(centerBlaze)) {
            world.modifyBlockEntity(blockPos, BlazeBurnerBlockEntity.class, SmartBlockEntity::markVirtual);
         }

         world.setBlocks(
            centerBlaze,
            (class_2680)((class_2680)class_2246.field_10616.method_9564().method_11657(class_2510.field_11572, class_2760.field_12619))
               .method_11657(class_2510.field_11571, class_2350.field_11035),
            false
         );
         world.showSectionAndMerge(blazeSelection, class_2350.field_11034, shipLink);
         scene.idle(20);
      }

      scene.addInstruction(new RedstoneSignalInstruction(util.select().fromTo(burnerPos, burnerPos.method_10067()), 6));
      scene.effects().indicateRedstone(burnerPos.method_10067().method_10095());
      scene.idle(10);
      scene.addInstruction(new RedstoneSignalInstruction(util.select().fromTo(secondBurnerPos, secondBurnerPos.method_10095()), 6));
      scene.effects().indicateRedstone(secondBurnerPos.method_10095());
      scene.idle(15);
      v = util.vector().blockSurface(burnerPos.method_10067(), class_2350.field_11036);
      bb = new class_238(v, v);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, bb, bb, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, bb, bb.method_1012(0.0, 3.5, 0.0), 20);
      v = util.vector().blockSurface(secondBurnerPos, class_2350.field_11036);
      bb3 = new class_238(v, v);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, bb3, bb3, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, bb3, bb3.method_1012(0.0, 3.5, 0.0), 20);
      scene.idle(8);
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb2, bb2, 1, 4.0));
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb2, bbFull, 80, 4.0));
      scene.idle(10);

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(0.0, 1.5, 0.0), 30, SmoothMovementUtils.cubicSmoothing()));
      }

      scene.idle(30);
      scene.overlay()
         .showText(70)
         .text("Multiple " + pluralTitle + " can combine their output into a single Balloon")
         .attachKeyFrame()
         .pointAt(class_243.method_24953(burnerPos.method_10067()).method_1031(0.0, shipOffset, 0.0))
         .placeNearTarget();
      scene.idle(100);
      if (isVent) {
         scene.overlay()
            .showText(90)
            .text("Note an adequate power level is needed for multiple Steam Vents to run at full capacity")
            .attachKeyFrame()
            .colored(PonderPalette.RED)
            .pointAt(class_243.method_24953(new class_2338(3, 1, 3)).method_1031(-0.5, shipOffset, 0.0))
            .placeNearTarget();
         scene.idle(120);
      }

      if (isVent) {
         scene.overlay()
            .showControls(util.vector().blockSurface(burnerPos.method_10067(), class_2350.field_11043).method_1031(0.0, shipOffset, 0.0), Pointing.RIGHT, 30)
            .withItem(new class_1799((class_1935)AllItems.IRON_SHEET.get()));
         scene.idle(5);
         scene.world()
            .setBlock(
               burnerPos,
               (class_2680)((class_2680)AeroBlocks.STEAM_VENT.getDefaultState().method_11657(SteamVentBlock.VARIANT, SteamVentBlock.Variant.IRON))
                  .method_11657(SteamVentBlock.FACING, class_2350.field_11039),
               true
            );
         scene.idle(5);
         scene.overlay()
            .showText(80)
            .text("For aesthetic purposes, the metal can be changed with an Iron Sheet")
            .attachKeyFrame()
            .pointAt(util.vector().blockSurface(burnerPos.method_10067(), class_2350.field_11039).method_1031(0.0, shipOffset, 0.0))
            .placeNearTarget();
      } else {
         scene.overlay()
            .showControls(util.vector().blockSurface(burnerPos.method_10067(), class_2350.field_11043).method_1031(0.0, shipOffset, 0.0), Pointing.RIGHT, 30)
            .withItem(new class_1799(class_2246.field_10114.method_8389()));
         scene.idle(5);
         scene.world()
            .setBlock(
               burnerPos,
               (class_2680)AeroBlocks.HOT_AIR_BURNER.getDefaultState().method_11657(HotAirBurnerBlock.VARIANT, HotAirBurnerBlock.Variant.SOUL_FIRE),
               true
            );
         scene.idle(5);
         scene.overlay()
            .showText(80)
            .text("For aesthetic purposes, the fire type can be changed with a Soul-Infused item")
            .attachKeyFrame()
            .pointAt(util.vector().blockSurface(burnerPos.method_10067(), class_2350.field_11039).method_1031(0.0, shipOffset, 0.0))
            .placeNearTarget();
      }

      scene.idle(30);
   }

   public static void envelope(SceneBuilder scene, SceneBuildingUtil util) {
      scene.title("envelope", "Constructing Balloons");
      scene.scaleSceneView(0.7F);
      scene.setSceneOffsetY(-2.0F);
      scene.configureBasePlate(0, 0, 9);
      scene.world().showSection(util.select().layer(0), class_2350.field_11036);
      scene.addInstruction(new RotateSceneInstruction(9.0F, 0.0F, true));
      class_2338 burnerPos = new class_2338(4, 2, 4);
      class_2338 envelopePos = new class_2338(1, 6, 4);
      class_2338 shaftPos = new class_2338(0, 7, 4);
      class_2338 encasedShaftPos = new class_2338(1, 6, 0);
      scene.idle(10);
      List<ElementLink<WorldSectionElement>> links = new ArrayList<>();
      ElementLink<WorldSectionElement> shipLink = scene.world().showIndependentSection(util.select().layer(1), class_2350.field_11033);
      links.add(shipLink);
      scene.idle(5);

      for (int i = 0; i < 4; i++) {
         int k = i == 3 ? 1 : 0;
         scene.world().showSectionAndMerge(util.select().position(burnerPos.method_10069(i - 2 + k, 0, 0)), class_2350.field_11033, shipLink);
         scene.idle(2 + k);
      }

      scene.addInstruction(new PullTheAssemblerKronkInstruction(util.grid().at(6, 2, 4), true, true));
      scene.world().showSectionAndMerge(util.select().fromTo(1, 3, 2, 1, 6, 2), class_2350.field_11033, shipLink);
      scene.world().showSectionAndMerge(util.select().fromTo(7, 3, 2, 7, 6, 2), class_2350.field_11033, shipLink);
      scene.world().showSectionAndMerge(util.select().fromTo(1, 3, 6, 1, 6, 6), class_2350.field_11033, shipLink);
      scene.world().showSectionAndMerge(util.select().fromTo(7, 3, 6, 7, 6, 6), class_2350.field_11033, shipLink);
      scene.world()
         .showSectionAndMerge(util.select().fromTo(1, 2, 2, 7, 2, 6).substract(util.select().fromTo(2, 2, 3, 6, 2, 5)), class_2350.field_11033, shipLink);
      scene.idle(3);
      ElementLink<WorldSectionElement> shaftLink = null;

      for (int i = 0; i < 4; i++) {
         Selection sel = util.select().fromTo(1, 5 + i, 3, 7, 5 + i, 6);
         if (i == 1) {
            sel = sel.substract(util.select().position(envelopePos));
            shaftLink = scene.world().showIndependentSection(util.select().position(envelopePos), class_2350.field_11033);
            links.add(shaftLink);
         }

         scene.world().showSectionAndMerge(sel, class_2350.field_11033, shipLink);
         scene.world().showSection(util.select().fromTo(2, 5 + i, 2, 6, 5 + i, 2), class_2350.field_11033);
         scene.idle(4);
      }

      scene.idle(2);
      scene.overlay()
         .showText(80)
         .text("Envelope Blocks enclose a volume that generates Lift when filled with Hot Air")
         .attachKeyFrame()
         .pointAt(class_243.method_24953(burnerPos).method_1031(0.0, 4.0, 0.5))
         .placeNearTarget();
      scene.idle(75);
      scene.addInstruction(new RedstoneSignalInstruction(util.select().fromTo(burnerPos, burnerPos.method_10067()), 8));
      scene.effects().indicateRedstone(burnerPos.method_10067());
      scene.idle(15);
      scene.world().hideSection(util.select().fromTo(2, 5, 2, 6, 7, 2), class_2350.field_11043);
      scene.idle(20);
      class_243 v = util.vector().blockSurface(burnerPos, class_2350.field_11036);
      class_238 bb = new class_238(v, v);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, bb, bb, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, bb, bb.method_1012(0.0, 4.5, 0.0), 30);
      scene.idle(10);

      for (int i = 0; i < 3; i++) {
         v = util.vector().blockSurface(burnerPos, class_2350.field_11033).method_1031(0.0, 5.5 - i, 0.0);
         class_238 bb2 = new class_238(v, v);
         class_238 bbFull = bb2.method_1009(2.5 - (i == 0 ? 1 : 0), 0.5, 1.5);
         scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb2, bb2, 1, 4.0));
         scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb2, bbFull, 160 - 12 * i, 4.0));
         scene.idle(12);
      }

      scene.overlay()
         .showText(70)
         .text("Hot Air sources fill Balloons from the top downwards")
         .attachKeyFrame()
         .pointAt(class_243.method_24953(burnerPos).method_1031(0.0, 4.0, 0.5))
         .placeNearTarget();
      scene.idle(75);

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(0.0, 1.0, 0.0), 30, SmoothMovementUtils.cubicSmoothing()));
      }

      scene.idle(35);
      scene.world().hideIndependentSection(shaftLink, class_2350.field_11039);
      links.remove(shaftLink);
      scene.idle(20);
      shaftLink = scene.world().showIndependentSection(util.select().position(encasedShaftPos.method_10084()), class_2350.field_11034);
      links.add(shaftLink);
      scene.world().moveSection(shaftLink, new class_243(0.0, 0.0, 4.0), 0);
      scene.idle(10);
      v = util.vector().blockSurface(burnerPos.method_10084(), class_2350.field_11036);
      bb = new class_238(v, v);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, bb, bb, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, bb, bb.method_1012(0.0, 4.5, 0.0), 30);
      scene.idle(10);
      class_238 bb2 = null;
      class_238 bbFull = null;

      for (int i = 0; i < 2; i++) {
         v = util.vector().blockSurface(burnerPos, class_2350.field_11033).method_1031(0.0, 5.5 - i, 0.0);
         bb2 = new class_238(v, v);
         bbFull = bb2.method_1009(2.5 - (i == 0 ? 1 : 0), 0.5, 1.5);
         scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb2, bb2, 1, 4.0));
         scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb2, bbFull, i == 0 ? 100 : 27, 4.0));
         scene.idle(12);
      }

      class_238 bb3 = new class_238(v.method_1031(-2.5, 0.0, 0.0), v.method_1031(-2.5, 0.0, 0.0)).method_1009(0.0, 0.5, 0.5);
      class_238 bbFull3 = bb3.method_1012(-2.0, 0.0, 0.0);
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb3, bb3, 1, 4.0));
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.INPUT, bb3, bbFull3, 15, 4.0));
      scene.idle(15);
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.RED, bb3, bbFull3.method_1002(0.0, -1.0, 0.0), 10, 4.0));
      scene.addInstruction(new ChaseAABBWithLinkInstruction(shipLink, PonderPalette.RED, bb2, bbFull.method_1002(0.0, -1.0, 0.0), 10, 4.0));
      scene.idle(5);
      scene.overlay()
         .showText(60)
         .text("Hot Air must be contained by Airtight Blocks")
         .attachKeyFrame()
         .colored(PonderPalette.RED)
         .pointAt(class_243.method_24953(envelopePos).method_1031(-0.5, 1.0, 0.0))
         .placeNearTarget();
      scene.idle(60);
      scene.world().hideIndependentSection(shaftLink, class_2350.field_11039);
      links.remove(shaftLink);
      scene.idle(25);
      shaftLink = scene.world().showIndependentSection(util.select().position(shaftPos), class_2350.field_11033);
      links.add(shaftLink);
      scene.idle(10);
      BlockEntry<EnvelopeEncasedShaftBlock> envelopeEncased = AeroBlocks.ENVELOPE_ENCASED_SHAFTS.get(class_1767.field_7952);
      class_1799 envelopeItem = AeroBlocks.WHITE_ENVELOPE_BLOCK.asStack();
      scene.overlay().showControls(util.vector().topOf(shaftPos), Pointing.DOWN, 20).rightClick().withItem(envelopeItem);
      scene.idle(7);
      scene.world()
         .setBlocks(
            util.select().position(shaftPos), (class_2680)envelopeEncased.getDefaultState().method_11657(EncasedShaftBlock.AXIS, class_2351.field_11048), true
         );
      CreateSceneBuilder createScene = new CreateSceneBuilder(scene.getScene().builder());
      createScene.world().setKineticSpeed(util.select().position(shaftPos), 32.0F);
      scene.idle(10);
      scene.world().moveSection(shaftLink, new class_243(1.0, 0.0, 0.0), 10);
      scene.idle(12);
      scene.overlay()
         .showText(60)
         .text("Shafts can be encased with Envelope Blocks to make them airtight")
         .attachKeyFrame()
         .pointAt(class_243.method_24953(shaftPos).method_1031(0.5, 0.0, 0.0))
         .placeNearTarget();
      scene.idle(50);
      scene.rotateCameraY(55.0F);
      scene.addInstruction(new RotateSceneInstruction(15.0F, 0.0F, true));
      scene.idle(20);
      ElementLink<WorldSectionElement> engine = scene.world().showIndependentSection(util.select().fromTo(2, 5, 0, 2, 6, 0), class_2350.field_11039);
      scene.world().moveSection(engine, new class_243(0.0, 1.0, 4.0), 0);
      scene.world().showSectionAndMerge(util.select().position(encasedShaftPos.method_10067()), class_2350.field_11034, engine);
      scene.idle(15);
      class_238 aabb = new class_238(new class_2338(2, 6, 4)).method_1012(0.0, 1.0, 0.0);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.RED, aabb, aabb, 90);
      scene.idle(15);
      scene.overlay()
         .showText(60)
         .text("Blocks inside the Balloon will reduce the available Volume")
         .attachKeyFrame()
         .colored(PonderPalette.RED)
         .pointAt(class_243.method_24953(envelopePos.method_10084()).method_1031(1.0, 0.0, 0.0))
         .placeNearTarget();
      scene.idle(70);
      scene.world().showSectionAndMerge(util.select().fromTo(2, 5, 2, 6, 7, 2), class_2350.field_11035, shipLink);
      scene.idle(20);
      scene.overlay()
         .showControls(util.vector().blockSurface(util.grid().at(4, 7, 2), class_2350.field_11043), Pointing.RIGHT, 30)
         .withItem(new class_1799(class_1802.field_8345));
      scene.idle(7);
      scene.world().setBlock(new class_2338(4, 6, 2), AeroBlocks.DYED_ENVELOPE_BLOCKS.get(class_1767.field_7966).getDefaultState(), false);
      scene.idle(10);
      scene.overlay()
         .showText(40)
         .colored(PonderPalette.BLUE)
         .text("Right-Click with Dye to paint them")
         .attachKeyFrame()
         .pointAt(util.vector().blockSurface(util.grid().at(4, 7, 2), class_2350.field_11039))
         .placeNearTarget();
      scene.idle(20);
      scene.overlay()
         .showControls(util.vector().blockSurface(util.grid().at(4, 7, 2), class_2350.field_11043), Pointing.RIGHT, 20)
         .withItem(new class_1799(class_1802.field_8345));
      scene.idle(7);
      scene.world()
         .setBlocks(
            util.select().fromTo(5, 6, 2, 3, 6, 2).add(util.select().fromTo(4, 5, 2, 4, 7, 2)),
            AeroBlocks.DYED_ENVELOPE_BLOCKS.get(class_1767.field_7966).getDefaultState(),
            false
         );
      scene.idle(20);
      scene.overlay()
         .showControls(util.vector().blockSurface(util.grid().at(4, 7, 2), class_2350.field_11043), Pointing.RIGHT, 20)
         .withItem(new class_1799(class_1802.field_8345));
      scene.idle(7);
      scene.world()
         .modifyBlocks(
            util.select().layers(5, 4),
            state -> state.method_27852((class_2248)AeroBlocks.WHITE_ENVELOPE_BLOCK.get())
               ? AeroBlocks.DYED_ENVELOPE_BLOCKS.get(class_1767.field_7966).getDefaultState()
               : state,
            false
         );
   }
}
