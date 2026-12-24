package dev.simulated_team.simulated.ponder.scenes;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.kinetics.simpleRelays.CogWheelBlock;
import com.simibubi.create.content.redstone.analogLever.AnalogLeverBlockEntity;
import com.simibubi.create.content.redstone.nixieTube.NixieTubeBlockEntity;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.EffectInstructions;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.SpecialInstructions;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.WorldInstructions;
import dev.simulated_team.simulated.content.blocks.analog_transmission.AnalogTransmissionBlockEntity;
import dev.simulated_team.simulated.content.blocks.directional_gearshift.DirectionalGearshiftBlock;
import dev.simulated_team.simulated.content.blocks.portable_engine.PortableEngineBlockEntity;
import dev.simulated_team.simulated.content.blocks.steering_wheel.SteeringWheelBlockEntity;
import dev.simulated_team.simulated.content.blocks.torsion_spring.TorsionSpringBlockEntity;
import dev.simulated_team.simulated.ponder.SmoothMovementUtils;
import dev.simulated_team.simulated.ponder.instructions.CustomAnimateWorldSectionInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomToggleBaseShadowInstruction;
import dev.simulated_team.simulated.ponder.instructions.PullTheAssemblerKronkInstruction;
import dev.simulated_team.simulated.ponder.instructions.RedstoneSignalInstruction;
import dev.simulated_team.simulated.ponder.instructions.SimAnimateBEInstruction;
import dev.simulated_team.simulated.service.SimItemService;
import net.createmod.catnip.math.Pointing;
import net.createmod.catnip.outliner.Outliner;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.ParrotElement;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.element.ParrotPose.FacePointOfInterestPose;
import net.createmod.ponder.api.scene.OverlayInstructions;
import net.createmod.ponder.api.scene.PositionUtil;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.createmod.ponder.api.scene.SelectionUtil;
import net.createmod.ponder.api.scene.VectorUtil;
import net.createmod.ponder.foundation.instruction.RotateSceneInstruction;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2363;
import net.minecraft.class_238;
import net.minecraft.class_2388;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2457;
import net.minecraft.class_2680;
import net.minecraft.class_2350.class_2351;

public class KineticScenes {
   public static void portableEngine(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SelectionUtil select = util.select();
      OverlayInstructions overlay = scene.overlay();
      EffectInstructions effects = scene.effects();
      VectorUtil vector = util.vector();
      scene.title("portable_engine", "Generating Rotational Force using the Portable Engine");
      scene.configureBasePlate(0, 0, 5);
      class_2338 enginePos = util.grid().at(2, 2, 1);
      class_2338 shaftPos = util.grid().at(2, 2, 2);
      class_243 textPos = vector.centerOf(enginePos);
      scene.world().modifyBlockEntity(enginePos, PortableEngineBlockEntity.class, be -> {
         be.openHatchOverride = true;
         be.hatchOpenTime = 1.0F;
         be.lastHatchOpenTime = 1.0F;
      });
      world.showSection(select.layer(0), class_2350.field_11036);
      scene.idle(10);
      world.showSection(select.fromTo(2, 1, 1, 2, 2, 3), class_2350.field_11033);
      scene.idle(10);
      overlay.showText(80).attachKeyFrame().placeNearTarget().pointAt(textPos).text("The Portable Engine generates rotational force by burning fuel");
      scene.idle(35);
      overlay.showControls(textPos, Pointing.DOWN, 30).withItem(class_1802.field_8713.method_7854());
      world.cycleBlockProperty(enginePos, class_2363.field_11105);
      world.modifyBlockEntity(enginePos, PortableEngineBlockEntity.class, be -> {
         be.setCurrentBurnTime(SimItemService.INSTANCE.getBurnTime(class_1802.field_8713.method_7854()));
         be.openHatchOverride = false;
      });
      world.setKineticSpeed(select.fromTo(2, 2, 1, 2, 2, 3), -32.0F);
      effects.rotationDirectionIndicator(shaftPos);
      effects.emitParticles(vector.of(2.5, 2.2, 0.9), effects.simpleParticleEmitter(class_2398.field_11239, class_243.field_1353), 3.0F, 1);
      scene.idle(70);
      scene.addKeyframe();
      class_243 configBox = new class_243(2.5, 2.75, 1.6);
      class_238 bb = new class_238(2.4, 2.75, 1.5, 2.6, 2.75, 1.7);
      overlay.chaseBoundingBoxOutline(PonderPalette.WHITE, bb, bb, 60);
      overlay.showText(60).placeNearTarget().pointAt(configBox).text("It can be configured to run in either direction.");
      scene.idle(40);
      overlay.showControls(configBox, Pointing.DOWN, 20).rightClick();
      scene.idle(10);
      world.multiplyKineticSpeed(select.fromTo(2, 2, 1, 2, 2, 3), -1.0F);
      effects.rotationDirectionIndicator(shaftPos);
      scene.idle(40);
      world.hideSection(select.position(shaftPos), class_2350.field_11033);
      scene.idle(15);
      class_2680 cogState = AllBlocks.COGWHEEL.getDefaultState();
      world.setBlock(shaftPos, (class_2680)cogState.method_11657(CogWheelBlock.AXIS, class_2351.field_11051), false);
      world.showSection(select.position(shaftPos).add(select.fromTo(0, 1, 1, 1, 2, 2)), class_2350.field_11033);
      world.setKineticSpeed(select.fromTo(0, 1, 1, 1, 2, 2), -16.0F);
      scene.idle(20);
      overlay.showText(80).attachKeyFrame().placeNearTarget().pointAt(vector.topOf(new class_2338(0, 1, 1))).text("Fuel can be inserted by automated means");
      class_1799 stack = class_1802.field_8665.method_7854();
      world.createItemOnBelt(new class_2338(0, 1, 1), class_2350.field_11039, stack);
      scene.idle(10);

      for (int i = 0; i < 2; i++) {
         scene.idle(24);
         if (i < 1) {
            world.createItemOnBelt(new class_2338(0, 1, 1), class_2350.field_11039, stack);
         }

         scene.idle(10);
         world.removeItemsFromBelt(util.grid().at(1, 1, 1));
         world.flapFunnel(util.grid().at(1, 2, 1), false);
      }

      scene.idle(20);
      overlay.showText(80)
         .attachKeyFrame()
         .placeNearTarget()
         .pointAt(textPos)
         .text("Using a Blaze Cake, the Portable Engine can be superheated for additional power output");
      scene.idle(10);
      world.modifyBlockEntity(enginePos, PortableEngineBlockEntity.class, be -> be.openHatchOverride = true);
      scene.idle(10);
      overlay.showControls(textPos, Pointing.DOWN, 30).withItem(AllItems.BLAZE_CAKE.asStack());
      world.modifyBlockEntity(enginePos, PortableEngineBlockEntity.class, be -> {
         be.setCurrentBurnTime(SimItemService.INSTANCE.getBurnTime(AllItems.BLAZE_CAKE.asStack()));
         be.setSuperHeated(true);
         be.openHatchOverride = false;
      });
      scene.idle(3);
      effects.rotationDirectionIndicator(shaftPos);
      effects.emitParticles(vector.of(2.5, 2.2, 0.9), effects.simpleParticleEmitter(class_2398.field_11239, class_243.field_1353), 3.0F, 1);
      world.multiplyKineticSpeed(select.everywhere(), 2.0F);
      scene.idle(10);
   }

   public static void directionalGearshift(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SelectionUtil select = util.select();
      scene.title("directional_gearshift", "Controlling rotational direction using Directional Gearshift");
      scene.configureBasePlate(0, 0, 5);
      world.showSection(select.layer(0), class_2350.field_11036);
      class_2338 rightLeverPos = new class_2338(3, 1, 0);
      class_2338 leftLeverPos = new class_2338(3, 1, 4);
      Selection rightLever = select.fromTo(rightLeverPos, rightLeverPos.method_10072());
      Selection leftLever = select.fromTo(leftLeverPos, leftLeverPos.method_10095());
      world.showSection(rightLever, class_2350.field_11036);
      world.showSection(leftLever, class_2350.field_11036);
      scene.idle(10);
      class_2338 backCogSmall = new class_2338(5, 1, 2);
      class_2338 frontCogSmall = new class_2338(1, 1, 2);
      class_2338 dirGearshift = new class_2338(3, 1, 2);
      world.showSection(select.position(backCogSmall), class_2350.field_11033);
      scene.idle(5);
      world.showSection(select.position(backCogSmall.method_10067()), class_2350.field_11033);
      scene.idle(5);
      ElementLink<WorldSectionElement> dirGearshiftElement = world.showIndependentSection(select.position(dirGearshift), class_2350.field_11033);
      scene.idle(5);
      world.showSection(select.position(dirGearshift.method_10067()), class_2350.field_11033);
      scene.idle(5);
      world.showSection(select.position(dirGearshift.method_10088(2)), class_2350.field_11033);
      scene.idle(10);
      scene.overlay()
         .showText(60)
         .text("Unpowered Directional Gearshifts do not relay rotational power")
         .colored(PonderPalette.RED)
         .pointAt(util.vector().topOf(dirGearshift))
         .placeNearTarget()
         .attachKeyFrame();
      scene.idle(70);
      Selection beyondDirGearshift = select.fromTo(dirGearshift.method_10067(), dirGearshift.method_10088(2));
      world.toggleRedstonePower(rightLever);
      scene.effects().indicateRedstone(rightLeverPos);
      world.cycleBlockProperty(dirGearshift, DirectionalGearshiftBlock.LEFT_POWERED);
      world.modifyKineticSpeed(beyondDirGearshift, f -> 32.0F);
      scene.effects().rotationDirectionIndicator(backCogSmall);
      scene.effects().rotationDirectionIndicator(frontCogSmall);
      scene.idle(30);
      scene.overlay()
         .showText(80)
         .text("When the straight side is powered, it will relay rotation")
         .pointAt(util.vector().topOf(dirGearshift))
         .placeNearTarget()
         .attachKeyFrame();
      scene.idle(90);
      world.toggleRedstonePower(rightLever);
      scene.effects().indicateRedstone(rightLeverPos);
      world.cycleBlockProperty(dirGearshift, DirectionalGearshiftBlock.LEFT_POWERED);
      world.modifyKineticSpeed(beyondDirGearshift, f -> 0.0F);
      scene.idle(10);
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(dirGearshiftElement, new class_243(0.0, 0.5, 0.0), 20, SmoothMovementUtils.quadraticJump())
      );
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(dirGearshiftElement, new class_243(-180.0, 0.0, 0.0), 20, SmoothMovementUtils.cubicSmoothing())
      );
      scene.idle(40);
      world.toggleRedstonePower(rightLever);
      scene.effects().indicateRedstone(rightLeverPos);
      world.cycleBlockProperty(dirGearshift, DirectionalGearshiftBlock.RIGHT_POWERED);
      world.modifyKineticSpeed(beyondDirGearshift, f -> -32.0F);
      scene.effects().rotationDirectionIndicator(backCogSmall);
      scene.effects().rotationDirectionIndicator(frontCogSmall);
      scene.idle(30);
      scene.overlay()
         .showText(80)
         .text("When the reverse side is powered, it will reverse rotation")
         .pointAt(util.vector().topOf(dirGearshift))
         .placeNearTarget()
         .attachKeyFrame();
      scene.idle(90);
      world.toggleRedstonePower(leftLever);
      scene.effects().indicateRedstone(leftLeverPos);
      world.cycleBlockProperty(dirGearshift, DirectionalGearshiftBlock.LEFT_POWERED);
      world.modifyKineticSpeed(beyondDirGearshift, f -> 0.0F);
      scene.idle(30);
      scene.overlay()
         .showText(80)
         .text("When both sides are powered, it will stop relaying rotation")
         .colored(PonderPalette.RED)
         .pointAt(util.vector().topOf(dirGearshift))
         .placeNearTarget()
         .attachKeyFrame();
      scene.idle(90);
      world.toggleRedstonePower(rightLever);
      scene.effects().indicateRedstone(rightLeverPos);
      world.cycleBlockProperty(dirGearshift, DirectionalGearshiftBlock.RIGHT_POWERED);
      world.modifyKineticSpeed(beyondDirGearshift, f -> 32.0F);
      scene.effects().rotationDirectionIndicator(backCogSmall);
      scene.effects().rotationDirectionIndicator(frontCogSmall);
      scene.markAsFinished();
   }

   public static void analogTransmission(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SpecialInstructions special = scene.special();
      EffectInstructions effects = scene.effects();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      VectorUtil vector = util.vector();
      scene.title("analog_transmission", "Controlling rotational speed using Analog Transmission");
      scene.configureBasePlate(0, 0, 5);
      world.showSection(select.fromTo(0, 0, 0, 5, 0, 4), class_2350.field_11036);
      class_2338 analogLeverPos = new class_2338(2, 1, 0);
      class_2338 redstonePos = new class_2338(2, 1, 1);
      class_2338 transmissionPos = new class_2338(2, 1, 2);
      class_2338 bottomGauge = new class_2338(0, 1, 2);
      class_2338 topGauge = new class_2338(0, 2, 2);
      ElementLink<WorldSectionElement> redstoneSection = world.showIndependentSection(select.position(redstonePos), class_2350.field_11036);
      ElementLink<WorldSectionElement> analogLeverSection = world.showIndependentSection(select.position(analogLeverPos), class_2350.field_11036);
      scene.idle(8);

      for (int i = 5; i >= 2; i--) {
         scene.idle(3);
         world.showSection(select.position(i, 1, 2), class_2350.field_11033);
      }

      scene.idle(10);
      world.showSection(select.position(transmissionPos.method_10084()), class_2350.field_11033);
      scene.idle(5);
      overlay.showText(60)
         .text("Unpowered Analog Transmissions behave exactly like Encased Cogwheels")
         .attachKeyFrame()
         .placeNearTarget()
         .pointAt(vector.blockSurface(transmissionPos, class_2350.field_11043));
      scene.idle(60);
      world.showSection(select.fromTo(0, 1, 2, 1, 2, 3), class_2350.field_11034);
      scene.idle(10);
      overlay.showText(50)
         .sharedText("rpm16")
         .colored(PonderPalette.MEDIUM)
         .placeNearTarget()
         .pointAt(vector.blockSurface(bottomGauge, class_2350.field_11043));
      scene.idle(5);
      overlay.showText(50).sharedText("rpm16").colored(PonderPalette.MEDIUM).placeNearTarget().pointAt(vector.blockSurface(topGauge, class_2350.field_11043));
      scene.idle(60);
      effects.indicateRedstone(analogLeverPos);
      world.toggleRedstonePower(select.position(transmissionPos));
      world.modifyBlock(redstonePos, s -> (class_2680)s.method_11657(class_2457.field_11432, 5), false);
      world.modifyBlockEntityNBT(select.position(analogLeverPos), AnalogLeverBlockEntity.class, nbt -> nbt.method_10569("State", 5));
      world.modifyBlockEntityNBT(
         select.position(transmissionPos), AnalogTransmissionBlockEntity.class, nbt -> nbt.method_10562("ExtraCogwheel").method_10548("Speed", 20.0F)
      );
      world.setKineticSpeed(select.fromTo(0, 2, 2, 2, 2, 2), -20.0F);
      scene.idle(10);
      overlay.showText(60)
         .text("Analog redstone inputs slows down the cogwheel relative to the shaft")
         .attachKeyFrame()
         .placeNearTarget()
         .pointAt(vector.blockSurface(transmissionPos, class_2350.field_11043));
      scene.idle(70);
      overlay.showText(50)
         .sharedText("rpm16")
         .colored(PonderPalette.MEDIUM)
         .placeNearTarget()
         .pointAt(vector.blockSurface(bottomGauge, class_2350.field_11043));
      scene.idle(5);
      overlay.showText(50).text("10 RPM").colored(PonderPalette.SLOW).placeNearTarget().pointAt(vector.blockSurface(topGauge, class_2350.field_11043));
      scene.idle(60);
      effects.indicateRedstone(analogLeverPos);
      world.modifyBlock(redstonePos, s -> (class_2680)s.method_11657(class_2457.field_11432, 11), false);
      world.modifyBlockEntityNBT(select.position(analogLeverPos), AnalogTransmissionBlockEntity.class, nbt -> nbt.method_10569("State", 11));
      world.modifyBlockEntityNBT(
         select.position(transmissionPos), AnalogTransmissionBlockEntity.class, nbt -> nbt.method_10562("ExtraCogwheel").method_10548("Speed", 8.0F)
      );
      world.setKineticSpeed(select.fromTo(0, 2, 2, 2, 2, 2), -8.0F);
      scene.idle(10);
      overlay.showText(60)
         .text("Higher signal strengths results in larger gear ratios")
         .attachKeyFrame()
         .placeNearTarget()
         .pointAt(vector.blockSurface(transmissionPos, class_2350.field_11043));
      scene.idle(70);
      overlay.showText(50)
         .sharedText("rpm16")
         .colored(PonderPalette.MEDIUM)
         .placeNearTarget()
         .pointAt(vector.blockSurface(bottomGauge, class_2350.field_11043));
      scene.idle(5);
      overlay.showText(50).text("4 RPM").colored(PonderPalette.SLOW).placeNearTarget().pointAt(vector.blockSurface(topGauge, class_2350.field_11043));
      scene.idle(60);
      world.toggleRedstonePower(select.position(transmissionPos));
      world.modifyBlock(redstonePos, s -> (class_2680)s.method_11657(class_2457.field_11432, 0), false);
      world.modifyBlockEntityNBT(select.position(analogLeverPos), AnalogLeverBlockEntity.class, nbt -> nbt.method_10569("State", 0));
      world.modifyBlockEntityNBT(
         select.position(transmissionPos), AnalogTransmissionBlockEntity.class, nbt -> nbt.method_10562("ExtraCogwheel").method_10548("Speed", 0.0F)
      );
      world.setKineticSpeed(select.fromTo(0, 1, 2, 2, 2, 2), 0.0F);
      ElementLink<WorldSectionElement> transmissionSection = world.makeSectionIndependent(select.fromTo(transmissionPos, transmissionPos.method_10084()));
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(transmissionSection, new class_243(0.0, 0.5, 0.0), 20, SmoothMovementUtils.quadraticJump())
      );
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(transmissionSection, new class_243(180.0, 0.0, 0.0), 20, SmoothMovementUtils.quinticSmoothing())
      );
      scene.idle(20);
      world.moveSection(transmissionSection, new class_243(0.0, -2.5, 0.0), 0);
      class_2338 newTransmissionPos = new class_2338(0, 2, 0);
      ElementLink<WorldSectionElement> newTransmissionSection = world.showIndependentSectionImmediately(
         select.fromTo(newTransmissionPos, newTransmissionPos.method_10074())
      );
      world.moveSection(newTransmissionSection, new class_243(2.0, 0.0, 2.0), 0);
      world.setKineticSpeed(select.fromTo(0, 2, 2, 1, 2, 2), -32.0F);
      world.setKineticSpeed(select.fromTo(0, 1, 2, 1, 1, 2), 32.0F);
      scene.idle(10);
      world.moveSection(redstoneSection, new class_243(0.0, 1.0, 0.0), 10);
      world.moveSection(analogLeverSection, new class_243(0.0, 1.0, 0.0), 10);
      scene.idle(10);
      ElementLink<WorldSectionElement> casingSection = world.showIndependentSection(select.fromTo(3, 1, 0, 3, 1, 1), class_2350.field_11039);
      world.moveSection(casingSection, new class_243(-1.0, 0.0, 0.0), 0);
      scene.idle(20);
      effects.indicateRedstone(analogLeverPos.method_10084());
      world.toggleRedstonePower(select.position(newTransmissionPos));
      world.modifyBlock(redstonePos, s -> (class_2680)s.method_11657(class_2457.field_11432, 11), false);
      world.modifyBlockEntityNBT(select.position(analogLeverPos), AnalogLeverBlockEntity.class, nbt -> nbt.method_10569("State", 11));
      world.setKineticSpeed(select.fromTo(0, 2, 2, 1, 2, 2), -128.0F);
      world.setKineticSpeed(select.position(newTransmissionPos), -128.0F);
      scene.idle(10);
      overlay.showText(60)
         .text("When the Transmission gets its input through the cogwheel, the shaft speeds up instead")
         .attachKeyFrame()
         .placeNearTarget()
         .pointAt(vector.blockSurface(transmissionPos.method_10084(), class_2350.field_11043));
      scene.idle(70);
      overlay.showText(50)
         .sharedText("rpm16")
         .colored(PonderPalette.MEDIUM)
         .placeNearTarget()
         .pointAt(vector.blockSurface(bottomGauge, class_2350.field_11043));
      scene.idle(5);
      overlay.showText(50).text("64 RPM").colored(PonderPalette.FAST).placeNearTarget().pointAt(vector.blockSurface(topGauge, class_2350.field_11043));
      scene.idle(60);
      world.toggleRedstonePower(select.position(newTransmissionPos));
      world.modifyBlock(redstonePos, s -> (class_2680)s.method_11657(class_2457.field_11432, 0), false);
      world.modifyBlockEntityNBT(select.position(analogLeverPos), AnalogLeverBlockEntity.class, nbt -> nbt.method_10569("State", 0));
      world.setKineticSpeed(select.fromTo(0, 2, 2, 1, 2, 2), -32.0F);
      world.setKineticSpeed(select.position(newTransmissionPos), -32.0F);
      scene.idle(5);
      world.hideIndependentSection(casingSection, class_2350.field_11034);
      scene.idle(20);
      world.moveSection(redstoneSection, new class_243(0.0, -1.0, 0.0), 10);
      world.moveSection(analogLeverSection, new class_243(0.0, -1.0, 0.0), 10);
      scene.idle(15);
      world.setKineticSpeed(select.fromTo(0, 1, 2, 1, 2, 2), 0.0F);
      world.moveSection(newTransmissionSection, new class_243(0.0, -2.5, 0.0), 0);
      world.moveSection(transmissionSection, new class_243(0.0, 2.5, 0.0), 0);
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(transmissionSection, new class_243(0.0, 0.5, 0.0), 20, SmoothMovementUtils.quadraticJump())
      );
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.rotate(transmissionSection, new class_243(180.0, 0.0, 0.0), 20, SmoothMovementUtils.quinticSmoothing())
      );
      scene.idle(20);
      world.setKineticSpeed(select.fromTo(0, 1, 2, 2, 1, 2), 32.0F);
      world.setKineticSpeed(select.fromTo(0, 2, 2, 2, 2, 2), -32.0F);
      world.modifyBlockEntityNBT(
         select.position(transmissionPos), AnalogTransmissionBlockEntity.class, nbt -> nbt.method_10562("ExtraCogwheel").method_10548("Speed", 32.0F)
      );
      scene.idle(10);
      world.hideIndependentSection(analogLeverSection, class_2350.field_11036);
      scene.idle(20);
      ElementLink<WorldSectionElement> leverSection = world.showIndependentSection(select.position(analogLeverPos.method_10067()), class_2350.field_11033);
      world.moveSection(leverSection, new class_243(1.0, 0.0, 0.0), 0);
      scene.idle(20);
      effects.indicateRedstone(analogLeverPos);
      world.toggleRedstonePower(select.fromTo(1, 1, 0, 2, 1, 2));
      world.modifyBlockEntityNBT(
         select.position(transmissionPos), AnalogTransmissionBlockEntity.class, nbt -> nbt.method_10562("ExtraCogwheel").method_10548("Speed", 0.0F)
      );
      world.setKineticSpeed(select.fromTo(0, 2, 2, 2, 2, 2), 0.0F);
      scene.idle(20);
      overlay.showText(60)
         .text("At full signal input or breaking speeds, the shaft and cogwheel disconnect...")
         .attachKeyFrame()
         .placeNearTarget()
         .pointAt(vector.blockSurface(transmissionPos, class_2350.field_11043));
      scene.idle(70);
      Selection sideInput = select.fromTo(2, 1, 3, 4, 1, 5).add(select.position(4, 0, 5));
      world.showSection(sideInput, class_2350.field_11043);
      world.modifyKineticSpeed(sideInput, x -> x * -2.0F);
      scene.idle(8);
      world.modifyBlockEntityNBT(
         select.position(transmissionPos), AnalogTransmissionBlockEntity.class, nbt -> nbt.method_10562("ExtraCogwheel").method_10548("Speed", -64.0F)
      );
      world.setKineticSpeed(select.fromTo(0, 2, 2, 2, 2, 2), 64.0F);
      scene.idle(20);
      overlay.showText(60)
         .text("...and can then rotate independently of each other")
         .attachKeyFrame()
         .placeNearTarget()
         .pointAt(vector.blockSurface(transmissionPos, class_2350.field_11043));
      scene.idle(60);
   }

   public static void steeringWheelIntro(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      EffectInstructions effects = scene.effects();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      VectorUtil vector = util.vector();
      PositionUtil grid = util.grid();
      scene.title("steering_wheel_intro", "Using the Steering Wheel");
      scene.configureBasePlate(0, 0, 5);
      scene.showBasePlate();
      class_2338 steeringWheelPos = grid.at(2, 2, 2);
      Selection steeringWheel = select.fromTo(2, 2, 1, 2, 2, 2);
      Selection rudderKinetics = select.fromTo(2, 1, 2, 2, 1, 3);
      class_2338 rudderBearing = grid.at(2, 2, 3);
      Selection rudderSails = select.fromTo(2, 3, 2, 2, 5, 4);
      scene.idle(5);
      world.showSection(rudderKinetics, class_2350.field_11033);
      scene.idle(10);
      world.showSection(select.position(steeringWheelPos), class_2350.field_11033);
      scene.idle(20);
      overlay.showText(60)
         .text("Steering Wheels provide precise rotational output")
         .placeNearTarget()
         .pointAt(vector.centerOf(steeringWheelPos).method_1031(0.0, 0.0, 0.1));
      scene.idle(80);
      overlay.showText(60)
         .text("Hold right click to grab the wheel...")
         .placeNearTarget()
         .pointAt(vector.centerOf(steeringWheelPos).method_1031(0.0, 0.0, 0.1))
         .attachKeyFrame();
      overlay.showControls(vector.topOf(steeringWheelPos).method_1031(0.0, 0.25, -0.5), Pointing.DOWN, 40).rightClick();
      scene.idle(80);
      overlay.showText(60).text("...and move the mouse to rotate").placeNearTarget().pointAt(vector.centerOf(steeringWheelPos).method_1031(0.25, 0.0, 0.1));
      world.setKineticSpeed(select.everywhere(), 16.0F);
      effects.rotationDirectionIndicator(steeringWheelPos);
      scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, -60.0F, 50));
      scene.idle(60);
      world.setKineticSpeed(select.everywhere(), 0.0F);
      scene.idle(40);
      overlay.showText(80)
         .text("Sneaking while turning the wheel snaps to 45° intervals")
         .placeNearTarget()
         .colored(PonderPalette.BLUE)
         .pointAt(vector.centerOf(steeringWheelPos).method_1031(0.25, 0.0, 0.1))
         .attachKeyFrame();
      scene.idle(20);
      world.setKineticSpeed(select.everywhere(), -16.0F);
      scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, 15.0F, 2));
      scene.idle(15);
      scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, 45.0F, 2));
      scene.idle(15);
      scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, 45.0F, 2));
      scene.idle(15);
      world.setKineticSpeed(select.everywhere(), 16.0F);
      scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, -45.0F, 2));
      scene.idle(15);
      world.setKineticSpeed(select.everywhere(), 0.0F);
      scene.idle(20);
      world.showSection(select.position(rudderBearing), class_2350.field_11043);
      ElementLink<WorldSectionElement> rudder = world.showIndependentSection(rudderSails, class_2350.field_11043);
      scene.idle(40);
      overlay.showText(80)
         .text("The maximum turning angle can be configured using the value panel")
         .placeNearTarget()
         .pointAt(vector.topOf(steeringWheelPos))
         .attachKeyFrame();
      scene.overlay().showControls(vector.topOf(steeringWheelPos), Pointing.DOWN, 60).rightClick();
      overlay.showScrollInput(vector.topOf(steeringWheelPos), class_2350.field_11036, 60);
      scene.idle(90);
      world.setKineticSpeed(steeringWheel, -16.0F);
      world.setKineticSpeed(rudderKinetics, 16.0F);
      effects.rotationDirectionIndicator(steeringWheelPos);
      world.rotateBearing(rudderBearing, 30.0F, 12);
      world.rotateSection(rudder, 0.0, 30.0, 0.0, 12);
      scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, -30.0F, 10));
      scene.idle(12);
      world.setKineticSpeed(steeringWheel, 0.0F);
      world.setKineticSpeed(rudderKinetics, 0.0F);
      scene.idle(30);
      world.setKineticSpeed(steeringWheel, 16.0F);
      world.setKineticSpeed(rudderKinetics, -16.0F);
      effects.rotationDirectionIndicator(steeringWheelPos);
      world.rotateBearing(rudderBearing, -60.0F, 24);
      world.rotateSection(rudder, 0.0, -60.0, 0.0, 24);
      scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, 60.0F, 20));
      scene.idle(24);
      world.setKineticSpeed(steeringWheel, 0.0F);
      world.setKineticSpeed(rudderKinetics, 0.0F);
      scene.idle(10);
      overlay.showText(60)
         .text("Mind that Bearings have to be specifically told not to disassemble")
         .placeNearTarget()
         .pointAt(vector.blockSurface(rudderBearing, class_2350.field_11039).method_1023(0.125, 0.125, 0.0));
      overlay.showFilterSlotInput(vector.blockSurface(rudderBearing, class_2350.field_11039).method_1023(0.0, 0.125, 0.0), class_2350.field_11034, 80);
      scene.idle(90);
      class_1799 crimsonPlanks = new class_1799(class_1802.field_22031);
      scene.overlay().showControls(util.vector().topOf(steeringWheelPos).method_1031(0.0, 0.25, -0.5), Pointing.DOWN, 20).rightClick().withItem(crimsonPlanks);
      scene.idle(7);
      scene.world().modifyBlockEntity(steeringWheelPos, SteeringWheelBlockEntity.class, be -> be.applyMaterialIfValid(crimsonPlanks));
      scene.effects()
         .emitParticles(
            util.vector().topOf(steeringWheelPos).method_1031(0.0, -0.25, 0.0),
            scene.effects()
               .particleEmitterWithinBlockSpace(new class_2388(class_2398.field_11217, class_2246.field_22126.method_9564()), util.vector().of(0.0, 0.0, 0.0)),
            25.0F,
            1
         );
      scene.overlay()
         .showText(50)
         .text("Use wood planks on the wheel to change its appearance")
         .colored(PonderPalette.BLUE)
         .placeNearTarget()
         .pointAt(util.vector().centerOf(steeringWheelPos).method_1031(0.0, 0.0, 0.1))
         .attachKeyFrame();
      scene.idle(40);
      class_1799 birchPlanks = new class_1799(class_1802.field_8191);
      scene.overlay().showControls(util.vector().topOf(steeringWheelPos).method_1031(0.0, 0.25, -0.5), Pointing.DOWN, 20).rightClick().withItem(birchPlanks);
      scene.idle(7);
      scene.world().modifyBlockEntity(steeringWheelPos, SteeringWheelBlockEntity.class, be -> be.applyMaterialIfValid(birchPlanks));
      scene.effects()
         .emitParticles(
            util.vector().topOf(steeringWheelPos).method_1031(0.0, -0.25, -0.25),
            scene.effects()
               .particleEmitterWithinBlockSpace(new class_2388(class_2398.field_11217, class_2246.field_10148.method_9564()), util.vector().of(0.0, 0.0, 0.0)),
            25.0F,
            1
         );
      scene.idle(40);
      class_1799 junglePlanks = new class_1799(class_1802.field_8842);
      scene.overlay().showControls(util.vector().topOf(steeringWheelPos).method_1031(0.0, 0.25, -0.5), Pointing.DOWN, 20).rightClick().withItem(junglePlanks);
      scene.idle(7);
      scene.world().modifyBlockEntity(steeringWheelPos, SteeringWheelBlockEntity.class, be -> be.applyMaterialIfValid(junglePlanks));
      scene.effects()
         .emitParticles(
            util.vector().topOf(steeringWheelPos).method_1031(0.0, -0.25, -0.25),
            scene.effects()
               .particleEmitterWithinBlockSpace(new class_2388(class_2398.field_11217, class_2246.field_10334.method_9564()), util.vector().of(0.0, 0.0, 0.0)),
            25.0F,
            1
         );
      scene.effects()
         .emitParticles(
            util.vector().topOf(steeringWheelPos).method_1031(0.0, -0.25, -0.25),
            scene.effects()
               .particleEmitterWithinBlockSpace(new class_2388(class_2398.field_11217, class_2246.field_10334.method_9564()), util.vector().of(0.0, 0.0, 0.0)),
            25.0F,
            1
         );
      scene.idle(60);
      scene.markAsFinished();
      world.setKineticSpeed(steeringWheel, -16.0F);
      world.setKineticSpeed(rudderKinetics, 16.0F);
      world.rotateBearing(rudderBearing, 30.0F, 12);
      world.rotateSection(rudder, 0.0, 30.0, 0.0, 12);
      scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, -30.0F, 10));
      scene.idle(12);
      world.setKineticSpeed(steeringWheel, 0.0F);
      world.setKineticSpeed(rudderKinetics, 0.0F);
   }

   public static void steeringWheelComparator(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      EffectInstructions effects = scene.effects();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      VectorUtil vector = util.vector();
      PositionUtil grid = util.grid();
      scene.title("steering_wheel_comparator", "Using Comparators With Steering Wheels");
      scene.configureBasePlate(0, 0, 5);
      scene.showBasePlate();
      class_2338 steeringWheelPos = grid.at(2, 1, 2);
      scene.special().movePointOfInterest(vector.topOf(steeringWheelPos));
      Selection leftComparator = select.position(3, 1, 2);
      Selection rightComparator = select.position(1, 1, 2);
      Selection leftNixie = select.position(4, 1, 2);
      Selection rightNixie = select.position(0, 1, 2);
      Selection backRedstone = select.fromTo(2, 1, 3, 2, 1, 4);
      class_2338 redstoneLamp = new class_2338(2, 1, 4);
      scene.idle(10);
      world.showSection(select.position(steeringWheelPos), class_2350.field_11033);
      scene.idle(5);
      world.showSection(select.position(steeringWheelPos.method_10078()), class_2350.field_11033);
      world.showSection(select.position(steeringWheelPos.method_10067()), class_2350.field_11033);
      scene.idle(5);
      world.showSection(leftNixie, class_2350.field_11033);
      world.showSection(rightNixie, class_2350.field_11033);
      scene.idle(20);
      overlay.showText(80)
         .text("Redstone Comparators can be used to read the current angle of the Steering Wheel")
         .placeNearTarget()
         .pointAt(steeringWheelPos.method_46558())
         .attachKeyFrame();
      scene.idle(60);
      scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, -80.0F, 16));
      scene.idle(4);
      effects.indicateRedstone(new class_2338(4, 1, 2));
      world.toggleRedstonePower(leftComparator);

      for (int i = 1; i < 9; i++) {
         world.modifyBlockEntityNBT(leftNixie, NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", i));
         scene.idle(2);
      }

      scene.idle(10);
      scene.addInstruction(SimAnimateBEInstruction.steeringWheel(steeringWheelPos, 120.0F, 24));

      for (int i = 1; i < 9; i++) {
         int finalI = 8 - i;
         world.modifyBlockEntityNBT(leftNixie, NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", finalI));
         scene.idle(2);
      }

      world.toggleRedstonePower(leftComparator);
      effects.indicateRedstone(new class_2338(0, 1, 2));
      world.toggleRedstonePower(rightComparator);

      for (int i = 1; i < 5; i++) {
         int finalI = i;
         world.modifyBlockEntityNBT(rightNixie, NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", finalI));
         scene.idle(2);
      }

      scene.idle(30);
      overlay.showText(80).text("The output Signal is proportional to the configured maximum Angle").placeNearTarget().pointAt(vector.of(0.0, 1.5, 2.5));
      scene.idle(40);
      overlay.showControls(vector.topOf(steeringWheelPos), Pointing.DOWN, 40).rightClick();
      overlay.showScrollInput(vector.topOf(steeringWheelPos), class_2350.field_11036, 40);
      scene.idle(6);
      effects.indicateRedstone(new class_2338(0, 1, 2));
      world.modifyBlockEntityNBT(rightNixie, NixieTubeBlockEntity.class, nbt -> nbt.method_10569("RedstoneStrength", 8));
      scene.idle(54);
      scene.rotateCameraY(-90.0F);
      scene.idle(10);
      world.showSection(backRedstone, class_2350.field_11033);
      scene.idle(10);
      scene.addKeyframe();
      scene.idle(20);
      ElementLink<ParrotElement> birb = scene.special()
         .createBirb(steeringWheelPos.method_10095().method_61082().method_1023(0.0, 2.0, 0.25), FacePointOfInterestPose::new);
      scene.idle(4);
      scene.special().moveParrot(birb, vector.of(0.0, 2.15, 0.0), 0);
      scene.special().moveParrot(birb, vector.of(0.0, -0.15, 0.0), 6);
      scene.idle(6);
      world.toggleRedstonePower(backRedstone);
      effects.indicateRedstone(redstoneLamp);
      overlay.showText(100)
         .text("Redstone Comparators placed on the back of the Steering Wheel will read if it is in use")
         .placeNearTarget()
         .pointAt(redstoneLamp.method_46558());
      scene.idle(40);
      scene.markAsFinished();
   }

   public static void torsionSpring(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      EffectInstructions effects = scene.effects();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      VectorUtil vector = util.vector();
      PositionUtil grid = util.grid();
      scene.title("torsion_spring", "Controlling Rotational Speed using Torsion Springs");
      scene.configureBasePlate(1, 0, 5);
      world.showSection(select.layer(0), class_2350.field_11036);
      scene.idle(5);
      world.showSection(select.fromTo(6, 1, 2, 4, 1, 2), class_2350.field_11033);
      class_2338 springPos = grid.at(3, 1, 2);
      class_2338 bearingPos = grid.at(1, 1, 2);
      Selection springSelection = select.position(springPos);
      Selection inputKinetics1 = select.fromTo(3, 1, 2, 6, 1, 2);
      Selection inputKinetics2 = select.position(6, 0, 3);
      Selection outputKinetics = select.fromTo(3, 1, 2, 1, 1, 2);
      Selection redstone = select.fromTo(5, 1, 0, 5, 1, 1);
      Selection redstoneLeft = select.fromTo(2, 1, 0, 3, 1, 1);
      Selection redstoneRight = select.fromTo(3, 1, 3, 4, 1, 4);
      class_2338 leverPos = grid.at(3, 1, 0);
      scene.idle(10);
      world.showSection(springSelection, class_2350.field_11033);
      scene.idle(10);
      world.showSection(select.fromTo(2, 1, 2, 1, 1, 2), class_2350.field_11034);
      scene.idle(10);
      class_243 top = vector.topOf(springPos);
      overlay.showText(60).text("Torsion Springs relay rotation within a set range of angles").attachKeyFrame().pointAt(top).placeNearTarget();
      scene.idle(80);
      ElementLink<WorldSectionElement> contraption = world.showIndependentSection(select.fromTo(0, 3, 2, 0, 1, 2), class_2350.field_11034);
      world.configureCenterOfRotation(contraption, vector.centerOf(bearingPos));
      scene.idle(20);
      world.setKineticSpeed(springSelection, 16.0F);
      world.setKineticSpeed(outputKinetics, 16.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 16.0F));
      world.setKineticSpeed(inputKinetics1, 16.0F);
      world.setKineticSpeed(inputKinetics2, -8.0F);
      world.rotateSection(contraption, 90.0, 0.0, 0.0, 30);
      world.rotateBearing(bearingPos, 90.0F, 30);
      scene.addInstruction(SimAnimateBEInstruction.torsionSpring(springPos, 90.0F, 30));
      scene.idle(30);
      world.setKineticSpeed(outputKinetics, 0.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 0.0F));
      scene.idle(20);
      world.setKineticSpeed(outputKinetics, -16.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", -16.0F));
      world.setKineticSpeed(inputKinetics1, -16.0F);
      world.setKineticSpeed(inputKinetics2, 8.0F);
      world.rotateSection(contraption, -180.0, 0.0, 0.0, 60);
      world.rotateBearing(bearingPos, -180.0F, 60);
      scene.addInstruction(SimAnimateBEInstruction.torsionSpring(springPos, -180.0F, 60));
      scene.idle(60);
      world.setKineticSpeed(outputKinetics, 0.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 0.0F));
      scene.idle(10);
      overlay.showText(60).text("When the input stops rotating, the Spring returns to its starting angle").attachKeyFrame().pointAt(top).placeNearTarget();
      scene.idle(40);
      world.setKineticSpeed(inputKinetics1, 0.0F);
      world.setKineticSpeed(inputKinetics2, 0.0F);
      world.setKineticSpeed(outputKinetics, 16.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 16.0F));
      world.rotateSection(contraption, 90.0, 0.0, 0.0, 30);
      world.rotateBearing(bearingPos, 90.0F, 30);
      scene.addInstruction(SimAnimateBEInstruction.torsionSpring(springPos, 90.0F, 30));
      scene.idle(30);
      world.setKineticSpeed(outputKinetics, 0.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 0.0F));
      scene.idle(10);
      class_243 blockSurface = vector.centerOf(springPos).method_1031(0.3125, 0.5, 0.0);
      class_238 point = new class_238(blockSurface, blockSurface);
      class_238 expanded = point.method_1009(0.125, 0.0625, 0.125);
      overlay.chaseBoundingBoxOutline(PonderPalette.WHITE, blockSurface, point, 1);
      scene.idle(1);
      overlay.chaseBoundingBoxOutline(PonderPalette.WHITE, blockSurface, expanded, 80);
      overlay.showControls(blockSurface, Pointing.DOWN, 60).rightClick();
      scene.idle(10);
      overlay.showText(60).text("The angle limit can be configured on the value panel").attachKeyFrame().placeNearTarget().pointAt(blockSurface);
      scene.idle(70);
      world.setKineticSpeed(outputKinetics, 16.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 16.0F));
      world.setKineticSpeed(inputKinetics1, 16.0F);
      world.setKineticSpeed(inputKinetics2, -8.0F);
      world.rotateSection(contraption, 30.0, 0.0, 0.0, 10);
      world.rotateBearing(bearingPos, 30.0F, 10);
      scene.addInstruction(SimAnimateBEInstruction.torsionSpring(springPos, 30.0F, 10));
      scene.idle(10);
      world.setKineticSpeed(outputKinetics, 0.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 0.0F));
      scene.idle(20);
      class_243 bearingSurface = vector.topOf(new class_2338(1, 1, 2)).method_1031(0.125, 0.0, 0.0);
      point = new class_238(bearingSurface, bearingSurface);
      expanded = point.method_1009(0.125, 0.0, 0.125);
      overlay.chaseBoundingBoxOutline(PonderPalette.WHITE, bearingSurface, point, 1);
      scene.idle(1);
      overlay.chaseBoundingBoxOutline(PonderPalette.WHITE, bearingSurface, expanded, 80);
      scene.idle(10);
      overlay.showText(70).text("Mind that Bearings have to be specifically told not to disassemble").placeNearTarget().pointAt(bearingSurface);
      scene.idle(60);
      world.setKineticSpeed(inputKinetics1, 0.0F);
      world.setKineticSpeed(inputKinetics2, 0.0F);
      world.setKineticSpeed(outputKinetics, -16.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", -16.0F));
      world.rotateSection(contraption, -30.0, 0.0, 0.0, 10);
      world.rotateBearing(bearingPos, -30.0F, 10);
      scene.addInstruction(SimAnimateBEInstruction.torsionSpring(springPos, -30.0F, 10));
      scene.idle(10);
      world.setKineticSpeed(outputKinetics, 0.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 0.0F));
      scene.idle(20);
      overlay.showControls(blockSurface, Pointing.DOWN, 10).rightClick();
      scene.idle(20);
      world.setKineticSpeed(outputKinetics, 16.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 16.0F));
      world.setKineticSpeed(inputKinetics1, 16.0F);
      world.setKineticSpeed(inputKinetics2, -8.0F);
      world.rotateSection(contraption, 120.0, 0.0, 0.0, 40);
      world.rotateBearing(bearingPos, 120.0F, 40);
      scene.addInstruction(SimAnimateBEInstruction.torsionSpring(springPos, 120.0F, 40));
      scene.idle(40);
      world.setKineticSpeed(outputKinetics, 0.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 0.0F));
      scene.idle(20);
      world.setKineticSpeed(inputKinetics1, 0.0F);
      world.setKineticSpeed(inputKinetics2, 0.0F);
      world.setKineticSpeed(outputKinetics, -16.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", -16.0F));
      world.rotateSection(contraption, -90.0, 0.0, 0.0, 30);
      world.rotateBearing(bearingPos, -90.0F, 30);
      scene.addInstruction(SimAnimateBEInstruction.torsionSpring(springPos, -90.0F, 30));
      scene.idle(10);
      ElementLink<WorldSectionElement> lever = world.showIndependentSection(redstone, class_2350.field_11033);
      world.moveSection(lever, new class_243(-2.0, 0.0, 0.0), 0);
      scene.idle(20);
      world.toggleRedstonePower(redstone);
      effects.indicateRedstone(leverPos);
      world.setKineticSpeed(outputKinetics, 0.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 0.0F));
      scene.idle(20);
      overlay.showText(60).text("When powered by Redstone, Torsion Springs will not spring back").attachKeyFrame().placeNearTarget().pointAt(blockSurface);
      scene.idle(40);
      world.setKineticSpeed(outputKinetics, -16.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", -16.0F));
      world.setKineticSpeed(inputKinetics1, -16.0F);
      world.setKineticSpeed(inputKinetics2, 8.0F);
      world.rotateSection(contraption, -90.0, 0.0, 0.0, 30);
      world.rotateBearing(bearingPos, -90.0F, 30);
      scene.addInstruction(SimAnimateBEInstruction.torsionSpring(springPos, -90.0F, 30));
      scene.idle(30);
      world.setKineticSpeed(outputKinetics, 0.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 0.0F));
      world.setKineticSpeed(inputKinetics1, 0.0F);
      world.setKineticSpeed(inputKinetics2, 0.0F);
      scene.idle(20);
      world.toggleRedstonePower(redstone);
      effects.indicateRedstone(leverPos);
      world.setKineticSpeed(outputKinetics, 16.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 16.0F));
      world.rotateSection(contraption, 60.0, 0.0, 0.0, 20);
      world.rotateBearing(bearingPos, 60.0F, 20);
      scene.addInstruction(SimAnimateBEInstruction.torsionSpring(springPos, 60.0F, 20));
      scene.idle(20);
      world.setKineticSpeed(outputKinetics, 0.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 0.0F));
      scene.idle(10);
      world.hideIndependentSection(lever, class_2350.field_11036);
      scene.idle(20);
      world.showSection(redstoneLeft, class_2350.field_11033);
      world.showSection(redstoneRight, class_2350.field_11033);
      scene.idle(20);
      world.setKineticSpeed(outputKinetics, 16.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 16.0F));
      world.setKineticSpeed(inputKinetics1, 16.0F);
      world.setKineticSpeed(inputKinetics2, -8.0F);
      world.rotateSection(contraption, 90.0, 0.0, 0.0, 30);
      world.rotateBearing(bearingPos, 90.0F, 30);
      scene.addInstruction(SimAnimateBEInstruction.torsionSpring(springPos, 90.0F, 30));

      for (int i = 0; i < 10; i++) {
         scene.idle(2);
         scene.addInstruction(new RedstoneSignalInstruction(redstoneRight, i + 1));
         scene.idle(1);
      }

      world.setKineticSpeed(outputKinetics, -16.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", -16.0F));
      world.setKineticSpeed(inputKinetics1, -16.0F);
      world.setKineticSpeed(inputKinetics2, 8.0F);
      world.rotateSection(contraption, -210.0, 0.0, 0.0, 75);
      world.rotateBearing(bearingPos, -210.0F, 75);
      scene.addInstruction(SimAnimateBEInstruction.torsionSpring(springPos, -210.0F, 75));

      for (int i = 0; i < 10; i++) {
         scene.idle(2);
         scene.addInstruction(new RedstoneSignalInstruction(redstoneRight, 9 - i));
         scene.idle(1);
         if (i == 3) {
            overlay.showText(80)
               .text("Redstone Comparators can be used to read the current angle of the spring")
               .attachKeyFrame()
               .placeNearTarget()
               .pointAt(vector.topOf(grid.at(3, 0, 1)));
         }
      }

      for (int ix = 0; ix < 15; ix++) {
         scene.idle(2);
         scene.addInstruction(new RedstoneSignalInstruction(redstoneLeft, ix + 1));
         scene.idle(1);
      }

      world.setKineticSpeed(outputKinetics, 0.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 0.0F));
      scene.idle(20);
      world.setKineticSpeed(inputKinetics1, 0.0F);
      world.setKineticSpeed(inputKinetics2, 0.0F);
      world.setKineticSpeed(outputKinetics, 16.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 16.0F));
      world.rotateSection(contraption, 120.0, 0.0, 0.0, 45);
      world.rotateBearing(bearingPos, 120.0F, 45);
      scene.addInstruction(SimAnimateBEInstruction.torsionSpring(springPos, 120.0F, 45));

      for (int ix = 0; ix < 15; ix++) {
         scene.idle(2);
         scene.addInstruction(new RedstoneSignalInstruction(redstoneLeft, 14 - ix));
         scene.idle(1);
      }

      world.setKineticSpeed(outputKinetics, 0.0F);
      world.modifyBlockEntityNBT(springSelection, TorsionSpringBlockEntity.class, nbt -> nbt.method_10562("TorsionSpringOutput").method_10548("Speed", 0.0F));
   }

   public static void nozzle(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      Outliner outliner = builder.getScene().getOutliner();
      scene.title("nozzle", "Moving Simulated Contraptions using Nozzles");
      scene.configureBasePlate(5, 0, 9);
      scene.scaleSceneView(0.8F);
      scene.showBasePlate();
      Selection fanNozzles = util.select()
         .fromTo(7, 2, 2, 7, 3, 2)
         .add(util.select().fromTo(13, 2, 2, 13, 3, 2))
         .add(util.select().fromTo(7, 2, 6, 7, 3, 6))
         .add(util.select().fromTo(13, 2, 6, 13, 3, 6));
      Selection theThing = util.select().fromTo(6, 2, 2, 12, 4, 6);
      scene.idle(10);
      ElementLink<WorldSectionElement> hoverCraft = world.showIndependentSection(fanNozzles, class_2350.field_11033);
      world.moveSection(hoverCraft, new class_243(0.0, -1.0, 0.0), 0);
      world.showSectionAndMerge(theThing.substract(fanNozzles), class_2350.field_11033, hoverCraft);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(new class_2338(8, 4, 5), true, true));
      scene.idle(20);
      class_2338 portableEngine = new class_2338(8, 4, 3);
      scene.overlay().showControls(util.vector().topOf(portableEngine.method_10074()), Pointing.DOWN, 10).withItem(class_1802.field_8713.method_7854());
      scene.idle(6);
      Selection forwards32 = util.select().fromTo(8, 4, 3, 10, 4, 3);
      Selection forwards64 = util.select().position(6, 3, 3).add(util.select().position(12, 3, 3));
      Selection reverse64 = util.select()
         .fromTo(6, 3, 4, 12, 3, 4)
         .add(util.select().position(6, 3, 5))
         .add(util.select().position(12, 3, 5))
         .add(util.select().position(6, 4, 2))
         .add(util.select().position(12, 4, 2))
         .add(util.select().position(6, 4, 6))
         .add(util.select().position(12, 4, 6));
      world.cycleBlockProperty(portableEngine, class_2363.field_11105);
      world.setKineticSpeed(forwards32, 32.0F);
      world.setKineticSpeed(forwards64, 64.0F);
      world.setKineticSpeed(reverse64, -64.0F);
      scene.idle(4);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(hoverCraft, new class_243(0.0, 1.5, 0.0), 40, SmoothMovementUtils.quadraticRiseInOut()));
      scene.idle(30);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(hoverCraft, new class_243(0.0, -0.7, 0.0), 30, SmoothMovementUtils.quadraticRiseInOut()));
      scene.idle(30);
      scene.overlay()
         .showText(70)
         .pointAt(new class_243(6.5, 2.5, 2.5))
         .placeNearTarget()
         .text("Nozzles attached to fans on Simulated Contraptions push away from nearby surfaces")
         .attachKeyFrame();
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(hoverCraft, new class_243(0.0, 0.2, 0.0), 30, SmoothMovementUtils.quadraticRiseInOut()));
      scene.idle(30);
      scene.addInstruction(new RotateSceneInstruction(25.0F, 25.0F, true));
      scene.idle(50);
      Selection worl = util.select().fromTo(14, 0, 0, 14, 4, 8);
      world.showSection(worl, class_2350.field_11039);
      scene.addInstruction(new CustomToggleBaseShadowInstruction());
      scene.idle(20);
      scene.overlay()
         .showText(70)
         .pointAt(new class_243(14.0, 2.5, 2.5))
         .placeNearTarget()
         .text("Nearby walls will be pushed away from horizontally")
         .attachKeyFrame();
      scene.idle(70);
      scene.addInstruction(new RotateSceneInstruction(-25.0F, -25.0F, true));
      Selection worterArea = util.select().fromTo(0, 0, 0, 4, 0, 8);
      ElementLink<WorldSectionElement> theWorld = world.makeSectionIndependent(util.select().fromTo(5, 0, 0, 8, 0, 8));
      ElementLink<WorldSectionElement> theWorldThatDisappears = world.makeSectionIndependent(
         util.select().fromTo(9, 0, 0, 13, 0, 8).add(util.select().fromTo(14, 0, 0, 14, 4, 8))
      );
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(theWorld, new class_243(1.0, 0.0, 0.0), 20, SmoothMovementUtils.quadraticRise()));
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(theWorldThatDisappears, new class_243(1.0, 0.0, 0.0), 20, SmoothMovementUtils.quadraticRise())
      );
      scene.idle(20);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(theWorld, new class_243(4.0, 0.0, 0.0), 80, SmoothMovementUtils.quadraticRiseOut()));
      scene.addInstruction(
         CustomAnimateWorldSectionInstruction.move(theWorldThatDisappears, new class_243(4.0, 0.0, 0.0), 80, SmoothMovementUtils.quadraticRiseOut())
      );
      ElementLink<WorldSectionElement> worter = world.showIndependentSection(worterArea, class_2350.field_11034);
      world.moveSection(worter, new class_243(1.0, 0.0, 0.0), 0);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(worter, new class_243(4.0, 0.0, 0.0), 80, SmoothMovementUtils.quadraticRiseOut()));
      scene.idle(60);
      scene.overlay().showText(70).pointAt(new class_243(7.5, 0.5, 4.5)).placeNearTarget().text("Fluids also act as a surface").attachKeyFrame();
      scene.idle(80);
      world.hideIndependentSection(theWorldThatDisappears, class_2350.field_11033);
      scene.addInstruction(new CustomToggleBaseShadowInstruction());
      scene.markAsFinished();
   }
}
