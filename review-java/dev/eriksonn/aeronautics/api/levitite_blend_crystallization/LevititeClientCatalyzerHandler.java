package dev.eriksonn.aeronautics.api.levitite_blend_crystallization;

import com.simibubi.create.foundation.utility.RaycastHelper;
import dev.eriksonn.aeronautics.network.packets.LevititeCatalystCrystallizationPacket;
import dev.eriksonn.aeronautics.util.CatalyzerHelper;
import dev.simulated_team.simulated.util.SimDistUtil;
import dev.simulated_team.simulated.util.click_interactions.InteractCallback;
import foundry.veil.api.network.VeilPacketManager;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5134;
import net.minecraft.class_746;
import net.minecraft.class_8710;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.jetbrains.annotations.NotNull;

public class LevititeClientCatalyzerHandler implements InteractCallback {
   @NotNull
   private static class_3959 gatherContext(class_1657 player) {
      class_243 origin = player.method_33571();
      class_243 target = RaycastHelper.getTraceTarget(player, player.method_45325(class_5134.field_47758), origin);
      return new class_3959(origin, target, class_3960.field_17558, class_242.field_1345, player);
   }

   @Override
   public InteractCallback.Result onUse(int modifiers, int action, class_304 rightKey) {
      if (action == 1) {
         class_746 player = (class_746)SimDistUtil.getClientPlayer();
         class_1937 level = player.method_37908();
         class_1268 hand = class_1268.field_5808;
         class_1799 catalyzer = player.method_5998(hand);
         if (!CatalyzerHelper.isCatalyzer(catalyzer)) {
            return InteractCallback.Result.empty();
         }

         class_3959 context = gatherContext(player);
         class_3965 ray = level.method_17742(context);
         if (ray.method_17783() != class_240.field_1333 && level.method_8316(ray.method_17777()).method_15772() == LevititeBlendHelper.getFluid()) {
            VeilPacketManager.server().sendPacket(new class_8710[]{new LevititeCatalystCrystallizationPacket(ray.method_17777(), hand)});
            player.method_6104(hand);
            return new InteractCallback.Result(true);
         }
      }

      return InteractCallback.Result.empty();
   }
}
