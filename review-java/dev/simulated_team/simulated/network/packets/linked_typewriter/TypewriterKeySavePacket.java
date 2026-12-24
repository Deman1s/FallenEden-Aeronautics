package dev.simulated_team.simulated.network.packets.linked_typewriter;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterBlockEntity;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterEntries;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import foundry.veil.api.network.handler.ServerPacketContext;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record TypewriterKeySavePacket(Map<Integer, LinkedTypewriterEntries.KeyboardEntry> changedKeys, class_2338 pos, boolean clearAll) implements class_8710 {
   public static final class_9154<TypewriterKeySavePacket> TYPE = new class_9154(Simulated.path("linked_typewriter_save"));
   public static final class_9139<class_9129, TypewriterKeySavePacket> CODEC = class_9139.method_56436(
      class_9135.method_56377(HashMap::new, class_9135.field_49675, LinkedTypewriterEntries.KeyboardEntry.STREAM_CODEC),
      TypewriterKeySavePacket::changedKeys,
      class_2338.field_48404,
      TypewriterKeySavePacket::pos,
      class_9135.field_48547,
      TypewriterKeySavePacket::clearAll,
      TypewriterKeySavePacket::new
   );

   public TypewriterKeySavePacket(LinkedTypewriterEntries keys, class_2338 pos, boolean clearAll) {
      this(keys.getKeyMap(), pos, clearAll);
   }

   public void handle(ServerPacketContext context) {
      class_1937 level = context.level();
      if (level != null && context.player() != null && level.method_8321(this.pos) instanceof LinkedTypewriterBlockEntity lbe) {
         for (LinkedTypewriterEntries.KeyboardEntry entry : this.changedKeys.values()) {
            entry.setLocation(this.pos);
         }

         lbe.getTypewriterEntries().clearAll();
         if (!this.clearAll) {
            lbe.getTypewriterEntries().addAll(this.changedKeys);
         }

         if (lbe.getTypewriterEntries().getSize() >= 26) {
            SimAdvancements.I_PAID_FOR_THE_WHOLE_TYPEWRITER.awardTo(context.player());
         }

         lbe.method_5431();
         lbe.sendData();
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
