package dev.simulated_team.simulated.network.packets.name_plate;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.nameplate.NameplateBlockEntity;
import foundry.veil.api.network.handler.ServerPacketContext;
import java.util.Optional;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;
import org.jetbrains.annotations.Nullable;

public record NameplateChangeNamePacket(class_2338 controllerPos, @Nullable String name) implements class_8710 {
   public static class_9154<NameplateChangeNamePacket> TYPE = new class_9154(Simulated.path("nameplate_change_name"));
   public static class_9139<class_9129, NameplateChangeNamePacket> CODEC = class_9139.method_56435(
      class_2338.field_48404,
      NameplateChangeNamePacket::controllerPos,
      class_9135.method_56382(class_9135.field_48554),
      packet -> Optional.ofNullable(packet.name()),
      NameplateChangeNamePacket::fromCodec
   );

   public static NameplateChangeNamePacket fromCodec(class_2338 controllerPos, Optional<String> name) {
      return new NameplateChangeNamePacket(controllerPos, name.orElse(null));
   }

   public void handle(ServerPacketContext context) {
      class_1937 level = context.level();
      if (level != null && context.player() != null && level.method_8321(this.controllerPos()) instanceof NameplateBlockEntity nbe && nbe.allowsEditing()) {
         nbe.setName(this.name, true, context.player());
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
