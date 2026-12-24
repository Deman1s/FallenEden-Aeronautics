package dev.simulated_team.simulated.mixin.lodestone_compat;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.simulated_team.simulated.content.navigation_targets.lodestone_compass_compatability.LodestoneTrackingMap;
import dev.simulated_team.simulated.index.SimDataComponents;
import java.util.UUID;
import net.minecraft.class_1297;
import net.minecraft.class_1759;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_3222;
import net.minecraft.class_9331;
import net.minecraft.class_1792.class_1793;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1759.class})
public abstract class CompassItemMixin extends class_1792 {
   public CompassItemMixin(class_1793 properties) {
      super(properties);
   }

   @Inject(
      method = {"method_7888(Lnet/minecraft/class_1799;Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;IZ)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1799;method_57824(Lnet/minecraft/class_9331;)Ljava/lang/Object;"
      )}
   )
   private void simulated$checkID(class_1799 stack, class_1937 level, class_1297 entity, int itemSlot, boolean isSelected, CallbackInfo ci) {
      if (!level.field_9236 && stack.method_57826(SimDataComponents.LODESTONE_COMPASS_SUBLEVEL_TRACKER)) {
         UUID trackerID = (UUID)stack.method_57824(SimDataComponents.LODESTONE_COMPASS_SUBLEVEL_TRACKER);
         LodestoneTrackingMap map = LodestoneTrackingMap.getOrLoad(level);
         if (map != null && entity instanceof class_3222 sp) {
            map.sendUpdateForPlayer(trackerID, sp);
         }
      }
   }

   @WrapOperation(
      method = {"method_7884(Lnet/minecraft/class_1838;)Lnet/minecraft/class_1269;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1799;method_57379(Lnet/minecraft/class_9331;Ljava/lang/Object;)Ljava/lang/Object;"
      )}
   )
   public <T> T simulated$setLodestoneData(
      class_1799 instance, class_9331<? super T> component, T value, Operation<T> original, @Local(argsOnly = true) class_1838 context
   ) {
      class_2338 pos = context.method_8037();
      LodestoneTrackingMap map = LodestoneTrackingMap.getOrLoad(context.method_8045());
      if (map != null) {
         UUID uuid = map.addOrGetLodestoneTrackingPoint(pos);
         if (uuid != null) {
            instance.method_57379(SimDataComponents.LODESTONE_COMPASS_SUBLEVEL_TRACKER, uuid);
         }
      }

      return (T)original.call(new Object[]{instance, component, value});
   }
}
