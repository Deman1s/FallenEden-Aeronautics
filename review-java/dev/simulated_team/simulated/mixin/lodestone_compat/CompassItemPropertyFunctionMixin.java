package dev.simulated_team.simulated.mixin.lodestone_compat;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.simulated_team.simulated.content.navigation_targets.lodestone_compass_compatability.ClientLodestonePositions;
import dev.simulated_team.simulated.index.SimDataComponents;
import java.util.UUID;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_638;
import net.minecraft.class_7391;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({class_7391.class})
public abstract class CompassItemPropertyFunctionMixin {
   @Shadow
   protected abstract float method_43214(class_1297 var1, long var2, class_2338 var4);

   @Shadow
   protected abstract float method_43212(int var1, long var2);

   @WrapMethod(
      method = {"method_43218(Lnet/minecraft/class_1799;Lnet/minecraft/class_638;ILnet/minecraft/class_1297;)F"}
   )
   private float simulated$prioritizeID(class_1799 stack, class_638 level, int seed, class_1297 entity, Operation<Float> original) {
      if (stack.method_57826(SimDataComponents.LODESTONE_COMPASS_SUBLEVEL_TRACKER)) {
         UUID trackerID = (UUID)stack.method_57824(SimDataComponents.LODESTONE_COMPASS_SUBLEVEL_TRACKER);
         ClientLodestonePositions positions = (ClientLodestonePositions)ClientLodestonePositions.clientPositions.get(level);
         Vector3d pos = (Vector3d)positions.CLIENT_LODESTONE_MAP.get(trackerID);
         return pos != null
            ? this.method_43214(entity, level.method_8510(), class_2338.method_49637(pos.x, pos.y, pos.z))
            : this.method_43212(seed, level.method_8510());
      } else {
         return (Float)original.call(new Object[]{stack, level, seed, entity});
      }
   }
}
