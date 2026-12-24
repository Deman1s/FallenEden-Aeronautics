package dev.simulated_team.simulated.content.blocks.altitude_sensor;

import com.simibubi.create.api.behaviour.movement.MovementBehaviour;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.content.contraptions.render.ContraptionMatrices;
import com.simibubi.create.foundation.virtualWorld.VirtualRenderWorld;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.minecraft.class_1937;
import net.minecraft.class_3532;
import net.minecraft.class_3545;
import net.minecraft.class_4597;
import net.minecraft.class_761;
import org.joml.Vector3d;

public class AltitudeSensorMovementBehaviour implements MovementBehaviour {
   public boolean disableBlockEntityRendering() {
      return true;
   }

   public void tick(MovementContext context) {
      float yPos = (float)Sable.HELPER.projectOutOfSubLevel(context.world, JOMLConversion.toJOML(context.position)).y;
      if (context.temporaryData instanceof class_3545<?, ?> heights) {
         context.temporaryData = new class_3545(heights.method_15441(), yPos);
      } else {
         context.temporaryData = new class_3545(yPos, yPos);
      }
   }

   public void renderInContraption(MovementContext context, VirtualRenderWorld renderWorld, ContraptionMatrices matrices, class_4597 buffer) {
      float lowSignal = context.blockEntityData.method_10583("low_signal");
      float highSignal = context.blockEntityData.method_10583("high_signal");
      float visualHeight;
      if (context.temporaryData instanceof class_3545<?, ?> heights) {
         visualHeight = (Float)heights.method_15442() * (1.0F - AnimationTickHolder.getPartialTicks())
            + (Float)heights.method_15441() * AnimationTickHolder.getPartialTicks();
      } else {
         Vector3d pos = context.position != null ? JOMLConversion.toJOML(context.position) : new Vector3d();
         visualHeight = (float)Sable.HELPER.projectOutOfSubLevel(context.world, pos).y;
      }

      class_1937 level = context.contraption.entity.method_37908();
      float y = (float)class_3532.method_33722(context.position.field_1351, level.method_31607(), level.method_31600(), 0.0, 1.0);
      float value = class_3532.method_37958(y, 0.0F, 1.0F, lowSignal, highSignal);
      AltitudeSensorRenderer.render(
         context.state,
         1000,
         value,
         visualHeight,
         matrices.getViewProjection(),
         matrices.getModel(),
         matrices.getWorld(),
         buffer,
         class_761.method_23794(renderWorld, context.localPos)
      );
   }
}
