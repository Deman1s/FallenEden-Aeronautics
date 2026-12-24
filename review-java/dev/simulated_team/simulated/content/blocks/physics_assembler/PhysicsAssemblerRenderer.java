package dev.simulated_team.simulated.content.blocks.physics_assembler;

import com.simibubi.create.content.redstone.analogLever.AnalogLeverBlock;
import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import dev.simulated_team.simulated.index.SimPartialModels;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2738;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;

public class PhysicsAssemblerRenderer extends SmartBlockEntityRenderer<PhysicsAssemblerBlockEntity> {
   public PhysicsAssemblerRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(PhysicsAssemblerBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      class_2680 blockState = be.method_11010();
      class_4588 vb = buffer.getBuffer(class_1921.method_23577());
      SuperByteBuffer handle = CachedBuffers.partial(SimPartialModels.ASSEMBLER_LEVER, blockState);
      float angle = getRenderAngle(be, partialTicks);
      ((SuperByteBuffer)((SuperByteBuffer)this.transform(handle, blockState).translate(0.5F, 0.4375F, 0.5F)).rotate(angle, class_2350.field_11034))
         .translate(-0.5F, -0.4375F, -0.5F);
      handle.light(light).renderInto(ms, vb);
   }

   public static float getRenderAngle(PhysicsAssemblerBlockEntity be, float partialTicks) {
      if (!be.isVirtual()) {
         be.initializeLeverPosition();
      }

      return (float)Math.toRadians(be.getClientAngle(partialTicks));
   }

   private SuperByteBuffer transform(SuperByteBuffer buffer, class_2680 leverState) {
      class_2738 face = (class_2738)leverState.method_11654(AnalogLeverBlock.field_11007);
      float rX = face == class_2738.field_12475 ? 0.0F : (face == class_2738.field_12471 ? 90.0F : 180.0F);
      float rY = AngleHelper.horizontalAngle((class_2350)leverState.method_11654(AnalogLeverBlock.field_11177));
      buffer.rotateCentered((float)(rY / 180.0F * Math.PI), class_2350.field_11036);
      buffer.rotateCentered((float)(rX / 180.0F * Math.PI), class_2350.field_11034);
      return buffer;
   }
}
