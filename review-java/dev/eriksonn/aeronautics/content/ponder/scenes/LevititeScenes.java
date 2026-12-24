package dev.eriksonn.aeronautics.content.ponder.scenes;

import com.simibubi.create.AllItems;
import com.simibubi.create.Create;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.SpecialInstructions;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.WorldInstructions;
import dev.eriksonn.aeronautics.config.AeroConfig;
import dev.eriksonn.aeronautics.content.ponder.instructions.ChangePropellerRotateInstruction;
import dev.eriksonn.aeronautics.content.ponder.instructions.PropellerParticleSpawningInstruction;
import dev.eriksonn.aeronautics.content.ponder.instructions.PropellerRotateInstruction;
import dev.eriksonn.aeronautics.index.AeroBlocks;
import dev.eriksonn.aeronautics.service.AeroLevititeService;
import dev.simulated_team.simulated.ponder.SmoothMovementUtils;
import dev.simulated_team.simulated.ponder.instructions.AirflowAABBInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomAnimateWorldSectionInstruction;
import dev.simulated_team.simulated.ponder.instructions.CustomToggleBaseShadowInstruction;
import dev.simulated_team.simulated.ponder.instructions.OffsetBreakParticlesInstruction;
import dev.simulated_team.simulated.ponder.instructions.PullTheAssemblerKronkInstruction;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.ParticleEmitter;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.scene.OverlayInstructions;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.createmod.ponder.api.scene.SelectionUtil;
import net.createmod.ponder.api.scene.VectorUtil;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_2394;
import net.minecraft.class_2398;
import net.minecraft.class_2400;
import net.minecraft.class_243;
import net.minecraft.class_2680;

public class LevititeScenes {
   public static void levititeBlend(SceneBuilder scene, SceneBuildingUtil util) {
      scene.title("levitite_blend", "Crystallizing Levitite Blend into Levitite");
      scene.configureBasePlate(1, 1, 5);
      scene.world().showSection(util.select().fromTo(1, 0, 1, 5, 0, 5), class_2350.field_11036);
      scene.idle(10);
      ElementLink<WorldSectionElement> link1 = scene.world().showIndependentSection(util.select().position(3, 3, 3), class_2350.field_11033);
      scene.world().moveSection(link1, new class_243(0.0, -2.0, 0.0), 0);
      scene.idle(20);
      scene.overlay()
         .showText(60)
         .pointAt(util.vector().topOf(3, 1, 3))
         .attachKeyFrame()
         .placeNearTarget()
         .text("Levitite Blend can be crystallized into Levitite");
      scene.idle(80);
      scene.overlay().showText(50).pointAt(util.vector().topOf(3, 1, 3)).attachKeyFrame().placeNearTarget().text("This process requires heat");
      scene.idle(20);
      scene.overlay().showControls(util.vector().topOf(3, 1, 3), Pointing.DOWN, 20).withItem(new class_1799(class_1802.field_8884));
      scene.idle(5);
      scene.effects().emitParticles(new class_243(3.5, 1.5, 3.5), withinBlockSpace(class_2398.field_11251, 1.5F), 15.0F, 2);
      scene.idle(50);
      scene.world().replaceBlocks(util.select().position(3, 3, 3), AeroBlocks.LEVITITE.getDefaultState(), false);
      scene.effects().emitParticles(new class_243(3.5, 1.5, 3.5), withinBlockSpace(class_2398.field_11240, 1.5F), 15.0F, 2);
      scene.idle(25);
      scene.overlay()
         .showText(60)
         .pointAt(util.vector().centerOf(3, 1, 3))
         .attachKeyFrame()
         .placeNearTarget()
         .colored(PonderPalette.RED)
         .text("Once catalyzed, the Levitite cannot be recollected");
      scene.idle(20);

      for (int i = 0; i < 4; i++) {
         scene.world().incrementBlockBreakingProgress(new class_2338(3, 3, 3));
         scene.world().incrementBlockBreakingProgress(new class_2338(3, 3, 3));
         scene.idle(5);
      }

      scene.world().setBlock(new class_2338(3, 3, 3), class_2246.field_10124.method_9564(), false);
      scene.addInstruction(new OffsetBreakParticlesInstruction(class_238.method_29968(new class_243(3.0, 1.0, 3.0)), AeroBlocks.LEVITITE.getDefaultState()));
      scene.idle(50);
      ElementLink<WorldSectionElement>[] link2 = new ElementLink[3];

      for (int i = 0; i < 3; i++) {
         link2[i] = scene.world().showIndependentSection(util.select().position(5 - 2 * i, 2, 3), class_2350.field_11033);
         scene.world().moveSection(link2[i], new class_243(0.0, -1.0, 0.0), 0);
         scene.idle(5);
      }

      scene.idle(5);
      ElementLink<WorldSectionElement>[] link3 = new ElementLink[3];
      Selection[] selections = new Selection[]{util.select().fromTo(1, 3, 3, 1, 4, 4), util.select().position(4, 3, 4), util.select().position(5, 3, 4)};

      for (int i = 0; i < 3; i++) {
         link3[i] = scene.world().showIndependentSection(selections[i], class_2350.field_11033);
         scene.world().moveSection(link3[i], new class_243((i == 1 ? -1 : 0) + (1 - i) * 4, -2.0, 0.0), 0);
         scene.idle(5);
      }

      scene.idle(10);
      scene.overlay()
         .showText(70)
         .pointAt(util.vector().topOf(3, 1, 4))
         .attachKeyFrame()
         .placeNearTarget()
         .text("Nearby heat sources can also start the crystallization process");

      for (int i = 0; i < 3; i++) {
         scene.effects().emitParticles(new class_243(5.5 - i * 2.0, 1.5, 3.5), withinBlockSpace(class_2398.field_11251, 1.5F), 15.0F, 2);
         scene.idle(5);
      }

      scene.idle(60);

      for (int i = 0; i < 3; i++) {
         scene.effects().emitParticles(new class_243(5.5 - i * 2.0, 1.5, 3.5), withinBlockSpace(class_2398.field_11240, 1.5F), 15.0F, 2);
         scene.world().replaceBlocks(util.select().position(5 - i * 2, 2, 3), AeroBlocks.LEVITITE.getDefaultState(), false);
         scene.idle(5);
      }

      scene.idle(20);

      for (int i = 0; i < 3; i++) {
         scene.world().hideIndependentSection(link2[i], class_2350.field_11036);
         scene.idle(2);
      }

      for (int i = 0; i < 3; i++) {
         scene.world().hideIndependentSection(link3[i], class_2350.field_11036);
         scene.idle(2);
      }

      scene.idle(20);
      Selection pulley = util.select().fromTo(2, 2, 6, 3, 5, 6).add(util.select().fromTo(3, 5, 5, 3, 5, 6));
      ElementLink<WorldSectionElement> pulleySection = scene.world().showIndependentSection(pulley, class_2350.field_11033);
      scene.world().moveSection(pulleySection, new class_243(0.0, -2.0, 0.0), 0);
      scene.idle(15);

      for (int i = 0; i < 7; i++) {
         Selection sel = null;

         for (int x = 0; x < 5; x++) {
            int z = 4 - i + Math.abs(x - 2);
            if (z >= 0 && z < 5) {
               sel = addSelection(sel, util.select().position(x + 1, 1, z + 1));
            }
         }

         if (sel != null) {
            scene.world().showSection(sel, class_2350.field_11033);
         }

         scene.idle(4);
      }

      scene.idle(3);
      scene.world().hideIndependentSection(pulleySection, class_2350.field_11036);
      scene.idle(20);
      scene.overlay().showControls(util.vector().topOf(3, 1, 3), Pointing.DOWN, 20).withItem(new class_1799(class_1802.field_8884));
      scene.addKeyframe();
      scene.idle(5);
      animateLeviblendSpread(
         scene,
         util,
         0L,
         new class_2338(3, 1, 3),
         2,
         5,
         k -> {
            if (k == 3) {
               scene.overlay()
                  .showText(60)
                  .pointAt(util.vector().topOf(3, 1, 3))
                  .placeNearTarget()
                  .text("After the reaction is started, the crystal will spread throughout the entire fluid");
            }
         }
      );

      boolean pass;
      try {
         pass = (Boolean)AeroConfig.server().blocks.breakBlocksOnCrystallize.get();
      } catch (Exception var17) {
         pass = true;
      }

      if (pass) {
         long clayIndex = 152746674644658L;
         Selection claySelection = null;
         Selection levititeSelection = null;
         long xx = 1L;

         for (int j = 0; j < 7; j++) {
            for (int i = 0; i < 7; i++) {
               if ((xx & clayIndex) > 0L) {
                  claySelection = addSelection(claySelection, util.select().position(i, 1, j));
               } else if (i > 0 && j > 0 && i < 6 && j < 6) {
                  levititeSelection = addSelection(levititeSelection, util.select().position(i, 1, j));
               }

               xx <<= 1;
            }
         }

         scene.idle(30);
         scene.world().hideSection(util.select().fromTo(1, 1, 1, 5, 1, 5), class_2350.field_11036);
         scene.idle(20);
         scene.world().replaceBlocks(claySelection, class_2246.field_10460.method_9564(), false);
         scene.world().replaceBlocks(levititeSelection, AeroLevititeService.INSTANCE.getFluid().method_15785().method_15759(), false);
         scene.world().showSection(claySelection, class_2350.field_11033);
         scene.idle(20);
         scene.world().showSection(levititeSelection, class_2350.field_11033);
         scene.idle(30);
         scene.overlay()
            .showText(60)
            .pointAt(util.vector().topOf(1, 1, 3))
            .attachKeyFrame()
            .placeNearTarget()
            .text("When certain blocks are used to cast Levitite...");
         scene.idle(70);
         scene.overlay().showControls(util.vector().topOf(2, 1, 3), Pointing.DOWN, 20).withItem(new class_1799(class_1802.field_8884));
         scene.idle(5);
         animateLeviblendSpread(scene, util, clayIndex, new class_2338(2, 1, 3), 2, 4, k -> {});
         scene.idle(10);
         scene.overlay()
            .showText(60)
            .pointAt(util.vector().topOf(1, 1, 3))
            .placeNearTarget()
            .text("...they will be destroyed during the crystallization process");
      }
   }

   static void animateLeviblendSpread(
      SceneBuilder scene, SceneBuildingUtil util, long clayIndex, class_2338 startPos, int minDelay, int maxDelay, Consumer<Integer> stepEvent
   ) {
      int[] arr1 = new int[25];
      int[] arr2 = new int[25];

      for (int x = 0; x < 5; x++) {
         for (int y = 0; y < 5; y++) {
            int i = x + 5 * y;
            int i2 = 1 + x + (y + 1) * 7;
            long n = 1L << i2;
            if ((n & clayIndex) > 0L) {
               arr1[i] = -2;
               arr2[i] = -2;
            }
         }
      }

      arr1[startPos.method_10263() + startPos.method_10260() * 5 - 6] = 4;
      scene.effects()
         .emitParticles(
            new class_243(0.5 + startPos.method_10263(), 1.5, 0.5 + startPos.method_10260()), withinBlockSpace(class_2398.field_11251, 1.5F), 10.0F, 2
         );

      for (int k = 0; k < 20; k++) {
         int[] source = k % 2 == 0 ? arr1 : arr2;
         int[] target = k % 2 == 0 ? arr2 : arr1;

         for (int x = 0; x < 5; x++) {
            for (int yx = 0; yx < 5; yx++) {
               int i = x + 5 * yx;
               if (source[i] > 0) {
                  source[i]--;
                  if (source[i] == 0) {
                     source[i] = -1;
                     scene.world().replaceBlocks(util.select().position(x + 1, 1, yx + 1), AeroBlocks.LEVITITE.getDefaultState(), false);
                     scene.effects().emitParticles(new class_243(1.5 + x, 1.5, 1.5 + yx), withinBlockSpace(class_2398.field_11240, 1.5F), 10.0F, 2);
                  }
               }
            }
         }

         boolean done = true;

         for (int x = 0; x < 5; x++) {
            for (int yxx = 0; yxx < 5; yxx++) {
               int i = x + 5 * yxx;
               target[i] = source[i];
               if (source[i] >= 0) {
                  done = false;
               }

               if (source[i] == 0
                  && (
                     x > 0 && source[x - 1 + 5 * yxx] == -1
                        || x < 4 && source[x + 1 + 5 * yxx] == -1
                        || yxx > 0 && source[x + 5 * yxx - 5] == -1
                        || yxx < 4 && source[x + 5 * yxx + 5] == -1
                  )) {
                  target[i] = Create.RANDOM.nextInt(minDelay, maxDelay);
                  scene.effects().emitParticles(new class_243(1.5 + x, 1.5, 1.5 + yxx), withinBlockSpace(class_2398.field_11251, 1.5F), 10.0F, 1);
               }
            }
         }

         long bit = 1L;

         for (int yxx = 0; yxx < 7; yxx++) {
            for (int x = 0; x < 7; x++) {
               if ((bit & clayIndex) > 0L) {
                  boolean remove = true;

                  for (int ix = 0; ix < 4; ix++) {
                     class_2382 dir = class_2350.method_10139(ix).method_10163();
                     int x2 = x + dir.method_10263() - 1;
                     int y2 = yxx + dir.method_10260() - 1;
                     if (x2 >= 0 && y2 >= 0 && x2 < 5 && y2 < 5 && source[x2 + y2 * 5] >= 0) {
                        remove = false;
                        break;
                     }
                  }

                  if (remove) {
                     scene.world().destroyBlock(new class_2338(x, 1, yxx));
                     clayIndex &= ~bit;
                  }
               }

               bit <<= 1;
            }
         }

         if (done) {
            return;
         }

         scene.idle(6);
         stepEvent.accept(k);
      }
   }

   static Selection addSelection(Selection source, Selection a) {
      return source == null ? a : source.add(a);
   }

   public static <T extends class_2394> ParticleEmitter withinBlockSpace(T data, float range) {
      return (w, x, y, z) -> w.method_8406(
         data,
         Math.floor(x) + 0.5 + (Create.RANDOM.nextFloat() - 0.5) * range,
         Math.floor(y) + 0.5 + (Create.RANDOM.nextFloat() - 0.5) * range,
         Math.floor(z) + 0.5 + (Create.RANDOM.nextFloat() - 0.5) * range,
         0.0,
         0.0,
         0.0
      );
   }

   public static void levitite(SceneBuilder builder, SceneBuildingUtil util, boolean watermelon) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SpecialInstructions special = scene.special();
      OverlayInstructions overlay = scene.overlay();
      SelectionUtil select = util.select();
      VectorUtil vector = util.vector();
      scene.title("levitite", "Levitating contraptions with Levitite");
      scene.configureBasePlate(0, 0, 9);
      scene.setSceneOffsetY(-1.0F);
      scene.scaleSceneView(0.8F);
      ElementLink<WorldSectionElement> ground = world.showIndependentSection(select.fromTo(0, 0, 0, 8, 0, 8), class_2350.field_11036);
      scene.idle(10);
      world.multiplyKineticSpeed(util.select().everywhere(), 1.0F);
      class_2338 propellerPos = new class_2338(2, 3, 4);
      class_2338 gearshiftPos = new class_2338(3, 3, 4);
      Selection propeller = select.fromTo(1, 2, 3, 1, 4, 5);
      scene.addInstruction(new PullTheAssemblerKronkInstruction(util.grid().at(7, 3, 4), true, true));
      ElementLink<WorldSectionElement> airship = world.showIndependentSection(select.fromTo(2, 2, 2, 7, 2, 6), class_2350.field_11033);
      ElementLink<WorldSectionElement> stirlingSection = null;
      scene.idle(5);

      for (int i = 0; i < 5; i++) {
         int k = i > 1 ? 1 : 0;
         if (i == 2) {
            stirlingSection = world.showIndependentSection(select.position(propellerPos.method_10069(2, 0, 0)), class_2350.field_11033);
         } else {
            world.showSectionAndMerge(
               select.fromTo(propellerPos.method_10069(5 - i - k, 0, 0), propellerPos.method_10069(5 - i - k, i == 3 ? 1 : 0, 0)),
               class_2350.field_11033,
               airship
            );
         }

         scene.idle(2);
      }

      ElementLink<WorldSectionElement> propellerLink = world.showIndependentSection(propeller, class_2350.field_11034);
      scene.idle(4);
      ElementLink<WorldSectionElement> stairs = world.showIndependentSection(
         util.select()
            .position(propellerPos.method_10069(0, 1, 2))
            .add(util.select().position(propellerPos.method_10069(4, 1, 2)))
            .add(util.select().position(propellerPos.method_10069(0, 1, -2)))
            .add(util.select().position(propellerPos.method_10069(4, 1, -2))),
         class_2350.field_11033
      );
      world.moveSection(stairs, new class_243(0.0, -1.0, 0.0), 0);
      scene.idle(2);
      world.showSectionAndMerge(
         util.select()
            .fromTo(propellerPos.method_10069(1, 0, 2), propellerPos.method_10069(3, 0, 2))
            .add(util.select().fromTo(propellerPos.method_10069(1, 0, -2), propellerPos.method_10069(3, 0, -2))),
         class_2350.field_11033,
         airship
      );
      scene.idle(10);
      class_2680 state = watermelon ? AeroBlocks.PEARLESCENT_LEVITITE.getDefaultState() : AeroBlocks.LEVITITE.getDefaultState();
      class_2400 particle = watermelon ? class_2398.field_22246 : class_2398.field_11240;

      for (int i = 0; i < 3; i++) {
         class_2338 p = propellerPos.method_10069(3 - i, 0, 2);
         world.replaceBlocks(util.select().position(p), state, false);
         scene.effects().emitParticles(p.method_46558(), withinBlockSpace(particle, 1.5F), 10.0F, 2);
         p = propellerPos.method_10069(3 - i, 0, -2);
         world.replaceBlocks(util.select().position(p), state, false);
         scene.effects().emitParticles(p.method_46558(), withinBlockSpace(particle, 1.5F), 10.0F, 2);
         scene.idle(5);
      }

      overlay.showText(50)
         .pointAt(util.vector().topOf(propellerPos.method_10069(1, 0, 2)))
         .attachKeyFrame()
         .placeNearTarget()
         .text("When enough Levitite is attached to a simulated contraption...");
      scene.idle(50);
      float revolutions = 0.75F;
      int duration = (int)(40.0F * revolutions);
      List<ElementLink<WorldSectionElement>> links = new ArrayList<>();
      links.add(airship);
      links.add(propellerLink);
      links.add(stairs);
      links.add(stirlingSection);
      PropellerRotateInstruction propellerRotate = new PropellerRotateInstruction(propellerPos, propellerLink, class_2350.field_11039, -32.0F, 4.0F);
      scene.addInstruction(propellerRotate);
      scene.addInstruction(new ChangePropellerRotateInstruction.SetParticles(propellerRotate, airship, 2.0F, -5.0F, 1.5F, false));

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(1.5, 0.0, 0.0), duration, SmoothMovementUtils.quadraticRise()));
      }

      scene.idle(20);
      duration -= 20;
      overlay.showText(40)
         .pointAt(util.vector().topOf(propellerPos.method_10069(3, 0, 2)))
         .attachKeyFrame()
         .placeNearTarget()
         .text("...it will keep the contraption afloat");
      scene.idle(duration);
      world.multiplyKineticSpeed(util.select().everywhere(), -1.0F);
      revolutions *= 2.0F;
      duration = (int)(40.0F * revolutions);
      scene.addInstruction(new ChangePropellerRotateInstruction.SetRotationRate(propellerRotate, 32.0F));

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(1.5, 0.0, 0.0), duration, SmoothMovementUtils.quadraticJump()));
      }

      scene.idle(duration);
      world.multiplyKineticSpeed(util.select().everywhere(), -1.0F);
      revolutions /= 2.0F;
      duration = (int)(40.0F * revolutions);
      scene.addInstruction(new ChangePropellerRotateInstruction.StopRotation(propellerRotate, 20.0F));

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(-1.5, 0.0, 0.0), duration, SmoothMovementUtils.quadraticRiseDual()));
      }

      scene.idle(duration);
      world.toggleRedstonePower(util.select().fromTo(gearshiftPos, gearshiftPos.method_10084()));
      scene.idle(5);
      world.hideIndependentSection(stairs, class_2350.field_11036);
      scene.idle(16);
      Selection levititeCorners = util.select()
         .position(propellerPos.method_10069(0, 0, 2))
         .add(util.select().position(propellerPos.method_10069(4, 0, 2)))
         .add(util.select().position(propellerPos.method_10069(0, 0, -2)))
         .add(util.select().position(propellerPos.method_10069(4, 0, -2)));
      if (watermelon) {
         world.replaceBlocks(levititeCorners, AeroBlocks.PEARLESCENT_LEVITITE.getDefaultState(), false);
      }

      world.showSectionAndMerge(levititeCorners, class_2350.field_11033, airship);
      scene.idle(15);
      overlay.showText(60)
         .pointAt(util.vector().topOf(propellerPos.method_10069(1, 0, 2)))
         .attachKeyFrame()
         .placeNearTarget()
         .text("Simulated Contraptions cannot gain altitude using Levitite alone");
      scene.idle(70);
      world.moveSection(stirlingSection, new class_243(1.0, 0.0, 0.0), 10);
      scene.idle(20);
      Selection minipropSelection = select.fromTo(propellerPos.method_10069(2, 1, 0), propellerPos.method_10069(2, 2, 0));
      ElementLink<WorldSectionElement> miniprop = world.showIndependentSection(minipropSelection, class_2350.field_11033);
      links.add(miniprop);
      world.moveSection(miniprop, new class_243(0.0, -1.0, 0.0), 0);
      world.setKineticSpeed(minipropSelection, -32.0F);
      scene.idle(20);
      scene.addInstruction(new PropellerParticleSpawningInstruction(miniprop, propellerPos.method_10069(2, 2, 0), class_2350.field_11033, 25, 2.0F, 3.0F, 0.7F));

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(0.0, 0.5, 0.0), 25, SmoothMovementUtils.quadraticRise()));
      }

      scene.idle(25);
      overlay.showText(60)
         .pointAt(util.vector().centerOf(propellerPos.method_10069(2, 2, 0)))
         .attachKeyFrame()
         .placeNearTarget()
         .text("Instead, additional forces are required");
      world.multiplyKineticSpeed(select.everywhere(), -1.0F);
      scene.addInstruction(new PropellerParticleSpawningInstruction(miniprop, propellerPos.method_10069(2, 2, 0), class_2350.field_11036, 50, 1.0F, 3.0F, 0.7F));

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(0.0, 0.5, 0.0), 50, SmoothMovementUtils.quadraticJump()));
      }

      scene.idle(50);
      world.multiplyKineticSpeed(select.everywhere(), -1.0F);
      scene.addInstruction(new PropellerParticleSpawningInstruction(miniprop, propellerPos.method_10069(2, 2, 0), class_2350.field_11033, 25, 1.0F, 3.0F, 0.7F));

      for (ElementLink<WorldSectionElement> link : links) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(0.0, -0.5, 0.0), 25, SmoothMovementUtils.quadraticRiseDual()));
      }

      scene.idle(30);
      world.hideIndependentSection(miniprop, class_2350.field_11036);
      scene.idle(15);
      world.moveSection(stirlingSection, new class_243(-1.0, 0.0, 0.0), 10);
      scene.idle(20);
      scene.addInstruction(new CustomToggleBaseShadowInstruction());
      world.toggleRedstonePower(util.select().fromTo(gearshiftPos, gearshiftPos.method_10084()));
      propellerRotate = new PropellerRotateInstruction(propellerPos, propellerLink, class_2350.field_11039, -32.0F, 4.0F);
      scene.addInstruction(propellerRotate);
      scene.addInstruction(new ChangePropellerRotateInstruction.SetParticles(propellerRotate, airship, 2.0F, -5.0F, 1.5F, false));
      ElementLink<WorldSectionElement> ground2 = world.showIndependentSection(util.select().fromTo(9, 0, 2, 39, 1, 6), class_2350.field_11039);
      ElementLink<WorldSectionElement>[] grounds = new ElementLink[]{ground, ground2};

      for (ElementLink<WorldSectionElement> link : grounds) {
         scene.addInstruction(CustomAnimateWorldSectionInstruction.move(link, new class_243(-0.5, 0.0, 0.0), 20, SmoothMovementUtils.quadraticRise()));
      }

      scene.idle(20);
      float movementDistance = 6.0F;
      int movementDuration = (int)(20.0F * movementDistance);

      for (ElementLink<WorldSectionElement> link : grounds) {
         world.moveSection(link, new class_243(-movementDistance, 0.0, 0.0), movementDuration);
      }

      scene.idle(10);
      movementDuration -= 10;
      class_238 aabb1 = new class_238(propellerPos.method_10069(0, 0, 2)).method_1012(4.0, 0.0, 0.0);
      class_238 aabb2 = new class_238(propellerPos.method_10069(0, 0, -2)).method_1012(4.0, 0.0, 0.0);
      overlay.chaseBoundingBoxOutline(PonderPalette.RED, aabb1, aabb1.method_1002(-5.0, 0.0, 0.0), 1);
      overlay.chaseBoundingBoxOutline(PonderPalette.RED, aabb1, aabb1, 100);
      overlay.chaseBoundingBoxOutline(PonderPalette.RED, aabb2, aabb2.method_1002(-5.0, 0.0, 0.0), 1);
      overlay.chaseBoundingBoxOutline(PonderPalette.RED, aabb2, aabb2, 100);
      scene.idle(10);
      movementDuration -= 10;
      scene.addInstruction(new AirflowAABBInstruction(PonderPalette.RED, aabb1, 90, class_2350.field_11039, 1.0F, 1.0F, false, false));
      scene.addInstruction(new AirflowAABBInstruction(PonderPalette.RED, aabb2, 90, class_2350.field_11039, 1.0F, 1.0F, false, false));
      scene.idle(15);
      movementDuration -= 15;
      overlay.showText(60)
         .pointAt(util.vector().topOf(propellerPos.method_10069(1, 0, 2)))
         .attachKeyFrame()
         .placeNearTarget()
         .text("At low movement speeds, Levitite significantly resists motion");
      scene.idle(movementDuration - 4);
      world.hideIndependentSection(ground, null);
      overlay.showControls(util.vector().topOf(gearshiftPos.method_10078()), Pointing.DOWN, 10).withItem(new class_1799(AllItems.BLAZE_CAKE.method_8389()));
      scene.idle(4);
      world.multiplyKineticSpeed(util.select().everywhere(), 2.0F);
      scene.addInstruction(new ChangePropellerRotateInstruction.SetRotationRate(propellerRotate, -64.0F));

      for (ElementLink<WorldSectionElement> link : grounds) {
         scene.addInstruction(
            CustomAnimateWorldSectionInstruction.move(link, new class_243(-2.0, 0.0, 0.0), 40, t -> SmoothMovementUtils.quadraticRise().apply(t) + t)
         );
      }

      scene.idle(20);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(ground2, new class_243(-0.5, 0.0, 0.0), 20, SmoothMovementUtils.quadraticRise()));
      scene.idle(20);
      movementDistance = 24.0F;
      movementDuration = (int)(movementDistance * 5.0F);
      world.moveSection(ground2, new class_243(-movementDistance, 0.0, 0.0), movementDuration);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, aabb1, aabb1.method_1002(-5.0, 0.0, 0.0), 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, aabb1, aabb1, 100);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, aabb2, aabb2.method_1002(-5.0, 0.0, 0.0), 1);
      scene.overlay().chaseBoundingBoxOutline(PonderPalette.INPUT, aabb2, aabb2, 100);
      scene.idle(10);
      movementDuration -= 10;
      scene.addInstruction(new AirflowAABBInstruction(PonderPalette.INPUT, aabb1, 90, class_2350.field_11039, 4.0F, 3.0F, false, false));
      scene.addInstruction(new AirflowAABBInstruction(PonderPalette.INPUT, aabb2, 90, class_2350.field_11039, 4.0F, 3.0F, false, false));
      scene.idle(15);
      movementDuration -= 15;
      scene.overlay()
         .showText(60)
         .pointAt(util.vector().topOf(propellerPos.method_10069(1, 0, 2)))
         .attachKeyFrame()
         .placeNearTarget()
         .text("This resistance drops at higher movement speeds");
      scene.idle(movementDuration);
      world.multiplyKineticSpeed(util.select().everywhere(), 0.0F);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(ground2, new class_243(-5.0, 0.0, 0.0), 50, SmoothMovementUtils.quadraticRiseDual()));
      ElementLink<WorldSectionElement> ground3 = world.showIndependentSection(util.select().fromTo(0, 0, 0, 8, 0, 8), class_2350.field_11039);
      world.moveSection(ground3, new class_243(5.0, 0.0, 0.0), 0);
      scene.addInstruction(CustomAnimateWorldSectionInstruction.move(ground3, new class_243(-5.0, 0.0, 0.0), 50, SmoothMovementUtils.quadraticRiseDual()));
      scene.addInstruction(new ChangePropellerRotateInstruction.StopRotation(propellerRotate, 30.0F));
      scene.idle(20);
      world.hideIndependentSection(ground2, null);
      scene.markAsFinished();
      scene.idle(30);
      scene.addInstruction(new CustomToggleBaseShadowInstruction());
   }
}
