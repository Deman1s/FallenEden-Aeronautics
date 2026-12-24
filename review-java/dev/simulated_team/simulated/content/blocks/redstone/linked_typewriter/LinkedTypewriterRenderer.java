package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter;

import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.simulated_team.simulated.index.SimPartialModels;
import java.util.Vector;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;

public class LinkedTypewriterRenderer extends SmartBlockEntityRenderer<LinkedTypewriterBlockEntity> {
   static Vector<LerpedFloat> keys = new Vector<>(14);

   public LinkedTypewriterRenderer(class_5615 context) {
      super(context);
   }

   public static void tick() {
      if (!class_310.method_1551().method_1493() && LinkedTypewriterInteractionHandler.getMode() != LinkedTypewriterInteractionHandler.Mode.IDLE) {
         for (int i = 0; i < keys.size(); i++) {
            LerpedFloat lerpedFloat = keys.get(i);
            lerpedFloat.chase(LinkedTypewriterInteractionHandler.getPressedKeys().contains(i) ? 1.0 : 0.0, 0.4F, Chaser.EXP);
            lerpedFloat.tickChaser();
         }
      }
   }

   public static void resetKeys() {
      for (LerpedFloat key : keys) {
         key.startWithValue(0.0);
      }
   }

   protected void renderSafe(LinkedTypewriterBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      super.renderSafe(be, partialTicks, ms, buffer, light, overlay);
      class_4588 vb = buffer.getBuffer(class_1921.method_23581());
      class_2680 blockState = be.method_11010();
      class_2350 facing = (class_2350)blockState.method_11654(class_2741.field_12481);
      TransformStack<PoseTransformStack> ps = TransformStack.of(ms);
      float pt = AnimationTickHolder.getPartialTicks();
      float s = 0.0625F;
      float b = -0.046875F;
      int index = 0;
      ps.translate(0.5, 0.25, 0.5);
      ps.rotateYDegrees(AngleHelper.horizontalAngle(facing));
      ps.pushPose();
      if (LinkedTypewriterInteractionHandler.getMode() == LinkedTypewriterInteractionHandler.Mode.BIND) {
         int i = (int)class_3532.method_16439((class_3532.method_15374(AnimationTickHolder.getRenderTime() / 4.0F) + 1.0F) / 2.0F, 5.0F, 15.0F);
         light = i << 20;
      }

      ps.translate(-0.4375F, 0.0625F, 0.125F);
      ps.pushPose();

      for (int i = 0; i < 6; i++) {
         ps.translate(0.125, 0.0, 0.0);
         renderKey(ms, vb, light, pt, blockState, be, -0.046875F, index++, false);
      }

      ms.method_22909();
      ps.translate(-0.0625F, -0.0625F, 0.125F);
      ps.pushPose();

      for (int i = 0; i < 7; i++) {
         ps.translate(0.125, 0.0, 0.0);
         renderKey(ms, vb, light, pt, blockState, be, -0.046875F, index++, false);
      }

      ms.method_22909();
      ps.translate(0.5F, -0.0625F, 0.125F);
      ps.pushPose();
      renderKey(ms, vb, light, pt, blockState, be, -0.046875F, index, true);
      ms.method_22909();
      ms.method_22909();
   }

   protected static void renderKey(
      class_4587 ms, class_4588 vb, int light, float pt, class_2680 blockState, LinkedTypewriterBlockEntity be, float b, int index, boolean isSpacebar
   ) {
      ms.method_22903();
      float depression = 0.0F;
      if (be.checkUser(class_310.method_1551().field_1724.method_5667())) {
         depression = b * keys.get(index).getValue(pt);
      }

      ms.method_46416(0.0F, depression, 0.0F);
      if (!isSpacebar) {
         CachedBuffers.partial(SimPartialModels.LINKED_TYPEWRITER_KEY, blockState).light(light).renderInto(ms, vb);
      } else {
         CachedBuffers.partial(SimPartialModels.LINKED_TYPEWRITER_KEY_SPACEBAR, blockState).light(light).renderInto(ms, vb);
      }

      ms.method_22909();
   }

   static {
      for (int i = 0; i < 14; i++) {
         keys.add(LerpedFloat.linear().startWithValue(0.0));
      }
   }
}
