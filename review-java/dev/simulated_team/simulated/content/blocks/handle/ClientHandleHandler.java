package dev.simulated_team.simulated.content.blocks.handle;

import com.simibubi.create.AllItems;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.index.SimTags;
import dev.simulated_team.simulated.network.packets.UpdatePlayerUsingHandlePacket;
import dev.simulated_team.simulated.util.SimDistUtil;
import dev.simulated_team.simulated.util.click_interactions.InteractCallback;
import dev.simulated_team.simulated.util.hold_interaction.BlockHoldInteraction;
import dev.simulated_team.simulated.util.hold_interaction.ClientHoldStarter;
import foundry.veil.api.network.VeilPacketManager;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5134;
import net.minecraft.class_746;
import net.minecraft.class_8710;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

public class ClientHandleHandler extends BlockHoldInteraction implements ClientHoldStarter {
   private float desiredRange = -1.0F;
   public int actuallyUsedBlockCountdown = 0;
   public boolean movingSubLevel = false;

   @Override
   public void start(class_1937 level, class_1657 player, class_2338 blockPos) {
      this.startHold(level, player, blockPos);
   }

   @Override
   public boolean isMovingSubLevel() {
      return this.movingSubLevel;
   }

   @Override
   public void setInteractionCountdown(int ticks) {
      this.actuallyUsedBlockCountdown = ticks;
   }

   @Override
   public void startHold(class_1937 level, class_1657 player, class_2338 blockPos) {
      class_1268 hand = this.getHandOrNull(player);
      if (hand != null && level.method_8321(blockPos) instanceof HandleBlockEntity handleBE) {
         Vector3d var9 = handleBE.getGrabCenter();
         Vector3d projected = Sable.HELPER.projectOutOfSubLevel(player.method_37908(), var9);
         class_243 eyePosition = player.method_33571();
         this.desiredRange = (float)Math.min(
            projected.distance(eyePosition.field_1352, eyePosition.field_1351, eyePosition.field_1350),
            Math.min(5.0, player.method_5996(class_5134.field_47758).method_6194())
         );
         this.movingSubLevel = player.method_5715();
         player.method_6104(hand);
         super.startHold(level, player, blockPos);
         this.sendUpdate(false);
      }
   }

   @Override
   public boolean activeTick(class_1937 level, class_746 player) {
      class_2338 interactionPos = this.getInteractionPos();
      class_1923 chunk = new class_1923(interactionPos);
      SubLevelContainer container = SubLevelContainer.getContainer(level);

      assert container != null;

      if (container.inBounds(chunk) && Sable.HELPER.getContaining(level, chunk) == null) {
         return true;
      } else {
         class_1268 hand = this.getHandOrNull(player);
         if (hand != null && !player.method_29504() && !player.method_7325()) {
            if (!(level.method_8321(interactionPos) instanceof HandleBlockEntity handleBE)) {
               return true;
            } else {
               Vector3d var18 = Sable.HELPER.projectOutOfSubLevel(level, handleBE.getGrabCenter());
               if (!inInteractionRange(player, var18, 4.0)) {
                  return true;
               } else if (!HandleBlock.canInteractWithHandle(player)) {
                  return true;
               } else {
                  class_310 minecraft = class_310.method_1551();
                  if (!minecraft.field_1773.method_19418().method_19333()) {
                     player.field_6279 = 0;
                     player.field_6252 = true;
                     player.field_6266 = class_1268.field_5808;
                  }

                  if (player.method_6128()) {
                     player.method_23670();
                  }

                  boolean crouchingOrFlying = this.movingSubLevel || player.method_31549().field_7479;
                  if (!crouchingOrFlying) {
                     if (player.field_3913.field_3910) {
                        this.deltaRange(player, -0.5F);
                     }

                     if (player.field_3913.field_3909) {
                        this.deltaRange(player, 0.5F);
                     }

                     VeilPacketManager.server().sendPacket(new class_8710[]{new UpdatePlayerUsingHandlePacket(-1.0F, false, interactionPos)});
                     class_243 eyePos = player.method_33571();
                     class_243 goalEyePos = JOMLConversion.toMojang(var18)
                        .method_1019(player.method_5720().method_1021(-(this.desiredRange * 0.4F) - Math.max(-player.method_5720().field_1351, 0.0)));
                     class_243 difference = goalEyePos.method_1020(eyePos);
                     double differenceLength = difference.method_1033();
                     double maxLength = 2.0;
                     if (differenceLength > 2.0) {
                        difference = difference.method_1021(2.0 / differenceLength);
                     }

                     player.method_18799(player.method_18798().method_1021(0.25).method_1019(difference.method_1021(0.3)));
                     player.method_38785();
                  } else {
                     this.sendUpdate(false);
                  }

                  return false;
               }
            }
         } else {
            return true;
         }
      }
   }

   @Override
   public void clientTick(class_1937 level, class_746 player) {
      if (this.actuallyUsedBlockCountdown > 0) {
         this.actuallyUsedBlockCountdown--;
      }

      if (!this.isActive()) {
         class_310 minecraft = class_310.method_1551();
         if (minecraft.field_1690.field_1904.method_1434()
            && !minecraft.field_1690.field_1832.method_1434()
            && !player.method_6115()
            && !AllItems.WRENCH.isIn(player.method_6047())
            && !AllItems.WRENCH.isIn(player.method_6079())
            && HandleBlock.canInteractWithHandle(player)
            && this.actuallyUsedBlockCountdown <= 0) {
            double length = player.method_18798().method_1033();
            class_243 moveNorm = player.method_18798().method_1029();

            for (double i = -0.2; i < length; i += 0.2) {
               class_243 castOrigin = player.method_33571().method_1019(moveNorm.method_1021(i));
               class_243 castDir = player.method_5720().method_1021(BlockHoldInteraction.getInteractionRange(player));
               class_3965 clip = level.method_17742(
                  new class_3959(castOrigin, castOrigin.method_1019(castDir), class_3960.field_17559, class_242.field_1348, player)
               );
               class_2680 state = level.method_8320(clip.method_17777());
               if (state.method_26164(SimTags.Blocks.HANDLES)) {
                  this.startHold(level, player, clip.method_17777());
                  return;
               }
            }
         }
      }
   }

   @Override
   public InteractCallback.Result onScroll(double deltaX, double deltaY) {
      class_1657 player = SimDistUtil.getClientPlayer();
      if (this.isActive() && player != null) {
         this.deltaRange(player, (float)deltaY);
         return new InteractCallback.Result(true);
      } else {
         return InteractCallback.Result.empty();
      }
   }

   public void deltaRange(class_1657 player, float delta) {
      this.desiredRange = (float)Math.clamp((double)(this.desiredRange + delta), 1.0, Math.min(player.method_5996(class_5134.field_47758).method_6194(), 5.0));
   }

   @Override
   public void stop() {
      this.sendUpdate(true);
      this.desiredRange = -1.0F;
      super.stop();
   }

   @Nullable
   public class_1268 getHandOrNull(class_1657 player) {
      class_1799 mainItem = player.method_5998(class_1268.field_5808);
      class_1799 offHandItem = player.method_5998(class_1268.field_5810);
      return this.isEmptyOrExtendoGrip(mainItem) ? class_1268.field_5808 : (this.isEmptyOrExtendoGrip(offHandItem) ? class_1268.field_5810 : null);
   }

   public boolean isEmptyOrExtendoGrip(class_1799 stack) {
      return stack.method_7960() || AllItems.EXTENDO_GRIP.is(stack.method_7909());
   }

   private void sendUpdate(boolean remove) {
      VeilPacketManager.server()
         .sendPacket(new class_8710[]{new UpdatePlayerUsingHandlePacket(remove ? -1.0F : this.desiredRange, remove, this.getInteractionPos())});
   }
}
