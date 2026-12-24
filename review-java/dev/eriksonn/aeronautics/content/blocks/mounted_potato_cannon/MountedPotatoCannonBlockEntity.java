package dev.eriksonn.aeronautics.content.blocks.mounted_potato_cannon;

import com.simibubi.create.AllEntityTypes;
import com.simibubi.create.AllSoundEvents;
import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.api.equipment.potatoCannon.PotatoCannonProjectileType;
import com.simibubi.create.content.equipment.potatoCannon.PotatoCannonAmmo;
import com.simibubi.create.content.equipment.potatoCannon.PotatoProjectileEntity;
import com.simibubi.create.content.kinetics.base.DirectionalKineticBlock;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.foundation.particle.AirParticleData;
import dev.eriksonn.aeronautics.config.AeroConfig;
import dev.eriksonn.aeronautics.data.AeroLang;
import dev.eriksonn.aeronautics.index.AeroAdvancements;
import dev.eriksonn.aeronautics.mixinterface.PotatoProjectileEntityExtension;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import net.createmod.catnip.math.VecHelper;
import net.createmod.catnip.nbt.NBTHelper;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3829;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5819;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.class_7225.class_7874;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class MountedPotatoCannonBlockEntity extends KineticBlockEntity implements BlockEntitySubLevelActor, IHaveGoggleInformation, class_3829 {
   private static final Vector3d RECOIL_DIR = new Vector3d();
   private static final Vector3d RECOIL_CENTER = new Vector3d();
   private MountedPotatoCannonBlockEntity.State currentState = MountedPotatoCannonBlockEntity.State.CHARGING;
   private final MountedPotatoCannonInventory inventory;
   private float chargeTimer;
   private int initialAmmoReloadTicks = -1;
   private float recoilMagnitude;
   boolean needsClientUpdate;
   private boolean blocked;
   private double blockedLength;
   private int itemRotationId;
   private int barrelTimer;
   private int itemTimer;
   private float animationSpeed;
   private float angle;
   private float previousAngle;

   public MountedPotatoCannonBlockEntity(class_2591<?> typeIn, class_2338 pos, class_2680 state) {
      super(typeIn, pos, state);
      this.chargeTimer = 0.0F;
      this.recoilMagnitude = 0.0F;
      this.inventory = new MountedPotatoCannonInventory(this);
      this.barrelTimer = 100;
      this.needsClientUpdate = false;
      this.itemTimer = 20;
   }

   public void initialize() {
      super.initialize();
      this.inventory.updateCachedType(this.field_11863.method_30349(), this.inventory.slot.getStack());
      this.resetAndUpdate();
   }

   public void tick() {
      super.tick();
      if (this.recoilMagnitude > 0.0F) {
         this.recoilMagnitude *= 0.5F;
      }

      if (this.field_11863.method_8608()) {
         this.previousAngle = this.angle;
         float targetSpeed = Math.abs(this.speed);
         float maxTarget = 32.0F;
         targetSpeed = (float)(1.0 - Math.exp(-targetSpeed / maxTarget)) * maxTarget;
         targetSpeed *= 0.3F;
         this.animationSpeed = this.animationSpeed + (targetSpeed - this.animationSpeed) * 0.3F;
         this.angle = this.angle + this.animationSpeed;
         if (this.angle > 360.0F) {
            this.angle -= 360.0F;
            this.previousAngle -= 360.0F;
         }
      }

      if (this.itemTimer < 20) {
         this.itemTimer++;
      }

      if (this.barrelTimer < 100) {
         this.barrelTimer++;
      }

      this.updateBlockedState();
      switch (this.currentState) {
         case CHARGED:
            boolean internalBlocked = this.blocked;
            class_2680 targetState = this.field_11863
               .method_8320(this.method_11016().method_10093((class_2350)this.method_11010().method_11654(DirectionalKineticBlock.FACING)));
            if (class_2246.field_37555 == targetState.method_26204()) {
               internalBlocked = false;
            }

            if (!internalBlocked && (Boolean)this.method_11010().method_11654(MountedPotatoCannonBlock.POWERED)) {
               this.currentState = MountedPotatoCannonBlockEntity.State.FIRING;
               this.barrelTimer = 0;
            }
            break;
         case FIRING:
            this.animationSpeed = this.barrelTimer * 75;
            if (this.barrelTimer > 2) {
               if (this.field_11863.field_9236) {
                  this.speed = 0.2F;
               }

               PotatoCannonAmmo ammo = this.getInventory().getAmmo();
               if (ammo != null) {
                  this.getInventory().extractSlot(0, 1, false);
                  class_243 barrelPos = this.getBarrelPos();
                  class_2680 cannonTargetState = this.field_11863
                     .method_8320(this.method_11016().method_10093((class_2350)this.method_11010().method_11654(DirectionalKineticBlock.FACING)));
                  if (this.blocked && class_2246.field_37555 == cannonTargetState.method_26204()) {
                     barrelPos = new class_243(
                           this.method_11016().method_10263() + 0.5, this.method_11016().method_10264() + 0.5, this.method_11016().method_10260() + 0.5
                        )
                        .method_1019(this.getAimingVector().method_1021(this.blockedLength / 1.725F));
                  }

                  if (this.field_11863.field_9236) {
                     for (int i = 0; i < 8; i++) {
                        class_243 vel = this.getAimingVector();
                        class_5819 rnd = this.field_11863.method_8409();
                        vel = vel.method_1019(new class_243(rnd.method_43058() - 0.5, rnd.method_43058() - 0.5, rnd.method_43058() - 0.5).method_1021(1.0));
                        vel = vel.method_1021(1.5);
                        this.field_11863
                           .method_8406(
                              new AirParticleData(0.5F, 0.1F),
                              barrelPos.field_1352,
                              barrelPos.field_1351,
                              barrelPos.field_1350,
                              vel.field_1352,
                              vel.field_1351,
                              vel.field_1350
                           );
                     }
                  } else {
                     PotatoCannonProjectileType type = ammo.type();
                     class_243 motion = this.getAimingVector().method_1021(type.velocityMultiplier() * 2.0);
                     class_243 sprayBase = VecHelper.rotate(
                        new class_243(0.0, 0.1, 0.0), 360.0F * this.field_11863.field_9229.method_43057(), class_2351.field_11051
                     );
                     float sprayChange = 360.0F / type.split();

                     for (int i = 0; i < type.split(); i++) {
                        PotatoProjectileEntity shootyBoomBoom = (PotatoProjectileEntity)AllEntityTypes.POTATO_PROJECTILE.create(this.method_10997());
                        if (shootyBoomBoom != null) {
                           shootyBoomBoom.setItem(ammo.stack());
                           ((PotatoProjectileEntityExtension)shootyBoomBoom).aeronautics$setDamageMultiplier(2.0F);
                           ((PotatoProjectileEntityExtension)shootyBoomBoom).aeronautics$setIsFromMountedPotatoCannon(true);
                           class_243 splitMotion = motion;
                           if (type.split() > 1) {
                              float imperfection = 40.0F * (this.field_11863.field_9229.method_43057() - 0.5F);
                              class_243 sprayOffset = VecHelper.rotate(sprayBase, i * sprayChange + imperfection, class_2351.field_11051);
                              splitMotion = motion.method_1019(VecHelper.lookAt(sprayOffset, motion));
                           }

                           shootyBoomBoom.method_5814(barrelPos.field_1352, barrelPos.field_1351, barrelPos.field_1350);
                           shootyBoomBoom.method_18799(splitMotion);
                           this.field_11863.method_8649(shootyBoomBoom);
                        }
                     }

                     this.recoilMagnitude = type.split() / 2.0F * AeroConfig.server().physics.mountedPotatoCannonMagnitude.getF();
                     AllSoundEvents.FWOOMP
                        .playOnServer(this.field_11863, this.field_11867, 1.0F, ammo.type().soundPitch() + this.field_11863.field_9229.method_43057() * 0.2F);
                     AeroAdvancements.HEAVIER_ARTILLERY.awardToNearby(this.method_11016(), this.field_11863);
                  }
               }

               this.resetToCharging();
            }
            break;
         case CHARGING:
            if (this.initialAmmoReloadTicks != -1) {
               if (this.chargeTimer < 1.0F) {
                  this.chargeTimer = this.chargeTimer + this.getChargeUpSpeed();
               }

               if (this.chargeTimer >= 1.0F) {
                  this.currentState = MountedPotatoCannonBlockEntity.State.CHARGED;
               }
            }
      }
   }

   private void updateBlockedState() {
      class_243 pos = new class_243(this.field_11867.method_10263() + 0.5, this.field_11867.method_10264() + 0.5, this.field_11867.method_10260() + 0.5);
      class_243 beginning = pos.method_1019(this.getAimingVector().method_1021(0.65F));
      class_243 end = pos.method_1019(this.getAimingVector().method_1021(1.15F));
      class_3965 ray = this.field_11863.method_17742(new class_3959(beginning, end, class_3960.field_17558, class_242.field_1348, class_3726.method_16194()));
      Vector3dc projected = Sable.HELPER.projectOutOfSubLevel(this.method_10997(), JOMLConversion.toJOML(ray.method_17784()));
      this.blocked = ray.method_17783() != class_240.field_1333;
      this.blockedLength = 1.0 - (projected.length() - beginning.method_1033()) / (end.method_1033() - beginning.method_1033()) + 0.1875;
      if (this.blocked != (Boolean)this.method_11010().method_11654(MountedPotatoCannonBlock.BLOCKED)) {
         this.field_11863.method_8501(this.method_11016(), (class_2680)this.method_11010().method_11657(MountedPotatoCannonBlock.BLOCKED, this.blocked));
      }
   }

   public void sable$physicsTick(ServerSubLevel subLevel, RigidBodyHandle handle, double timeStep) {
      if (this.recoilMagnitude > 0.0F) {
         RECOIL_DIR.set(
            JOMLConversion.toJOML(
               class_243.method_24954(((class_2350)this.method_11010().method_11654(DirectionalKineticBlock.FACING)).method_10153().method_10163())
            )
         );
         RECOIL_CENTER.set(JOMLConversion.toJOML(class_243.method_24953(this.method_11016())));
         RECOIL_DIR.mul(this.recoilMagnitude);
         handle.applyImpulseAtPoint(RECOIL_CENTER, RECOIL_DIR);
      }
   }

   public void resetAndUpdate() {
      this.currentState = MountedPotatoCannonBlockEntity.State.CHARGING;
      this.initialAmmoReloadTicks = -1;
      this.chargeTimer = 0.0F;
      this.itemTimer = 0;
      this.itemRotationId = -1;
      PotatoCannonAmmo ammo = this.getInventory().getAmmo();
      if (ammo != null) {
         this.initialAmmoReloadTicks = ammo.type().reloadTicks();
         this.itemRotationId = this.field_11863.method_8409().method_43048(10000);
      }

      if (!this.field_11863.method_8608()) {
         this.needsClientUpdate = true;
      }
   }

   private void resetToCharging() {
      this.currentState = MountedPotatoCannonBlockEntity.State.CHARGING;
      this.itemTimer = 0;
      this.chargeTimer = 0.0F;
   }

   protected void write(class_2487 compound, boolean clientPacket) {
      this.write(compound, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.write(compound, registries, clientPacket);
      compound.method_10566("inventory", this.inventory.write(registries));
      compound.method_10569("ItemRotationID", this.itemRotationId);
      compound.method_10569("ItemTimer", this.itemTimer);
      compound.method_10548("ChargeTimer", this.chargeTimer);
      NBTHelper.writeEnum(compound, "State", this.currentState);
      compound.method_10569("BarrelTimer", this.barrelTimer);
      if (clientPacket) {
         compound.method_10556("NeedsUpdate", this.needsClientUpdate);
         this.needsClientUpdate = false;
      }
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.read(compound, registries, clientPacket);
      this.inventory.read(registries, compound.method_10562("inventory"));
      this.inventory.updateCachedType(registries, this.inventory.slot.getStack());
      if (clientPacket && compound.method_10577("NeedsUpdate")) {
         this.resetAndUpdate();
      }

      this.chargeTimer = compound.method_10583("ChargeTimer");
      this.barrelTimer = compound.method_10550("BarrelTimer");
      this.itemRotationId = compound.method_10550("ItemRotationID");
      this.itemTimer = compound.method_10550("ItemTimer");
      this.currentState = (MountedPotatoCannonBlockEntity.State)NBTHelper.readEnum(compound, "State", MountedPotatoCannonBlockEntity.State.class);
   }

   private float getChargeUpSpeed() {
      return this.initialAmmoReloadTicks != -1 && this.getSpeed() != 0.0F ? Math.abs(this.getSpeed()) / (64 * this.initialAmmoReloadTicks) : 0.0F;
   }

   public float getBarrelDistance(float partialTick) {
      float normalizedTimer = this.barrelTimer - 1 + partialTick;
      float x = Math.max(normalizedTimer - 0.5F, 0.0F);
      double recoilMultiplier = 0.75;
      float distance = (float)(Math.E * (x * 0.75) * Math.exp(-x));
      return -0.5F * distance;
   }

   public float getBellowDistance(float partialTick) {
      float normalizedTimer = this.barrelTimer - 1 + partialTick;
      float distance;
      if (this.currentState == MountedPotatoCannonBlockEntity.State.FIRING) {
         distance = 1.0F - (1.0F - normalizedTimer) * 0.75F;
      } else {
         distance = 1.0F - Math.min(this.chargeTimer + this.getChargeUpSpeed() * partialTick, 1.0F);
      }

      distance = Math.min(distance, 1.0F);
      distance = Math.max(distance, 0.0F);
      return distance * 0.15F;
   }

   public float getCogwheelAngle(float partialTicks) {
      return class_3532.method_16439(partialTicks, this.previousAngle, this.angle);
   }

   public float getCogwheelSpeed() {
      return -class_3532.method_15363(this.getSpeed(), -1.0F, 1.0F);
   }

   public float getItemTime(float partialTicks) {
      return this.itemTimer + partialTicks;
   }

   public int getItemRotationId() {
      return this.itemRotationId;
   }

   public class_243 getBarrelPos() {
      return new class_243(this.method_11016().method_10263() + 0.5, this.method_11016().method_10264() + 0.5, this.method_11016().method_10260() + 0.5)
         .method_1019(this.getAimingVector().method_1021(1.2));
   }

   public class_243 getAimingVector() {
      return class_243.method_24954(((class_2350)this.method_11010().method_11654(DirectionalKineticBlock.FACING)).method_10163());
   }

   public MountedPotatoCannonInventory getInventory() {
      return this.inventory;
   }

   public boolean isBlocked() {
      return this.blocked;
   }

   public double getBlockedLength() {
      return this.blockedLength;
   }

   public class_238 createRenderBoundingBox() {
      return super.createRenderBoundingBox().method_1014(1.0);
   }

   public boolean addToGoggleTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      super.addToGoggleTooltip(tooltip, isPlayerSneaking);
      AeroLang.emptyLine(tooltip);
      AeroLang.blockName(this.method_11010()).text(":").forGoggles(tooltip);
      PotatoCannonAmmo ammo = this.inventory.getAmmo();
      if (ammo != null) {
         PotatoCannonProjectileType type = ammo.type();
         class_1799 currentStack = this.inventory.slot.getStack();
         AeroLang.translate("potato_cannon.ammo", currentStack.method_7954(), currentStack.method_7947()).style(class_124.field_1080).forGoggles(tooltip, 1);
         float damage = type.damage() * 2.0F;
         AeroLang.translate("potato_cannon.attack_damage", damage).style(class_124.field_1077).forGoggles(tooltip, 1);
         if (Math.abs(this.getSpeed()) > 0.0F) {
            AeroLang.translate("potato_cannon.reload_ticks", Math.round(1.0F / this.getChargeUpSpeed())).style(class_124.field_1077).forGoggles(tooltip, 1);
         }

         AeroLang.translate("potato_cannon.knockback", type.knockback()).style(class_124.field_1077).forGoggles(tooltip, 1);
         return true;
      } else {
         return false;
      }
   }

   public void method_5448() {
      this.inventory.method_5448();
   }

   public static enum State {
      CHARGED,
      FIRING,
      CHARGING;
   }
}
