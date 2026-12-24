package dev.ryanhcode.offroad.network.borehead_bearing;

import dev.ryanhcode.offroad.Offroad;
import dev.ryanhcode.offroad.handlers.ClientMultiMiningBridge;
import dev.ryanhcode.offroad.handlers.server.MultiMiningServerManager;
import foundry.veil.api.network.handler.ClientPacketContext;
import io.netty.handler.codec.DecoderException;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_2338;
import net.minecraft.class_2540;
import net.minecraft.class_8710;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;
import org.jetbrains.annotations.ApiStatus.Internal;

public final class ClientboundMultiMiningSync implements class_8710 {
   public static final class_9154<ClientboundMultiMiningSync> TYPE = new class_9154(Offroad.path("borehead_sync_blocks"));
   public static final class_9139<class_2540, ClientboundMultiMiningSync> CODEC = class_9139.method_56437(
      (buf, p) -> p.write(buf), ClientboundMultiMiningSync::read
   );
   private int breakingID;
   public final Map<class_2338, MultiMiningServerManager.BlockBreakingData> inData;
   private final Map<class_2338, ClientboundMultiMiningSync.InboundProgress> clientInData;

   private ClientboundMultiMiningSync(
      Map<class_2338, MultiMiningServerManager.BlockBreakingData> inData, Map<class_2338, ClientboundMultiMiningSync.InboundProgress> outData
   ) {
      this.inData = inData;
      this.clientInData = outData;
   }

   public static ClientboundMultiMiningSync serverOutboundData(int id) {
      ClientboundMultiMiningSync syncPacket = new ClientboundMultiMiningSync(new Object2ObjectOpenHashMap(), null);
      syncPacket.breakingID = id;
      return syncPacket;
   }

   @Internal
   private static ClientboundMultiMiningSync clientInboundData() {
      return new ClientboundMultiMiningSync(null, new Object2ObjectOpenHashMap());
   }

   private void write(class_2540 buf) {
      buf.method_53002(this.breakingID);
      buf.method_53002(this.inData.size());

      for (Entry<class_2338, MultiMiningServerManager.BlockBreakingData> set : this.inData.entrySet()) {
         class_2338.field_48404.encode(buf, set.getKey());
         set.getValue().clientAimedSerialization(buf);
      }
   }

   private static ClientboundMultiMiningSync read(class_2540 buf) {
      ClientboundMultiMiningSync clientSidePacket = clientInboundData();
      clientSidePacket.breakingID = buf.readInt();
      int size = buf.readInt();
      if (size >= 0 && size <= 65536) {
         for (int i = 0; i < size; i++) {
            class_2338 pos = (class_2338)class_2338.field_48404.decode(buf);
            boolean invalid = buf.readBoolean();
            byte destroyProgress = invalid ? 0 : buf.readByte();
            clientSidePacket.clientInData.put(pos, new ClientboundMultiMiningSync.InboundProgress(invalid, destroyProgress));
         }

         return clientSidePacket;
      } else {
         throw new DecoderException("Invalid multi-mining entry count: " + size);
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(ClientPacketContext context) {
      if (context.player() != null && context.level() != null && this.clientInData != null) {
         ClientMultiMiningBridge.handleInbound(context.level(), this.clientInData, this.breakingID);
      }
   }

   public record InboundProgress(boolean invalid, byte destroyProgress) {
   }
}
