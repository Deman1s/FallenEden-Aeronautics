package dev.simulated_team.simulated.network.packets.linked_typewriter;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.LinkedTypewriterMenuCommon;
import foundry.veil.api.network.handler.ServerPacketContext;
import net.minecraft.class_1799;
import net.minecraft.class_3222;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record TypewriterMenuModifySlots(class_1799 first, class_1799 second) implements class_8710 {
   public static class_9154<TypewriterMenuModifySlots> TYPE = new class_9154(Simulated.path("entry_modify"));
   public static class_9139<class_9129, TypewriterMenuModifySlots> CODEC = class_9139.method_56435(
      class_1799.field_49268, TypewriterMenuModifySlots::first, class_1799.field_49268, TypewriterMenuModifySlots::second, TypewriterMenuModifySlots::new
   );

   public void handle(ServerPacketContext context) {
      class_3222 player = context.player();
      if (player != null && player.field_7512 instanceof LinkedTypewriterMenuCommon menu) {
         menu.ghostInventory.setStackInSlot(0, this.first);
         menu.ghostInventory.setStackInSlot(1, this.second);
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
