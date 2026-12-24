package dev.simulated_team.simulated.content.physics_staff;

import io.netty.buffer.ByteBuf;
import net.createmod.catnip.codecs.stream.CatnipStreamCodecBuilders;
import net.minecraft.class_9139;

public enum PhysicsStaffAction {
   STOP_DRAG,
   LOCK,
   START_DRAG;

   public static final class_9139<ByteBuf, PhysicsStaffAction> STREAM_CODEC = CatnipStreamCodecBuilders.ofEnum(PhysicsStaffAction.class);
}
