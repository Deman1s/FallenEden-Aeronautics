package dev.eriksonn.aeronautics.content.blocks.propeller.small.smart_propeller;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.eriksonn.aeronautics.content.blocks.propeller.small.SimplePropellerRenderer;
import dev.eriksonn.aeronautics.index.AeroPartialModels;
import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_5614.class_5615;

public class SmartPropellerRenderer extends SimplePropellerRenderer<SmartPropellerBlockEntity> {
   public SmartPropellerRenderer(class_5615 context) {
      super(context);
   }

   public void renderSafe(SmartPropellerBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      class_2680 state = this.getRenderedBlockState(be);
      class_1921 type = this.getRenderType(be, state);
      renderRotatingBuffer(be, this.getRotatedModel(be, state), ms, buffer.getBuffer(type), light);
      class_2351 horizontal = (class_2351)be.method_11010().method_11654(class_2741.field_12529);
      class_4588 vb = buffer.getBuffer(class_1921.method_23577());
      SuperByteBuffer propeller = CachedBuffers.partialFacing(this.getCurrentModel(be), state, class_2350.field_11036).light(light);
      SuperByteBuffer hinge = CachedBuffers.partialFacing(AeroPartialModels.SMART_PROPELLER_HINGE, state, class_2350.field_11036).light(light);
      float hingeAngle = be.getLerpedHingeAngle(partialTicks);
      float angle = this.getAngle(partialTicks, class_2350.field_11036, be);
      class_2350 d = class_2350.method_10156(class_2352.field_11060, horizontal);
      hinge.rotateCentered(AngleHelper.rad(hingeAngle), d.method_10170());
      propeller.rotateCentered(AngleHelper.rad(hingeAngle), d.method_10170());
      float factChecked = AngleHelper.rad(AngleHelper.horizontalAngle(d));
      propeller.rotateCentered(factChecked, class_2350.field_11036);
      hinge.rotateCentered(factChecked, class_2350.field_11036);
      kineticRotationTransform(propeller, be, class_2350.field_11036.method_10166(), angle, light);
      propeller.translate(0.0F, 0.625F, 0.0F);
      propeller.rotateCentered(AngleHelper.rad(90.0), class_2350.field_11034);
      hinge.translate(0.0F, -0.0625F, 0.0F);
      hinge.rotateCentered(AngleHelper.rad(90.0), class_2350.field_11034);
      propeller.renderInto(ms, vb);
      hinge.renderInto(ms, vb);
   }

   public PartialModel getCurrentModel(SmartPropellerBlockEntity be) {
      return be.method_11010().method_11654(SmartPropellerBlock.REVERSED) ? AeroPartialModels.SMART_PROPELLER_REVERSED : AeroPartialModels.SMART_PROPELLER;
   }

   protected SuperByteBuffer getRotatedModel(SmartPropellerBlockEntity be, class_2680 state) {
      return CachedBuffers.partialFacing(SimKineticBlockEntityRenderer.createShaftHalf(), state, class_2350.field_11033);
   }
}
