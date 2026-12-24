package dev.simulated_team.simulated.content.items.plunger_launcher;

import com.simibubi.create.content.equipment.armor.BacktankUtil;
import com.simibubi.create.content.equipment.zapper.ShootableGadgetItemMethods;
import com.simibubi.create.foundation.item.CustomArmPoseItem;
import com.simibubi.create.foundation.utility.RaycastHelper;
import dev.ryanhcode.sable.Sable;
import dev.simulated_team.simulated.SimulatedClient;
import dev.simulated_team.simulated.content.entities.launched_plunger.LaunchedPlungerEntity;
import dev.simulated_team.simulated.content.entities.launched_plunger.LaunchedPlungerServerHandler;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimEntityTypes;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.mixin_interface.PlayerLaunchedPlungerExtension;
import dev.simulated_team.simulated.network.packets.PlungerLauncherShootPacket;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.service.SimEntityService;
import foundry.veil.api.network.VeilPacketManager;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1839;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3222;
import net.minecraft.class_3419;
import net.minecraft.class_3468;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_742;
import net.minecraft.class_8710;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.class_572.class_573;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PlungerLauncherItem extends class_1792 implements CustomArmPoseItem {
   public static boolean reloadCooldown = false;

   public boolean onEntitySwing(class_1799 stack, class_1309 entity) {
      return true;
   }

   public PlungerLauncherItem(class_1793 properties) {
      super(properties);
   }

   public class_1269 method_7884(class_1838 context) {
      return class_1269.field_5811;
   }

   public class_1271<class_1799> method_7836(class_1937 level, class_1657 player, class_1268 interactionHand) {
      class_1799 heldStack = player.method_5998(interactionHand);
      if (SimEntityService.INSTANCE.isFake(player)) {
         return class_1271.method_22431(heldStack);
      } else if (ShootableGadgetItemMethods.shouldSwap(player, heldStack, interactionHand, s -> s.method_7909() instanceof PlungerLauncherItem)) {
         return class_1271.method_22431(heldStack);
      } else {
         if (!level.field_9236) {
            if (player.method_5715()) {
               LaunchedPlungerServerHandler.removePlayerPlungers(player);
               player.method_7353(SimLang.translate("plunger_launcher.clear_plungers").color(11184810).component(), true);
               return class_1271.method_22427(heldStack);
            }

            PlungerLauncherItem.BarrelAndCorrectionInfo info = this.getCorrectionInfo(player, interactionHand);
            class_243 barrelPos = info.barrelPos();
            level.method_43128(
               null,
               barrelPos.field_1352,
               barrelPos.field_1351,
               barrelPos.field_1350,
               SimSoundEvents.PLUNGER_LAUNCH.event(),
               class_3419.field_15248,
               1.0F,
               1.0F
            );
            LaunchedPlungerEntity newPlunger = (LaunchedPlungerEntity)SimEntityTypes.PLUNGER.create(level);
            newPlunger.method_33574(barrelPos);
            newPlunger.method_24919(player, player.method_36455(), player.method_36454(), 0.0F, 0.5F, 0.0F);
            newPlunger.method_22862();
            newPlunger.method_18799(info.motion());
            newPlunger.method_7432(player);
            level.method_8649(newPlunger);
            PlayerLaunchedPlungerExtension duck = (PlayerLaunchedPlungerExtension)player;
            LaunchedPlungerEntity plunger = duck.simulated$getLaunchedPlunger();
            if (plunger != null && !plunger.method_31481()) {
               duck.simulated$setLaunchedPlunger(null);
               newPlunger.setOther(plunger);
               plunger.setOther(newPlunger);
               ShootableGadgetItemMethods.applyCooldown(player, heldStack, interactionHand, b -> b.method_7909() instanceof PlungerLauncherItem, 16);
               reloadCooldown = true;
            } else {
               newPlunger.setData(LaunchedPlungerEntity.IS_FIRST, true);
               duck.simulated$setLaunchedPlunger(newPlunger);
               ShootableGadgetItemMethods.applyCooldown(player, heldStack, interactionHand, b -> b.method_7909() instanceof PlungerLauncherItem, 4);
               reloadCooldown = false;
            }

            player.method_7259(class_3468.field_15372.method_14956(heldStack.method_7909()));
            VeilPacketManager.player((class_3222)player).sendPacket(new class_8710[]{new PlungerLauncherShootPacket(interactionHand)});
            if (!BacktankUtil.canAbsorbDamage(player, maxUses())) {
               heldStack.method_7970(1, player, class_1309.method_56079(interactionHand));
            }
         } else {
            SimulatedClient.PLUNGER_LAUNCHER_RENDER_HANDLER.dontAnimateItem(interactionHand);
         }

         return class_1271.method_22427(heldStack);
      }
   }

   public boolean method_31567(class_1799 stack) {
      return BacktankUtil.isBarVisible(stack, maxUses());
   }

   public int method_31569(class_1799 stack) {
      return BacktankUtil.getBarWidth(stack, maxUses());
   }

   public int method_31571(class_1799 stack) {
      return BacktankUtil.getBarColor(stack, maxUses());
   }

   private static int maxUses() {
      return (Integer)SimConfigService.INSTANCE.server().equipment.maxPlungerLauncherShots.get();
   }

   @NotNull
   public PlungerLauncherItem.BarrelAndCorrectionInfo getCorrectionInfo(class_1657 player, class_1268 interactionHand) {
      class_243 barrelPos = ShootableGadgetItemMethods.getGunBarrelVec(player, interactionHand == class_1268.field_5808, new class_243(0.825F, -0.3F, 1.5));
      class_1937 level = player.method_37908();
      barrelPos = level.method_17742(new class_3959(player.method_33571(), barrelPos, class_3960.field_17558, class_242.field_1348, class_3726.method_16194()))
         .method_17784();
      barrelPos = Sable.HELPER.projectOutOfSubLevel(level, barrelPos);
      class_243 motion = player.method_5720();
      class_3965 hit = RaycastHelper.rayTraceRange(level, player, 48.0);
      if (hit != null) {
         class_243 projectedHit = Sable.HELPER.projectOutOfSubLevel(level, hit.method_17784());
         motion = projectedHit.method_1020(barrelPos).method_1029().method_1021(1.35F);
      }

      return new PlungerLauncherItem.BarrelAndCorrectionInfo(barrelPos, motion);
   }

   public class_1839 method_7853(class_1799 stack) {
      return class_1839.field_8952;
   }

   @Nullable
   public class_573 getArmPose(class_1799 stack, class_742 player, class_1268 hand) {
      return class_573.field_3408;
   }

   public boolean method_7885(class_2680 state, class_1937 level, class_2338 pos, class_1657 player) {
      return false;
   }

   public int method_7837() {
      return 1;
   }

   public record BarrelAndCorrectionInfo(class_243 barrelPos, class_243 motion) {
   }
}
