package dev.simulated_team.simulated.mixin.ponder;

import dev.simulated_team.simulated.mixin_interface.ponder.PonderSceneExtension;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.createmod.catnip.render.SuperRenderTypeBuffer;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.PonderScene.SceneCamera;
import net.createmod.ponder.foundation.PonderScene.SceneTransform;
import net.minecraft.class_243;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({PonderScene.class})
public class PonderSceneMixin implements PonderSceneExtension {
   @Shadow
   float scaleFactor;
   @Shadow
   float yOffset;
   @Unique
   LerpedFloat simulated$shadowAlpha = LerpedFloat.linear();
   @Unique
   class_243 simulated$shadowOffset;
   @Unique
   class_243 simulated$oldShadowOffset;
   @Unique
   float simulated$oldScaleFactor;
   @Unique
   float simulated$oldYOffset;
   @Shadow
   private SceneTransform transform;

   @Inject(
      remap = false,
      method = {"begin()V"},
      at = {@At("TAIL")}
   )
   public void tailBegin(CallbackInfo ci) {
      this.simulated$shadowAlpha.chase(1.0, 0.1, Chaser.LINEAR).startWithValue(1.0);
      this.simulated$shadowOffset = class_243.field_1353;
      this.simulated$oldShadowOffset = class_243.field_1353;
   }

   @Inject(
      remap = false,
      method = {"tick()V"},
      at = {@At("HEAD")}
   )
   public void headTick(CallbackInfo ci) {
      this.simulated$shadowAlpha.tickChaser();
      this.simulated$oldShadowOffset = this.simulated$shadowOffset;
   }

   @Override
   public void simulated$toggleRenderBasePlateShadow() {
      this.simulated$shadowAlpha.updateChaseTarget(1.0F - this.simulated$shadowAlpha.getChaseTarget());
   }

   @Override
   public float simulated$getBasePlateAnimationTimer(float partialTicks) {
      return this.simulated$shadowAlpha.getValue(partialTicks);
   }

   @Override
   public class_243 simulated$getShadowOffset(float pt) {
      return this.simulated$shadowOffset.method_1021(pt).method_1019(this.simulated$oldShadowOffset.method_1021(1.0F - pt));
   }

   @Override
   public void simulated$setShadowOffset(class_243 shadowOffset) {
      this.simulated$shadowOffset = shadowOffset;
   }

   @Override
   public void simulated$setOldShadowOffset(class_243 oldShadowOffset) {
      this.simulated$oldShadowOffset = oldShadowOffset;
   }

   @Override
   public void simulated$moveShadowOffset(class_243 shadowDelta) {
      this.simulated$shadowOffset = this.simulated$shadowOffset.method_1019(shadowDelta);
   }

   @Override
   public void simulated$setScaleFactor(float scale) {
      this.scaleFactor = scale;
   }

   @Override
   public float simulated$getScale(float pt) {
      return class_3532.method_16439(pt, this.simulated$oldScaleFactor, this.scaleFactor);
   }

   @Override
   public void simulated$setYOffset(float yOffset) {
      this.yOffset = yOffset;
   }

   @Override
   public float simulated$getYOffset(float pt) {
      return class_3532.method_16439(pt, this.simulated$oldYOffset, this.yOffset);
   }

   @Inject(
      remap = false,
      method = {"tick()V"},
      at = {@At("HEAD")}
   )
   private void recordOldValues(CallbackInfo ci) {
      this.simulated$oldYOffset = this.yOffset;
      this.simulated$oldScaleFactor = this.scaleFactor;
   }

   @Redirect(
      remap = false,
      method = {"renderScene(Lnet/createmod/catnip/render/SuperRenderTypeBuffer;Lnet/minecraft/class_332;F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/createmod/ponder/foundation/PonderScene$SceneCamera;set(FF)V"
      )}
   )
   public void onCameraSet(SceneCamera instance, float xRotation, float yRotation, SuperRenderTypeBuffer buffer, class_332 graphics, float pt) {
      instance.set(-this.transform.xRotation.getValue(pt), this.transform.yRotation.getValue(pt) + 180.0F);
   }
}
