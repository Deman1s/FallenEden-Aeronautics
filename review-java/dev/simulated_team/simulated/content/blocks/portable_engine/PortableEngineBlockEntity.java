package dev.simulated_team.simulated.content.blocks.portable_engine;

import com.simibubi.create.Create;
import com.simibubi.create.content.contraptions.IControlContraption.MovementMode;
import com.simibubi.create.content.contraptions.bearing.WindmillBearingBlockEntity.RotationDirection;
import com.simibubi.create.content.kinetics.base.GeneratingKineticBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollOptionBehaviour;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.index.SimStats;
import dev.simulated_team.simulated.multiloader.inventory.ContainerSlot;
import dev.simulated_team.simulated.multiloader.inventory.ItemInfoWrapper;
import dev.simulated_team.simulated.service.SimItemService;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.createmod.catnip.lang.LangBuilder;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1936;
import net.minecraft.class_2246;
import net.minecraft.class_2272;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_2398;
import net.minecraft.class_2400;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_310;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_3829;
import net.minecraft.class_4587;
import net.minecraft.class_5134;
import net.minecraft.class_5819;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_7225.class_7874;

public class PortableEngineBlockEntity extends GeneratingKineticBlockEntity implements class_3829 {
   public static int INFINITE_THRESHOLD = 51840000;
   public PortableEngineInventory inventory;
   private int burnTime = 0;
   private boolean superHeated = false;
   protected float generatedSpeed;
   protected ScrollOptionBehaviour<MovementMode> movementDirection;
   protected float clientAngle;
   public float lastHatchOpenTime = 0.0F;
   public float hatchOpenTime = 0.0F;
   protected boolean eatingCake = false;
   protected LerpedFloat visualSpeed = LerpedFloat.linear();
   protected LerpedFloat visualStrength = LerpedFloat.linear();
   public boolean openHatchOverride;

   public PortableEngineBlockEntity(class_2591<?> typeIn, class_2338 pos, class_2680 state) {
      super(typeIn, pos, state);
      this.inventory = new PortableEngineInventory(this);
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      this.movementDirection = new ScrollOptionBehaviour(
         RotationDirection.class,
         class_2561.method_43471("create.contraptions.windmill.rotation_direction"),
         this,
         new PortableEngineBlockEntity.PortableEngineValueBoxTransform()
      );
      this.movementDirection.withCallback(t -> this.onDirectionChanged());
      behaviours.add(this.movementDirection);
      super.addBehaviours(behaviours);
   }

   public void method_5448() {
      this.inventory.method_5448();
   }

   private void onDirectionChanged() {
      if (!this.field_11863.field_9236) {
         this.updateGeneratedRotation();
      }
   }

   protected static class_2338 getCameraPos() {
      class_1297 renderViewEntity = class_310.method_1551().field_1719;
      return renderViewEntity == null ? class_2338.field_10980 : renderViewEntity.method_24515();
   }

   public float getGeneratedSpeed() {
      return convertToDirection(
            this.generatedSpeed * (this.movementDirection.getValue() > 0 ? -1 : 1), (class_2350)this.method_11010().method_11654(class_2741.field_12481)
         )
         * (this.superHeated ? 2 : 1);
   }

   public void tick() {
      super.tick();
      boolean isLit = this.burnTime > 0;
      if (this.field_11863.field_9236) {
         float targetSpeed = this.isVirtual() ? this.speed : this.getGeneratedSpeed();
         this.visualSpeed.updateChaseTarget(targetSpeed);
         this.visualSpeed.tickChaser();
         float heatTarget = isLit ? 1.0F : 0.0F;
         float heatSpeed = 0.02F;
         if (this.visualStrength.getValue() > heatTarget) {
            heatSpeed = 0.1F;
         }

         this.visualStrength.chase(heatTarget, heatSpeed, Chaser.EXP);
         this.visualStrength.tickChaser();
         float s = this.visualSpeed.getValue() * 3.0F / 10.0F;
         float soundAngle = Math.abs(this.clientAngle % 90.0F) - 45.0F;
         if (soundAngle > 0.0F && soundAngle < Math.abs(s)) {
            double pRand = this.field_11863.method_8409().method_43058();
            double distSq = Sable.HELPER
               .distanceSquaredWithSubLevels(this.field_11863, JOMLConversion.atCenterOf(getCameraPos()), JOMLConversion.atCenterOf(this.field_11867));
            double dist = Math.sqrt(distSq);
            double ratio = 1.0 - dist / 8.0;
            if (ratio > 0.0) {
               SimSoundEvents.PORTABLE_ENGINE_PUFF.playAt(this.field_11863, this.field_11867, (float)ratio, 1.0F, false);
            }

            if (pRand < 0.05) {
               SimSoundEvents.PORTABLE_ENGINE_AMBIENT.playAt(this.field_11863, this.field_11867, 0.8F, 1.0F, false);
            }
         }

         this.clientAngle += s;
         this.clientAngle %= 360.0F;
         if (isLit && !this.isVirtual()) {
            this.spawnParticles();
         }

         this.updateHatchTime();
      }

      if (!this.isVirtual()) {
         if (this.getGeneratedSpeed() != 0.0F && this.getSpeed() == 0.0F) {
            this.updateGeneratedRotation();
         }

         ContainerSlot slot = this.inventory.slot;
         class_1799 stack = slot.getStack();
         boolean previousSuperHeated = false;
         if (this.burnTime > 0 && !this.isCurrentFuelInfinite()) {
            this.burnTime--;
            if (PortableEngineBlock.analogPower(this.burnTime) != PortableEngineBlock.analogPower(this.burnTime + 1)) {
               this.field_11863.method_8452(this.method_11016(), this.method_11010().method_26204());
            }
         }

         if (this.burnTime <= 0 && !this.inventory.method_5442()) {
            this.burnTime = SimItemService.INSTANCE.getBurnTime(stack);
            this.superHeated = this.getNextSuperHeated();
            if (this.burnTime > 0) {
               if (stack.method_7947() == 1 && stack.method_7909().method_7857()) {
                  slot.setStack(slot.getType().method_7858().method_7854());
               } else {
                  slot.shrink(1L);
               }
            }
         }

         if (this.burnTime <= 0) {
            this.superHeated = false;
         }

         boolean isLitState = PortableEngineBlock.isLitState(this.method_11010());
         int generatedSpeed = 32;
         if (this.generatedSpeed == 0.0F && isLit && this.getSpeed() != 0.0) {
            float newSpeed = convertToDirection(
               this.movementDirection.getValue() > 0 ? -1.0F : 1.0F, (class_2350)this.method_11010().method_11654(class_2741.field_12481)
            );
            if (class_3532.method_17822(newSpeed) != class_3532.method_17822(this.getSpeed())) {
               this.generatedSpeed = isLit ? 32.0F : 0.0F;
               MovementMode[] directions = MovementMode.values();
               MovementMode existingValue = directions[this.movementDirection.getValue()];
               this.movementDirection.setValue((existingValue.ordinal() + 1) % directions.length);
               this.updateGeneratedRotation();
            }
         }

         this.generatedSpeed = isLit ? 32.0F : 0.0F;
         if (isLitState && !isLit) {
            this.field_11863.method_8652(this.method_11016(), (class_2680)this.method_11010().method_11657(class_2741.field_12548, false), 2);
            this.updateGeneratedRotation();
         }

         if (!isLitState && isLit) {
            this.field_11863.method_8652(this.method_11016(), (class_2680)this.method_11010().method_11657(class_2741.field_12548, true), 2);
            this.field_11863
               .method_8396(
                  null,
                  this.field_11867,
                  SimSoundEvents.PORTABLE_ENGINE_ROARS.event(),
                  class_3419.field_15245,
                  0.125F + this.field_11863.field_9229.method_43057() * 0.125F,
                  0.75F - this.field_11863.field_9229.method_43057() * 0.25F
               );
            class_243 pos = VecHelper.getCenterOf(this.field_11867);
            class_2350 direction = (class_2350)this.method_11010().method_11654(class_2741.field_12481);
            class_2382 N = direction.method_10163();
            class_243 N2 = new class_243(N.method_10263(), N.method_10264(), N.method_10260());
            pos = pos.method_1031(-N.method_10263() * 0.53, -0.1, -N.method_10260() * 0.53);
            class_243 speed = VecHelper.offsetRandomly(class_243.field_1353, class_5819.method_43047(), 0.01F).method_1019(N2.method_1021(-0.03));

            for (int i = 0; i < 2; i++) {
               class_243 random = VecHelper.offsetRandomly(class_243.field_1353, class_5819.method_43047(), 0.1F);
               random = random.method_1020(N2.method_1021(random.method_1026(N2)));
               pos = pos.method_1019(random);
               this.field_11863
                  .method_8406(class_2398.field_11240, pos.field_1352, pos.field_1351, pos.field_1350, speed.field_1352, speed.field_1351, speed.field_1350);
            }

            this.updateGeneratedRotation();
         }

         if (this.superHeated && isLitState && isLit) {
            this.updateGeneratedRotation();
         }

         if (!this.field_11863.method_8608()) {
            if (this.eatingCake) {
               this.eatingCake = false;
               this.sendData();
            }

            class_2350 direction = ((class_2350)this.method_11010().method_11654(PortableEngineBlock.HORIZONTAL_FACING)).method_10153();
            class_2338 front = this.method_11016().method_10093(direction);
            long time = this.field_11863.method_8510() % 60L;
            if (time == 0L && this.field_11863.method_8320(front).method_27852(class_2246.field_10183)) {
               this.eatingCake = true;
               this.sendData();
               class_2680 state = this.field_11863.method_8320(front);
               if ((Integer)state.method_11654(class_2272.field_10739) < 6) {
                  this.field_11863.method_8652(front, (class_2680)state.method_28493(class_2272.field_10739), 2);
               } else {
                  this.field_11863.method_8650(front, false);
                  class_238 aabb = new class_238(this.method_11016()).method_1014(8.0);

                  for (class_1657 player : this.field_11863.method_18467(class_1657.class, aabb)) {
                     SimStats.PORTABLE_ENGINES_FED.awardTo(player);
                  }
               }

               this.burnTime += 100;
               this.field_11863.method_8396(null, this.method_11016(), class_3417.field_20614, class_3419.field_15245, 1.0F, 1.0F);
            }
         }
      }
   }

   public float getHatchOpenTime(float partialTicks) {
      return class_3532.method_16439(partialTicks, this.lastHatchOpenTime, this.hatchOpenTime);
   }

   private void updateHatchTime() {
      boolean openHatch = false;
      class_2338 pos = this.method_11016();
      class_243 center = pos.method_46558();

      for (class_1657 player : this.field_11863.method_18467(class_1657.class, new class_238(pos).method_1014(7.0))) {
         if (Sable.HELPER.distanceSquaredWithSubLevels(this.field_11863, player.method_33571(), center)
            < class_3532.method_33723(player.method_45325(class_5134.field_47758) + 0.7)) {
            openHatch = this.canOpenHatch(player);
            if (openHatch) {
               break;
            }
         }
      }

      openHatch |= this.openHatchOverride;
      float speed = 1.35F;
      int dir = openHatch ? 1 : -1;
      if (this.eatingCake) {
         dir = -dir * 5;
      }

      this.lastHatchOpenTime = this.hatchOpenTime;
      this.hatchOpenTime = Math.clamp(this.hatchOpenTime + dir * 1.35F, 0.0F, 10.0F);
   }

   private boolean canOpenHatch(class_1657 player) {
      class_1799 heldItem = player.method_6047();
      return this.inventory.insertGeneral(ItemInfoWrapper.generateFromStack(heldItem), heldItem.method_7947(), true) > 0;
   }

   public void spawnParticles() {
      class_243 hatchPos = VecHelper.getCenterOf(this.field_11867);
      class_2350 direction = (class_2350)this.method_11010().method_11654(class_2741.field_12481);
      class_2382 facingDirI = direction.method_10163();
      class_243 facingDir = new class_243(facingDirI.method_10263(), facingDirI.method_10264(), facingDirI.method_10260());
      class_243 rightDir = facingDir.method_1024((float) (Math.PI / 2));
      hatchPos = hatchPos.method_1031(-facingDirI.method_10263() * 0.53, -0.1, -facingDirI.method_10260() * 0.53);
      if (Create.RANDOM.nextFloat() < 0.12) {
         class_243 random = VecHelper.offsetRandomly(class_243.field_1353, class_5819.method_43047(), 0.15F);
         random = random.method_1020(facingDir.method_1021(random.method_1026(facingDir)));
         hatchPos = hatchPos.method_1019(random);
         if (this.isSuperHeated() && Create.RANDOM.nextFloat() < 0.3) {
            class_2400 var16 = class_2398.field_11240;
         } else {
            class_2400 randomx = class_2398.field_11251;
         }

         class_243 var17 = VecHelper.offsetRandomly(class_243.field_1353, class_5819.method_43047(), 0.01F);
      }

      for (int i = -1; i < 2; i += 2) {
         if (Create.RANDOM.nextFloat() < 0.25) {
            class_243 random = VecHelper.offsetRandomly(class_243.field_1353, class_5819.method_43047(), 0.0625F);
            class_243 pos = class_243.method_26410(this.field_11867, 0.6875)
               .method_1019(facingDir.method_1021(0.5))
               .method_1019(rightDir.method_1021(0.5 * i))
               .method_1019(random);
            class_243 speed = VecHelper.offsetRandomly(class_243.field_1353, class_5819.method_43047(), 0.01F);
            this.field_11863
               .method_8406(class_2398.field_11251, pos.field_1352, pos.field_1351, pos.field_1350, speed.field_1352, speed.field_1351, speed.field_1350);
         }
      }

      if (this.hatchOpenTime > 0.0F && Create.RANDOM.nextFloat() < 0.08) {
         class_243 random = VecHelper.offsetRandomly(class_243.field_1353, class_5819.method_43047(), 0.1F);
         random = random.method_1020(facingDir.method_1021(random.method_1026(facingDir)));
         hatchPos = hatchPos.method_1019(random);
         this.field_11863
            .method_8406(
               this.isSuperHeated() ? class_2398.field_22246 : class_2398.field_11240,
               hatchPos.field_1352,
               hatchPos.field_1351,
               hatchPos.field_1350,
               0.0,
               0.0,
               0.0
            );
      }
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   public void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.write(compound, registries, clientPacket);
      compound.method_10556("SuperHeated", this.superHeated);
      compound.method_10548("GeneratedSpeed", this.generatedSpeed);
      compound.method_10556("EatingCake", this.eatingCake);
      compound.method_10566("Inventory", this.inventory.write(registries));
      compound.method_10569("BurnTime", this.burnTime);
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.read(compound, registries, clientPacket);
      this.superHeated = compound.method_10577("SuperHeated");
      this.inventory.read(registries, compound.method_10562("Inventory"));
      this.burnTime = compound.method_10550("BurnTime");
      this.generatedSpeed = compound.method_10583("GeneratedSpeed");
      this.eatingCake = compound.method_10577("EatingCake");
      if (clientPacket || this.isVirtual()) {
         this.visualSpeed.chase(this.getGeneratedSpeed(), 0.125, Chaser.EXP);
      }
   }

   public boolean addToGoggleTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      super.addToGoggleTooltip(tooltip, isPlayerSneaking);
      SimLang.translate("portable_engine.tooltip_name").text(":").forGoggles(tooltip);
      class_1799 currentStack = this.inventory.slot.getStack();
      boolean hasByProduct = !currentStack.method_7960() && SimItemService.INSTANCE.getBurnTime(currentStack) == 0;
      LangBuilder noFuel = SimLang.translate("portable_engine.none").style(class_124.field_1061);
      LangBuilder stackName = SimLang.builder().add(currentStack.method_7964()).text(" x" + currentStack.method_7947()).style(class_124.field_1060);
      if (!this.isCurrentFuelInfinite()) {
         String langKey = hasByProduct ? "byproduct" : "fuel";
         SimLang.translate("portable_engine." + langKey, currentStack.method_7960() ? noFuel : stackName).style(class_124.field_1080).forGoggles(tooltip);
      }

      if (this.burnTime > 0) {
         int seconds = this.getCurrentBurnTime() / 20;
         int secondsTotal = this.getTotalBurnTime() / 20;
         LangBuilder infiniteLang = SimLang.translate("portable_engine.infinite").style(class_124.field_1076);
         LangBuilder timeLang = SimLang.text(this.getTime(secondsTotal)).style(this.isSuperHeated() ? class_124.field_1065 : class_124.field_1075);
         SimLang.translate("portable_engine.time", this.isTotalFuelInfinite() ? infiniteLang : timeLang).style(class_124.field_1080).forGoggles(tooltip);
         if (this.superHeated) {
            if (this.isCurrentFuelInfinite()) {
               SimLang.translate("portable_engine.superheated").style(class_124.field_1065).forGoggles(tooltip);
            } else {
               SimLang.translate("portable_engine.superheated_time", this.getTime(this.getNextSuperHeated() ? secondsTotal : seconds))
                  .style(class_124.field_1065)
                  .forGoggles(tooltip);
            }
         }
      }

      return true;
   }

   private String getTime(int sec) {
      String s = "";
      int min = sec / 60;
      int hour = min / 60;
      sec = Math.floorMod(sec, 60);
      min = Math.floorMod(min, 60);
      if (hour > 0) {
         s = s + hour + "h ";
      }

      if (min < 10 && hour > 0) {
         s = s + "0";
      }

      if (min > 0 || hour > 0) {
         s = s + min + "m ";
      }

      if (sec < 10 && min > 0) {
         s = s + "0";
      }

      return s + sec + "s";
   }

   public boolean isCurrentFuelInfinite() {
      return this.burnTime >= INFINITE_THRESHOLD;
   }

   public boolean isTotalFuelInfinite() {
      return this.getNextBurnTime() >= INFINITE_THRESHOLD || this.isCurrentFuelInfinite();
   }

   public int getCurrentBurnTime() {
      return this.burnTime;
   }

   public void setCurrentBurnTime(int value) {
      this.burnTime = value;
   }

   public int getTotalBurnTime() {
      return this.getCurrentBurnTime() + this.inventory.slot.getStack().method_7947() * this.getNextBurnTime();
   }

   private int getNextBurnTime() {
      return SimItemService.INSTANCE.getBurnTime(this.inventory.slot.getStack());
   }

   public boolean isSuperHeated() {
      return this.superHeated;
   }

   public void setSuperHeated(boolean value) {
      this.superHeated = value;
   }

   private boolean getNextSuperHeated() {
      return SimItemService.INSTANCE.getSuperheatedBurnTime(this.inventory.slot.getStack()) > 0;
   }

   private static class PortableEngineValueBoxTransform extends ValueBoxTransform {
      public class_243 getLocalOffset(class_1936 var1, class_2338 var2, class_2680 var3) {
         class_2350 var4 = (class_2350)var3.method_11654(PortableEngineBlock.HORIZONTAL_FACING);
         float var5 = AngleHelper.horizontalAngle(var4);
         return VecHelper.rotateCentered(VecHelper.voxelSpace(8.0, 13.5, 7.4F), var5, class_2351.field_11052);
      }

      public void rotate(class_1936 var1, class_2338 var2, class_2680 var3, class_4587 var4) {
         float var5 = AngleHelper.horizontalAngle((class_2350)var3.method_11654(class_2741.field_12481));
         ((PoseTransformStack)((PoseTransformStack)TransformStack.of(var4).rotateYDegrees(var5)).rotateXDegrees(90.0F)).translate(0.0, 0.1, 0.0);
      }
   }
}
