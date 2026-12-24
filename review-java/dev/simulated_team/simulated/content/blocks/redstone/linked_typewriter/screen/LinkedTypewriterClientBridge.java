package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen;

import net.minecraft.class_2338;
import org.jetbrains.annotations.Nullable;

public final class LinkedTypewriterClientBridge {
   private static class_2338 pendingPos;

   private LinkedTypewriterClientBridge() {
   }

   public static void setPending(class_2338 pos) {
      pendingPos = pos.method_10062();
   }

   @Nullable
   public static class_2338 getPendingPos() {
      return pendingPos;
   }

   public static void clear() {
      pendingPos = null;
   }
}
