package dev.simulated_team.simulated.content.blocks.physics_assembler;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.util.SableDistUtil;
import dev.simulated_team.simulated.index.SimGUITextures;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.network.packets.AssemblePacket;
import dev.simulated_team.simulated.util.hold_interaction.BlockHoldInteraction;
import foundry.veil.api.network.VeilPacketManager;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_8710;

public class PhysicsAssemblerGUIHandler extends BlockHoldInteraction {
   private static final double PULLED_THRESHOLD = 0.015;
   public static int lastSignal = 0;
   public static float animatedVelocity;
   public static float animatedValue;
   public static float lastAnimatedValue;

   @Override
   public void startHold(class_1937 level, class_1657 player, class_2338 blockPos) {
      super.startHold(level, player, blockPos);
      if (level.method_8321(blockPos) instanceof PhysicsAssemblerBlockEntity assembler) {
         animatedValue = 0.0F;
         if (Sable.HELPER.getContaining(assembler) != null) {
            animatedValue = 1.0F;
         }

         animatedVelocity = 0.0F;
      }
   }

   @Override
   public void release() {
      if (SableDistUtil.getClientLevel().method_8321(this.getInteractionPos()) instanceof PhysicsAssemblerBlockEntity be) {
         if (be.holdingLever) {
            return;
         }

         boolean inPlot = this.getSubLevelHolding() != null;
         if (inPlot && animatedValue < 0.015 && lastAnimatedValue < 0.015 || !inPlot && lastAnimatedValue > 0.985 && animatedValue > 0.985) {
            VeilPacketManager.server().sendPacket(new class_8710[]{new AssemblePacket(this.getInteractionPos())});
            inPlot = !inPlot;
            be.setClientHoldLeverInPlace(true);
         }

         be.visualAngle.setValue(animatedValue * 45.0);
         be.clientFlickLeverTo(inPlot);
         be.stopControllingPlayer();
      }
   }

   @Override
   public boolean activeTick(class_1937 level, class_746 player) {
      if (level == null) {
         return true;
      } else if (level.method_8321(this.getInteractionPos()) instanceof PhysicsAssemblerBlockEntity be) {
         if (BlockHoldInteraction.inInteractionRange(player, this.getInteractionPos().method_46558(), 2.0)) {
            lastAnimatedValue = animatedValue;
            animatedValue = animatedValue + animatedVelocity;
            animatedVelocity *= 0.8F;
            be.updateControlledByPlayer(animatedValue * 45.0F);
            return false;
         } else {
            boolean inPlot = this.getSubLevelHolding() != null;
            be.visualAngle.setValue(animatedValue * 45.0);
            be.clientFlickLeverTo(inPlot);
            be.stopControllingPlayer();
            return true;
         }
      } else {
         return true;
      }
   }

   @Override
   public boolean activeOnMouseMove(double yaw, double pitch) {
      double scalar = 0.5 - Math.abs(0.5 - animatedValue) + 0.05;
      if (!(SableDistUtil.getClientLevel().method_8321(this.getInteractionPos()) instanceof PhysicsAssemblerBlockEntity)) {
         return false;
      } else {
         animatedValue -= (float)(pitch / 80.0 * scalar);
         if (animatedValue > 1.0) {
            animatedValue = 1.0F;
         } else if (animatedValue < 0.0) {
            animatedValue = 0.0F;
            animatedVelocity = 0.0F;
         }

         int signal = Math.round(animatedValue * 4.0F);
         if (signal != lastSignal) {
            lastSignal = signal;
            if (signal != 0.0F && signal != 4.0F) {
               SimSoundEvents.ASSEMBLER_TICK.playAt(class_310.method_1551().field_1687, this.getInteractionPos(), 0.5F, 0.8F + animatedValue * 0.3F, false);
            } else {
               SimSoundEvents.ASSEMBLER_SHIFT.playAt(class_310.method_1551().field_1687, this.getInteractionPos(), 0.5F, 0.8F + animatedValue * 0.3F, false);
            }
         }

         return true;
      }
   }

   @Override
   public void renderOverlay(class_332 graphics, int width1, int height1, boolean hideGui) {
      if (!hideGui) {
         class_4587 ps = graphics.method_51448();
         ps.method_22903();
         ps.method_46416(graphics.method_51421() / 2, graphics.method_51443() / 2, 0.0F);
         int height = 72;
         ps.method_46416(10.0F, -36.0F, 0.0F);
         graphics.method_25290(SimGUITextures.ASSEMBLER_TRACK_START.location, 0, 0, 0.0F, 0.0F, 14, 6, 32, 32);
         ps.method_46416(0.0F, 6.0F, 0.0F);

         for (int c = 0; c < 6; c++) {
            graphics.method_25290(SimGUITextures.ASSEMBLER_TRACK_MIDDLE.location, 0, 0, 0.0F, 7.0F, 14, 10, 32, 32);
            ps.method_46416(0.0F, 10.0F, 0.0F);
         }

         graphics.method_25290(SimGUITextures.ASSEMBLER_TRACK_END.location, 0, 0, 0.0F, 18.0F, 14, 6, 32, 32);
         float value = class_3532.method_16439(AnimationTickHolder.getPartialTicks(), lastAnimatedValue, animatedValue);
         ps.method_46416(-2.0F, -12.0F - 51.0F * value, 0.0F);
         graphics.method_25290(SimGUITextures.ASSEMBLER_TRACK_MIDDLE.location, 0, 0, 14.0F, 0.0F, 18, 14, 32, 32);
         ps.method_22909();
      }
   }

   public ClientSubLevel getSubLevelHolding() {
      return Sable.HELPER.getContainingClient(this.getInteractionPos());
   }

   public double getFraction() {
      return animatedValue;
   }
}
