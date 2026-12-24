package dev.simulated_team.simulated.ponder.scenes;

import com.simibubi.create.AllItems;
import com.simibubi.create.content.redstone.analogLever.AnalogLeverBlockEntity;
import com.simibubi.create.content.redstone.nixieTube.NixieTubeBlockEntity;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.EffectInstructions;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.WorldInstructions;
import dev.simulated_team.simulated.content.blocks.redstone.redstone_accumulator.RedstoneAccumulatorBlockEntity;
import dev.simulated_team.simulated.content.blocks.redstone.redstone_inductor.RedstoneInductorBlockEntity;
import dev.simulated_team.simulated.content.blocks.throttle_lever.ThrottleLeverBlock;
import dev.simulated_team.simulated.content.blocks.throttle_lever.ThrottleLeverBlockEntity;
import dev.simulated_team.simulated.ponder.SmoothMovementUtils;
import dev.simulated_team.simulated.ponder.instructions.ChasingLineInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomAnimateWorldSectionInstruction;
import dev.simulated_team.simulated.ponder.instructions.PullTheAssemblerKronkInstruction;
import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.level.PonderLevel;
import net.createmod.ponder.api.scene.OverlayInstructions;
import net.createmod.ponder.api.scene.PositionUtil;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.createmod.ponder.api.scene.SelectionUtil;
import net.createmod.ponder.api.scene.VectorUtil;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2457;
import net.minecraft.class_2487;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_2758;
import net.minecraft.class_5455;

public class RedstoneScenes {
   public static void modulatingReceiver(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SelectionUtil select = util.select();
      OverlayInstructions overlay = scene.overlay();
      EffectInstructions effects = scene.effects();
      VectorUtil vector = util.vector();
      PositionUtil grid = util.grid();
      scene.title("modulating_receiver", "Using Modulating Linked Receivers");
      scene.configureBasePlate(0, 0, 7);
      world.showSection(select.layer(0), class_2350.field_11036);
      class_2338 modulatingLink = new class_2338(1, 1, 3);
      class_2338 nixieTube = new class_2338(0, 1, 4);
      class_2338 mainDust = new class_2338(0, 1, 3);
      Selection link1 = select.fromTo(1, 1, 1, 3, 1, 1);
      Selection link2 = select.fromTo(4, 1, 3, 5, 1, 4);
      Selection link3 = select.fromTo(3, 1, 5, 3, 2, 6);
      Selection link4 = select.fromTo(6, 1, 5, 6, 2, 6);
      world.showSection(link1, class_2350.field_11036);
      world.showSection(link2, class_2350.field_11036);
      scene.idle(10);
      world.showSection(select.fromTo(3, 1, 5, 6, 2, 6), class_2350.field_11033);
      scene.idle(5);
      world.showSection(select.position(mainDust), class_2350.field_11033);
      world.showSection(select.position(nixieTube), class_2350.field_11033);
      scene.idle(5);
      world.showSection(select.position(modulatingLink), class_2350.field_11033);
      scene.idle(20);
      class_243 top = new class_243(1.5, 1.5, 3.5);
      Selection linkSelection = select.position(modulatingLink);
      overlay.showText(50)
         .attachKeyFrame()
         .text("Modulating Linked Receivers can detect the distance to other nearby Redstone Links")
         .placeNearTarget()
         .pointAt(top);
      scene.idle(60);
      overlay.showControls(vector.topOf(modulatingLink), Pointing.DOWN, 40).rightClick();
      scene.idle(7);
      overlay.showOutlineWithText(linkSelection, 50)
         .colored(PonderPalette.BLUE)
         .text("Right-click it to open the Configuration UI")
         .pointAt(top)
         .placeNearTarget();
      scene.idle(65);
      overlay.showText(50).attachKeyFrame().text("This allows setting a minimum range...").pointAt(top).placeNearTarget();
      scene.idle(20);
      class_243 v = vector.blockSurface(modulatingLink, class_2350.field_11033);
      class_238 bb = new class_238(v, v);
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, bb, bb, 1);
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, bb, bb.method_1012(2.5, 0.0, 0.0), 30);
      scene.idle(10);

      for (int i = 0; i < 8; i++) {
         double angle = Math.PI * (i / 4.0 - 0.125);
         class_243 relPos = new class_243(Math.cos(angle), 0.0, Math.sin(angle)).method_1021(2.70575).method_1031(1.5, 1.0, 3.5);
         class_243 relPos2 = new class_243(Math.cos(angle + (Math.PI / 4)), 0.0, Math.sin(angle + (Math.PI / 4)))
            .method_1021(2.70575)
            .method_1031(1.5, 1.0, 3.5);
         overlay.showLine(PonderPalette.OUTPUT, relPos, relPos2, 230 - i);
         scene.idle(1);
      }

      scene.idle(25);
      overlay.showText(50).attachKeyFrame().text("...and a maximum range").pointAt(top).placeNearTarget();
      scene.idle(20);
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, bb, bb, 1);
      overlay.chaseBoundingBoxOutline(PonderPalette.OUTPUT, bb, bb.method_1012(4.5, 0.0, 0.0), 30);
      scene.idle(10);

      for (int i = 0; i < 8; i++) {
         double angle = Math.PI * (i / 4.0 - 0.125);
         class_243 relPos = new class_243(Math.cos(angle), 0.0, Math.sin(angle)).method_1021(4.87035).method_1031(1.5, 1.0, 3.5);
         class_243 relPos2 = new class_243(Math.cos(angle + (Math.PI / 4)), 0.0, Math.sin(angle + (Math.PI / 4)))
            .method_1021(4.87035)
            .method_1031(1.5, 1.0, 3.5);
         overlay.showLine(PonderPalette.OUTPUT, relPos, relPos2, 40 - i);
         scene.idle(1);
      }

      scene.idle(50);
      world.toggleRedstonePower(link1);
      effects.indicateRedstone(new class_2338(3, 1, 1));
      scene.idle(5);
      world.toggleRedstonePower(select.position(modulatingLink));
      world.modifyBlock(mainDust, s -> (class_2680)s.method_11657(class_2457.field_11432, 15), false);
      world.modifyBlockEntityNBT(select.position(nixieTube), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 15));
      effects.indicateRedstone(modulatingLink);
      class_243 link1Vec = vector.blockSurface(new class_2338(1, 1, 1), class_2350.field_11033).method_1031(0.0, 0.1875, 0.0);
      scene.idle(15);
      overlay.showText(50)
         .attachKeyFrame()
         .text("Redstone Links within the minimum range will be received at their full signal strength")
         .pointAt(link1Vec)
         .placeNearTarget();
      scene.idle(70);
      world.toggleRedstonePower(link1);
      scene.idle(5);
      world.toggleRedstonePower(select.position(modulatingLink));
      world.modifyBlock(mainDust, s -> (class_2680)s.method_11657(class_2457.field_11432, 0), false);
      world.modifyBlockEntityNBT(select.position(nixieTube), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 0));
      scene.idle(10);

      for (int i = 0; i < 8; i++) {
         double angle = Math.PI * (i / 4.0 - 0.125);
         class_243 relPos = new class_243(Math.cos(angle), 0.0, Math.sin(angle)).method_1021(4.87035).method_1031(1.5, 1.0, 3.5);
         class_243 relPos2 = new class_243(Math.cos(angle + (Math.PI / 4)), 0.0, Math.sin(angle + (Math.PI / 4)))
            .method_1021(4.87035)
            .method_1031(1.5, 1.0, 3.5);
         overlay.showLine(PonderPalette.OUTPUT, relPos, relPos2, 270 - i);
         scene.idle(1);
      }

      scene.idle(10);
      world.toggleRedstonePower(link4);
      effects.indicateRedstone(new class_2338(6, 2, 6));
      scene.idle(10);
      class_243 link4Vec = vector.blockSurface(new class_2338(6, 1, 5), class_2350.field_11035).method_1031(0.0, 0.0, -0.1875);
      scene.idle(15);
      overlay.showText(50).attachKeyFrame().text("Redstone Links outside the maximum range will not be received at all").pointAt(link4Vec).placeNearTarget();
      scene.idle(60);
      world.toggleRedstonePower(link4);
      scene.idle(10);

      for (int i = 0; i < 8; i++) {
         double angle = Math.PI * (i / 4.0 - 0.125);
         class_243 relPos = new class_243(Math.cos(angle), 0.0, Math.sin(angle)).method_1021(2.70575).method_1031(1.5, 1.0, 3.5);
         class_243 relPos2 = new class_243(Math.cos(angle + (Math.PI / 4)), 0.0, Math.sin(angle + (Math.PI / 4)))
            .method_1021(2.70575)
            .method_1031(1.5, 1.0, 3.5);
         overlay.showLine(PonderPalette.OUTPUT, relPos, relPos2, 160 - i);
         scene.idle(1);
      }

      scene.idle(10);
      world.toggleRedstonePower(link2);
      effects.indicateRedstone(new class_2338(4, 1, 3));
      scene.idle(5);
      world.toggleRedstonePower(select.position(modulatingLink));
      effects.indicateRedstone(modulatingLink);
      world.modifyBlock(mainDust, s -> (class_2680)s.method_11657(class_2457.field_11432, 4), false);
      world.modifyBlockEntityNBT(select.position(nixieTube), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 4));
      scene.idle(25);
      world.toggleRedstonePower(link3);
      effects.indicateRedstone(new class_2338(3, 2, 6));
      scene.idle(5);
      effects.indicateRedstone(modulatingLink);
      world.modifyBlock(mainDust, s -> (class_2680)s.method_11657(class_2457.field_11432, 11), false);
      world.modifyBlockEntityNBT(select.position(nixieTube), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 11));
      class_243 link3Vec = vector.blockSurface(new class_2338(3, 1, 5), class_2350.field_11035).method_1031(0.0, 0.0, -0.1875);
      scene.idle(15);
      overlay.showText(60)
         .attachKeyFrame()
         .text("Redstone Links in-between the two ranges will be received with proportional signal strengths")
         .pointAt(link3Vec)
         .placeNearTarget();
      scene.idle(70);
      world.toggleRedstonePower(link2);
      scene.idle(5);
      world.toggleRedstonePower(link3);
      scene.idle(5);
      world.toggleRedstonePower(select.position(modulatingLink));
      world.modifyBlock(mainDust, s -> (class_2680)s.method_11657(class_2457.field_11432, 0), false);
      world.modifyBlockEntityNBT(select.position(nixieTube), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 0));
      scene.idle(20);
      class_243 frontSlot = top.method_1031(0.1875, -0.3125, -0.3125);
      class_243 backSlot = top.method_1031(0.1875, -0.3125, 0.3125);
      class_243 front1Slot = link1Vec.method_1031(0.18, -0.05, -0.15);
      class_243 back1Slot = link1Vec.method_1031(0.18, -0.05, 0.15);
      class_243 top3Slot = link3Vec.method_1031(-0.09, 0.15, 0.0);
      class_243 bottom3Slot = link3Vec.method_1031(-0.09, -0.2, 0.0);
      scene.addKeyframe();
      scene.idle(10);
      overlay.showFilterSlotInput(frontSlot, class_2350.field_11036, 100);
      overlay.showFilterSlotInput(backSlot, class_2350.field_11036, 100);
      scene.idle(10);
      class_1799 iron = new class_1799(class_1802.field_8620);
      class_1799 gold = new class_1799(class_1802.field_8695);
      class_1799 sapling = new class_1799(class_1802.field_17535);
      overlay.showControls(frontSlot, Pointing.UP, 40).withItem(iron);
      scene.idle(7);
      overlay.showControls(backSlot, Pointing.DOWN, 40).withItem(sapling);
      setNBTValue(scene, modulatingLink, "FrequencyLast", iron);
      scene.idle(7);
      setNBTValue(scene, modulatingLink, "FrequencyFirst", sapling);
      scene.idle(20);
      overlay.showControls(front1Slot, Pointing.UP, 40).withItem(gold);
      scene.idle(7);
      overlay.showControls(back1Slot, Pointing.DOWN, 40).withItem(sapling);
      setNBTValue(scene, new class_2338(1, 1, 1), "FrequencyLast", gold);
      scene.idle(7);
      setNBTValue(scene, new class_2338(1, 1, 1), "FrequencyFirst", sapling);
      scene.idle(20);
      overlay.showControls(bottom3Slot, Pointing.UP, 40).withItem(iron);
      scene.idle(7);
      overlay.showControls(top3Slot, Pointing.DOWN, 40).withItem(sapling);
      setNBTValue(scene, new class_2338(3, 1, 5), "FrequencyLast", iron);
      scene.idle(7);
      setNBTValue(scene, new class_2338(3, 1, 5), "FrequencyFirst", sapling);
      scene.idle(50);
      world.toggleRedstonePower(link1);
      effects.indicateRedstone(new class_2338(3, 1, 1));
      scene.idle(25);
      world.toggleRedstonePower(link3);
      effects.indicateRedstone(new class_2338(3, 2, 6));
      scene.idle(5);
      world.toggleRedstonePower(select.position(modulatingLink));
      effects.indicateRedstone(modulatingLink);
      world.modifyBlock(mainDust, s -> (class_2680)s.method_11657(class_2457.field_11432, 11), false);
      world.modifyBlockEntityNBT(select.position(nixieTube), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 11));
      scene.idle(15);
      overlay.showText(50)
         .attachKeyFrame()
         .text("Modulating Linked Receivers respect the same item frequencies that Redstone Links use")
         .pointAt(top)
         .placeNearTarget();
      scene.idle(50);
   }

   private static void setNBTValue(CreateSceneBuilder scene, class_2338 modulatingLink, String FrequencyLast, class_1799 iron) {
      scene.addInstruction(subScene -> {
         PonderLevel level = subScene.getWorld();
         class_2586 blockEntity = level.method_8321(modulatingLink);
         class_5455 registryAccess = level.method_30349();
         class_2487 tag = blockEntity.method_38242(registryAccess);
         tag.method_10566(FrequencyLast, iron.method_57376(registryAccess, new class_2487()));
         blockEntity.method_58690(tag, registryAccess);
      });
   }

   public static void directionalReceiver(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SelectionUtil select = util.select();
      OverlayInstructions overlay = scene.overlay();
      EffectInstructions effects = scene.effects();
      VectorUtil vector = util.vector();
      PositionUtil grid = util.grid();
      scene.title("directional_receiver", "Using Directional Linked Receivers");
      scene.configureBasePlate(0, 0, 7);
      world.showSection(select.layer(0), class_2350.field_11036);
      scene.rotateCameraY(-25.0F);
      class_2338 directionalLink = new class_2338(4, 1, 3);
      class_2338 nixieTube = new class_2338(5, 2, 3);
      Selection link1 = select.fromTo(0, 1, 3, 1, 1, 3);
      Selection link2 = select.fromTo(1, 1, 5, 2, 1, 5);
      Selection link3 = select.fromTo(2, 1, 1, 3, 1, 1);
      Selection link4 = select.fromTo(4, 1, 0, 6, 1, 0);
      class_243 linkVec = vector.blockSurface(directionalLink, class_2350.field_11033).method_1031(0.0, 0.1875, 0.0);
      class_243 link1Vec = vector.blockSurface(new class_2338(1, 1, 3), class_2350.field_11033).method_1031(0.0, 0.1875, 0.0);
      class_243 link2Vec = vector.blockSurface(new class_2338(2, 1, 5), class_2350.field_11033).method_1031(0.0, 0.1875, 0.0);
      class_243 link3Vec = vector.blockSurface(new class_2338(3, 1, 1), class_2350.field_11033).method_1031(0.0, 0.1875, 0.0);
      world.showSection(link1, class_2350.field_11036);
      world.showSection(link2, class_2350.field_11036);
      world.showSection(link3, class_2350.field_11036);
      scene.idle(10);
      world.showSection(select.fromTo(5, 1, 2, 5, 1, 4), class_2350.field_11033);
      scene.idle(5);
      world.showSection(select.position(nixieTube), class_2350.field_11033);
      scene.idle(5);
      world.showSection(select.position(directionalLink), class_2350.field_11034);
      scene.idle(20);
      class_243 top = new class_243(4.5, 1.5, 3.5);
      overlay.showText(50)
         .attachKeyFrame()
         .text("Directional Linked Receivers can detect the angle to other nearby Redstone Links")
         .placeNearTarget()
         .pointAt(top);
      scene.idle(60);
      world.toggleRedstonePower(link1);
      effects.indicateRedstone(new class_2338(0, 1, 3));
      scene.idle(5);
      world.toggleRedstonePower(select.position(directionalLink));
      effects.indicateRedstone(directionalLink);
      world.modifyBlockEntityNBT(select.position(nixieTube), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 15));
      scene.idle(10);
      scene.addInstruction(
         new ChasingLineInstruction(
            link1Vec.method_1023(0.0, 0.1, 0.0),
            linkVec.method_1023(0.0, 0.1, 0.0),
            1,
            PonderPalette.OUTPUT.getColor(),
            10,
            95,
            SmoothMovementUtils.quadraticRise()
         )
      );
      scene.idle(20);
      overlay.showText(50)
         .attachKeyFrame()
         .text("Redstone Links directly infront will be received at their full signal strength")
         .pointAt(link1Vec)
         .placeNearTarget();
      scene.idle(70);
      world.toggleRedstonePower(link1);
      scene.idle(5);
      world.toggleRedstonePower(select.position(directionalLink));
      world.modifyBlockEntityNBT(select.position(nixieTube), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 0));
      scene.idle(20);
      world.toggleRedstonePower(link2);
      effects.indicateRedstone(new class_2338(1, 1, 5));
      scene.idle(5);
      world.toggleRedstonePower(select.position(directionalLink));
      world.modifyBlockEntityNBT(select.position(nixieTube), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 7));
      effects.indicateRedstone(directionalLink);
      scene.idle(10);
      scene.addInstruction(
         new ChasingLineInstruction(
            link2Vec.method_1023(0.0, 0.1, 0.0),
            linkVec.method_1023(0.0, 0.1, 0.0),
            1,
            PonderPalette.OUTPUT.getColor(),
            10,
            25,
            SmoothMovementUtils.quadraticRise()
         )
      );
      scene.idle(30);
      world.toggleRedstonePower(link2);
      scene.idle(5);
      world.toggleRedstonePower(select.position(directionalLink));
      world.modifyBlockEntityNBT(select.position(nixieTube), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 0));
      scene.idle(20);
      world.toggleRedstonePower(link3);
      effects.indicateRedstone(new class_2338(2, 1, 1));
      scene.idle(5);
      world.toggleRedstonePower(select.position(directionalLink));
      world.modifyBlockEntityNBT(select.position(nixieTube), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 4));
      effects.indicateRedstone(directionalLink);
      scene.idle(10);
      scene.addInstruction(
         new ChasingLineInstruction(
            link3Vec.method_1023(0.0, 0.1, 0.0),
            linkVec.method_1023(0.0, 0.1, 0.0),
            1,
            PonderPalette.OUTPUT.getColor(),
            10,
            80,
            SmoothMovementUtils.quadraticRise()
         )
      );
      scene.idle(30);
      overlay.showText(50).attachKeyFrame().text("A shallower angle results in a lower received signal strength").pointAt(link3Vec).placeNearTarget();
      scene.idle(70);
      world.toggleRedstonePower(link3);
      scene.idle(5);
      world.toggleRedstonePower(select.position(directionalLink));
      world.modifyBlockEntityNBT(select.position(nixieTube), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 0));
      scene.idle(20);
      world.showSection(link4, class_2350.field_11033);
      scene.idle(20);
      world.toggleRedstonePower(link4);
      effects.indicateRedstone(new class_2338(4, 1, 0));
      scene.idle(20);
      class_238 bb = new class_238(5.0, 1.0, 3.0, 5.0, 2.0, 4.0);
      overlay.chaseBoundingBoxOutline(PonderPalette.RED, bb, bb, 10);
      scene.idle(10);
      overlay.chaseBoundingBoxOutline(PonderPalette.RED, bb, bb.method_1009(0.0, 3.5, 3.5), 10);
      scene.idle(10);
      overlay.chaseBoundingBoxOutline(PonderPalette.RED, bb, bb.method_1009(0.0, 3.5, 3.5).method_1012(10.0, 0.0, 0.0), 70);
      overlay.showText(60)
         .attachKeyFrame()
         .colored(PonderPalette.RED)
         .text("Directional Linked Receivers cannot receive signals from Redstone Links behind them")
         .pointAt(new class_243(5.0, 1.0, 7.5))
         .placeNearTarget();
      scene.idle(80);
      world.hideSection(link4, class_2350.field_11036);
      scene.idle(20);
      class_243 frontSlot = top.method_1031(0.3125, -0.3125, -0.1875);
      class_243 backSlot = top.method_1031(0.3125, 0.3125, -0.1875);
      class_243 front1Slot = link1Vec.method_1031(0.18, -0.05, -0.15);
      class_243 back1Slot = link1Vec.method_1031(0.18, -0.05, 0.15);
      class_243 top3Slot = link3Vec.method_1031(0.18, -0.05, 0.15);
      class_243 bottom3Slot = link3Vec.method_1031(0.18, -0.05, -0.15);
      scene.addKeyframe();
      scene.idle(10);
      overlay.showFilterSlotInput(frontSlot, class_2350.field_11039, 100);
      overlay.showFilterSlotInput(backSlot, class_2350.field_11039, 100);
      scene.idle(10);
      class_1799 iron = new class_1799(class_1802.field_8620);
      class_1799 gold = new class_1799(class_1802.field_8695);
      class_1799 sapling = new class_1799(class_1802.field_17535);
      overlay.showControls(frontSlot, Pointing.UP, 40).withItem(iron);
      scene.idle(7);
      overlay.showControls(backSlot, Pointing.DOWN, 40).withItem(sapling);
      setNBTValue(scene, directionalLink, "FrequencyLast", iron);
      scene.idle(7);
      setNBTValue(scene, directionalLink, "FrequencyFirst", sapling);
      scene.idle(20);
      overlay.showControls(bottom3Slot, Pointing.UP, 40).withItem(iron);
      scene.idle(7);
      overlay.showControls(top3Slot, Pointing.DOWN, 40).withItem(sapling);
      setNBTValue(scene, new class_2338(3, 1, 1), "FrequencyLast", iron);
      scene.idle(7);
      setNBTValue(scene, new class_2338(3, 1, 1), "FrequencyFirst", sapling);
      scene.idle(20);
      overlay.showControls(front1Slot, Pointing.UP, 40).withItem(gold);
      scene.idle(7);
      overlay.showControls(back1Slot, Pointing.DOWN, 40).withItem(sapling);
      setNBTValue(scene, new class_2338(1, 1, 3), "FrequencyLast", gold);
      scene.idle(7);
      setNBTValue(scene, new class_2338(1, 1, 3), "FrequencyFirst", sapling);
      scene.idle(50);
      world.toggleRedstonePower(link1);
      effects.indicateRedstone(new class_2338(0, 1, 3));
      scene.idle(25);
      world.toggleRedstonePower(link3);
      effects.indicateRedstone(new class_2338(2, 1, 1));
      scene.idle(5);
      world.toggleRedstonePower(select.position(directionalLink));
      effects.indicateRedstone(directionalLink);
      world.modifyBlockEntityNBT(select.position(nixieTube), NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 4));
      scene.idle(15);
      overlay.showText(50)
         .attachKeyFrame()
         .text("Directional Linked Receivers respect the same item frequencies that Redstone Links use")
         .pointAt(top)
         .placeNearTarget();
      scene.idle(50);
   }

   public static void redstoneAccumulator(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SelectionUtil select = util.select();
      OverlayInstructions overlay = scene.overlay();
      EffectInstructions effects = scene.effects();
      VectorUtil vector = util.vector();
      PositionUtil grid = util.grid();
      scene.title("redstone_accumulator", "Controlling signals using Redstone Accumulators");
      scene.configureBasePlate(0, 0, 5);
      scene.showBasePlate();
      Selection addInput = select.fromTo(2, 1, 0, 2, 1, 1);
      Selection subInput = select.fromTo(0, 1, 2, 1, 1, 2);
      class_2338 outputDustPos = grid.at(2, 1, 3);
      class_2338 tubePos = grid.at(2, 1, 4);
      Selection tube = select.position(tubePos);
      Selection output = select.fromTo(outputDustPos, tubePos);
      world.showSection(addInput.add(subInput).add(output), class_2350.field_11036);
      scene.idle(5);
      class_2338 accumulatorPos = grid.at(2, 1, 2);
      Selection accumulator = select.position(accumulatorPos);
      world.showSection(accumulator, class_2350.field_11033);
      scene.idle(20);
      overlay.showText(100)
         .text("Redstone Accumulators store an analog signal that can be modified over time")
         .placeNearTarget()
         .pointAt(vector.centerOf(accumulatorPos).method_1031(0.0, -0.125, 0.0));
      scene.idle(120);
      class_238 bb = new class_238(accumulatorPos).method_1009(-0.05F, -0.45F, -0.48F).method_989(0.0, -0.45, -0.575);
      overlay.chaseBoundingBoxOutline(PonderPalette.GREEN, bb, bb, 120);
      overlay.showText(120)
         .attachKeyFrame()
         .placeNearTarget()
         .pointAt(vector.blockSurface(accumulatorPos, class_2350.field_11043).method_1031(0.0, -0.5, -0.05))
         .text("Signals at the back increase the output strength")
         .colored(PonderPalette.GREEN);
      world.toggleRedstonePower(addInput);
      effects.indicateRedstone(grid.at(2, 1, 0));

      for (int i = 1; i <= 11; i++) {
         scene.idle(10);
         world.modifyBlockEntityNBT(accumulator, RedstoneAccumulatorBlockEntity.class, tag -> tag.method_10569("OutputSignal", i));
         world.modifyBlock(outputDustPos, s -> (class_2680)s.method_11657(class_2457.field_11432, i), false);
         world.modifyBlockEntityNBT(tube, NixieTubeBlockEntity.class, tag -> tag.method_10569("RedstoneStrength", i));
      }

      world.toggleRedstonePower(addInput);
      effects.indicateRedstone(grid.at(2, 1, 0));
      scene.idle(30);
      bb = new class_238(accumulatorPos).method_1009(-0.48F, -0.45F, -0.05F).method_989(0.575, -0.45, 0.0);
      class_238 bb2 = new class_238(accumulatorPos).method_1009(-0.48F, -0.45F, -0.05F).method_989(-0.575, -0.45, 0.0);
      overlay.chaseBoundingBoxOutline(PonderPalette.RED, bb, bb, 90);
      overlay.chaseBoundingBoxOutline(PonderPalette.RED, bb2, bb2, 90);
      overlay.showText(90)
         .attachKeyFrame()
         .text("Signals from the sides decrease the output strength")
         .placeNearTarget()
         .pointAt(vector.blockSurface(accumulatorPos, class_2350.field_11039).method_1031(-0.05, -0.5, 0.0))
         .colored(PonderPalette.RED);
      scene.idle(20);
      world.toggleRedstonePower(subInput);
      effects.indicateRedstone(grid.at(0, 1, 2));

      for (int i = 1; i <= 7; i++) {
         int fi = 11 - i;
         world.modifyBlockEntityNBT(accumulator, RedstoneAccumulatorBlockEntity.class, tag -> tag.method_10569("OutputSignal", fi));
         world.modifyBlock(outputDustPos, s -> (class_2680)s.method_11657(class_2457.field_11432, fi), false);
         world.modifyBlockEntityNBT(tube, NixieTubeBlockEntity.class, tag -> tag.method_10569("RedstoneStrength", fi));
         scene.idle(10);
      }

      world.toggleRedstonePower(subInput);
      effects.indicateRedstone(grid.at(0, 1, 2));
      scene.idle(30);
      class_243 circuitTop = vector.blockSurface(accumulatorPos, class_2350.field_11033).method_1031(0.0, 0.4375, 0.0);
      overlay.showFilterSlotInput(circuitTop, class_2350.field_11036, 80);
      overlay.showControls(circuitTop, Pointing.DOWN, 70).rightClick();
      scene.idle(10);
      overlay.showText(60).attachKeyFrame().text("Using the value panel, the rate of change can be configured").placeNearTarget().pointAt(circuitTop);
      world.modifyBlockEntityNBT(accumulator, RedstoneAccumulatorBlockEntity.class, tag -> tag.method_10569("DelayTicks", 120));
      scene.idle(80);
      world.toggleRedstonePower(addInput);
      effects.indicateRedstone(grid.at(2, 1, 0));

      for (int i = 4; i <= 15; i++) {
         int fi = i;
         world.modifyBlockEntityNBT(accumulator, RedstoneAccumulatorBlockEntity.class, tag -> tag.method_10569("OutputSignal", fi));
         world.modifyBlock(outputDustPos, s -> (class_2680)s.method_11657(class_2457.field_11432, fi), false);
         world.modifyBlockEntityNBT(tube, NixieTubeBlockEntity.class, tag -> tag.method_10569("RedstoneStrength", fi));
         scene.idle(20);
         if (i == 6) {
            overlay.showText(60).text("Configured delays can range up to an hour").placeNearTarget().pointAt(circuitTop);
         }

         if (i == 8) {
            scene.markAsFinished();
         }
      }

      world.toggleRedstonePower(addInput);
      effects.indicateRedstone(grid.at(2, 1, 0));
   }

   public static void redstoneInductor(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SelectionUtil select = util.select();
      OverlayInstructions overlay = scene.overlay();
      EffectInstructions effects = scene.effects();
      VectorUtil vector = util.vector();
      PositionUtil grid = util.grid();
      scene.title("redstone_inductor", "Controlling signals using Redstone Inductor");
      scene.configureBasePlate(0, 0, 5);
      scene.showBasePlate();
      class_2338 lever = grid.at(2, 1, 0);
      class_2338 inputTubePos = grid.at(3, 1, 1);
      Selection inputTube = select.position(inputTubePos);
      class_2338 inputWirePos = grid.at(2, 1, 1);
      class_2338 outputTubePos = grid.at(2, 1, 4);
      Selection outputTube = select.position(outputTubePos);
      class_2338 outputWirePos = grid.at(2, 1, 3);
      world.showSection(select.fromTo(lever, inputTubePos), class_2350.field_11036);
      world.showSection(select.fromTo(outputWirePos, outputTubePos), class_2350.field_11036);
      scene.idle(5);
      class_2338 inductorPos = grid.at(2, 1, 2);
      Selection inductor = select.position(inductorPos);
      world.showSection(inductor, class_2350.field_11033);
      scene.idle(20);
      class_243 circuitTop = vector.blockSurface(inductorPos, class_2350.field_11033).method_1031(0.0, 0.4375, 0.0);
      class_243 outputSide = vector.blockSurface(outputTubePos, class_2350.field_11039);
      overlay.showText(140).text("Redstone Inductors output an analog signal that changes over time to match its input").placeNearTarget().pointAt(circuitTop);
      scene.idle(160);

      for (int i = 1; i <= 7; i++) {
         world.modifyBlockEntityNBT(select.position(lever), AnalogLeverBlockEntity.class, tag -> tag.method_10569("State", i));
         world.modifyBlock(inputWirePos, s -> (class_2680)s.method_11657(class_2457.field_11432, i), false);
         world.modifyBlockEntityNBT(inputTube, NixieTubeBlockEntity.class, tag -> tag.method_10569("RedstoneStrength", i));
         scene.idle(2);
      }

      world.toggleRedstonePower(inductor);
      scene.idle(10);

      for (int i = 1; i <= 7; i++) {
         world.modifyBlockEntityNBT(inductor, RedstoneInductorBlockEntity.class, tag -> tag.method_10569("OutputSignal", i));
         world.modifyBlock(outputWirePos, s -> (class_2680)s.method_11657(class_2457.field_11432, i), false);
         world.modifyBlockEntityNBT(outputTube, NixieTubeBlockEntity.class, tag -> tag.method_10569("RedstoneStrength", i));
         scene.idle(10);
      }

      scene.idle(30);

      for (int i = 1; i <= 7; i++) {
         int fi = 7 - i;
         world.modifyBlockEntityNBT(select.position(lever), AnalogLeverBlockEntity.class, tag -> tag.method_10569("State", fi));
         world.modifyBlock(inputWirePos, s -> (class_2680)s.method_11657(class_2457.field_11432, fi), false);
         world.modifyBlockEntityNBT(inputTube, NixieTubeBlockEntity.class, tag -> tag.method_10569("RedstoneStrength", fi));
         scene.idle(2);
      }

      world.toggleRedstonePower(inductor);
      scene.idle(10);

      for (int i = 1; i <= 7; i++) {
         int fi = 7 - i;
         world.modifyBlockEntityNBT(inductor, RedstoneInductorBlockEntity.class, tag -> tag.method_10569("OutputSignal", fi));
         world.modifyBlock(outputWirePos, s -> (class_2680)s.method_11657(class_2457.field_11432, fi), false);
         world.modifyBlockEntityNBT(outputTube, NixieTubeBlockEntity.class, tag -> tag.method_10569("RedstoneStrength", fi));
         scene.idle(10);
      }

      scene.idle(20);
      overlay.showFilterSlotInput(circuitTop, class_2350.field_11036, 60);
      overlay.showControls(circuitTop, Pointing.DOWN, 60).rightClick();
      scene.idle(10);
      overlay.showText(60).attachKeyFrame().text("Using the value panel, the rate of change can be configured").placeNearTarget().pointAt(circuitTop);
      world.modifyBlockEntityNBT(inductor, RedstoneAccumulatorBlockEntity.class, tag -> tag.method_10569("DelayTicks", 120));
      scene.idle(60);

      for (int i = 1; i <= 15; i++) {
         int fi = i;
         world.modifyBlockEntityNBT(select.position(lever), AnalogLeverBlockEntity.class, tag -> tag.method_10569("State", fi));
         world.modifyBlock(inputWirePos, s -> (class_2680)s.method_11657(class_2457.field_11432, fi), false);
         world.modifyBlockEntityNBT(inputTube, NixieTubeBlockEntity.class, tag -> tag.method_10569("RedstoneStrength", fi));
         scene.idle(2);
      }

      world.toggleRedstonePower(inductor);
      effects.indicateRedstone(grid.at(2, 1, 0));

      for (int i = 1; i <= 15; i++) {
         int fi = i;
         world.modifyBlockEntityNBT(inductor, RedstoneAccumulatorBlockEntity.class, tag -> tag.method_10569("OutputSignal", fi));
         world.modifyBlock(outputWirePos, s -> (class_2680)s.method_11657(class_2457.field_11432, fi), false);
         world.modifyBlockEntityNBT(outputTube, NixieTubeBlockEntity.class, tag -> tag.method_10569("RedstoneStrength", fi));
         if (i == 2) {
            overlay.showText(60).text("Configured delays can range up to an hour").placeNearTarget().pointAt(circuitTop);
         }

         if (i == 4) {
            scene.markAsFinished();
         }

         scene.idle(30);
      }
   }

   public static void throttleLever(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SelectionUtil select = util.select();
      OverlayInstructions overlay = scene.overlay();
      EffectInstructions effects = scene.effects();
      VectorUtil vector = util.vector();
      PositionUtil grid = util.grid();
      scene.title("throttle_lever", "Controlling signals using the Throttle Lever");
      scene.configureBasePlate(0, 0, 5);
      scene.showBasePlate();
      class_2338[] wireLocations = new class_2338[]{
         grid.at(2, 1, 1),
         grid.at(2, 1, 0),
         grid.at(3, 1, 0),
         grid.at(4, 1, 0),
         grid.at(4, 1, 1),
         grid.at(4, 1, 2),
         grid.at(4, 1, 3),
         grid.at(4, 1, 4),
         grid.at(3, 1, 4),
         grid.at(2, 1, 4),
         grid.at(1, 1, 4),
         grid.at(0, 1, 4),
         grid.at(0, 1, 3),
         grid.at(0, 1, 2),
         grid.at(0, 1, 1)
      };
      Selection leverSelection = select.fromTo(2, 1, 2, 2, 2, 2);
      Selection lamp = select.position(0, 1, 0);
      class_2338 leverPos = grid.at(2, 2, 2);
      class_243 leverVec = vector.centerOf(leverPos).method_1031(0.0, -0.25, 0.0);
      world.showSection(select.layersFrom(0).substract(lamp).substract(leverSelection), class_2350.field_11036);
      scene.idle(5);
      world.showSection(lamp, class_2350.field_11033);
      scene.idle(10);
      world.showSection(leverSelection, class_2350.field_11033);
      scene.idle(20);
      overlay.showText(60).text("Throttle Levers make for a compact and precise source of redstone power").placeNearTarget().attachKeyFrame().pointAt(leverVec);
      scene.idle(70);
      class_2758 power = class_2457.field_11432;
      overlay.showControls(vector.centerOf(leverPos), Pointing.DOWN, 50).rightClick();
      scene.idle(7);

      for (int i = 0; i < 13; i++) {
         scene.idle(2);
         int state = i + 1;
         world.modifyBlockEntityNBT(leverSelection, ThrottleLeverBlockEntity.class, nbt -> nbt.method_10569("State", state));
         world.modifyBlock(wireLocations[i], s -> (class_2680)s.method_11657(power, 14 - state), false);
         effects.indicateRedstone(wireLocations[i]);
      }

      scene.idle(5);

      for (int i = 13; i > 0; i--) {
         scene.idle(2);
         int state = i - 1;
         if (i > 10) {
            world.modifyBlockEntityNBT(leverSelection, ThrottleLeverBlockEntity.class, nbt -> nbt.method_10569("State", state));
            effects.indicateRedstone(wireLocations[i - 1]);
         }

         world.modifyBlock(wireLocations[i], s -> (class_2680)s.method_11657(power, state > 10 ? 0 : 10 - state), false);
      }

      world.modifyBlock(wireLocations[0], s -> (class_2680)s.method_11657(power, 10), false);
      scene.idle(20);
      overlay.showText(60).attachKeyFrame().text("Right-click and drag to set its analog power output").placeNearTarget().pointAt(leverVec);
      scene.idle(70);
      overlay.showControls(vector.centerOf(leverPos), Pointing.DOWN, 40).rightClick().withItem(AllItems.WRENCH.asStack());
      scene.idle(6);

      for (int i = 0; i < 10; i++) {
         int state = i + 1;
         world.modifyBlock(wireLocations[i], s -> (class_2680)s.method_11657(power, state > 6 ? 0 : 6 - state), false);
         if (state > 4) {
            effects.indicateRedstone(wireLocations[i + 1]);
         }
      }

      world.modifyBlock(leverPos, s -> (class_2680)s.method_11657(ThrottleLeverBlock.INVERTED, true), false);
      scene.idle(1);
      world.modifyBlockEntityNBT(leverSelection, ThrottleLeverBlockEntity.class, nbt -> nbt.method_10569("State", 5));
      effects.indicateRedstone(leverPos);
      scene.idle(30);
      overlay.showText(60).attachKeyFrame().text("Using a Wrench, the signal can be inverted").placeNearTarget().pointAt(leverVec);
      scene.idle(80);
      overlay.showControls(vector.centerOf(leverPos), Pointing.DOWN, 40).rightClick();
      scene.idle(7);

      for (int ix = 0; ix < 15; ix++) {
         scene.idle(2);
         int state = ix + 1;
         effects.indicateRedstone(wireLocations[ix]);
         world.modifyBlockEntityNBT(leverSelection, ThrottleLeverBlockEntity.class, nbt -> nbt.method_10569("State", Math.min(state + 5, 15)));
         world.modifyBlock(wireLocations[ix], s -> (class_2680)s.method_11657(power, 15 - state), false);
      }

      world.toggleRedstonePower(lamp);
      effects.indicateRedstone(leverPos);
      effects.indicateRedstone(grid.at(0, 1, 0));
      scene.idle(20);
   }

   public static void redstoneMagnet(SceneBuilder scene, SceneBuildingUtil util) {
      scene.title("redstone_magnet", "Using Redstone Magnets");
      scene.configureBasePlate(0, 0, 9);
      scene.world().showSection(util.select().layer(0), class_2350.field_11036);
      scene.scaleSceneView(0.8F);
      scene.idle(10);
      class_2338 magnet1Pos = new class_2338(7, 3, 4);
      class_2338 lever1Pos = new class_2338(7, 2, 3);
      class_2338 magnet2Pos = new class_2338(4, 3, 4);
      class_2338 lever2Pos = new class_2338(3, 3, 4);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(new class_2338(1, 3, 4), true, true));
      scene.world().showSection(util.select().fromTo(7, 1, 3, 8, 2, 5), class_2350.field_11033);
      scene.idle(5);
      scene.world().showSection(util.select().position(magnet1Pos), class_2350.field_11033);
      scene.idle(7);
      ElementLink<WorldSectionElement> cart = scene.world().showIndependentSection(util.select().fromTo(1, 1, 3, 4, 2, 5), class_2350.field_11033);
      scene.idle(5);

      for (int i = 4; i >= 1; i--) {
         scene.world().showSectionAndMerge(util.select().position(i, 3, 4), class_2350.field_11033, cart);
         scene.idle(3);
      }

      scene.world().showSectionAndMerge(util.select().fromTo(1, 3, 3, 3, 3, 3), class_2350.field_11033, cart);
      scene.world().showSectionAndMerge(util.select().fromTo(1, 3, 5, 3, 3, 5), class_2350.field_11033, cart);
      scene.idle(5);
      scene.overlay()
         .showText(60)
         .attachKeyFrame()
         .text("Redstone Magnets can attract or repel other Redstone Magnets")
         .pointAt(util.vector().topOf(magnet2Pos))
         .placeNearTarget();
      scene.idle(70);
      scene.effects().indicateRedstone(lever1Pos);
      scene.world().toggleRedstonePower(util.select().fromTo(magnet1Pos, lever1Pos));
      scene.idle(10);
      scene.effects().indicateRedstone(lever2Pos);
      scene.world().toggleRedstonePower(util.select().fromTo(magnet2Pos, lever2Pos));
      scene.idle(10);
      class_243 m1 = class_243.method_24953(magnet1Pos).method_1031(-0.5, 0.0, 0.0);
      class_243 m2 = class_243.method_24953(magnet2Pos).method_1031(0.5, 0.0, 0.0);
      class_238 bb1 = new class_238(m1, m1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.BLUE, bb1, bb1, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.BLUE, bb1, bb1.method_1012(-0.96, 0.0, 0.0), 20);
      class_238 bb2 = new class_238(m2, m2);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.RED, bb2, bb2, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.RED, bb2, bb2.method_1012(0.96, 0.0, 0.0), 20);
      scene.idle(10);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(cart, new class_243(2.0, 0.0, 0.0), 20, SmoothMovementUtils.cubicRise()));
      scene.idle(25);
      scene.overlay()
         .showText(50)
         .attachKeyFrame()
         .text("Opposite poles attract each other")
         .pointAt(util.vector().topOf(magnet2Pos.method_10069(2, 0, 0)))
         .placeNearTarget();
      scene.idle(40);
      scene.world().toggleRedstonePower(util.select().fromTo(magnet1Pos, lever1Pos));
      scene.world().toggleRedstonePower(util.select().fromTo(magnet2Pos, lever2Pos));
      scene.world().moveSection(cart, new class_243(-2.0, 0.0, 0.0), 15);
      scene.idle(20);
      ElementLink<WorldSectionElement> magnetSection = scene.world().makeSectionIndependent(util.select().position(magnet1Pos));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(magnetSection, new class_243(0.0, 0.5, 0.0), 20, SmoothMovementUtils.quadraticJump()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(magnetSection, new class_243(0.0, 0.0, 180.0), 20, SmoothMovementUtils.cubicSmoothing()));
      scene.idle(25);
      scene.effects().indicateRedstone(lever1Pos);
      scene.world().toggleRedstonePower(util.select().fromTo(magnet1Pos, lever1Pos));
      scene.idle(10);
      scene.effects().indicateRedstone(lever2Pos);
      scene.world().toggleRedstonePower(util.select().fromTo(magnet2Pos, lever2Pos));
      scene.idle(10);
      m1 = class_243.method_24953(magnet1Pos).method_1019(class_243.method_24953(magnet2Pos)).method_1021(0.5);
      m1 = m1.method_1031(0.03, 0.0, 0.0);
      m2 = m1.method_1031(-0.03, 0.0, 0.0);
      bb1 = new class_238(m1, m1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.RED, bb1, bb1, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.RED, bb1, bb1.method_1012(0.96, 0.0, 0.0), 20);
      bb2 = new class_238(m2, m2);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.RED, bb2, bb2, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.RED, bb2, bb2.method_1012(-0.96, 0.0, 0.0), 20);
      scene.idle(10);
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(cart, new class_243(-10.0, 0.0, 0.0), 60, SmoothMovementUtils.asymptoticAcceleration(3.0F))
      );
      scene.idle(18);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(cart, new class_243(0.0, -5.0, 0.0), 40, SmoothMovementUtils.quadraticRise()));
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(cart, new class_243(0.0, 0.0, 170.0), 40, SmoothMovementUtils.asymptoticAcceleration(2.0F))
      );
      scene.overlay()
         .showText(50)
         .attachKeyFrame()
         .text("Similar poles repel each other")
         .pointAt(util.vector().topOf(magnet2Pos.method_10069(-3, 0, 0)))
         .placeNearTarget();
      scene.idle(20);
      scene.world().hideIndependentSection(cart, null);
      scene.idle(30);
      cart = scene.world().showIndependentSection(util.select().fromTo(1, 1, 3, 4, 3, 5), class_2350.field_11033);
      scene.world().moveSection(cart, new class_243(0.5, 0.0, 1.5), 0);
      scene.world().rotateSection(cart, 0.0, 90.0, 0.0, 0);
      scene.world().toggleRedstonePower(util.select().fromTo(magnet1Pos, lever1Pos));
      scene.world().toggleRedstonePower(util.select().fromTo(magnet2Pos, lever2Pos));
      scene.idle(5);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(magnetSection, new class_243(0.0, 0.5, 0.0), 20, SmoothMovementUtils.quadraticJump()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(magnetSection, new class_243(0.0, 0.0, 180.0), 20, SmoothMovementUtils.cubicSmoothing()));
      scene.idle(25);
      scene.effects().indicateRedstone(lever1Pos);
      scene.world().toggleRedstonePower(util.select().fromTo(magnet1Pos, lever1Pos));
      scene.idle(10);
      scene.effects().indicateRedstone(lever2Pos.method_10069(0, 0, 1));
      scene.world().toggleRedstonePower(util.select().fromTo(magnet2Pos, lever2Pos));
      scene.idle(10);
      m1 = class_243.method_24953(magnet1Pos).method_1031(-0.5, 0.0, 0.0);
      m2 = class_243.method_24953(magnet2Pos).method_1031(-1.0, 0.0, -0.5);
      bb1 = new class_238(m1, m1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.BLUE, bb1, bb1, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.BLUE, bb1, bb1.method_1012(-0.96, 0.0, 0.0), 20);
      bb2 = new class_238(m2, m2);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.RED, bb2, bb2, 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.RED, bb2, bb2.method_1012(0.0, 0.0, -0.96), 20);
      scene.idle(10);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(cart, new class_243(0.0, 0.0, -1.5), 30, SmoothMovementUtils.cubicSmoothing()));
      scene.addInstruction(CustomAnimateWorldSectionInstruction.rotate(cart, new class_243(0.0, -90.0, 0.0), 30, SmoothMovementUtils.cubicSmoothing()));
      scene.idle(15);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(cart, new class_243(1.5, 0.0, 0.0), 20, SmoothMovementUtils.cubicRise()));
      scene.idle(25);
      scene.overlay()
         .showText(50)
         .attachKeyFrame()
         .text("Attracting magnets attempt to align with each other")
         .pointAt(util.vector().topOf(magnet2Pos.method_10069(2, 0, 0)))
         .placeNearTarget();
      scene.idle(50);
   }
}
