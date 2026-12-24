package dev.simulated_team.simulated.ponder.instructions;

import dev.simulated_team.simulated.mixin_interface.ponder.PonderSceneExtension;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.TickingInstruction;
import net.minecraft.class_243;

public class CustomMoveBaseShadowInstruction extends TickingInstruction {
   protected class_243 previousPos;
   protected Function<class_243, Function<Float, class_243>> initialPosFunc;
   protected Function<Float, class_243> posFunc;

   protected CustomMoveBaseShadowInstruction(Function<class_243, Function<Float, class_243>> initialPosFunc, int ticks) {
      super(false, ticks);
      this.initialPosFunc = initialPosFunc;
   }

   public static CustomMoveBaseShadowInstruction delta(class_243 delta, int ticks, UnaryOperator<Float> interpolation) {
      return new CustomMoveBaseShadowInstruction(v -> f -> {
         float i = interpolation.apply(f);
         return delta.method_1021(i);
      }, ticks);
   }

   public static CustomMoveBaseShadowInstruction to(class_243 target, int ticks, UnaryOperator<Float> interpolation) {
      return new CustomMoveBaseShadowInstruction(v -> f -> {
         float i = interpolation.apply(f);
         return target.method_1020(v).method_1021(i).method_1019(v.method_1021(1.0F - i));
      }, ticks);
   }

   public static CustomMoveBaseShadowInstruction to(class_243 target) {
      return new CustomMoveBaseShadowInstruction(v -> f -> target.method_1020(v), 1);
   }

   protected void firstTick(PonderScene scene) {
      super.firstTick(scene);
      this.previousPos = class_243.field_1353;
      this.posFunc = this.initialPosFunc.apply(((PonderSceneExtension)scene).simulated$getShadowOffset(0.0F));
   }

   public void tick(PonderScene scene) {
      super.tick(scene);
      float f = 1.0F - (float)this.remainingTicks / this.totalTicks;
      class_243 pos = this.posFunc.apply(f);
      if (this.totalTicks <= 1) {
         ((PonderSceneExtension)scene).simulated$setShadowOffset(pos);
         ((PonderSceneExtension)scene).simulated$setOldShadowOffset(pos);
      } else {
         ((PonderSceneExtension)scene).simulated$moveShadowOffset(pos.method_1020(this.previousPos));
      }

      this.previousPos = pos;
   }
}
