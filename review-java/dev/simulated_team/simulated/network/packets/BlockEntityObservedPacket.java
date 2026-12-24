package dev.simulated_team.simulated.network.packets;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.util.Observable;
import foundry.veil.api.network.handler.ServerPacketContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_3222;
import net.minecraft.class_8710;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;
import org.jetbrains.annotations.NotNull;

public record BlockEntityObservedPacket(class_2338 pos) implements class_8710 {
   public static class_9154<BlockEntityObservedPacket> TYPE = new class_9154(Simulated.path("be_observed"));
   public static class_9139<ByteBuf, BlockEntityObservedPacket> CODEC = class_2338.field_48404
      .method_56432(BlockEntityObservedPacket::new, BlockEntityObservedPacket::pos);

   @NotNull
   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(ServerPacketContext context) {
      class_1937 level = context.level();
      class_3222 player = context.player();
      if (level != null && player != null && player.method_56093(this.pos, 4.0) && level.method_8321(this.pos) instanceof Observable observable) {
         observable.onObserved(player);
      }
   }
}
