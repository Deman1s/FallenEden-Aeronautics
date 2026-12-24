package dev.eriksonn.aeronautics.content.blocks.hot_air.balloon;

import dev.eriksonn.aeronautics.content.blocks.hot_air.BlockEntityLiftingGasProvider;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.graph.BalloonLayerData;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.graph.BalloonLayerGraph;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.map.SavedBalloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.lifting_gas.LiftingGasData;
import dev.eriksonn.aeronautics.content.blocks.hot_air.lifting_gas.LiftingGasHolder;
import dev.eriksonn.aeronautics.content.blocks.hot_air.lifting_gas.LiftingGasType;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.SubLevelAssemblyHelper.AssemblyTransform;
import dev.ryanhcode.sable.api.physics.force.ForceGroup;
import dev.ryanhcode.sable.api.physics.force.ForceGroups;
import dev.ryanhcode.sable.api.physics.force.QueuedForceGroup;
import dev.ryanhcode.sable.companion.math.BoundingBox3i;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysicsData;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.util.LevelAccelerator;
import dev.ryanhcode.sable.util.SableMathUtils;
import falleneden.aero.FlightMath;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import org.jetbrains.annotations.ApiStatus.Internal;
import org.joml.Matrix3d;
import org.joml.Vector3d;

public class ServerBalloon extends Balloon {
   private final Map<LiftingGasType, LiftingGasData> gasAmounts = new Object2ObjectOpenHashMap();
   private final Matrix3d outerProduct = new Matrix3d();
   private final Matrix3d translatedOuterProduct = new Matrix3d();
   private final Vector3d averagePosition = new Vector3d();
   private final Vector3d translatedAveragePosition = new Vector3d();
   private final Vector3d physicsOrigin;
   private double totalLift;
   private double totalFilledVolume;
   private double totalTargetVolume;
   private double totalVolumeChange;
   private boolean leaking = false;
   static final Vector3d force = new Vector3d();
   static final Vector3d torque = new Vector3d();
   static final Vector3d localAveragePosition = new Vector3d();
   static final Vector3d worldCenter = new Vector3d();
   static final Vector3d gradient = new Vector3d();
   static final Vector3d gravity = new Vector3d();
   static final Vector3d POSITION_TEMP = new Vector3d();
   private int[] fe$bounds;
   private class_2338 fe$controller;
   private Object[] fe$types;
   private double[] fe$values;

   @Internal
   public ServerBalloon(
      class_1937 level, LevelAccelerator accelerator, class_2338 controllerPos, BalloonLayerGraph graph, ObjectArrayList<BlockEntityLiftingGasProvider> heaters
   ) {
      super(level, accelerator, controllerPos, graph, heaters);
      this.physicsOrigin = new Vector3d(controllerPos.method_10263(), controllerPos.method_10264(), controllerPos.method_10260());
      this.onRebuilt();
   }

   public void translateMatrices() {
      this.translatedOuterProduct.set(this.outerProduct);
      SableMathUtils.fmaOuterProduct(this.averagePosition, this.averagePosition, -this.getCapacity(), this.translatedOuterProduct);
   }

   @Override
   protected void checkHeaters() {
      super.checkHeaters();

      for (LiftingGasData data : this.gasAmounts.values()) {
         data.target = 0.0;
      }

      if (!this.leaking) {
         for (BlockEntityLiftingGasProvider heater : this.heaters) {
            this.gasAmounts.compute(heater.getLiftingGasType(), (k, v) -> {
               if (v == null) {
                  v = new LiftingGasData();
               }

               v.target = v.target + heater.getGasOutput();
               return (LiftingGasData)v;
            });
         }
      }
   }

   public void applyForces(double timeStep) {
      int capacity = this.getCapacity();
      if (capacity > 0) {
         ServerSubLevel subLevel = (ServerSubLevel)Sable.HELPER.getContaining(this.level, this.controllerPos);
         if (subLevel != null && this.totalFilledVolume != 0.0) {
            this.translateMatrices();
            class_1937 level = subLevel.getLevel();
            Pose3d pose = subLevel.logicalPose();
            this.translatedAveragePosition.set(this.averagePosition).add(this.physicsOrigin);
            localAveragePosition.set(this.translatedAveragePosition).sub(pose.rotationPoint());
            worldCenter.set(localAveragePosition);
            pose.orientation().transform(worldCenter).add(pose.position());
            DimensionPhysicsData.getGravity(level, worldCenter, gravity);
            pose.orientation().transformInverse(gravity);
            double pressure = DimensionPhysicsData.getAirPressure(level, worldCenter);
            if (!(pressure < 1.0E-5) && gravity.lengthSquared() != 0.0) {
               double diff = 0.1;
               double pressureX = DimensionPhysicsData.getAirPressure(level, gradient.set(0.1, 0.0, 0.0).add(worldCenter)) - pressure;
               double pressureY = DimensionPhysicsData.getAirPressure(level, gradient.set(0.0, 0.1, 0.0).add(worldCenter)) - pressure;
               double pressureZ = DimensionPhysicsData.getAirPressure(level, gradient.set(0.0, 0.0, 0.1).add(worldCenter)) - pressure;
               gradient.set(pressureX, pressureY, pressureZ).div(0.1);
               pose.orientation().transformInverse(gradient);
               force.set(gravity).mul(-this.totalLift);
               torque.set(localAveragePosition).mul(pressure);
               torque.fma(1.0 / capacity, this.translatedOuterProduct.transform(gradient));
               torque.cross(force);
               force.mul(pressure);
               force.mul(timeStep);
               torque.mul(timeStep);
               QueuedForceGroup forceGroup = subLevel.getOrCreateQueuedForceGroup((ForceGroup)ForceGroups.BALLOON_LIFT.get());
               forceGroup.getForceTotal().applyLinearAndAngularImpulse(force, torque);
               if (subLevel.isTrackingIndividualQueuedForces()) {
                  forceGroup.recordPointForce(new Vector3d(this.translatedAveragePosition).fma(1.0 / (pressure * capacity), gradient), new Vector3d(force));
               }
            }
         }
      }
   }

   @Override
   protected void onRebuilt() {
      this.outerProduct.zero();
      this.averagePosition.zero();
      List<BalloonLayerData>[] var1 = this.graph.getAllLayers();
      int var2 = var1.length;

      for (int var3 = 0; var3 < var2; var3++) {
         for (BalloonLayerData layer : var1[var3]) {
            Iterator<class_2338> iter = layer.nonSolidBlockIterator();

            while (iter.hasNext()) {
               class_2338 pos = iter.next();
               POSITION_TEMP.set(pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5).sub(this.physicsOrigin);
               this.averagePosition.add(POSITION_TEMP);
            }
         }
      }

      FlightMath.center(this.averagePosition, this.getCapacity());
      var1 = this.graph.getAllLayers();
      var2 = var1.length;

      for (int var14 = 0; var14 < var2; var14++) {
         for (BalloonLayerData layer : var1[var14]) {
            Iterator<class_2338> iter = layer.nonSolidBlockIterator();

            while (iter.hasNext()) {
               class_2338 pos = iter.next();
               int x = pos.method_10263();
               int y = pos.method_10264();
               int z = pos.method_10260();
               POSITION_TEMP.set(x + 0.5, y + 0.5, z + 0.5).sub(this.physicsOrigin);
               SableMathUtils.fmaOuterProduct(POSITION_TEMP, POSITION_TEMP, 1.0, this.outerProduct);
            }
         }
      }

      this.leaking = false;
   }

   @Override
   protected void onHotAirAdded(class_2338 pos) {
      POSITION_TEMP.set(pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5).sub(this.physicsOrigin);
      FlightMath.center(this.averagePosition.mul(this.getCapacity() - 1).add(POSITION_TEMP), this.getCapacity());
      SableMathUtils.fmaOuterProduct(POSITION_TEMP, POSITION_TEMP, 1.0, this.outerProduct);
   }

   @Override
   protected void onHotAirRemoved(class_2338 pos) {
      POSITION_TEMP.set(pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5).sub(this.physicsOrigin);
      FlightMath.center(this.averagePosition.mul(this.getCapacity() + 1).sub(POSITION_TEMP), this.getCapacity());
      SableMathUtils.fmaOuterProduct(POSITION_TEMP, POSITION_TEMP, -1.0, this.outerProduct);
   }

   @Override
   protected void onHotAirRemoved(Iterable<class_2338> iterable) {
      super.onHotAirRemoved(iterable);

      for (class_2338 blockPos : iterable) {
         int y = blockPos.method_10264();
         int x = blockPos.method_10263();
         int z = blockPos.method_10260();
         POSITION_TEMP.set(x + 0.5, y + 0.5, z + 0.5).sub(this.physicsOrigin);
         FlightMath.center(this.averagePosition.mul(this.capacity).sub(POSITION_TEMP), this.capacity - 1);
         SableMathUtils.fmaOuterProduct(POSITION_TEMP, POSITION_TEMP, -1.0, this.outerProduct);
         this.capacity--;
      }
   }

   @Override
   public boolean isValid() {
      return this.totalTargetVolume > 0.05 || this.totalFilledVolume > 0.05;
   }

   @Override
   public void tick() {
      super.tick();
      this.updateGasAmounts();
   }

   public void updateGasAmounts() {
      int capacity = this.getCapacity();
      this.totalTargetVolume = 0.0;

      for (LiftingGasData data : this.gasAmounts.values()) {
         this.totalTargetVolume = this.totalTargetVolume + data.target;
      }

      double scale = Math.min(FlightMath.ratio(capacity, this.totalTargetVolume), 1.0);
      double totalDesiredVolume = 0.0;

      for (Entry<LiftingGasType, LiftingGasData> entry : this.gasAmounts.entrySet()) {
         LiftingGasData data = entry.getValue();
         LiftingGasType type = entry.getKey();
         double diff = data.target * scale - data.amount;
         data.nudge = diff > 0.0 ? diff / type.getFillingTime() : (diff < 0.0 ? diff / type.getEmptyingTime() : 0.0);
         if (type.getResponsivenessAdjustmentFactor() > 0.0 && type.getResponsivenessAdjustmentRange() > 0.0) {
            double x = FlightMath.ratio(diff, capacity * type.getResponsivenessAdjustmentRange());
            data.nudge = data.nudge * (1.0 + type.getResponsivenessAdjustmentFactor() / (1.0 + 3.0 * x * x));
         }

         totalDesiredVolume += data.amount + data.nudge;
      }

      this.totalLift = 0.0;
      this.totalFilledVolume = 0.0;
      this.totalVolumeChange = 0.0;

      for (Entry<LiftingGasType, LiftingGasData> entry : this.gasAmounts.entrySet()) {
         LiftingGasData data = entry.getValue();
         data.amount = data.amount + data.nudge;
         this.totalLift = this.totalLift + data.amount * entry.getKey().getLiftStrength();
         this.totalFilledVolume = this.totalFilledVolume + data.amount;
         this.totalVolumeChange = this.totalVolumeChange + data.nudge;
      }

      this.totalTargetVolume = Math.min(this.totalTargetVolume, (double)capacity);
   }

   @Override
   public void merge(Balloon other) {
      super.merge(other);
      if (other instanceof ServerBalloon otherServerBalloon) {
         for (Entry<LiftingGasType, LiftingGasData> entry : otherServerBalloon.gasAmounts.entrySet()) {
            LiftingGasType type = entry.getKey();
            LiftingGasData data = entry.getValue();
            LiftingGasData var10000 = this.gasAmounts.computeIfAbsent(type, x -> new LiftingGasData());
            var10000.amount = var10000.amount + data.amount;
         }
      }
   }

   @Override
   public void setLeaking() {
      this.leaking = true;
   }

   public class_243 getCenter() {
      return JOMLConversion.toMojang(this.averagePosition).method_1031(this.physicsOrigin.x(), this.physicsOrigin.y(), this.physicsOrigin.z());
   }

   public double getTotalLift() {
      return this.totalLift;
   }

   public double getTotalFilledVolume() {
      return this.totalFilledVolume;
   }

   public double getTotalTargetVolume() {
      return this.totalTargetVolume;
   }

   public double getTotalVolumeChange() {
      return this.totalVolumeChange;
   }

   @Override
   public boolean shouldSpawnGust(class_2338 pos) {
      float percentHeight = (pos.method_10264() + 0.5F - this.bounds.minY) / this.getHeight();
      return percentHeight > 1.0 - Math.clamp(FlightMath.ratio(this.totalFilledVolume, this.getCapacity()), 0.0, 1.0);
   }

   @Override
   public void spawnGust(class_1937 level, class_2338 pos, class_2350 dir) {
      int contributingGases = 0;

      for (LiftingGasHolder liftingGasHolder : this.getLiftingGasHolders()) {
         if (liftingGasHolder.data().amount > 0.0) {
            contributingGases++;
         }
      }

      if (contributingGases != 0) {
         boolean canSpawnGust = true;
         double nudge = 1.0 / contributingGases;

         for (LiftingGasHolder liftingGasHolderx : this.getLiftingGasHolders()) {
            if (liftingGasHolderx.data().amount < nudge) {
               canSpawnGust = false;
               liftingGasHolderx.data().amount = 0.0;
            } else {
               liftingGasHolderx.data().amount -= nudge;
            }
         }

         if (canSpawnGust) {
            super.spawnGust(level, pos, dir);
         }
      }
   }

   @Override
   public void setAssembling(AssemblyTransform transform) {
      super.setAssembling(transform);
      this.physicsOrigin.set(this.controllerPos.method_10263(), this.controllerPos.method_10264(), this.controllerPos.method_10260());
   }

   public void loadFrom(SavedBalloon unloaded) {
      for (LiftingGasHolder entry : unloaded.gasData()) {
         LiftingGasType type = entry.type();
         LiftingGasData data = entry.data();
         this.gasAmounts.put(type, data);
      }
   }

   public List<LiftingGasHolder> getLiftingGasHolders() {
      List<LiftingGasHolder> holders = new ObjectArrayList();

      for (Entry<LiftingGasType, LiftingGasData> entry : this.gasAmounts.entrySet()) {
         holders.add(new LiftingGasHolder(entry.getKey(), entry.getValue()));
      }

      return holders;
   }

   public boolean fe$changed() {
      BoundingBox3i var1 = this.fe$box();
      int[] var2 = this.fe$bounds;
      boolean var3 = var2 == null
         || !Objects.equals(this.fe$controller, this.getControllerPos())
         || var2[0] != var1.minX
         || var2[1] != var1.maxX
         || var2[2] != var1.minY
         || var2[3] != var1.maxY
         || var2[4] != var1.minZ
         || var2[5] != var1.maxZ;
      if (var3) {
         this.fe$controller = this.getControllerPos();
         this.fe$bounds = new int[]{var1.minX, var1.maxX, var1.minY, var1.maxY, var1.minZ, var1.maxZ};
      }

      if (this.fe$types == null || this.fe$types.length != this.gasAmounts.size()) {
         this.fe$types = new Object[this.gasAmounts.size()];
         this.fe$values = new double[3 * this.fe$types.length];
         var3 = true;
      }

      int var4 = 0;

      for (Entry var6 : this.gasAmounts.entrySet()) {
         LiftingGasData var7 = (LiftingGasData)var6.getValue();
         int var8 = var4 * 3;
         if (this.fe$types[var4] != var6.getKey()
            || this.fe$values[var8] != var7.amount
            || this.fe$values[var8 + 1] != var7.target
            || this.fe$values[var8 + 2] != var7.nudge) {
            this.fe$types[var4] = var6.getKey();
            this.fe$values[var8] = var7.amount;
            this.fe$values[var8 + 1] = var7.target;
            this.fe$values[var8 + 2] = var7.nudge;
            var3 = true;
         }

         var4++;
      }

      return var3;
   }
}
