package dev.eriksonn.aeronautics.content.blocks.hot_air.sound;

import dev.eriksonn.aeronautics.content.blocks.hot_air.hot_air_burner.HotAirBurnerBlockEntity;
import dev.eriksonn.aeronautics.content.blocks.hot_air.steam_vent.SteamVentBlockEntity;
import dev.eriksonn.aeronautics.index.AeroSoundEvents;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.class_1101;
import net.minecraft.class_1113;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_2586;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class BalloonBurnerSoundInstance extends class_1101 {
   public static final BalloonBurnerSoundInstance GLOBAL_HOT_AIR_BURNER_SOUND = new BalloonBurnerSoundInstance(AeroSoundEvents.HOT_AIR_BURNER_HEAT.event());
   public static final BalloonBurnerSoundInstance GLOBAL_STEAM_VENT_AIR_BURNER_SOUND = new BalloonBurnerSoundInstance(AeroSoundEvents.STEAM_VENT_HEAT.event());
   private static final int MAX_DISTANCE = 10;
   private static final float VOLUME_SCALE = 0.325F;
   private final Set<class_2338> NEARBY_BLOCKS = new HashSet<>();
   private final Vector3d meanPos = new Vector3d();
   private float meanPitch = 0.0F;
   private float meanVolume = 0.0F;

   public BalloonBurnerSoundInstance(class_3414 sound) {
      super(sound, class_3419.field_15256, class_1113.method_43221());
      this.field_5446 = true;
      this.field_5451 = 0;
      this.field_5442 = 0.0F;
      this.field_5441 = 0.0F;
   }

   public void addPos(class_2338 pos) {
      class_310 mc = class_310.method_1551();
      if (mc != null && mc.field_1773 != null && mc.field_1687 != null) {
         class_4184 camera = mc.field_1773.method_19418();
         if (camera != null) {
            if (distSquared(camera, pos) < 100.0 && this.NEARBY_BLOCKS.add(pos.method_10062())) {
               this.updateMeanPos();
            }
         }
      }
   }

   public void removePos(class_2338 pos) {
      this.NEARBY_BLOCKS.remove(pos);
      this.updateMeanPos();
   }

   private void updateMeanPos() {
      this.meanPos.zero();
      Vector3d v = new Vector3d();
      if (!this.NEARBY_BLOCKS.isEmpty()) {
         for (class_2338 nearby : this.NEARBY_BLOCKS) {
            v.set(nearby.method_10263() + 0.5, nearby.method_10264() + 0.5, nearby.method_10260() + 0.5);
            ClientSubLevel subLevel = Sable.HELPER.getContainingClient(v);
            if (subLevel != null) {
               subLevel.logicalPose().transformPosition(v);
            }

            this.meanPos.add(v);
         }

         this.meanPos.div(this.NEARBY_BLOCKS.size());
      }
   }

   private void updateInformation() {
      if (!this.NEARBY_BLOCKS.isEmpty()) {
         class_310 mc = class_310.method_1551();
         if (mc == null || mc.field_1687 == null || mc.field_1773 == null) {
            this.NEARBY_BLOCKS.clear();
            return;
         }

         class_638 level = mc.field_1687;
         class_4184 camera = mc.field_1773.method_19418();
         if (camera == null) {
            return;
         }

         this.meanVolume = 0.001F;
         int volumeChangers = 0;
         Iterator<class_2338> iter = this.NEARBY_BLOCKS.iterator();

         while (iter.hasNext()) {
            class_2338 next = iter.next();
            if (next != null) {
               if (distSquared(camera, next) > 100.0) {
                  iter.remove();
                  this.updateMeanPos();
               } else {
                  class_2586 be = level.method_8321(next);
                  float intensityScaling;
                  if (be instanceof HotAirBurnerBlockEntity hbe) {
                     intensityScaling = class_3532.method_15363(hbe.getClientIntensity().getValue(), 0.0F, 1.0F);
                  } else {
                     if (!(be instanceof SteamVentBlockEntity sbe)) {
                        iter.remove();
                        this.updateMeanPos();
                        continue;
                     }

                     intensityScaling = class_3532.method_15363(sbe.getClientIntensity().getValue(), 0.0F, 1.0F);
                  }

                  this.meanVolume = this.meanVolume + Math.clamp(intensityScaling * 4.0F, 0.0F, 2.0F);
                  volumeChangers++;
               }
            }
         }

         if (!this.NEARBY_BLOCKS.isEmpty() && volumeChangers > 0) {
            this.meanPitch = 1.0F;
            this.meanVolume /= volumeChangers;
            this.meanVolume = this.meanVolume * (float)(1.0 - Math.sqrt(distSquared(camera, this.meanPos)) / 10.0);
         }
      }
   }

   private static double distSquared(class_4184 camera, Vector3dc pos) {
      if (camera != null && pos != null) {
         class_310 mc = class_310.method_1551();
         if (mc != null && mc.field_1687 != null) {
            class_638 level = mc.field_1687;
            return Sable.HELPER.distanceSquaredWithSubLevels(level, camera.method_19326(), pos.x(), pos.y(), pos.z());
         } else {
            return Double.MAX_VALUE;
         }
      } else {
         return Double.MAX_VALUE;
      }
   }

   private static double distSquared(class_4184 camera, class_2382 pos) {
      if (camera != null && pos != null) {
         class_310 mc = class_310.method_1551();
         if (mc != null && mc.field_1687 != null) {
            class_638 level = mc.field_1687;
            return Sable.HELPER
               .distanceSquaredWithSubLevels(level, camera.method_19326(), pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5);
         } else {
            return Double.MAX_VALUE;
         }
      } else {
         return Double.MAX_VALUE;
      }
   }

   public void method_16896() {
      class_638 level = class_310.method_1551().field_1687;
      if (level != null) {
         this.updateInformation();
         if (!this.NEARBY_BLOCKS.isEmpty()) {
            this.field_5439 = this.meanPos.x;
            this.field_5450 = this.meanPos.y;
            this.field_5449 = this.meanPos.z;
            this.field_5442 = this.meanVolume * 0.325F;
            this.field_5441 = this.meanPitch;
         }
      }
   }

   public boolean method_4785() {
      return true;
   }

   public boolean method_26273() {
      class_638 level = class_310.method_1551().field_1687;
      return level != null && !this.NEARBY_BLOCKS.isEmpty();
   }

   public boolean method_4793() {
      class_638 level = class_310.method_1551().field_1687;
      return level == null || this.NEARBY_BLOCKS.isEmpty();
   }
}
