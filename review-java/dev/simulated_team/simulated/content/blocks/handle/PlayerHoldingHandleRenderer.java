package dev.simulated_team.simulated.content.blocks.handle;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_572;

public class PlayerHoldingHandleRenderer {
   private static final Set<UUID> holdingPlayers = new HashSet<>();

   public static void updatePlayerList(Collection<UUID> uuids) {
      holdingPlayers.clear();
      holdingPlayers.addAll(uuids);
   }

   public static void afterSetupAnim(class_1657 player, class_572<?> model) {
      if (holdingPlayers.contains(player.method_5667())) {
         setHangingPose(model);
      }
   }

   private static void setHangingPose(class_572<?> model) {
      if (!class_310.method_1551().method_1493()) {
         model.field_27433.field_3674 = 0.0F;
         model.field_27433.field_3674 = 0.0F;
         model.field_27433.field_3654 = (float)Math.toRadians(-80.0) + model.field_3398.field_3654;
         model.field_3401.field_3654 = (float)Math.toRadians(-80.0) + model.field_3398.field_3654;
         model.field_3401.field_3675 = (float)Math.toRadians(-15.0);
         model.field_27433.field_3675 = (float)Math.toRadians(15.0);
      }
   }
}
