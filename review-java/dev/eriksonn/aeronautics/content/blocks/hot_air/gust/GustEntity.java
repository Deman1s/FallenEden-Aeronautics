package dev.eriksonn.aeronautics.content.blocks.hot_air.gust;

import com.simibubi.create.foundation.entity.IEntityWithComplexSpawn;
import dev.eriksonn.aeronautics.content.particle.AirPoofParticleData;
import dev.eriksonn.aeronautics.content.particle.GustParticleData;
import dev.eriksonn.aeronautics.index.AeroEntityTypes;
import dev.eriksonn.aeronautics.index.AeroSoundEvents;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.util.SableBufferUtils;
import dev.ryanhcode.sable.util.SableNBTUtils;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_2596;
import net.minecraft.class_2602;
import net.minecraft.class_2604;
import net.minecraft.class_3231;
import net.minecraft.class_3419;
import net.minecraft.class_3619;
import net.minecraft.class_9129;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_2945.class_9222;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Quaternionf;
import org.joml.Vector3d;

public class GustEntity extends class_1297 implements IEntityWithComplexSpawn {
   private final Quaterniond orientation = new Quaterniond();
   private boolean spawnedInitialBurst = false;

   public static void addGust(class_1937 level, class_2338 pos, class_2350 direction) {
      Quaterniond orientation = new Quaterniond(direction.method_23224());
      GustEntity gust = new GustEntity((class_1299<?>)AeroEntityTypes.GUST.get(), level, orientation);
      gust.method_33574(pos.method_46558());
      level.method_8649(gust);
   }

   public GustEntity(class_1299<?> entityType, class_1937 level) {
      this(entityType, level, JOMLConversion.QUAT_IDENTITY);
   }

   public GustEntity(class_1299<?> entityType, class_1937 level, Quaterniondc orientation) {
      super(entityType, level);
      this.orientation.set(orientation);
   }

   public void method_5773() {
      super.method_5773();
      if (this.method_37908().field_9236) {
         this.spawnClientEffects();
      } else {
         if (Sable.HELPER.getContaining(this) instanceof ServerSubLevel serverSubLevel) {
            Vector3d forceDir = this.orientation.transform(new Vector3d(0.0, 1.0, 0.0)).mul(-3.0);
            RigidBodyHandle.of(serverSubLevel).applyImpulseAtPoint(this.method_19538(), JOMLConversion.toMojang(forceDir));
         }

         if (this.field_6012 > 5) {
            this.method_5650(class_5529.field_26999);
         }
      }
   }

   private void spawnClientEffects() {
      class_1937 level = this.method_37908();
      if (!this.spawnedInitialBurst) {
         class_243 soundPos = this.method_19538();
         level.method_8486(
            soundPos.field_1352, soundPos.field_1351, soundPos.field_1350, AeroSoundEvents.GUST.event(), class_3419.field_15245, 0.65F, 0.35F, false
         );
         int poofParticleCount = 30;

         for (int i = 0; i < 3; i++) {
            if (!(level.field_9229.method_43057() < 0.1)) {
               Quaternionf particleOrientation = new Quaternionf(this.orientation);
               particleOrientation.rotateY((float)((Math.PI * 2.0 / 3.0) * i));
               particleOrientation.rotateZ((float)Math.toRadians(-10.0));
               float randomRot = (float)Math.toRadians(12.0);
               particleOrientation.rotateX(this.field_5974.method_43057() * randomRot - randomRot / 2.0F);
               particleOrientation.rotateZ(this.field_5974.method_43057() * randomRot - randomRot / 2.0F);
               particleOrientation.rotateY(this.field_5974.method_43057() * randomRot - randomRot / 2.0F);
               Vector3d particlePos = JOMLConversion.toJOML(this.method_19538());
               particlePos.add(particleOrientation.transform(new Vector3d(0.5, 0.5, 0.0)));
               level.method_8406(new GustParticleData(particleOrientation), particlePos.x, particlePos.y, particlePos.z, 0.0, 0.0, 0.0);
            }
         }

         for (int ix = 0; ix < 30; ix++) {
            Vector3d outDir = this.orientation.transform(new Vector3d(0.0, 1.0, 0.0));
            float velocity = 0.07F + this.field_5974.method_43057() * 0.1F;
            double vx = outDir.x * velocity + this.field_5974.method_43059() * 0.01;
            double vy = outDir.y * velocity + this.field_5974.method_43059() * 0.01;
            double vz = outDir.z * velocity + this.field_5974.method_43059() * 0.01;
            float positionalRandomness = 0.7F;
            class_243 particlePos = this.method_19538()
               .method_1023(outDir.x, outDir.y, outDir.z)
               .method_1031(
                  0.7F * (this.field_5974.method_43057() - 0.5), 0.7F * (this.field_5974.method_43057() - 0.5), 0.7F * (this.field_5974.method_43057() - 0.5)
               );
            level.method_8406(AirPoofParticleData.INSTANCE, particlePos.field_1352, particlePos.field_1351, particlePos.field_1350, vx, vy, vz);
         }

         this.spawnedInitialBurst = true;
      }
   }

   @NotNull
   public class_3619 method_5657() {
      return class_3619.field_15975;
   }

   @NotNull
   protected class_238 method_33332() {
      class_238 boundingBox = this.method_18377(this.method_18376()).method_30757(this.method_19538());
      return boundingBox.method_989(0.0, -boundingBox.method_17940() / 2.0, 0.0);
   }

   protected void method_5693(@NotNull class_9222 builder) {
   }

   protected void method_5749(class_2487 compoundTag) {
      class_2487 orientationTag = compoundTag.method_10562("GustOrientation");
      if (!orientationTag.method_33133()) {
         this.orientation.set(SableNBTUtils.readQuaternion(orientationTag));
      }
   }

   protected void method_5652(@NotNull class_2487 compoundTag) {
      compoundTag.method_10566("GustOrientation", SableNBTUtils.writeQuaternion(this.orientation));
   }

   public class_2596<class_2602> method_18002(class_3231 serverEntity) {
      return new class_2604(this, serverEntity);
   }

   public void writeSpawnData(@NotNull class_2540 buffer) {
      SableBufferUtils.write(buffer, this.orientation);
   }

   public void readSpawnData(@NotNull class_2540 buffer) {
      SableBufferUtils.read(buffer, this.orientation);
   }

   public void writeSpawnData(class_9129 var1) {
      this.writeSpawnData((class_2540)var1);
   }

   public void readSpawnData(class_9129 var1) {
      this.readSpawnData((class_2540)var1);
   }
}
