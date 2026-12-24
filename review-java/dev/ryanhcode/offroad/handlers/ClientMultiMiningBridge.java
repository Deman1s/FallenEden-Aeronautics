package dev.ryanhcode.offroad.handlers;

import dev.ryanhcode.offroad.network.borehead_bearing.ClientboundMultiMiningSync;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.class_1937;
import net.minecraft.class_2338;

public final class ClientMultiMiningBridge {
   private static volatile ClientMultiMiningBridge.InboundHandler inboundHandler;
   private static volatile Consumer<class_1937> ticker;

   private ClientMultiMiningBridge() {
   }

   public static void setInboundHandler(ClientMultiMiningBridge.InboundHandler handler) {
      inboundHandler = handler;
   }

   public static void setTicker(Consumer<class_1937> handler) {
      ticker = handler;
   }

   public static void handleInbound(class_1937 level, Map<class_2338, ClientboundMultiMiningSync.InboundProgress> data, int breakingID) {
      ClientMultiMiningBridge.InboundHandler handler = inboundHandler;
      if (handler != null) {
         handler.accept(level, data, breakingID);
      }
   }

   public static void tick(class_1937 level) {
      Consumer<class_1937> handler = ticker;
      if (handler != null) {
         handler.accept(level);
      }
   }

   @FunctionalInterface
   public interface InboundHandler {
      void accept(class_1937 var1, Map<class_2338, ClientboundMultiMiningSync.InboundProgress> var2, int var3);
   }
}
