package dev.simulated_team.simulated.mixin.extra_kinetics;

import com.llamalad7.mixinextras.injector.ModifyReceiver;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.kinetics.RotationPropagator;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.simpleRelays.ICogWheel;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraBlockPos;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import java.util.List;
import java.util.ListIterator;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_4538;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({RotationPropagator.class})
public abstract class RotationPropagatorMixin {
   @WrapOperation(
      method = {"handleRemoved(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)V", "propagateMissingSource(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)V", "findConnectedNeighbour(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lnet/minecraft/class_2338;)Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1937;method_8321(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;"
      )}
   )
   private static class_2586 simulated$accountForExtraKinetics(class_1937 instance, class_2338 pos, Operation<class_2586> original) {
      class_2586 be = (class_2586)original.call(new Object[]{instance, pos});
      return (class_2586)(be instanceof ExtraKinetics ek && pos instanceof ExtraBlockPos ? ek.getExtraKinetics() : be);
   }

   @WrapOperation(
      method = {"getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isSmallCog(Lnet/minecraft/class_2680;)Z",
         ordinal = 0
      ), @At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isSmallCog(Lnet/minecraft/class_2680;)Z",
         ordinal = 3
      )}
   )
   private static boolean testSmallCogFrom1(class_2680 state, Operation<Boolean> original, @Local(argsOnly = true,ordinal = 0) KineticBlockEntity fromBE) {
      return simulated$checkCogStateSmall((Boolean)original.call(new Object[]{state}), fromBE);
   }

   @WrapOperation(
      method = {"getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isSmallCog(Lnet/minecraft/class_2680;)Z",
         ordinal = 1
      ), @At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isSmallCog(Lnet/minecraft/class_2680;)Z",
         ordinal = 2
      )}
   )
   private static boolean testSmallCogTo(class_2680 state, Operation<Boolean> original, @Local(argsOnly = true,ordinal = 1) KineticBlockEntity toBE) {
      return simulated$checkCogStateSmall((Boolean)original.call(new Object[]{state}), toBE);
   }

   @WrapOperation(
      method = {"getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isLargeCog(Lnet/minecraft/class_2680;)Z",
         ordinal = 0
      )}
   )
   private static boolean testLargeCogFrom(class_2680 state, Operation<Boolean> original, @Local(argsOnly = true,ordinal = 0) KineticBlockEntity fromBE) {
      return simulated$checkCogStateLarge((Boolean)original.call(new Object[]{state}), fromBE);
   }

   @WrapOperation(
      method = {"getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isLargeCog(Lnet/minecraft/class_2680;)Z",
         ordinal = 1
      ), @At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isLargeCog(Lnet/minecraft/class_2680;)Z",
         ordinal = 2
      )}
   )
   private static boolean testLargeCogTo(class_2680 state, Operation<Boolean> original, @Local(argsOnly = true,ordinal = 1) KineticBlockEntity toBE) {
      return simulated$checkCogStateLarge((Boolean)original.call(new Object[]{state}), toBE);
   }

   @ModifyReceiver(
      method = {"getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/base/IRotate;hasShaftTowards(Lnet/minecraft/class_4538;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;)Z",
         ordinal = 0
      )}
   )
   private static IRotate changeIRotateShaftFrom(
      IRotate instance,
      class_4538 levelReader,
      class_2338 blockPos,
      class_2680 state,
      class_2350 direction,
      @Local(argsOnly = true,ordinal = 0) KineticBlockEntity fromBE
   ) {
      return simulated$getNewIRotate(instance, fromBE);
   }

   @ModifyReceiver(
      method = {"getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/base/IRotate;hasShaftTowards(Lnet/minecraft/class_4538;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;)Z",
         ordinal = 1
      )}
   )
   private static IRotate changeIRotateShaftTo(
      IRotate instance,
      class_4538 levelReader,
      class_2338 blockPos,
      class_2680 state,
      class_2350 direction,
      @Local(argsOnly = true,ordinal = 1) KineticBlockEntity toBe
   ) {
      return simulated$getNewIRotate(instance, toBe);
   }

   @ModifyReceiver(
      method = {"getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/base/IRotate;getRotationAxis(Lnet/minecraft/class_2680;)Lnet/minecraft/class_2350$class_2351;",
         ordinal = 0
      ), @At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/base/IRotate;getRotationAxis(Lnet/minecraft/class_2680;)Lnet/minecraft/class_2350$class_2351;",
         ordinal = 1
      )}
   )
   private static IRotate changeIRotateAxisFrom(IRotate instance, class_2680 state, @Local(argsOnly = true,ordinal = 0) KineticBlockEntity fromBE) {
      return simulated$getNewIRotate(instance, fromBE);
   }

   @ModifyReceiver(
      method = {"getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/base/IRotate;getRotationAxis(Lnet/minecraft/class_2680;)Lnet/minecraft/class_2350$class_2351;",
         ordinal = 2
      )}
   )
   private static IRotate changeIRotateAxisTo(IRotate instance, class_2680 state, @Local(argsOnly = true,ordinal = 1) KineticBlockEntity toBe) {
      return simulated$getNewIRotate(instance, toBe);
   }

   @Inject(
      method = {"getConnectedNeighbours(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Ljava/util/List;"},
      at = {@At("TAIL")},
      remap = false
   )
   private static void simulated$addExtraKineticsBlockEntities(KineticBlockEntity be, CallbackInfoReturnable<List<KineticBlockEntity>> cir) {
      List<KineticBlockEntity> list = (List<KineticBlockEntity>)cir.getReturnValue();
      if (be instanceof ExtraKinetics.ExtraKineticsBlockEntity ekbe) {
         KineticBlockEntity parent = ekbe.getParentBlockEntity();
         if (parent != null && ((ExtraKinetics)parent).shouldConnectExtraKinetics()) {
            list.add(parent);
         }
      } else if (be instanceof ExtraKinetics ek && ek.shouldConnectExtraKinetics()) {
         KineticBlockEntity extraKinetics = ek.getExtraKinetics();
         if (extraKinetics != null) {
            list.add(extraKinetics);
         }
      }
   }

   @Inject(
      method = {"getPotentialNeighbourLocations(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Ljava/util/List;"},
      at = {@At("TAIL")},
      remap = false
   )
   private static void simulated$getExtraKineticsBlockPositions(KineticBlockEntity be, CallbackInfoReturnable<List<class_2338>> cir) {
      List<class_2338> list = (List<class_2338>)cir.getReturnValue();
      class_1937 level = be.method_10997();
      ListIterator<class_2338> lIter = list.listIterator();

      while (lIter.hasNext()) {
         class_2338 current = lIter.next();
         if (level.method_8320(current).method_26204() instanceof ExtraKinetics.ExtraKineticsBlock) {
            lIter.add(new ExtraBlockPos(current));
         }
      }
   }

   @Unique
   private static boolean simulated$checkCogStateSmall(boolean original, KineticBlockEntity be) {
      if (original) {
         return true;
      } else {
         return !(be.method_11016() instanceof ExtraBlockPos && be.method_11010().method_26204() instanceof ExtraKinetics.ExtraKineticsBlock ekb)
            ? false
            : ekb.getExtraKineticsRotationConfiguration() instanceof ICogWheel ic && ic.isSmallCog();
      }
   }

   @Unique
   private static boolean simulated$checkCogStateLarge(boolean original, KineticBlockEntity be) {
      if (original) {
         return true;
      } else {
         return !(be.method_11016() instanceof ExtraBlockPos && be.method_11010().method_26204() instanceof ExtraKinetics.ExtraKineticsBlock ekb)
            ? false
            : ekb.getExtraKineticsRotationConfiguration() instanceof ICogWheel ic && ic.isLargeCog();
      }
   }

   @Unique
   private static IRotate simulated$getNewIRotate(IRotate currentRotate, KineticBlockEntity be) {
      return be.method_11016() instanceof ExtraBlockPos && be.method_11010().method_26204() instanceof ExtraKinetics.ExtraKineticsBlock ekb
         ? ekb.getExtraKineticsRotationConfiguration()
         : currentRotate;
   }
}
