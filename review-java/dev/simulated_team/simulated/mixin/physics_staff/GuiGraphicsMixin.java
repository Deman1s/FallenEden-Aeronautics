package dev.simulated_team.simulated.mixin.physics_staff;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.simulated_team.simulated.index.SimItems;
import net.minecraft.class_1041;
import net.minecraft.class_1309;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({class_332.class})
public abstract class GuiGraphicsMixin {
   @Shadow
   @Final
   private class_310 field_44656;
   @Shadow
   @Final
   private class_4587 field_44657;

   @Shadow
   public abstract int method_51421();

   @Shadow
   public abstract void method_25294(int var1, int var2, int var3, int var4, int var5);

   @WrapMethod(
      method = {"method_51425(Lnet/minecraft/class_1309;Lnet/minecraft/class_1937;Lnet/minecraft/class_1799;IIII)V"}
   )
   private void simulated$renderPhysicsStaff(
      class_1309 entity, class_1937 level, class_1799 stack, int x, int y, int seed, int guiOffset, Operation<Void> original
   ) {
      boolean isStaff = stack.method_31574((class_1792)SimItems.PHYSICS_STAFF.get());
      if (isStaff) {
         class_1041 window = class_310.method_1551().method_22683();
         float scale = (float)window.method_4495();
         Matrix4fc pose = this.field_44657.method_23760().method_23761();
         Vector3f position = pose.transformPosition(new Vector3f(x, y, 0.0F));
         Vector3f corner = pose.transformPosition(new Vector3f(x + 16, y + 16, 0.0F));
         position.mul(scale);
         corner.mul(scale);
         int slotHeight = (int)(corner.y - position.y);
         RenderSystem.enableScissor((int)position.x, window.method_4506() - (int)position.y - slotHeight, (int)(corner.x - position.x), slotHeight);
      }

      original.call(new Object[]{entity, level, stack, x, y, seed, guiOffset});
      if (isStaff) {
         RenderSystem.disableScissor();
      }
   }
}
