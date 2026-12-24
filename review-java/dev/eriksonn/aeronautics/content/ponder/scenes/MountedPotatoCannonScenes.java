package dev.eriksonn.aeronautics.content.ponder.scenes;

import com.simibubi.create.AllEntityTypes;
import com.simibubi.create.content.equipment.potatoCannon.PotatoProjectileEntity;
import com.simibubi.create.foundation.particle.AirParticleData;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder.WorldInstructions;
import dev.eriksonn.aeronautics.content.blocks.mounted_potato_cannon.MountedPotatoCannonBlockEntity;
import java.util.Objects;
import java.util.Random;
import net.createmod.catnip.math.Pointing;
import net.createmod.catnip.nbt.NBTHelper;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.EntityElement;
import net.createmod.ponder.api.scene.EffectInstructions;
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
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2509;
import net.minecraft.class_2520;
import net.minecraft.class_2741;

public class MountedPotatoCannonScenes {
   public static void mountedPotatoCannonIntro(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      WorldInstructions world = scene.world();
      SelectionUtil select = util.select();
      OverlayInstructions overlay = scene.overlay();
      VectorUtil vector = util.vector();
      PositionUtil grid = util.grid();
      scene.title("mounted_potato_cannon", "Using the Mounted Potato Cannon");
      scene.configureBasePlate(0, 0, 5);
      scene.showBasePlate();
      class_2338 cannon = grid.at(2, 2, 2);
      class_2338 lever = grid.at(1, 2, 3);
      class_2338 beltInput = grid.at(0, 1, 3);
      Selection cannonAll = select.fromTo(2, 1, 2, 2, 2, 3);
      Selection itemInput = select.fromTo(0, 1, 2, 1, 2, 5).substract(select.position(lever)).add(select.position(2, 0, 5));
      Selection kinetics = select.fromTo(3, 0, 2, 5, 2, 2).substract(select.fromTo(3, 0, 2, 4, 0, 2));
      class_1799 potato = new class_1799(class_1802.field_8512);
      class_243 aimingVec = vector.of(0.0, 0.0, -0.9);
      class_243 barrelVec = vector.centerOf(cannon).method_1019(aimingVec.method_1021(1.2));
      Random rnd = new Random();
      world.showSection(cannonAll.substract(select.position(cannon)), class_2350.field_11036);
      world.showSection(select.position(lever), class_2350.field_11036);
      scene.idle(15);
      world.showSection(select.position(cannon), class_2350.field_11033);
      scene.idle(20);
      overlay.showText(80).text("The Mounted Potato Cannon is a block version of the Potato Cannon").placeNearTarget().pointAt(vector.centerOf(cannon));
      scene.idle(100);
      overlay.showText(70)
         .text("It accepts the same ammo as the Potato Cannon...")
         .colored(PonderPalette.INPUT)
         .pointAt(vector.centerOf(cannon))
         .placeNearTarget()
         .attachKeyFrame();
      scene.idle(10);
      overlay.showControls(vector.blockSurface(cannon, class_2350.field_11036), Pointing.DOWN, 30).withItem(potato).rightClick();
      scene.idle(70);
      world.showSection(itemInput, class_2350.field_11033);
      world.setKineticSpeed(select.position(2, 0, 5), 32.0F);
      world.setKineticSpeed(select.fromTo(1, 1, 5, 0, 1, 2), -32.0F);
      scene.idle(20);
      overlay.showText(80)
         .text("...and can be loaded by automated means")
         .colored(PonderPalette.INPUT)
         .pointAt(vector.centerOf(cannon.method_10067()))
         .placeNearTarget();
      scene.idle(10);

      for (int i = 0; i < 4; i++) {
         world.createItemOnBelt(beltInput, class_2350.field_11039, potato);
         scene.idle(20);
         world.removeItemsFromBelt(grid.at(1, 1, 3));
         world.flapFunnel(grid.at(1, 2, 3), false);
      }

      scene.idle(20);
      world.hideSection(itemInput, class_2350.field_11036);
      scene.idle(30);
      world.showSection(kinetics, class_2350.field_11033);
      scene.idle(6);
      world.setKineticSpeed(select.position(cannon), -16.0F);
      world.setKineticSpeed(select.fromTo(5, 2, 2, 3, 2, 2), -16.0F);
      world.setKineticSpeed(select.fromTo(5, 0, 2, 5, 1, 2), 16.0F);
      windUpMountedPotatoCannon(scene, select.position(cannon), 30);
      overlay.showText(80)
         .attachKeyFrame()
         .text("Use rotational force to charge up the Cannon")
         .placeNearTarget()
         .pointAt(vector.blockSurface(cannon, class_2350.field_11039));
      scene.idle(100);
      overlay.showText(80)
         .attachKeyFrame()
         .text("After the Cannon is fully charged, power it with redstone to fire")
         .colored(PonderPalette.RED)
         .placeNearTarget()
         .pointAt(vector.blockSurface(lever, class_2350.field_11034).method_1031(-0.25, 0.0, 0.0));
      scene.idle(40);
      scene.effects().indicateRedstone(lever);
      world.toggleRedstonePower(select.position(lever));
      world.cycleBlockProperty(cannon, class_2741.field_12484);

      for (int i = 0; i < 3; i++) {
         if (i == 1) {
            overlay.showText(60)
               .text("The Cannon can be continuously powered for automatic fire")
               .colored(PonderPalette.BLUE)
               .placeNearTarget()
               .pointAt(vector.centerOf(cannon));
         }

         fireMountedPotatoCannon(scene, select.position(cannon));
         playMountedPotatoCannonParticles(scene, barrelVec, aimingVec, rnd);
         spawnPotatoCannonProjectile(scene, potato, barrelVec, aimingVec, false);
         scene.idle(10);
         windUpMountedPotatoCannon(scene, select.position(cannon), 30);
         if (i == 2) {
            scene.effects().indicateRedstone(lever);
            world.toggleRedstonePower(select.position(lever));
            world.cycleBlockProperty(cannon, class_2741.field_12484);
         }

         scene.idle(50);
      }
   }

   private static void windUpMountedPotatoCannon(SceneBuilder scene, Selection cannon, int windupTime) {
      scene.world()
         .modifyBlockEntityNBT(
            cannon,
            MountedPotatoCannonBlockEntity.class,
            tag -> {
               class_2487 inventory = new class_2487();
               inventory.method_10566(
                  "item", (class_2520)class_1799.field_49266.encodeStart(class_2509.field_11560, new class_1799(class_1802.field_8567)).result().orElseThrow()
               );
               tag.method_10566("inventory", inventory);
               tag.method_10569("ItemTimer", 20);
               NBTHelper.writeEnum(tag, "State", MountedPotatoCannonBlockEntity.State.CHARGING);
               tag.method_10569("ChargeTimer", windupTime);
            }
         );
   }

   private static void fireMountedPotatoCannon(SceneBuilder scene, Selection cannon) {
      scene.world().modifyBlockEntityNBT(cannon, MountedPotatoCannonBlockEntity.class, tag -> {
         tag.method_10566("inventory", new class_2487());
         tag.method_10569("BarrelTimer", 0);
         tag.method_10569("ItemTimer", 0);
         NBTHelper.writeEnum(tag, "State", MountedPotatoCannonBlockEntity.State.FIRING);
      });
   }

   private static void playMountedPotatoCannonParticles(SceneBuilder scene, class_243 pos, class_243 aiming, Random rnd) {
      EffectInstructions effects = scene.effects();

      for (int i = 0; i < 8; i++) {
         class_243 vel = aiming.method_1019(new class_243(rnd.nextDouble() - 0.5, rnd.nextDouble() - 0.5, rnd.nextDouble() - 0.5)).method_1021(1.5);
         effects.emitParticles(pos, effects.simpleParticleEmitter(new AirParticleData(0.5F, 0.1F), vel), 1.0F, 1);
      }
   }

   private static ElementLink<EntityElement> spawnPotatoCannonProjectile(SceneBuilder scene, class_1799 stack, class_243 pos, class_243 aiming, boolean physics) {
      return scene.world().createEntity(level -> {
         PotatoProjectileEntity entity = Objects.requireNonNull((PotatoProjectileEntity)AllEntityTypes.POTATO_PROJECTILE.create(level), "entity");
         entity.setItem(stack);
         entity.method_33574(pos);
         entity.field_6014 = pos.field_1352;
         entity.field_6036 = pos.field_1351;
         entity.field_5969 = pos.field_1350;
         entity.method_18799(aiming.method_1021(2.5));
         entity.field_5960 = !physics;
         return entity;
      });
   }
}
