package dev.simulated_team.simulated.mixin.catnip_outline;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import net.createmod.catnip.outliner.AABBOutline;
import net.createmod.catnip.outliner.Outline;
import net.createmod.catnip.outliner.Outliner;
import net.createmod.catnip.render.SuperRenderTypeBuffer;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import org.joml.Quaternionf;
import org.joml.Vector3dc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(
   value = {Outliner.class},
   remap = false
)
public class OutlinerSubLevelMixin {
   @Unique
   private static final Quaternionf simulated$orientation = new Quaternionf();

   @WrapOperation(
      method = {"lambda$renderOutlines$0(FLnet/minecraft/class_4587;Lnet/createmod/catnip/render/SuperRenderTypeBuffer;Lnet/minecraft/class_243;Ljava/lang/Object;Lnet/createmod/catnip/outliner/Outliner$OutlineEntry;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/createmod/catnip/outliner/Outline;render(Lnet/minecraft/class_4587;Lnet/createmod/catnip/render/SuperRenderTypeBuffer;Lnet/minecraft/class_243;F)V"
      )}
   )
   private static void simulated$renderInSubLevel(
      Outline outline, class_4587 ms, SuperRenderTypeBuffer buffer, class_243 camera, float pt, Operation<Void> original
   ) {
      ClientSubLevel subLevel = null;
      class_310 mc = class_310.method_1551();
      if (outline instanceof AABBOutline && mc.field_1687 != null) {
         class_238 bb = ((AABBOutlineAccessor)outline).simulated$getBb();
         if (bb != null) {
            subLevel = Sable.HELPER.getContainingClient(class_2338.method_49638(bb.method_1005()));
         }
      }

      if (subLevel == null) {
         original.call(new Object[]{outline, ms, buffer, camera, pt});
      } else {
         Pose3dc pose = subLevel.renderPose();
         Vector3dc position = pose.position();
         Vector3dc rotationPoint = pose.rotationPoint();
         Vector3dc scale = pose.scale();
         ms.method_22903();
         ms.method_46416((float)(position.x() - camera.field_1352), (float)(position.y() - camera.field_1351), (float)(position.z() - camera.field_1350));
         ms.method_22907(simulated$orientation.set(pose.orientation()));
         ms.method_22905((float)scale.x(), (float)scale.y(), (float)scale.z());
         original.call(new Object[]{outline, ms, buffer, new class_243(rotationPoint.x(), rotationPoint.y(), rotationPoint.z()), pt});
         ms.method_22909();
      }
   }
}
