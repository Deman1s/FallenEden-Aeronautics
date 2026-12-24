package dev.simulated_team.simulated.events;

import java.util.Collection;
import java.util.UUID;
import java.util.function.Consumer;

public final class ClientPlayerHandleBridge {
   private static volatile Consumer<Collection<UUID>> handler;

   private ClientPlayerHandleBridge() {
   }

   public static void setHandler(Consumer<Collection<UUID>> consumer) {
      handler = consumer;
   }

   public static void handle(Collection<UUID> uuids) {
      Consumer<Collection<UUID>> consumer = handler;
      if (consumer != null) {
         consumer.accept(uuids);
      }
   }
}
