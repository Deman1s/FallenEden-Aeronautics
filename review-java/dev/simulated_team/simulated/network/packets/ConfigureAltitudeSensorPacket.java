package dev.simulated_team.simulated.network.packets;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.altitude_sensor.AltitudeSensorBlockEntity;
import dev.simulated_team.simulated.network.packets.helpers.SimBlockEntityConfigurationPacket;
import io.netty.buffer.ByteBuf;
import net.minecraft.class_2338;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import net.minecraft.class_8710;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;
import org.jetbrains.annotations.NotNull;

public class ConfigureAltitudeSensorPacket extends SimBlockEntityConfigurationPacket<AltitudeSensorBlockEntity> {
   public static final class_9154<ConfigureAltitudeSensorPacket> TYPE = new class_9154(Simulated.path("configure_altitude_sensor"));
   public static final class_9139<ByteBuf, ConfigureAltitudeSensorPacket> CODEC = class_9139.method_56436(
      class_2338.field_48404,
      SimBlockEntityConfigurationPacket::getPos,
      class_9135.field_48552,
      ConfigureAltitudeSensorPacket::highSignal,
      class_9135.field_48552,
      ConfigureAltitudeSensorPacket::lowSignal,
      ConfigureAltitudeSensorPacket::new
   );
   private final float highSignal;
   private final float lowSignal;

   public ConfigureAltitudeSensorPacket(class_2338 pos, float highSignal, float lowSignal) {
      super(pos);
      this.highSignal = class_3532.method_15363(highSignal, 0.0F, 1.0F);
      this.lowSignal = class_3532.method_15363(lowSignal, 0.0F, 1.0F);
   }

   private float lowSignal() {
      return this.lowSignal;
   }

   private float highSignal() {
      return this.highSignal;
   }

   @NotNull
   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   protected void applySettings(class_3222 serverPlayer, AltitudeSensorBlockEntity be) {
      if (be instanceof AltitudeSensorBlockEntity) {
         be.highSignal = this.highSignal;
         be.lowSignal = this.lowSignal;
         be.notifyUpdate();
      }
   }
}
