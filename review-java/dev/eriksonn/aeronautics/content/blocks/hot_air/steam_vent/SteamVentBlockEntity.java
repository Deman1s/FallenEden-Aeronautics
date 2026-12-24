package dev.eriksonn.aeronautics.content.blocks.hot_air.steam_vent;

import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.content.contraptions.DirectionalExtenderScrollOptionSlot;
import com.simibubi.create.content.fluids.tank.FluidTankBlockEntity;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform.Sided;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.eriksonn.aeronautics.config.AeroConfig;
import dev.eriksonn.aeronautics.config.server.AeroBlockConfigs;
import dev.eriksonn.aeronautics.content.blocks.hot_air.BlockEntityLiftingGasProvider;
import dev.eriksonn.aeronautics.content.blocks.hot_air.GasEmitterRenderHandler;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.Balloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.ServerBalloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.hot_air_burner.HotAirBurnerValueBehaviour;
import dev.eriksonn.aeronautics.content.blocks.hot_air.lifting_gas.LiftingGasType;
import dev.eriksonn.aeronautics.data.AeroLang;
import dev.eriksonn.aeronautics.index.AeroLiftingGasTypes;
import dev.eriksonn.aeronautics.index.AeroSoundEvents;
import dev.eriksonn.aeronautics.util.AeroSoundDistUtil;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.createmod.catnip.data.Iterate;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_5250;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.Nullable;

public class SteamVentBlockEntity extends SmartBlockEntity implements BlockEntityLiftingGasProvider, IHaveGoggleInformation {
   public static final class_2350 CHECKING_DIR = class_2350.field_11033;
   private static final class_5250 SCROLL_OPTION_TITLE = AeroLang.translate("scroll_option.hot_air_amount").component();
   private static final String VALUE_FORMAT = "%s m³";
   public int signalStrength = 0;
   public int rawSignalStrength = 0;
   protected ScrollValueBehaviour steamAmountBehaviour;
   private GasEmitterRenderHandler renderHandler;
   private Balloon currentBalloon;
   private BlockEntityLiftingGasProvider.ClientBalloonInfo clientBalloonInfo;
   private WeakReference<FluidTankBlockEntity> source;
   private double efficiency = 0.0;
   private int ticksSinceSync;
   private int maxCapacity;
   protected LerpedFloat intensity = LerpedFloat.linear();
   @Nullable
   private class_2338 castPosition;

   public SteamVentBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.source = new WeakReference<>(null);
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      AeroBlockConfigs config = AeroConfig.server().blocks;
      this.setMaxCapacity((Integer)config.steamVentMaxHotAir.get());
      this.steamAmountBehaviour = new SteamVentBlockEntity.SteamVentValueBehaviour(
            SCROLL_OPTION_TITLE, this, new SteamVentBlockEntity.SteamVentValueBoxTransform()
         )
         .between(() -> 50, config.steamVentMaxHotAir::get)
         .withFormatter(xva$0 -> "%s m³".formatted(xva$0));
      this.steamAmountBehaviour.value = this.maxCapacity;
      behaviours.add(this.steamAmountBehaviour);
   }

   public void setMaxCapacity(int maxCapacity) {
      this.maxCapacity = maxCapacity;
   }

   public void lazyTick() {
      super.lazyTick();
      this.getAndCacheTank();
      if (!this.isVirtual() && this.canOutputGas()) {
         this.tickBalloonLogic();
         this.notifyUpdate();
      }
   }

   public void tick() {
      super.tick();
      this.ticksSinceSync++;
      FluidTankBlockEntity fluidTank = this.source.get();
      if (fluidTank != null) {
         FluidTankBlockEntity controller = fluidTank.getControllerBE();
         if (controller != null) {
            this.efficiency = class_3532.method_15363(controller.boiler.getEngineEfficiency(controller.getTotalTankSize()), 0.0F, 1.0F);
         }
      } else {
         this.efficiency = 0.0;
      }

      double intensityGoal = Math.max(0.0, this.signalStrength / 15.0);
      this.intensity.chase(intensityGoal, 0.1, Chaser.EXP);
      this.intensity.tickChaser();
      if (this.field_11863.field_9236) {
         GasEmitterRenderHandler renderHandler = this.getRenderHandler();
         if (this.isVirtual()) {
            renderHandler.targetFromRedstoneSignal(this.signalStrength);
         } else {
            renderHandler.targetFromRedstoneSignal(this.getGasOutput() > 0.0 ? this.signalStrength : 0);
         }

         renderHandler.tick();
         if (this.canOutputGas()) {
            AeroSoundDistUtil.addPosSteamVentSound(this.method_11016());
         } else {
            AeroSoundDistUtil.removePosSteamVentSound(this.method_11016());
         }
      }
   }

   public void initialize() {
      super.initialize();
      if (!this.isVirtual() && this.canOutputGas()) {
         this.tickBalloonLogic();
         this.notifyUpdate();
      }
   }

   public void invalidate() {
      super.invalidate();
      if (this.field_11863.field_9236) {
         AeroSoundDistUtil.removePosSteamVentSound(this.method_11016());
      } else {
         this.removeFromBalloon();
      }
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
      int range = (Integer)blocks.steamVentMaxRange.get();
      this.castPosition = this.getRaycastedPosition(this.field_11863, class_243.method_26410(pos, 1.0), class_243.method_26410(pos, 1.0 + range));
   }

   public boolean updateRawSignal() {
      int newStrength = this.field_11863.method_49804(this.method_11016());
      if (newStrength == this.rawSignalStrength) {
         return false;
      } else {
         if (!this.field_11863.field_9236) {
            class_2680 existentState = this.field_11863.method_8320(this.method_11016());
            if (newStrength > 0 && this.rawSignalStrength == 0) {
               this.field_11863.method_8501(this.field_11867, (class_2680)existentState.method_11657(SteamVentBlock.POWERED, true));
            } else if (newStrength == 0 && this.rawSignalStrength > 0) {
               this.field_11863.method_8501(this.field_11867, (class_2680)existentState.method_11657(SteamVentBlock.POWERED, false));
            }
         }

         this.rawSignalStrength = newStrength;
         this.signalSync();
         return true;
      }
   }

   public void updateSignal(int signal) {
      if (signal != this.signalStrength) {
         if (this.signalStrength == 0 && signal != 0) {
            this.field_11863
               .method_8396(
                  null,
                  this.field_11867,
                  AeroSoundEvents.STEAM_VENT_OPEN.event(),
                  class_3419.field_15245,
                  0.25F,
                  1.1F - this.field_11863.field_9229.method_43057() * 0.2F
               );
         } else if (signal == 0) {
            this.field_11863
               .method_8396(
                  null,
                  this.field_11867,
                  AeroSoundEvents.STEAM_VENT_CLOSE.event(),
                  class_3419.field_15245,
                  0.5F,
                  0.7F - this.field_11863.field_9229.method_43057() * 0.2F
               );
         }

         this.signalStrength = signal;
         this.sendData();
      }
   }

   public static boolean inTankBounds(class_2338 pos, FluidTankBlockEntity controller) {
      int minX = controller.method_11016().method_10263();
      int minZ = controller.method_11016().method_10260();
      int maxX = minX + controller.getWidth();
      int maxZ = minZ + controller.getWidth();
      return pos.method_10263() >= minX && pos.method_10263() < maxX && pos.method_10260() >= minZ && pos.method_10260() < maxZ;
   }

   public void signalSync() {
      FluidTankBlockEntity fluidTank = this.source.get();
      if (fluidTank != null) {
         FluidTankBlockEntity controller = fluidTank.getControllerBE();
         if (controller != null) {
            List<SteamVentBlockEntity> adjacent = new ArrayList<>();
            adjacent.add(this);
            int maxRaw = this.searchSignalSync(controller, new HashSet<>(), adjacent);

            for (SteamVentBlockEntity steamVentBlockEntity : adjacent) {
               steamVentBlockEntity.updateSignal(maxRaw);
            }
         }
      }
   }

   protected int searchSignalSync(FluidTankBlockEntity controller, Set<class_2338> visited, List<SteamVentBlockEntity> vents) {
      int maxRaw = this.rawSignalStrength;
      class_2339 mutablePos = new class_2339();

      for (class_2350 dir : Iterate.horizontalDirections) {
         mutablePos.method_25505(this.method_11016(), dir);
         if (inTankBounds(mutablePos, controller) && !visited.contains(mutablePos)) {
            visited.add(mutablePos.method_10062());
            if (this.field_11863.method_8321(mutablePos) instanceof SteamVentBlockEntity vent) {
               vents.add(vent);
               maxRaw = Math.max(maxRaw, vent.searchSignalSync(controller, visited, vents));
            }
         }
      }

      return maxRaw;
   }

   public void getAndCacheTank() {
      FluidTankBlockEntity ftbe = this.source.get();
      if (ftbe == null || ftbe.method_11015()) {
         class_2338 check = this.method_11016().method_10093(CHECKING_DIR);
         if (this.field_11863.method_8321(check) instanceof FluidTankBlockEntity fluidTank) {
            this.source = new WeakReference<>(fluidTank);
         }
      }
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.write(tag, registries, clientPacket);
      tag.method_10569("SignalStrength", this.signalStrength);
      tag.method_10569("RawSignalStrength", this.rawSignalStrength);
      if (clientPacket) {
         BlockEntityLiftingGasProvider.ClientBalloonInfo.writeToNBT(tag, (ServerBalloon)this.currentBalloon);
      }
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.read(tag, registries, clientPacket);
      this.signalStrength = tag.method_10550("SignalStrength");
      this.rawSignalStrength = tag.method_10550("RawSignalStrength");
      if (clientPacket) {
         this.ticksSinceSync = 0;
         this.clientBalloonInfo = BlockEntityLiftingGasProvider.ClientBalloonInfo.readFromNBT(tag);
      }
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

   @Nullable
   @Override
   public Balloon getBalloon() {
      return this.currentBalloon;
   }

   @Override
   public void setBalloon(Balloon balloon) {
      this.currentBalloon = balloon;
   }

   @Override
   public double getGasOutput() {
      return this.steamAmountBehaviour.getValue() * this.efficiency * (this.signalStrength / 15.0F);
   }

   @Override
   public LiftingGasType getLiftingGasType() {
      return (LiftingGasType)AeroLiftingGasTypes.STEAM.get();
   }

   @Override
   public boolean canOutputGas() {
      return this.efficiency > 0.0 && this.signalStrength > 0 && !this.method_11015();
   }

   @Override
   public double getClientPredictedVolume() {
      return this.clientBalloonInfo == null ? 0.0 : BlockEntityLiftingGasProvider.getPredictedVolume(this.clientBalloonInfo, this.ticksSinceSync);
   }

   public LerpedFloat getClientIntensity() {
      return this.intensity;
   }

   public GasEmitterRenderHandler getRenderHandler() {
      return this.renderHandler == null ? (this.renderHandler = new GasEmitterRenderHandler()) : this.renderHandler;
   }

   public static class SteamVentValueBehaviour extends HotAirBurnerValueBehaviour {
      public SteamVentValueBehaviour(class_2561 label, SmartBlockEntity be, SteamVentBlockEntity.SteamVentValueBoxTransform slot) {
         super(label, be, slot);
         slot.be = be;
      }
   }

   public static class SteamVentValueBoxTransform extends Sided {
      class_2586 be;

      public Sided fromSide(class_2350 direction) {
         this.direction = direction;
         class_1937 level = this.be.method_10997();
         if (level != null && level.field_9236 && direction == class_2350.field_11036) {
            class_310 mc = class_310.method_1551();
            class_239 target = mc.field_1765;
            if (target instanceof class_3965) {
               class_243 hit = target.method_17784();
               class_243 localHit = hit.method_1020(class_243.method_24953(this.be.method_11016()));
               if (localHit.field_1351 < 0.4) {
                  this.direction = class_2350.method_10142(localHit.field_1352, 0.0, localHit.field_1350);
               }
            }
         }

         return this;
      }

      protected class_243 getSouthLocation() {
         return VecHelper.voxelSpace(8.0, 8.0, 12.0);
      }

      public float getScale() {
         return 0.45F;
      }

      protected ValueBoxTransform getMovementModeSlot() {
         return new DirectionalExtenderScrollOptionSlot((state, d) -> {
            class_2351 axis = d.method_10166();
            class_2351 shaftAxis = ((IRotate)state.method_26204()).getRotationAxis(state);
            return shaftAxis != axis;
         });
      }

      public void rotate(class_1936 var1, class_2338 var2, class_2680 var3, class_4587 var4) {
         float var5 = AngleHelper.horizontalAngle(this.getSide()) + 180.0F;
         float var6 = this.getSide() == class_2350.field_11036 ? 90.0F : (this.getSide() == class_2350.field_11033 ? 270.0F : 0.0F);
         var6 += 22.5F;
         ((PoseTransformStack)TransformStack.of(var4).rotateYDegrees(var5)).rotateXDegrees(var6);
      }

      protected boolean isSideActive(class_2680 state, class_2350 direction) {
         class_1937 level = this.be.method_10997();
         if (level != null && level.field_9236 && direction == class_2350.field_11036) {
            class_310 mc = class_310.method_1551();
            class_239 target = mc.field_1765;
            if (target instanceof class_3965) {
               class_243 hit = target.method_17784();
               class_243 localHit = hit.method_1020(class_243.method_24953(this.be.method_11016()));
               return localHit.field_1351 < 0.4;
            }
         }

         return true;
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
