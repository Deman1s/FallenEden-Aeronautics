package dev.simulated_team.simulated.content.blocks.nav_table;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.content.blocks.nav_table.navigation_target.NavigationTarget;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.util.SimMathUtils;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.createmod.catnip.data.Iterate;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3829;
import net.minecraft.class_7225.class_7874;
import org.joml.Quaterniond;
import org.joml.Quaternionf;

public class NavTableBlockEntity extends SmartBlockEntity implements class_3829 {
   public SubLevel subLevel;
   public NavTableInventory inventory;
   @Nullable
   public class_243 currentTarget;
   public boolean isPowering;
   private float relativeAngle;
   public final LerpedFloat lerpedAngleDegrees;
   private final Map<class_2350, Integer> signalStrengthCache = new EnumMap<>(class_2350.class);
   private int ticks = 0;
   private double distanceToTarget;
   private double lastDistanceToTarget;

   public NavTableBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.inventory = new NavTableInventory(this);
      this.currentTarget = null;
      this.relativeAngle = 0.0F;
      this.lerpedAngleDegrees = LerpedFloat.angular();
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
   }

   public void tick() {
      super.tick();
      if (this.field_11863.field_9236) {
         this.lerpedAngleDegrees.tickChaser();
      }

      if (this.field_11863 != null && !this.isVirtual()) {
         this.subLevel = Sable.HELPER.getContaining(this);
         if (!this.field_11863.field_9236) {
            this.updateTarget();
            this.updateCurrentAngle();
            if (this.getTargetPosition(false) != null) {
               double dist = this.getProjectedSelfPos().method_1022(this.getTargetPosition(true));
               if (dist >= 5000.0) {
                  SimAdvancements.FAR_FROM_HOME.awardToNearby(this.method_11016(), this.field_11863, 40, 10.0);
               }

               this.sendData();
            }
         }

         if (this.selectivelyUpdateNeighbors()) {
            this.notifyUpdate();
            this.field_11863.method_8452(this.field_11867, this.method_11010().method_26204());
         }

         NavigationTarget navigationTarget = this.getNavTableItem();
         if (navigationTarget != null) {
            if (this.ticks > 10) {
               this.ticks = 0;
               this.lastDistanceToTarget = this.distanceToTarget;
               this.distanceToTarget = navigationTarget.distanceToTarget(this);
            }

            this.ticks++;
         }
      }
   }

   private void updateTarget() {
      NavigationTarget nti = this.getNavTableItem();
      if (nti != null) {
         this.currentTarget = nti.getTarget(this, this.getHeldItem());
      } else {
         this.currentTarget = null;
      }

      this.notifyUpdate();
   }

   public float getClientTargetAngle(float partialTicks) {
      return this.field_11863.field_9236 ? -AngleHelper.rad(this.lerpedAngleDegrees.getValue(partialTicks)) : 0.0F;
   }

   public void forceCurrentAngle(float angle) {
      this.lerpedAngleDegrees.chase(angle, 0.8F, Chaser.EXP);
   }

   private void updateCurrentAngle() {
      if (!this.field_11863.field_9236 && this.getTargetPosition(false) != null) {
         class_243 originPos = this.getProjectedSelfPos();
         class_243 difference = this.getTargetPosition(true).method_1020(originPos);
         class_243 directionToTarget = difference.method_1029();
         Quaterniond sublevelRot = this.getSublevelRot();
         Quaternionf rotation = ((class_2350)this.method_11010().method_11654(NavTableBlock.field_10927)).method_23224();
         directionToTarget = SimMathUtils.rotateQuat(directionToTarget, sublevelRot);
         directionToTarget = SimMathUtils.rotateQuat(directionToTarget, rotation);
         directionToTarget = new class_243(directionToTarget.field_1352, 0.0, directionToTarget.field_1350);
         this.relativeAngle = (360.0F + AngleHelper.deg((float)Math.atan2(directionToTarget.field_1350, directionToTarget.field_1352))) % 360.0F;
      } else {
         this.relativeAngle = 0.0F;
      }
   }

   public int getRedstoneStrength(class_2350 direction) {
      if (this.field_11863.field_9236 && this.isVirtual()) {
         class_2350 facing = (class_2350)this.method_11010().method_11654(NavTableBlock.field_10927);
         class_2382 normal = facing.method_10163();
         double andleRad = Math.toRadians(this.lerpedAngleDegrees.getValue());
         class_243 targetPos = new class_243(Math.cos(andleRad), 0.0, Math.sin(andleRad));
         targetPos = NavigationTarget.getPlaneProjectedPos(targetPos, normal);
         double dot = -targetPos.method_1026(class_243.method_24954(direction.method_10163()));
         return (int)(Math.asin(dot) / Math.PI * 30.0 + 0.5);
      } else {
         int power = 0;
         NavigationTarget nti = this.getNavTableItem();
         if (nti != null && this.getTargetPosition(false) != null) {
            power = nti.getRedstoneStrength(this, direction, this.getHeldItem());
         }

         return power;
      }
   }

   public class_243 getProjectedSelfPos() {
      class_243 pos = class_243.method_24953(this.field_11867);
      if (this.subLevel != null) {
         pos = this.subLevel.logicalPose().transformPosition(pos);
      }

      return pos;
   }

   @Nullable
   public class_243 getTargetPosition(boolean project) {
      if (this.currentTarget == null) {
         return null;
      } else {
         return project ? Sable.HELPER.projectOutOfSubLevel(this.method_10997(), this.currentTarget) : this.currentTarget;
      }
   }

   public Quaterniond getSublevelRot() {
      Quaterniond rot = new Quaterniond();
      if (this.subLevel != null) {
         rot = this.subLevel.logicalPose().orientation();
      }

      return rot;
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      tag.method_10566("CurrentStack", this.getHeldItem().method_57375(registries));
      if (this.currentTarget != null) {
         this.writeCurrentTarget(tag);
      }

      tag.method_10548("RelativeAngle", this.relativeAngle);
      super.write(tag, registries, clientPacket);
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      class_1799 stack = class_1799.method_57359(registries, tag.method_10562("CurrentStack"));
      this.inventory.slot.setStack(stack);
      if (tag.method_10545("CurrentTarget")) {
         this.currentTarget = this.readCurrentTarget(tag);
         this.isPowering = true;
      } else {
         this.isPowering = false;
      }

      this.relativeAngle = tag.method_10583("RelativeAngle");
      if (clientPacket) {
         this.lerpedAngleDegrees.chase(this.relativeAngle, 0.8F, Chaser.EXP);
      }

      super.read(tag, registries, clientPacket);
   }

   private void writeCurrentTarget(class_2487 tag) {
      class_2499 currentTarget = VecHelper.writeNBT(this.currentTarget);
      tag.method_10566("CurrentTarget", currentTarget);
   }

   private class_243 readCurrentTarget(class_2487 tag) {
      class_2499 targetList = tag.method_10554("CurrentTarget", 6);
      return VecHelper.readNBT(targetList);
   }

   private boolean selectivelyUpdateNeighbors() {
      if (this.field_11863 != null && !this.field_11863.field_9236) {
         class_2680 state = this.method_11010();
         boolean notifyUpdate = false;

         for (class_2350 direction : Iterate.directions) {
            if (direction.method_10166() != ((class_2350)state.method_11654(NavTableBlock.field_10927)).method_10166()) {
               int oldStrength = this.signalStrengthCache.computeIfAbsent(direction, d -> -1);
               int curStrength = this.getRedstoneStrength(direction);
               if (oldStrength != curStrength) {
                  this.signalStrengthCache.put(direction, curStrength);
                  this.field_11863.method_8452(this.field_11867.method_10093(direction), state.method_26204());
                  notifyUpdate = true;
               }
            }
         }

         return notifyUpdate;
      } else {
         return false;
      }
   }

   public NavigationTarget getNavTableItem() {
      return NavigationTarget.ofStack(this.getHeldItem());
   }

   public class_1799 getHeldItem() {
      return this.inventory.method_5438(0);
   }

   public class_1799 setHeldItem(class_1799 newStack) {
      class_1799 oldStack = this.getHeldItem();
      this.inventory.method_5447(0, newStack);
      return oldStack;
   }

   public void dropHeldItem() {
      class_1799 heldItem = this.getHeldItem();
      if (!heldItem.method_7960()) {
         NavigationTarget target = this.getNavTableItem();
         if (target != null) {
            target.onExtract(heldItem, this, null);
         }

         class_1542 itementity = new class_1542(
            this.field_11863, this.field_11867.method_10263() + 0.5, this.field_11867.method_10264() + 0.5, this.field_11867.method_10260() + 0.5, heldItem
         );
         itementity.method_6988();
         this.field_11863.method_8649(itementity);
         this.inventory.method_5448();
      }
   }

   public double distanceToTarget() {
      return this.distanceToTarget;
   }

   public double lastDistanceToTarget() {
      return this.lastDistanceToTarget;
   }

   public void method_5448() {
      this.inventory.method_5448();
   }

   public float getRelativeAngle() {
      return this.relativeAngle;
   }
}
