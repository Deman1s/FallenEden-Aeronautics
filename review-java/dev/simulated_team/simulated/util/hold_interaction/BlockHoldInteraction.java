package dev.simulated_team.simulated.util.hold_interaction;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.mixin.hold_interaction.KeyMappingInvoker;
import dev.simulated_team.simulated.util.click_interactions.InteractCallback;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2374;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_5134;
import net.minecraft.class_746;
import org.jetbrains.annotations.ApiStatus.OverrideOnly;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public abstract class BlockHoldInteraction implements InteractCallback {
   private class_2338 interactionPos = null;

   @OverrideOnly
   public void start() {
      ((KeyMappingInvoker)class_310.method_1551().field_1690.field_1886).invokeRelease();
   }

   @OverrideOnly
   public void stop() {
      this.interactionPos = null;
   }

   @OverrideOnly
   public void release() {
   }

   public boolean isActive() {
      return HoldInteractionManager.isActive(this);
   }

   public boolean isBlockActive(class_2338 pos) {
      return this.isActive() && pos.equals(this.interactionPos);
   }

   public void renderOverlay(class_332 graphics, int width1, int height1, boolean hideGui) {
   }

   public static double getInteractionRange(class_1657 player) {
      return player.method_5996(class_5134.field_47758).method_6194();
   }

   public static boolean inInteractionRange(class_1657 player, class_2374 target, double reachBuffer) {
      double distance = getInteractionRange(player) + reachBuffer;
      class_243 eyePosition = player.method_33571();
      return Sable.HELPER
            .projectOutOfSubLevel(player.method_37908(), JOMLConversion.toJOML(target))
            .distanceSquared(eyePosition.field_1352, eyePosition.field_1351, eyePosition.field_1350)
         < distance * distance;
   }

   public static boolean inInteractionRange(class_1657 player, Vector3dc target, double reachBuffer) {
      double distance = getInteractionRange(player) + reachBuffer;
      class_243 eyePosition = player.method_33571();
      return Sable.HELPER
            .projectOutOfSubLevel(player.method_37908(), target, new Vector3d())
            .distanceSquared(eyePosition.field_1352, eyePosition.field_1351, eyePosition.field_1350)
         < distance * distance;
   }

   public static boolean inInteractionRange(class_1657 player, class_2374 target) {
      return inInteractionRange(player, target, 0.0);
   }

   public int getCrouchBlockingTicks() {
      return 0;
   }

   public class_2338 getInteractionPos() {
      return this.interactionPos;
   }

   public void startHold(class_1937 level, class_1657 player, class_2338 blockPos) {
      HoldInteractionManager.start(this);
      this.interactionPos = blockPos;
   }

   @Override
   public InteractCallback.Result onAttack(int modifiers, int action, class_304 leftKey) {
      return this.isActive() && action != 0 ? new InteractCallback.Result(true) : InteractCallback.super.onAttack(modifiers, action, leftKey);
   }

   @Override
   public InteractCallback.Result onUse(int modifiers, int action, class_304 rightKey) {
      if (action == 0 && this.isActive()) {
         this.release();
         HoldInteractionManager.stop();
         ((KeyMappingInvoker)class_310.method_1551().field_1690.field_1904).invokeRelease();
      }

      return InteractCallback.super.onUse(modifiers, action, rightKey);
   }

   public boolean activeTick(class_1937 level, class_746 player) {
      return false;
   }

   @Override
   public InteractCallback.Result onMouseMove(double yaw, double pitch) {
      return this.isActive() && this.activeOnMouseMove(yaw, pitch) ? new InteractCallback.Result(true) : InteractCallback.super.onMouseMove(yaw, pitch);
   }

   public boolean activeOnMouseMove(double yaw, double pitch) {
      return false;
   }
}
