package dev.simulated_team.simulated.mixin_interface.ponder;

import net.minecraft.class_243;

public interface PonderSceneExtension {
   float simulated$getBasePlateAnimationTimer(float var1);

   void simulated$toggleRenderBasePlateShadow();

   class_243 simulated$getShadowOffset(float var1);

   void simulated$setShadowOffset(class_243 var1);

   void simulated$setOldShadowOffset(class_243 var1);

   void simulated$moveShadowOffset(class_243 var1);

   void simulated$setScaleFactor(float var1);

   float simulated$getScale(float var1);

   void simulated$setYOffset(float var1);

   float simulated$getYOffset(float var1);
}
