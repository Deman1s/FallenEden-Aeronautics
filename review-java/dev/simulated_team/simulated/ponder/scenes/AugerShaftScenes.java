package dev.simulated_team.simulated.ponder.scenes;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.kinetics.simpleRelays.encased.EncasedCogwheelBlock;
import com.simibubi.create.content.logistics.funnel.AndesiteFunnelBlock;
import com.simibubi.create.content.logistics.funnel.BeltFunnelBlock;
import com.simibubi.create.content.logistics.funnel.BeltFunnelBlock.Shape;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.WorldInstructions;
import dev.simulated_team.simulated.content.blocks.auger_shaft.AugerCogBlock;
import dev.simulated_team.simulated.content.blocks.auger_shaft.AugerShaftBlock;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.ponder.instructions.AirflowAABBInstruction;
import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.EntityElement;
import net.createmod.ponder.api.scene.OverlayInstructions;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.createmod.ponder.api.scene.SelectionUtil;
import net.createmod.ponder.api.scene.VectorUtil;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2350.class_2351;

public class AugerShaftScenes {
   public static void augerShaftIntro(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      scene.title("auger_shaft_intro", "Using the Auger Shaft");
      scene.configureBasePlate(0, 0, 5);
      scene.showBasePlate();
      WorldInstructions world = scene.world();
      SelectionUtil select = util.select();
      OverlayInstructions overlay = scene.overlay();
      VectorUtil vector = util.vector();
      class_2338 augerCog = util.grid().at(2, 2, 3);
      Selection augerShafts = select.fromTo(2, 2, 1, 2, 2, 4);
      class_2338 inputFunnel = util.grid().at(2, 3, 1);
      class_2338 invalidFunnel = util.grid().at(2, 2, 0);
      class_2338 invalidSideFunnel = util.grid().at(1, 2, 3);
      Selection validFunnel = select.fromTo(1, 1, 4, 1, 2, 4);
      Selection smallCogs = select.fromTo(2, 1, 5, 2, 2, 5);
      class_2338 largeCog = util.grid().at(1, 0, 5);
      Selection andesiteCasing = select.fromTo(2, 1, 1, 2, 1, 4);
      world.setKineticSpeed(select.position(largeCog), 16.0F);
      world.setKineticSpeed(select.position(2, 1, 5), -32.0F);
      world.setKineticSpeed(select.position(2, 2, 5), 32.0F);
      world.setKineticSpeed(augerShafts, 32.0F);
      world.showSection(smallCogs, class_2350.field_11036);
      world.showSection(select.position(largeCog), class_2350.field_11036);
      world.showSection(andesiteCasing, class_2350.field_11036);
      scene.idle(5);
      world.showSection(augerShafts, class_2350.field_11033);
      scene.idle(10);
      world.showSection(select.position(inputFunnel), class_2350.field_11033);
      world.setBlock(
         inputFunnel, (class_2680)AllBlocks.ANDESITE_FUNNEL.getDefaultState().method_11657(AndesiteFunnelBlock.FACING, class_2350.field_11036), false
      );
      scene.idle(12);
      world.modifyBlock(new class_2338(2, 2, 1), s -> (class_2680)s.method_11657(AugerShaftBlock.UP, true), false);
      scene.idle(8);
      overlay.showText(80)
         .attachKeyFrame()
         .text("Powered Auger Shafts will transport items and extract them from actors")
         .placeNearTarget()
         .pointAt(vector.blockSurface(util.grid().at(2, 2, 2), class_2350.field_11039));

      for (int i = 0; i < 3; i++) {
         class_1799 stack = new class_1799(class_1802.field_27071);
         ElementLink<EntityElement> remove = world.createItemEntity(new class_243(2.5, 5.0, 1.5), class_243.field_1353, stack);
         scene.idle(9);
         world.modifyEntity(remove, class_1297::method_31472);
         scene.idle(10);
      }

      scene.idle(30);
      world.setBlock(inputFunnel, class_2246.field_10124.method_9564(), true);
      world.modifyBlock(new class_2338(2, 2, 1), s -> (class_2680)s.method_11657(AugerShaftBlock.UP, false), false);
      scene.idle(20);
      scene.addKeyframe();
      scene.overlay().showControls(vector.topOf(augerCog), Pointing.DOWN, 80).rightClick().withItem(AllItems.WRENCH.asStack());
      scene.idle(7);
      world.modifyBlock(augerCog.method_10095(), s -> (class_2680)s.method_11657(AugerShaftBlock.SECTION, AugerShaftBlock.BarrelSection.FRONT), false);
      world.modifyBlock(augerCog.method_10072(), s -> (class_2680)s.method_11657(AugerShaftBlock.SECTION, AugerShaftBlock.BarrelSection.SINGLE), false);
      world.setBlock(augerCog, (class_2680)SimBlocks.AUGER_COG.getDefaultState().method_11657(AugerCogBlock.AXIS, class_2351.field_11051), true);
      overlay.showText(80)
         .text("Using a Wrench, you can cycle between the Auger Shaft and Auger Cog")
         .placeNearTarget()
         .pointAt(vector.blockSurface(augerCog, class_2350.field_11036));
      scene.idle(100);
      scene.overlay().showControls(vector.topOf(augerCog.method_10095()), Pointing.DOWN, 80).rightClick().withItem(AllBlocks.INDUSTRIAL_IRON_BLOCK.asStack());
      scene.idle(7);
      world.modifyBlock(
         augerCog.method_10095(),
         s -> (class_2680)((class_2680)s.method_11657(AugerShaftBlock.SECTION, AugerShaftBlock.BarrelSection.FRONT))
            .method_11657(AugerShaftBlock.ENCASED, true),
         true
      );
      overlay.showText(80)
         .text("Using Industrial Iron Blocks, Auger Shafts can be encased")
         .placeNearTarget()
         .pointAt(vector.blockSurface(augerCog.method_10095(), class_2350.field_11036));
      scene.idle(100);
      class_243 augerCenter = new class_243(2.5, 2.5, 5.0);
      class_238 bb = new class_238(augerCenter, augerCenter).method_1009(0.5, 0.5, 0.0);
      scene.addInstruction(new AirflowAABBInstruction(PonderPalette.GREEN, bb.method_1012(0.0, 0.0, -4.0), 150, class_2350.field_11035, 0.75F, 1.5F));
      overlay.showText(60)
         .attachKeyFrame()
         .text("Item flow can be observed via the indicator on the Auger Cog...")
         .placeNearTarget()
         .pointAt(vector.blockSurface(augerCog, class_2350.field_11039));
      scene.idle(80);
      scene.overlay().showControls(new class_243(3.0, 2.5, 2.5), Pointing.RIGHT, 60).withItem(AllItems.GOGGLES.asStack());
      overlay.showText(60).text("...Or by inspecting the Auger while wearing Goggles").placeNearTarget().pointAt(new class_243(2.0, 2.5, 2.5));
      scene.idle(85);
      world.setBlock(
         invalidFunnel, (class_2680)AllBlocks.ANDESITE_FUNNEL.getDefaultState().method_11657(AndesiteFunnelBlock.FACING, class_2350.field_11043), false
      );
      world.setBlock(
         invalidSideFunnel,
         (class_2680)((class_2680)AllBlocks.ANDESITE_FUNNEL.getDefaultState().method_11657(AndesiteFunnelBlock.FACING, class_2350.field_11039))
            .method_11657(AndesiteFunnelBlock.EXTRACTING, true),
         false
      );
      world.setBlock(
         new class_2338(1, 2, 4),
         (class_2680)((class_2680)AllBlocks.ANDESITE_BELT_FUNNEL.getDefaultState().method_11657(BeltFunnelBlock.HORIZONTAL_FACING, class_2350.field_11039))
            .method_11657(BeltFunnelBlock.SHAPE, Shape.PUSHING),
         false
      );
      world.showSection(select.position(invalidFunnel), class_2350.field_11033);
      world.showSection(select.position(invalidSideFunnel), class_2350.field_11033);
      scene.idle(10);
      overlay.showOutlineWithText(select.position(invalidSideFunnel), 60)
         .attachKeyFrame()
         .colored(PonderPalette.RED)
         .text("Items cannot be inserted or extracted from the Auger Cog...")
         .pointAt(invalidSideFunnel.method_46558())
         .placeNearTarget();
      scene.idle(80);
      overlay.showOutlineWithText(select.position(invalidFunnel), 60)
         .colored(PonderPalette.RED)
         .text("...or either end of the Auger")
         .pointAt(invalidFunnel.method_46558())
         .placeNearTarget();
      scene.idle(80);
      world.showSection(validFunnel, class_2350.field_11033);
      scene.idle(12);
      world.modifyBlock(new class_2338(2, 2, 4), s -> (class_2680)s.method_11657(AugerShaftBlock.WEST, true), false);
      world.createItemOnBeltLike(new class_2338(1, 1, 4), class_2350.field_11034, new class_1799(class_1802.field_27071));
   }

   public static void augerShaftExtracting(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      scene.title("auger_shaft_extracting", "Extracting from Harvesting actors using the Auger Shaft");
      scene.configureBasePlate(0, 0, 7);
      scene.showBasePlate();
      WorldInstructions world = scene.world();
      SelectionUtil select = util.select();
      OverlayInstructions overlay = scene.overlay();
      VectorUtil vector = util.vector();
      class_2338 largeCog = util.grid().at(7, 0, 3);
      Selection kineticsShaft = select.fromTo(7, 1, 4, 4, 1, 3);
      Selection allCogs = select.fromTo(2, 1, 3, 4, 2, 3);
      Selection bottomActors = select.fromTo(2, 1, 2, 4, 1, 2);
      Selection allActors = select.fromTo(2, 1, 2, 4, 2, 2);
      Selection bottomAuger = select.fromTo(3, 1, 3, 3, 1, 5);
      Selection topAuger = select.fromTo(3, 2, 3, 3, 2, 5);
      Selection planks = select.fromTo(2, 1, 1, 4, 2, 1);
      Selection andesiteCasing = select.fromTo(3, 1, 4, 3, 1, 5);
      Selection funnel = select.fromTo(2, 1, 5, 2, 2, 5);
      world.setKineticSpeed(bottomAuger, 0.0F);
      world.showSection(bottomAuger, class_2350.field_11033);
      scene.idle(15);
      world.showSection(bottomActors, class_2350.field_11033);
      overlay.showText(180)
         .attachKeyFrame()
         .text("Auger Shafts collect materials from Harvesting actors")
         .placeNearTarget()
         .pointAt(vector.blockSurface(new class_2338(2, 1, 2), class_2350.field_11039));
      scene.idle(20);
      class_2680[] states = new class_2680[]{
         AllBlocks.MECHANICAL_HARVESTER.getDefaultState(), AllBlocks.MECHANICAL_SAW.getDefaultState(), AllBlocks.MECHANICAL_DRILL.getDefaultState()
      };

      for (class_2680 state : states) {
         scene.idle(20);
         world.hideSection(bottomActors, class_2350.field_11034);
         scene.idle(20);
         world.setBlocks(bottomActors, state, false);
         world.showSection(bottomActors, class_2350.field_11034);
      }

      scene.idle(40);
      world.hideSection(bottomActors, class_2350.field_11036);
      world.hideSection(bottomAuger, class_2350.field_11036);
      scene.idle(20);
      world.setBlock(
         new class_2338(3, 1, 3),
         (class_2680)AllBlocks.ANDESITE_ENCASED_COGWHEEL.getDefaultState().method_11657(EncasedCogwheelBlock.AXIS, class_2351.field_11051),
         false
      );
      world.setBlocks(andesiteCasing, AllBlocks.ANDESITE_CASING.getDefaultState(), false);
      world.setKineticSpeed(select.position(3, 1, 3), -32.0F);
      world.setKineticSpeed(select.position(3, 1, 4), -32.0F);
      world.setKineticSpeed(select.position(2, 1, 2), 32.0F);
      world.setKineticSpeed(select.position(3, 1, 2), -32.0F);
      world.setKineticSpeed(select.position(4, 1, 2), 32.0F);
      world.showSection(andesiteCasing, class_2350.field_11033);
      world.showSection(topAuger, class_2350.field_11033);
      world.showSection(allActors, class_2350.field_11033);
      world.showSection(select.position(largeCog), class_2350.field_11033);
      world.showSection(kineticsShaft, class_2350.field_11033);
      world.showSection(allCogs, class_2350.field_11033);
      scene.idle(20);
      class_238 bb = new class_238(3.0, 2.0, 3.0, 4.0, 3.0, 3.0);
      overlay.chaseBoundingBoxOutline(PonderPalette.INPUT, bb, bb.method_1012(0.0, 0.0, 0.0), 5);
      overlay.chaseBoundingBoxOutline(PonderPalette.INPUT, bb, bb.method_1012(0.0, 0.0, -1.0), 15);
      scene.idle(15);
      overlay.chaseBoundingBoxOutline(PonderPalette.INPUT, bb, bb.method_1009(1.0, 0.0, 0.0).method_1012(0.0, -1.0, -1.0), 70);
      overlay.showText(70)
         .attachKeyFrame()
         .text("All horizontally connected actors are included")
         .placeNearTarget()
         .pointAt(vector.blockSurface(new class_2338(2, 2, 2), class_2350.field_11039));
      scene.idle(80);
      scene.rotateCameraY(-90.0F);
      scene.idle(30);
      world.showSection(planks, class_2350.field_11033);
      scene.idle(30);
      class_2338 p1 = util.grid().at(2, 1, 1);
      class_2338 p2 = util.grid().at(3, 1, 1);
      class_2338 p3 = util.grid().at(4, 1, 1);
      class_2338 p4 = util.grid().at(2, 2, 1);
      class_2338 p5 = util.grid().at(3, 2, 1);
      class_2338 p6 = util.grid().at(4, 2, 1);

      for (int i = 0; i < 10; i++) {
         scene.idle(10);
         world.incrementBlockBreakingProgress(p1);
         world.incrementBlockBreakingProgress(p2);
         world.incrementBlockBreakingProgress(p3);
         world.incrementBlockBreakingProgress(p4);
         world.incrementBlockBreakingProgress(p5);
         world.incrementBlockBreakingProgress(p6);
         if (i == 1) {
            overlay.showText(70)
               .attachKeyFrame()
               .colored(PonderPalette.INPUT)
               .text("When a connected actor breaks a block...")
               .placeNearTarget()
               .pointAt(vector.blockSurface(new class_2338(3, 2, 2), class_2350.field_11036));
         }
      }

      scene.idle(10);
      scene.addInstruction(new AirflowAABBInstruction(PonderPalette.GREEN, bb.method_1012(0.0, 0.0, 3.0), 110, class_2350.field_11035, 0.75F, 1.5F));
      scene.idle(40);
      overlay.showText(70)
         .colored(PonderPalette.OUTPUT)
         .text("...its items are automatically collected")
         .placeNearTarget()
         .pointAt(vector.blockSurface(new class_2338(3, 2, 4), class_2350.field_11034));
      scene.idle(70);
      world.setBlock(
         new class_2338(2, 2, 5),
         (class_2680)((class_2680)AllBlocks.ANDESITE_BELT_FUNNEL.getDefaultState().method_11657(BeltFunnelBlock.HORIZONTAL_FACING, class_2350.field_11039))
            .method_11657(BeltFunnelBlock.SHAPE, Shape.PUSHING),
         false
      );
      world.showSection(funnel, class_2350.field_11033);
      scene.idle(12);
      world.modifyBlock(new class_2338(3, 2, 5), s -> (class_2680)s.method_11657(AugerShaftBlock.WEST, true), false);
      world.createItemOnBeltLike(new class_2338(2, 1, 5), class_2350.field_11034, new class_1799(class_1802.field_8118));
   }
}
