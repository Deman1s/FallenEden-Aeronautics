package dev.simulated_team.simulated.mixin.extra_kinetics;

import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.kinetics.base.GeneratingKineticBlockEntity;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import dev.simulated_team.simulated.mixin_interface.extra_kinetics.KineticBlockEntityExtension;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraBlockPos;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_5455;
import net.minecraft.class_7225.class_7874;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({KineticBlockEntity.class})
public abstract class KineticBlockEntityMixin extends SmartBlockEntity implements KineticBlockEntityExtension {
   @Shadow
   protected float speed;
   @Shadow
   private int validationCountdown;
   @Unique
   private boolean simulated$extraKineticsConnected = false;

   public KineticBlockEntityMixin(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   @Shadow
   public abstract boolean hasSource();

   @Shadow
   public abstract void initialize();

   @Override
   public void simulated$setConnectedToExtraKinetics(boolean connectedToExtraKinetics) {
      this.simulated$extraKineticsConnected = connectedToExtraKinetics;
   }

   @Override
   public boolean simulated$getConnectedToExtraKinetics() {
      return this.simulated$extraKineticsConnected;
   }

   @Inject(
      method = {"switchToBlockState(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V"},
      at = {@At("TAIL")}
   )
   private static void simulated$switchExtraKinetics(class_1937 world, class_2338 pos, class_2680 state, CallbackInfo ci, @Local class_2586 be) {
      if (be instanceof ExtraKinetics ek) {
         KineticBlockEntity extraKinetics = ek.getExtraKinetics();
         if (extraKinetics != null && extraKinetics.hasNetwork()) {
            extraKinetics.getOrCreateNetwork().remove(extraKinetics);
            extraKinetics.detachKinetics();
            extraKinetics.removeSource();
            if (extraKinetics instanceof GeneratingKineticBlockEntity gbe) {
               gbe.reActivateSource = true;
            }
         }
      }
   }

   @Redirect(
      method = {"validateKinetics()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1937;method_8321(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;"
      )}
   )
   public class_2586 simulated$useProperSource(class_1937 instance, class_2338 blockPos) {
      class_2586 be = instance.method_8321(blockPos);
      if (be instanceof ExtraKinetics ek && this.simulated$extraKineticsConnected) {
         be = ek.getExtraKinetics();
      }

      return be;
   }

   @Redirect(
      method = {"setSource(Lnet/minecraft/class_2338;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1937;method_8321(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;"
      )}
   )
   public class_2586 simulated$useProperSource2(class_1937 instance, class_2338 blockPos) {
      class_2586 be = instance.method_8321(blockPos);
      if (be instanceof ExtraKinetics ek && blockPos instanceof ExtraBlockPos exp) {
         this.simulated$extraKineticsConnected = true;
         be = ek.getExtraKinetics();
      }

      return be;
   }

   public void method_31662(class_1937 level) {
      super.method_31662(level);
      if (this instanceof ExtraKinetics ek) {
         KineticBlockEntity extraKinetics = ek.getExtraKinetics();
         if (extraKinetics != null) {
            extraKinetics.method_31662(level);
         }
      }
   }

   public void method_31664(class_2680 blockState) {
      super.method_31664(blockState);
      if (this instanceof ExtraKinetics ek) {
         KineticBlockEntity extraKinetics = ek.getExtraKinetics();
         if (extraKinetics != null) {
            extraKinetics.method_31664(blockState);
         }
      }
   }

   public void invalidate() {
      super.invalidate();
      if (this instanceof ExtraKinetics ek) {
         KineticBlockEntity extraKinetics = ek.getExtraKinetics();
         if (extraKinetics != null) {
            extraKinetics.invalidate();
         }
      }
   }

   @Inject(
      method = {"remove()V"},
      at = {@At("TAIL")},
      remap = false
   )
   public void simulated$injectRemove(CallbackInfo ci) {
      if (this instanceof ExtraKinetics ek) {
         KineticBlockEntity extraKinetics = ek.getExtraKinetics();
         if (extraKinetics != null) {
            extraKinetics.remove();
         }
      }
   }

   @Inject(
      method = {"removeSource()V"},
      at = {@At("TAIL")},
      remap = false
   )
   public void simulated$removeConnected(CallbackInfo ci) {
      this.simulated$extraKineticsConnected = false;
   }

   @Inject(
      method = {"write(Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;Z)V"},
      at = {@At("TAIL")},
      remap = false
   )
   public void simulated$saveConnected(class_2487 compound, class_7874 registryLookup, boolean clientPacket, CallbackInfo ci) {
      class_5455 var5 = this.method_10997() != null ? this.method_10997().method_30349() : null;
      if (this instanceof ExtraKinetics var6) {
         KineticBlockEntity var7 = var6.getExtraKinetics();
         if (var7 != null) {
            class_2487 var8 = new class_2487();
            if (clientPacket) {
               var7.writeClient(var8, registryLookup);
            } else {
               var7.method_11007(var8, var5);
            }

            compound.method_10566(var6.getExtraKineticsSaveName(), var8);
         }
      }

      if (this.hasSource()) {
         compound.method_10556("ConnectedToExtraKinetics", this.simulated$extraKineticsConnected);
      }
   }

   @Inject(
      method = {"read(Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;Z)V"},
      at = {@At("TAIL")},
      remap = false
   )
   public void simulated$readConnected(class_2487 compound, class_7874 registries, boolean clientPacket, CallbackInfo ci) {
      if (this instanceof ExtraKinetics ek) {
         KineticBlockEntity extraKinetics = ek.getExtraKinetics();
         if (extraKinetics != null) {
            class_2487 extraKineticsTag = compound.method_10562(ek.getExtraKineticsSaveName());
            if (clientPacket) {
               extraKinetics.readClient(extraKineticsTag, registries);
            } else {
               extraKinetics.method_11014(extraKineticsTag, registries);
            }
         }
      }

      if (compound.method_10545("ConnectedToExtraKinetics")) {
         this.simulated$extraKineticsConnected = compound.method_10577("ConnectedToExtraKinetics");
      }
   }

   @Override
   public void simulated$setValidationCountdown(int validationCountdown) {
      this.validationCountdown = validationCountdown;
   }
}
