package dev.simulated_team.simulated.network.packets;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.redstone.modulating_receiver.ModulatingLinkedReceiverBlockEntity;
import dev.simulated_team.simulated.network.packets.helpers.SimBlockEntityConfigurationPacket;
import io.netty.buffer.ByteBuf;
import net.minecraft.class_2338;
import net.minecraft.class_3222;
import net.minecraft.class_8710;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;
import org.jetbrains.annotations.NotNull;

public class ConfigureModulatingLinkedRecieverPacket extends SimBlockEntityConfigurationPacket<ModulatingLinkedReceiverBlockEntity> {
   public static final class_9154<ConfigureModulatingLinkedRecieverPacket> TYPE = new class_9154(Simulated.path("configure_modulating_linked_reciever"));
   public static final class_9139<ByteBuf, ConfigureModulatingLinkedRecieverPacket> CODEC = class_9139.method_56436(
      class_2338.field_48404,
      SimBlockEntityConfigurationPacket::getPos,
      class_9135.field_49675,
      ConfigureModulatingLinkedRecieverPacket::getMinRange,
      class_9135.field_49675,
      ConfigureModulatingLinkedRecieverPacket::getMaxRange,
      ConfigureModulatingLinkedRecieverPacket::new
   );
   private final int minRange;
   private final int maxRange;

   public ConfigureModulatingLinkedRecieverPacket(class_2338 pos, int minRange, int maxRange) {
      super(pos);
      this.minRange = minRange;
      this.maxRange = maxRange;
   }

   public int getMinRange() {
      return this.minRange;
   }

   public int getMaxRange() {
      return this.maxRange;
   }

   @NotNull
   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   protected void applySettings(class_3222 serverPlayer, ModulatingLinkedReceiverBlockEntity be) {
      if (be instanceof ModulatingLinkedReceiverBlockEntity) {
         be.minRange = this.minRange;
         be.maxRange = this.maxRange;
         be.notifyUpdate();
      }
   }
}
