package dev.simulated_team.simulated.network.packets.handle;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.events.ClientPlayerHandleBridge;
import foundry.veil.api.network.handler.ClientPacketContext;
import io.netty.buffer.ByteBuf;
import java.util.Collection;
import java.util.HashSet;
import java.util.UUID;
import net.minecraft.class_4844;
import net.minecraft.class_8710;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record ClientboundPlayersHoldingHandlePacket(Collection<UUID> uuids) implements class_8710 {
   public static class_9154<ClientboundPlayersHoldingHandlePacket> TYPE = new class_9154(Simulated.path("players_holding_handles"));
   public static final class_9139<ByteBuf, ClientboundPlayersHoldingHandlePacket> CODEC = class_9139.method_56434(
      class_9135.method_56376(HashSet::new, class_4844.field_48453), ClientboundPlayersHoldingHandlePacket::uuids, ClientboundPlayersHoldingHandlePacket::new
   );

   public void handle(ClientPacketContext context) {
      ClientPlayerHandleBridge.handle(this.uuids);
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
