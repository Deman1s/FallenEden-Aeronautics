package dev.simulated_team.simulated.network.packets.linked_typewriter;

import com.mojang.serialization.DataResult;
import com.mojang.serialization.DataResult.Error;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterEntries;
import dev.simulated_team.simulated.index.SimBlocks;
import foundry.veil.api.network.handler.ServerPacketContext;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2509;
import net.minecraft.class_2520;
import net.minecraft.class_3222;
import net.minecraft.class_6903;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_9279;
import net.minecraft.class_9334;
import net.minecraft.class_8710.class_9154;

public record TypewriterSaveKeyToItemPacket(class_1268 hand, LinkedTypewriterEntries.KeyboardEntry entry) implements class_8710 {
   public static class_9154<TypewriterSaveKeyToItemPacket> TYPE = new class_9154(Simulated.path("linked_typewriter_bind_item"));
   public static class_9139<class_9129, TypewriterSaveKeyToItemPacket> CODEC = class_9139.method_56435(
      class_9135.field_49675,
      packet -> packet.hand.ordinal(),
      LinkedTypewriterEntries.KeyboardEntry.STREAM_CODEC,
      TypewriterSaveKeyToItemPacket::entry,
      (h, e) -> new TypewriterSaveKeyToItemPacket(class_1268.values()[h], e)
   );

   public void handle(ServerPacketContext context) {
      class_3222 player = context.player();
      if (player != null && context.level() != null) {
         class_1799 item = player.method_5998(this.hand);
         class_2487 currentTag = new class_2487();
         if (item.method_57826(class_9334.field_49611)) {
            currentTag = ((class_9279)item.method_57824(class_9334.field_49611)).method_57461();
         } else {
            currentTag.method_10582("id", item.method_7909().toString());
         }

         class_6903<class_2520> ops = context.level().method_30349().method_57093(class_2509.field_11560);
         DataResult<class_2520> result = LinkedTypewriterEntries.KeyboardEntry.CODEC.encodeStart(ops, this.entry);
         if (result.isError()) {
            Simulated.LOGGER.warn("Unable to process entry for item saving!: {}", ((Error)result.error().get()).message());
         } else {
            class_2487 entryTag = (class_2487)result.getOrThrow();
            if (!currentTag.method_10545("Keys")) {
               currentTag.method_10566("Keys", new class_2499());
            }

            class_2499 keys = currentTag.method_10554("Keys", 10);
            boolean alreadyPresent = false;

            for (int i = 0; i < keys.size(); i++) {
               class_2520 key = keys.method_10534(i);
               int glfwKey = ((class_2487)key).method_10550("GLFWKey");
               if (glfwKey == this.entry.glfwKeyCode) {
                  alreadyPresent = true;
                  keys.method_10606(i, entryTag);
                  break;
               }
            }

            if (!alreadyPresent) {
               keys.add(entryTag);
            }

            currentTag.method_10566("Keys", keys);
            if (item.method_31574(SimBlocks.LINKED_TYPEWRITER.method_8389())) {
               class_9279.method_57453(class_9334.field_49611, item, currentTag);
            }
         }
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
