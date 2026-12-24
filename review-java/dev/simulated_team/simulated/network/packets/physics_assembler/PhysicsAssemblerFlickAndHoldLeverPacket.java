package dev.simulated_team.simulated.network.packets.physics_assembler;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.physics_assembler.PhysicsAssemblerBlockEntity;
import foundry.veil.api.network.handler.ClientPacketContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_8710;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;
import org.jetbrains.annotations.NotNull;

public record PhysicsAssemblerFlickAndHoldLeverPacket(class_2338 pos, boolean flicked) implements class_8710 {
   public static class_9154<PhysicsAssemblerFlickAndHoldLeverPacket> TYPE = new class_9154(Simulated.path("flick_assembler_lever"));
   public static class_9139<ByteBuf, PhysicsAssemblerFlickAndHoldLeverPacket> CODEC = class_9139.method_56435(
      class_2338.field_48404,
      PhysicsAssemblerFlickAndHoldLeverPacket::pos,
      class_9135.field_48547,
      PhysicsAssemblerFlickAndHoldLeverPacket::flicked,
      PhysicsAssemblerFlickAndHoldLeverPacket::new
   );

   @NotNull
   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(ClientPacketContext context) {
      class_1937 level = context.level();
      if (level != null && level.method_8321(this.pos) instanceof PhysicsAssemblerBlockEntity blockEntity) {
         blockEntity.clientFlickLeverTo(this.flicked);
         blockEntity.setClientHoldLeverInPlace(true);
      }
   }
}
