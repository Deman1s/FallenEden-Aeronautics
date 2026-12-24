package dev.simulated_team.simulated.network.packets.physics_assembler;

import dev.ryanhcode.sable.Sable;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.physics_assembler.PhysicsAssemblerBlockEntity;
import dev.simulated_team.simulated.index.SimSoundEvents;
import foundry.veil.api.network.handler.ClientPacketContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_8710;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;
import org.jetbrains.annotations.NotNull;

public record PhysicsAssemblerFailedPacket(class_2338 pos) implements class_8710 {
   public static class_9154<PhysicsAssemblerFailedPacket> TYPE = new class_9154(Simulated.path("assembler_failed"));
   public static class_9139<ByteBuf, PhysicsAssemblerFailedPacket> CODEC = class_9139.method_56434(
      class_2338.field_48404, PhysicsAssemblerFailedPacket::pos, PhysicsAssemblerFailedPacket::new
   );

   @NotNull
   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(ClientPacketContext context) {
      class_1937 level = context.level();
      if (level != null && level.method_8321(this.pos) instanceof PhysicsAssemblerBlockEntity blockEntity) {
         blockEntity.clientFlickLeverTo(Sable.HELPER.getContaining(level, this.pos) != null);
         blockEntity.setClientHoldLeverInPlace(false);
         SimSoundEvents.ASSEMBLER_FAIL.playAt(level, this.pos, 1.0F, 1.0F, false);
      }
   }
}
