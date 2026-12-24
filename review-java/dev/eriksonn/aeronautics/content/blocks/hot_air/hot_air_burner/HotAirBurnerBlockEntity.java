package dev.eriksonn.aeronautics.content.blocks.hot_air.hot_air_burner;

import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.api.equipment.goggles.IHaveHoveringInformation;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform.Sided;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import dev.eriksonn.aeronautics.config.AeroConfig;
import dev.eriksonn.aeronautics.config.server.AeroBlockConfigs;
import dev.eriksonn.aeronautics.content.blocks.hot_air.BlockEntityLiftingGasProvider;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.Balloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.ServerBalloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.lifting_gas.LiftingGasType;
import dev.eriksonn.aeronautics.content.particle.HotAirEmberParticleData;
import dev.eriksonn.aeronautics.data.AeroLang;
import dev.eriksonn.aeronautics.index.AeroLiftingGasTypes;
import dev.eriksonn.aeronautics.util.AeroSoundDistUtil;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_1936;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5250;
import net.minecraft.class_5819;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.Nullable;

public class HotAirBurnerBlockEntity extends SmartBlockEntity implements BlockEntityLiftingGasProvider, IHaveGoggleInformation, IHaveHoveringInformation {
   private static final class_5250 SCROLL_OPTION_TITLE = AeroLang.translate("scroll_option.hot_air_amount").component();
   private static final String VALUE_FORMAT = "%s m³";
   protected BlockEntityLiftingGasProvider.ClientBalloonInfo clientBalloonInfo;
   protected boolean powered;
   protected int signalStrength;
   protected ScrollValueBehaviour hotAirAmountBehaviour;
   protected double lastRenderTime;
   protected double renderTime;
   protected LerpedFloat intensity = LerpedFloat.linear();
   private int maxCapacity;
   private int ticksSinceSync;
   private Balloon currentBalloon;
   @Nullable
   private class_2338 castPosition;

   public HotAirBurnerBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.setLazyTickRate(20);
   }

   public void initialize() {
      super.initialize();
      this.updateSignal();
      if (!this.isVirtual() && this.canOutputGas()) {
         this.tickBalloonLogic();
         this.notifyUpdate();
      }
   }

   public int getSignalStrength() {
      return this.signalStrength;
   }

   public void setSignalStrength(int signalStrength) {
      this.signalStrength = signalStrength;
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      this.setMaxCapacity((Integer)AeroConfig.server().blocks.hotAirBurnerMaxHotAir.get());
      this.hotAirAmountBehaviour = new HotAirBurnerValueBehaviour(SCROLL_OPTION_TITLE, this, new HotAirBurnerBlockEntity.HotAirBurnerValueBoxTransform())
         .between(() -> 5, () -> (Integer)AeroConfig.server().blocks.hotAirBurnerMaxHotAir.get())
         .withFormatter(xva$0 -> "%s m³".formatted(xva$0));
      this.hotAirAmountBehaviour.value = this.maxCapacity;
      behaviours.add(this.hotAirAmountBehaviour);
   }

   public void updateSignal() {
      boolean shouldPower = this.field_11863.method_49803(this.field_11867);
      int newSignalStrength = this.field_11863.method_49804(this.field_11867);
      if (newSignalStrength != this.signalStrength) {
         if (this.signalStrength == 0 && newSignalStrength != 0) {
            this.field_11863
               .method_8396(
                  null,
                  this.field_11867,
                  class_3417.field_15013,
                  class_3419.field_15245,
                  0.125F + this.field_11863.field_9229.method_43057() * 0.125F,
                  0.75F - this.field_11863.field_9229.method_43057() * 0.25F
               );
         } else if (newSignalStrength == 0) {
            this.field_11863
               .method_8396(
                  null,
                  this.field_11867,
                  class_3417.field_15102,
                  class_3419.field_15245,
                  0.125F + this.field_11863.field_9229.method_43057() * 0.125F,
                  1.1F - this.field_11863.field_9229.method_43057() * 0.2F
               );
         }

         this.signalStrength = newSignalStrength;
         this.powered = shouldPower;
         this.sendData();
      }
   }

   public void lazyTick() {
      super.lazyTick();
      if (this.field_11863 != null) {
         if (this.canOutputGas() && !this.isVirtual()) {
            this.tickBalloonLogic();
         }

         if (!this.field_11863.field_9236 && !this.isVirtual()) {
            this.notifyUpdate();
         }
      }
   }

   public class_238 getRenderBoundingBox() {
      return class_238.method_54784(this.method_11016(), this.method_11016().method_10084());
   }

   public void tick() {
      super.tick();
      this.ticksSinceSync++;
      if (this.field_11863.field_9236) {
         double intensityGoal = Math.max(0.0, this.getSignalStrength() / 15.0);
         this.intensity.chase(intensityGoal, 0.1, Chaser.EXP);
         this.intensity.tickChaser();
         this.lastRenderTime = this.renderTime;
         this.renderTime = this.renderTime + 0.05 * (1.0 + this.intensity.getValue() * this.intensity.getValue() * 1.8);
         if (!this.isVirtual()) {
            double particleProbability = 0.4 * Math.sqrt(this.getGasOutput() / this.maxCapacity);
            class_2338 pos = this.method_11016();
            class_5819 random = this.field_11863.method_8409();
            double speed = this.signalStrength / 15.0F;
            if (particleProbability > random.method_43057()) {
               this.field_11863
                  .method_17452(
                     class_2398.field_11237,
                     true,
                     pos.method_10263() + 0.5 + random.method_43058() / 5.0 * (random.method_43056() ? 1 : -1),
                     pos.method_10264() + (random.method_43058() + random.method_43058()) * 0.5 + 0.56,
                     pos.method_10260() + 0.5 + random.method_43058() / 5.0 * (random.method_43056() ? 1 : -1),
                     0.0,
                     speed * speed * 0.3,
                     0.0
                  );
            }

            if (random.method_43048(20) == 0 && this.powered) {
               this.field_11863
                  .method_8486(
                     pos.method_10263() + 0.5,
                     pos.method_10264() + 0.5,
                     pos.method_10260() + 0.5,
                     class_3417.field_17483,
                     class_3419.field_15245,
                     0.25F + random.method_43057() * 0.25F,
                     random.method_43057() * 0.7F + 0.6F,
                     false
                  );
            }

            particleProbability /= 5.0;
            if (particleProbability > random.method_43057()) {
               for (int i = 0; i < random.method_43048(1) + 1; i++) {
                  this.field_11863
                     .method_8406(
                        class_2398.field_11239,
                        pos.method_10263() + 0.5,
                        pos.method_10264() + 0.5,
                        pos.method_10260() + 0.5,
                        random.method_43057() / 2.0F,
                        5.0E-5,
                        random.method_43057() / 2.0F
                     );
               }
            }

            if (random.method_43057() < 0.5F * this.intensity.getValue()) {
               this.field_11863
                  .method_8406(
                     new HotAirEmberParticleData(this.method_11010().method_11654(HotAirBurnerBlock.VARIANT) == HotAirBurnerBlock.Variant.SOUL_FIRE),
                     pos.method_10263() + 0.5 + (random.method_43058() - 0.5) * 0.5,
                     pos.method_10264() + 0.5 + 0.1,
                     pos.method_10260() + 0.5 + (random.method_43058() - 0.5) * 0.5,
                     this.intensity.getValue(),
                     this.intensity.getValue(),
                     this.intensity.getValue()
                  );
            }

            if (this.canOutputGas()) {
               AeroSoundDistUtil.addPosHotAirBurnerSound(this.method_11016());
            } else {
               AeroSoundDistUtil.removePosHotAirBurnerSound(this.method_11016());
            }
         }
      }
   }

   public void invalidate() {
      super.invalidate();
      if (this.field_11863.field_9236) {
         AeroSoundDistUtil.removePosHotAirBurnerSound(this.method_11016());
      } else {
         this.removeFromBalloon();
      }
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   public void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      compound.method_10556("IsPowered", this.powered);
      compound.method_10569("SignalStrength", this.signalStrength);
      if (clientPacket) {
         BlockEntityLiftingGasProvider.ClientBalloonInfo.writeToNBT(compound, (ServerBalloon)this.getBalloon());
      }

      super.write(compound, registries, clientPacket);
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      this.powered = tag.method_10577("IsPowered");
      this.signalStrength = tag.method_10550("SignalStrength");
      if (clientPacket) {
         this.ticksSinceSync = 0;
         this.clientBalloonInfo = BlockEntityLiftingGasProvider.ClientBalloonInfo.readFromNBT(tag);
      }

      super.read(tag, registries, clientPacket);
   }

   @Override
   public Balloon getBalloon() {
      return this.currentBalloon;
   }

   @Override
   public void setBalloon(Balloon balloon) {
      this.currentBalloon = balloon;
   }

   @Nullable
   @Override
   public class_2338 getCastPosition() {
      return this.castPosition;
   }

   @Override
   public void doRaycast() {
      class_2338 pos = this.method_11016();
      AeroBlockConfigs blocks = AeroConfig.server().blocks;
      int range = (Integer)blocks.hotAirBurnerMaxRange.get();
      this.castPosition = this.getRaycastedPosition(this.field_11863, class_243.method_26410(pos, 1.0), class_243.method_26410(pos, 1.0 + range));
   }

   @Override
   public double getGasOutput() {
      return this.hotAirAmountBehaviour.value * this.signalStrength / 15.0;
   }

   @Override
   public LiftingGasType getLiftingGasType() {
      return (LiftingGasType)AeroLiftingGasTypes.DEFAULT_GAS.get();
   }

   @Override
   public boolean canOutputGas() {
      return this.signalStrength > 0 & !this.method_11015();
   }

   @Override
   public double getClientPredictedVolume() {
      return this.clientBalloonInfo == null ? 0.0 : BlockEntityLiftingGasProvider.getPredictedVolume(this.clientBalloonInfo, this.ticksSinceSync);
   }

   public void setMaxCapacity(int maxCapacity) {
      this.maxCapacity = maxCapacity;
   }

   public boolean addToGoggleTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      if (!this.canOutputGas()) {
         return false;
      } else {
         AeroLang.blockName(this.method_11010()).text(":").forGoggles(tooltip, 1);
         if (this.clientBalloonInfo != null) {
            this.addBalloonGoggleInformation(
               tooltip, this.clientBalloonInfo, this.ticksSinceSync, this.getAirPressure(this.clientBalloonInfo, this.field_11863)
            );
         }

         return true;
      }
   }

   protected float getFlameIntensity(float partialTicks) {
      return this.intensity.getValue(partialTicks);
   }

   public float getTimeOffset() {
      return this.method_11016().hashCode() % 10;
   }

   public LerpedFloat getClientIntensity() {
      return this.intensity;
   }

   private static class HotAirBurnerValueBoxTransform extends Sided {
      protected class_243 getSouthLocation() {
         return VecHelper.voxelSpace(8.0, 8.0, 14.0);
      }

      public float getScale() {
         return 0.45F;
      }

      protected boolean isSideActive(class_2680 state, class_2350 direction) {
         return direction.method_10166() != class_2351.field_11052 || direction.equals(class_2350.field_11033);
      }

      public class_243 getLocalOffset(class_1936 var1, class_2338 var2, class_2680 var3) {
         if (this.getSide() == class_2350.field_11033) {
            return VecHelper.voxelSpace(8.0, 0.0, 8.0);
         } else {
            class_243 var4 = this.getSouthLocation();
            var4 = var4.method_1019(VecHelper.voxelSpace(0.0, -3.0, 1.75));
            return VecHelper.rotateCentered(var4, AngleHelper.horizontalAngle(this.getSide()), class_2351.field_11052);
         }
      }
   }
}
