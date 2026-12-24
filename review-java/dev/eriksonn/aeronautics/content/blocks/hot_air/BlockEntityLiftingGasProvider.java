package dev.eriksonn.aeronautics.content.blocks.hot_air;

import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.Balloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.ServerBalloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.graph.BalloonBuilder;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.graph.BalloonLayerGraph;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.map.BalloonMap;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.map.SavedBalloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.lifting_gas.LiftingGasType;
import dev.eriksonn.aeronautics.data.AeroLang;
import dev.eriksonn.aeronautics.index.AeroAdvancements;
import dev.eriksonn.aeronautics.index.AeroTags;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysicsData;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import joptsimple.internal.Strings;
import net.createmod.ponder.api.level.PonderLevel;
import net.minecraft.class_124;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5250;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Vector3dc;

public interface BlockEntityLiftingGasProvider {
   static double getPredictedVolume(BlockEntityLiftingGasProvider.ClientBalloonInfo info, int ticksSinceSync) {
      double volumeInterp = info.clientBalloonFilled + info.clientBalloonChange * ticksSinceSync;
      if (Math.abs(info.clientBalloonFilled - info.clientBalloonTarget - info.clientBalloonChange) > 0.01) {
         double r = (info.clientBalloonFilled - info.clientBalloonTarget) / (info.clientBalloonFilled - info.clientBalloonTarget - info.clientBalloonChange);
         volumeInterp = Math.pow(r, ticksSinceSync) * (info.clientBalloonFilled - info.clientBalloonTarget) + info.clientBalloonTarget;
      }

      return volumeInterp;
   }

   static class_5250 barComponent(int amount, int target, int total) {
      int lower = Math.min(amount, target - 1);
      int upper = Math.max(amount - target, 0);
      return class_2561.method_43473()
         .method_10852(bars(Math.max(0, lower), class_124.field_1062))
         .method_10852(bars(Math.max(0, target - lower - 1), class_124.field_1063))
         .method_10852(bars(target == 0 ? 0 : 1, class_124.field_1065))
         .method_10852(bars(upper, class_124.field_1062))
         .method_10852(bars(Math.max(0, total - target - upper), class_124.field_1063));
   }

   private static class_5250 bars(int count, class_124 format) {
      return class_2561.method_43470(Strings.repeat('|', count)).method_27692(format);
   }

   default class_2338 getRaycastedPosition(class_1937 level, class_243 rayStart, class_243 rayEnd) {
      class_3965 clip = level.method_17742(new class_3959(rayStart, rayEnd, class_3960.field_17558, class_242.field_1348, class_3726.method_16194()));
      class_2338 hitBlockPos = clip.method_17777();
      return clip.method_17783() != class_240.field_1333 && level.method_8320(hitBlockPos).method_26164(AeroTags.BlockTags.AIRTIGHT)
         ? hitBlockPos.method_10093(clip.method_17780())
         : null;
   }

   Balloon getBalloon();

   void setBalloon(Balloon var1);

   default void tryJoinBalloon() {
      if (this.getBalloon() == null) {
         class_2338 castPos = this.getCastPosition();
         if (castPos != null) {
            Balloon existingBalloon = ((BalloonMap)BalloonMap.MAP.get(this.getLevel())).getBalloon(castPos);
            if (existingBalloon != null) {
               existingBalloon.addHeater(this);
               this.setBalloon(existingBalloon);
            }
         }
      }
   }

   default void tryCreateBalloon() {
      if (this.getBalloon() == null) {
         class_1937 level = this.getLevel();
         class_2338 castPos = this.getCastPosition();
         BalloonMap balloonMap = (BalloonMap)BalloonMap.MAP.get(level);
         if (castPos != null) {
            Balloon newBalloon = BalloonBuilder.attemptBuildBalloon(this, castPos);
            if (newBalloon != null) {
               if (newBalloon instanceof ServerBalloon serverBalloon) {
                  Iterable<SavedBalloon> unloadedBalloons = balloonMap.getUnloadedBalloons();
                  Iterator<SavedBalloon> iter = unloadedBalloons.iterator();

                  while (iter.hasNext()) {
                     SavedBalloon unloaded = iter.next();
                     BalloonLayerGraph graph = newBalloon.getGraph();
                     if (graph.hasBlockAt(unloaded.controllerPos())) {
                        serverBalloon.loadFrom(unloaded);
                        balloonMap.markDirty();
                        iter.remove();
                        break;
                     }
                  }
               }

               this.setBalloon(newBalloon);
               balloonMap.addBalloon(newBalloon);
            }
         }
      }
   }

   default void removeFromBalloon() {
      Balloon balloon = this.getBalloon();
      if (balloon instanceof ServerBalloon serverBalloon) {
         balloon.removeHeater(this);
         if (this.isChunkUnloaded() && balloon.getHeaters().isEmpty()) {
            class_1937 level = this.getLevel();
            if (!<unrepresentable>.$assertionsDisabled && level == null) {
               throw new AssertionError();
            }

            ((BalloonMap)BalloonMap.MAP.get(level)).unloadBalloon(serverBalloon);
         }

         this.setBalloon(null);
      }
   }

   default void addBalloonGoggleInformation(
      List<class_2561> tooltip, BlockEntityLiftingGasProvider.ClientBalloonInfo info, int ticksSinceSync, double airPressure
   ) {
      if (info != null) {
         int totalVolume = info.clientBalloonVolume;
         if (totalVolume == 0) {
            AeroLang.translate("lifting_gas.no_suitable_balloon").style(class_124.field_1061).forGoggles(tooltip, 2);
            return;
         }

         class_5250 gasOutputComponent = AeroLang.translate("unit.meter_cubed", String.format("%.2f", this.getGasOutput()))
            .style(class_124.field_1075)
            .component();
         AeroLang.translate("lifting_gas.gas_output", this.getLiftingGasType().getName(), gasOutputComponent)
            .style(class_124.field_1080)
            .forGoggles(tooltip, 2);
         AeroLang.emptyLine(tooltip);
         AeroLang.translate("lifting_gas.balloon").forGoggles(tooltip, 1);
         int totalBar = 30;
         int targetBar = (int)Math.ceil(30.0 * info.clientBalloonTarget / totalVolume);
         double volumeInterp = getPredictedVolume(info, ticksSinceSync);
         int volumeBar = class_3532.method_15340((int)Math.ceil(30.0 * volumeInterp / totalVolume), 0, 30);
         class_5250 base = barComponent(volumeBar, targetBar, 30);
         AeroLang.translate("lifting_gas.fill", base).style(class_124.field_1080).forGoggles(tooltip, 2);
         double lift = info.clientBalloonLift * airPressure;
         if (info.clientBalloonFilled > 0.01) {
            lift *= volumeInterp / info.clientBalloonFilled;
         }

         class_5250 liftComponent = AeroLang.kilopixelGram(lift).style(class_124.field_1075).component();
         AeroLang.translate("lifting_gas.total_lift", liftComponent).style(class_124.field_1080).forGoggles(tooltip, 2);
         class_5250 balloonVolumeComponent = AeroLang.translate("unit.meter_cubed", totalVolume).style(class_124.field_1075).component();
         AeroLang.translate("lifting_gas.balloon_volume", balloonVolumeComponent).style(class_124.field_1080).forGoggles(tooltip, 2);
      }
   }

   default double getAirPressure(BlockEntityLiftingGasProvider.ClientBalloonInfo balloonInfo, class_1937 level) {
      Vector3dc globalPosition = Sable.HELPER.projectOutOfSubLevel(level, JOMLConversion.toJOML(balloonInfo.gasCenter()));
      return DimensionPhysicsData.getAirPressure(level, globalPosition);
   }

   @Nullable
   class_2338 getCastPosition();

   @Nullable
   void doRaycast();

   double getGasOutput();

   LiftingGasType getLiftingGasType();

   boolean canOutputGas();

   double getClientPredictedVolume();

   default class_2338 getBlockPos() {
      return this instanceof class_2586 be ? be.method_11016() : class_2338.field_10980;
   }

   default class_1937 getLevel() {
      return this instanceof class_2586 be ? be.method_10997() : null;
   }

   boolean isChunkUnloaded();

   default void tickBalloonLogic() {
      if (!(this.getLevel() instanceof PonderLevel)) {
         this.doRaycast();
         if (this.getBalloon() == null) {
            this.tryJoinBalloon();
         }

         if (this.getBalloon() == null) {
            this.tryCreateBalloon();
         }

         if (this.getBalloon() instanceof ServerBalloon balloon && balloon.getTotalFilledVolume() > 1.0) {
            AeroAdvancements.HEAD_IN_THE_CLOUDS.awardToNearby(this.getBlockPos(), this.getLevel());
         }
      }
   }

   static {
      if (<unrepresentable>.$assertionsDisabled) {
      }
   }

   public record ClientBalloonInfo(
      int clientBalloonVolume,
      double clientBalloonFilled,
      double clientBalloonTarget,
      double clientBalloonLift,
      double clientBalloonChange,
      class_243 gasCenter
   ) {
      public static void writeToNBT(class_2487 tag, ServerBalloon balloon) {
         if (balloon != null && balloon.getCenter() != null) {
            tag.method_10569("Volume", balloon.getCapacity());
            tag.method_10549("Filled", balloon.getTotalFilledVolume());
            tag.method_10549("Target", balloon.getTotalTargetVolume());
            tag.method_10549("Delta", balloon.getTotalVolumeChange());
            tag.method_10549("Lift", balloon.getTotalLift());
            tag.method_10549("CenterX", balloon.getCenter().field_1352);
            tag.method_10549("CenterY", balloon.getCenter().field_1351);
            tag.method_10549("CenterZ", balloon.getCenter().field_1350);
         }
      }

      public static BlockEntityLiftingGasProvider.ClientBalloonInfo readFromNBT(class_2487 tag) {
         return new BlockEntityLiftingGasProvider.ClientBalloonInfo(
            tag.method_10550("Volume"),
            tag.method_10574("Filled"),
            tag.method_10574("Target"),
            tag.method_10574("Lift"),
            tag.method_10574("Delta"),
            new class_243(tag.method_10574("CenterX"), tag.method_10574("CenterY"), tag.method_10574("CenterZ"))
         );
      }
   }
}
