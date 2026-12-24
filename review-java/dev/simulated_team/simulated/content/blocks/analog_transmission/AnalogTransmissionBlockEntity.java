package dev.simulated_team.simulated.content.blocks.analog_transmission;

import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.simpleRelays.ICogWheel;
import com.simibubi.create.foundation.item.TooltipHelper;
import com.simibubi.create.infrastructure.config.AllConfigs;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.mixin_interface.extra_kinetics.KineticBlockEntityExtension;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraBlockPos;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import java.util.List;
import net.createmod.catnip.lang.FontHelper.Palette;
import net.minecraft.class_124;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_4538;
import net.minecraft.class_5250;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.VisibleForTesting;

public class AnalogTransmissionBlockEntity extends KineticBlockEntity implements ExtraKinetics {
   private final AnalogTransmissionBlockEntity.AnalogTransmissionCogwheel extraWheel;
   private int signal = 0;
   private boolean oversaturated = false;
   boolean alreadySentEffects = false;

   public AnalogTransmissionBlockEntity(class_2591<?> typeIn, class_2338 pos, class_2680 state) {
      super(typeIn, pos, state);
      this.extraWheel = new AnalogTransmissionBlockEntity.AnalogTransmissionCogwheel(typeIn, new ExtraBlockPos(pos), state, this);
   }

   public void tick() {
      int bestNeighborSignal = this.method_10997().method_49804(this.method_11016());
      if (!this.method_10997().field_9236) {
         if (bestNeighborSignal != this.signal) {
            this.detachKinetics();
            this.extraWheel.detachKinetics();
            this.removeSource();
            this.extraWheel.removeSource();
            this.signal = bestNeighborSignal;
            this.method_10997()
               .method_8501(this.method_11016(), (class_2680)this.method_11010().method_11657(AnalogTransmissionBlock.POWERED, this.signal > 0));
            if (((KineticBlockEntityExtension)this).simulated$getConnectedToExtraKinetics()) {
               this.attachKinetics();
               this.extraWheel.attachKinetics();
            } else {
               this.extraWheel.attachKinetics();
               this.attachKinetics();
            }
         }
      } else if (this.oversaturated) {
         if (!this.alreadySentEffects) {
            this.alreadySentEffects = true;
            this.effects.triggerOverStressedEffect();
         }
      } else {
         this.alreadySentEffects = false;
      }

      this.extraWheel.tick();
      super.tick();
   }

   @VisibleForTesting
   public float getRotationModifier() {
      return 1.0F - (this.signal + 1) / 16.0F;
   }

   public float propagateRotationTo(
      KineticBlockEntity target, class_2680 stateFrom, class_2680 stateTo, class_2338 diff, boolean connectedViaAxes, boolean connectedViaCogs
   ) {
      float gatheredRotationModifier = 0.0F;
      if (this.signal != 15) {
         if (target == this.extraWheel) {
            gatheredRotationModifier = this.signal == 0 ? 1.0F : this.getRotationModifier();
            if (this.oversaturated) {
               return 0.0F;
            }
         } else if (target == this) {
            gatheredRotationModifier = this.signal == 0 ? 1.0F : 1.0F / this.getRotationModifier();
            if (Math.abs(this.extraWheel.getTheoreticalSpeed() * gatheredRotationModifier)
               > ((Integer)AllConfigs.server().kinetics.maxRotationSpeed.get()).intValue()) {
               this.oversaturated = true;
               return 0.0F;
            }

            this.oversaturated = false;
         }
      } else {
         this.oversaturated = false;
      }

      return gatheredRotationModifier;
   }

   protected void write(class_2487 compound, boolean clientPacket) {
      this.write(compound, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.write(compound, registries, clientPacket);
      compound.method_10569("Signal", this.signal);
      compound.method_10556("Oversaturated", this.oversaturated);
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.read(compound, registries, clientPacket);
      this.signal = compound.method_10550("Signal");
      this.oversaturated = compound.method_10577("Oversaturated");
   }

   public boolean isOverStressed() {
      return !this.field_11863.field_9236 ? super.isOverStressed() : this.oversaturated || this.overStressed;
   }

   @NotNull
   @Override
   public KineticBlockEntity getExtraKinetics() {
      return this.extraWheel;
   }

   @Override
   public boolean shouldConnectExtraKinetics() {
      return true;
   }

   @Override
   public String getExtraKineticsSaveName() {
      return "ExtraCogwheel";
   }

   public boolean addToTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      if (this.oversaturated) {
         SimLang.translate("analog_transmission.too_fast").style(class_124.field_1065).forGoggles(tooltip);
         class_5250 component = SimLang.translate("analog_transmission.too_fast_error").component();
         List<class_2561> cutString = TooltipHelper.cutTextComponent(component, Palette.GRAY_AND_WHITE);
         tooltip.addAll(cutString);
         return true;
      } else {
         return super.addToTooltip(tooltip, isPlayerSneaking);
      }
   }

   public static class AnalogTransmissionCogwheel extends KineticBlockEntity implements ExtraKinetics.ExtraKineticsBlockEntity {
      public static final ICogWheel EXTRA_COGWHEEL_CONFIG = new ICogWheel() {
         public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
            return false;
         }

         public class_2351 getRotationAxis(class_2680 state) {
            return (class_2351)state.method_11654(AnalogTransmissionBlock.AXIS);
         }
      };
      private final KineticBlockEntity parentBlockEntity;

      public AnalogTransmissionCogwheel(class_2591<?> typeIn, ExtraBlockPos pos, class_2680 state, KineticBlockEntity parentBlockEntity) {
         super(typeIn, pos, state);
         this.parentBlockEntity = parentBlockEntity;
      }

      public float propagateRotationTo(
         KineticBlockEntity target, class_2680 stateFrom, class_2680 stateTo, class_2338 diff, boolean connectedViaAxes, boolean connectedViaCogs
      ) {
         return this.parentBlockEntity.propagateRotationTo(target, stateFrom, stateTo, diff, connectedViaAxes, connectedViaCogs);
      }

      protected boolean canPropagateDiagonally(IRotate block, class_2680 state) {
         return true;
      }

      @Override
      public KineticBlockEntity getParentBlockEntity() {
         return this.parentBlockEntity;
      }
   }
}
