package dev.eriksonn.aeronautics.content.blocks.propeller.behaviour;

import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.content.contraptions.AbstractContraptionEntity;
import com.simibubi.create.content.equipment.armor.DivingBootsItem;
import com.simibubi.create.content.kinetics.fan.AirCurrent;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BehaviourType;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.eriksonn.aeronautics.content.particle.PropellerAirParticleData;
import dev.eriksonn.aeronautics.data.AeroLang;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.block.propeller.BlockEntityPropeller;
import dev.ryanhcode.sable.companion.math.BoundingBox3d;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysicsData;
import dev.ryanhcode.sable.sublevel.SubLevel;
import falleneden.aero.FlightMath;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_2350;
import net.minecraft.class_2388;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3611;
import net.minecraft.class_3612;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5250;
import net.minecraft.class_5819;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class PropellerActorBehaviour extends BlockEntityBehaviour implements IHaveGoggleInformation {
   public static final BehaviourType<PropellerActorBehaviour> TYPE = new BehaviourType("prop_behaviour");
   private static final int MAX_ACCELERATION = 5;
   private static final Vector3d STORED_MUT_POS = new Vector3d();
   private static final Vector3d STORED_TRANSFORMED_THRUST = new Vector3d();
   private static final Vector3d TEMP_CLIP_START = new Vector3d();
   private static final Vector3d TEMP_CLIP_END = new Vector3d();
   private static final Vector3d globalThrust = new Vector3d();
   private static final Vector3d relativeDiff = new Vector3d();
   private static final Vector3d normal = new Vector3d();
   private static final Vector3d particleVelocity = new Vector3d();
   protected final BlockEntityPropeller propeller;
   public double updatedParticleAmount;
   public int maxParticleAmount = 20;
   public double particleSmoothing = 10.0;
   public double radius = 0.0;
   protected Supplier<Double> particleAmountUpdater;
   protected BiConsumer<Vector3d, class_5819> particlePositionUpdater;
   protected List<PropellerActorBehaviour.PropellerLayer> propellerLayers = new ObjectArrayList();
   private Vector3dc thrustDirection;

   public PropellerActorBehaviour(SmartBlockEntity be, BlockEntityPropeller propeller) {
      super(be);
      this.propeller = propeller;
   }

   public void addPropellerLayer(PropellerActorBehaviour.PropellerLayer layer) {
      this.radius = Math.max(this.radius, layer.outerRadius);
      this.propellerLayers.add(layer);
      this.propellerLayers.sort(Comparator.comparingDouble(propellerLayer -> propellerLayer.offset));
   }

   public void addSimpleLayer(double offset, double radius) {
      this.addPropellerLayer(new PropellerActorBehaviour.PropellerLayer(offset, 0.0, radius));
   }

   public List<PropellerActorBehaviour.PropellerLayer> getLayers() {
      return this.propellerLayers;
   }

   public void tick() {
      this.updatedParticleAmount = this.particleAmountUpdater.get();
      super.tick();
   }

   public void pushEntities() {
      if (!this.propellerLayers.isEmpty()) {
         double thrust = this.propeller.getThrust();
         if (!FlightMath.skip(thrust)) {
            class_2350 direction = this.propeller.getBlockDirection();
            double thrustFlowMult = Math.signum(thrust);
            Quaternionf quat = direction.method_23224();
            double dist = this.getParticleRange();
            double radius = 0.0;
            double offsetMax = Double.MIN_VALUE;
            double offsetMin = Double.MAX_VALUE;
            double d1 = Math.max(dist, 0.0);
            double d0 = Math.min(dist, 0.0);

            for (PropellerActorBehaviour.PropellerLayer layer : this.propellerLayers) {
               radius = Math.max(radius, layer.outerRadius);
               offsetMax = Math.max(offsetMax, layer.offset + d1);
               offsetMin = Math.min(offsetMin, layer.offset + d0);
            }

            Vector3d max = new Vector3d(radius, offsetMax, radius);
            Vector3d min = new Vector3d(-radius, offsetMin, -radius);
            quat.transform(max);
            quat.transform(min);
            min.add(JOMLConversion.toJOML(this.getPos().method_46558()));
            max.add(JOMLConversion.toJOML(this.getPos().method_46558()));
            BoundingBox3d aabb = new BoundingBox3d(min.x, min.y, min.z, max.x, max.y, max.z);
            STORED_TRANSFORMED_THRUST.set(this.thrustDirection);
            SubLevel subLevel = Sable.HELPER.getContaining(this.getWorld(), this.getPos());
            if (subLevel != null) {
               aabb.transform(subLevel.logicalPose(), aabb);
               subLevel.logicalPose().transformNormal(STORED_TRANSFORMED_THRUST);
            }

            List<class_1297> entities = this.getWorld().method_8335(null, aabb.toMojang());
            if (!entities.isEmpty()) {
               for (class_1297 entity : entities) {
                  if (!(entity instanceof AbstractContraptionEntity) && !AirCurrent.isPlayerCreativeFlying(entity) && !DivingBootsItem.isWornBy(entity)) {
                     class_243 qc = entity.method_5829().method_1005();
                     STORED_MUT_POS.set(qc.field_1352, qc.field_1351, qc.field_1350);
                     Vector3d temp = new Vector3d().set(JOMLConversion.toJOML(this.getPos().method_46558()));
                     if (subLevel != null) {
                        subLevel.logicalPose().transformPosition(temp);
                     }

                     STORED_MUT_POS.sub(temp);
                     double entityDistance = STORED_TRANSFORMED_THRUST.dot(STORED_MUT_POS);
                     STORED_MUT_POS.fma(-entityDistance, STORED_TRANSFORMED_THRUST);
                     double radialDistanceSq = STORED_MUT_POS.lengthSquared();
                     double layerForceScale = 0.0;
                     double minLayerDistance = 100.0;

                     for (PropellerActorBehaviour.PropellerLayer layer : this.propellerLayers) {
                        double layerDistance = entityDistance - layer.offset;
                        layerDistance *= thrustFlowMult;
                        if (layerDistance > 0.0 && radialDistanceSq < layer.outerRadiusSquared()) {
                           double distanceScale = layerDistance * 0.2;
                           double innerRadiusScale = 0.0;
                           if (layer.innerRadius > 0.0 && radialDistanceSq < layer.innerRadiusSquared()) {
                              innerRadiusScale = (layer.innerRadiusSquared() - radialDistanceSq) / (layer.innerRadius * layer.outerRadius);
                              innerRadiusScale *= innerRadiusScale * 12.0;
                           }

                           minLayerDistance = layerDistance;
                           layerForceScale = Math.max(layerForceScale, Math.exp(-distanceScale - innerRadiusScale));
                        }
                     }

                     if (layerForceScale > 0.0) {
                        TEMP_CLIP_START.set(qc.field_1352, qc.field_1351, qc.field_1350).fma(thrustFlowMult * -minLayerDistance, STORED_TRANSFORMED_THRUST);
                        TEMP_CLIP_END.set(qc.field_1352, qc.field_1351, qc.field_1350);
                        class_243 mojStart = JOMLConversion.toMojang(TEMP_CLIP_START);
                        class_243 mojEnd = JOMLConversion.toMojang(TEMP_CLIP_END);
                        class_3959 ctx = new class_3959(mojStart, mojEnd, class_3960.field_17558, class_242.field_1347, class_3726.method_16194());
                        if (this.getWorld().method_17742(ctx).method_17783() == class_240.field_1333) {
                           float modifier = entity.method_5715() ? 0.125F : 1.0F;
                           double forceScale = 2.2;
                           double acceleration = 2.2 * this.getAirflowTickSpeed() * modifier * layerForceScale * Math.min(this.getAirPressure(), 1.0);
                           class_243 previousMotion = entity.method_18798();
                           entity.method_18799(
                              previousMotion.method_1031(
                                 Math.min(Math.max(STORED_TRANSFORMED_THRUST.x() * acceleration - previousMotion.field_1352, -5.0), 5.0) * 0.125,
                                 Math.min(Math.max(STORED_TRANSFORMED_THRUST.y() * acceleration - previousMotion.field_1351, -5.0), 5.0) * 0.125,
                                 Math.min(Math.max(STORED_TRANSFORMED_THRUST.z() * acceleration - previousMotion.field_1350, -5.0), 5.0) * 0.125
                              )
                           );
                           entity.field_6017 = 0.0F;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public double getParticleRange() {
      float var1;
      return Math.signum(var1 = this.getAirflowTickSpeed()) * Math.log(Math.abs(var1) * 0.2 * 20.0 + 1.0) / 0.2;
   }

   public float getAirflowTickSpeed() {
      double airflow = this.propeller.getAirflow();
      return (float)(airflow / 20.0);
   }

   public float getParticleSpeed() {
      float speed = this.getAirflowTickSpeed();
      return Math.clamp(speed, -5.0F, 5.0F);
   }

   public void spawnParticles() {
      if (this.getWorld().field_9236 && !this.propellerLayers.isEmpty()) {
         double speed = this.getParticleSpeed();
         Vector3d mutSpeed = new Vector3d();
         class_5819 random = this.getWorld().method_8409();
         int particleCount = this.getParticleCount();
         SubLevel subLevel = Sable.HELPER.getContaining(this.getWorld(), this.getPos());
         Vector3d origin = new Vector3d(this.getPos().method_10263() + 0.5, this.getPos().method_10264() + 0.5, this.getPos().method_10260() + 0.5);

         for (int i = 0; i < particleCount; i++) {
            this.particlePositionUpdater.accept(STORED_MUT_POS, random);
            STORED_MUT_POS.add(origin);
            double positionNudge = speed * random.method_43057();
            STORED_MUT_POS.fma(positionNudge, this.thrustDirection);
            this.thrustDirection.mul(speed * Math.exp(-0.2 * positionNudge), mutSpeed);
            this.getWorld()
               .method_8406(new PropellerAirParticleData(true, false), STORED_MUT_POS.x, STORED_MUT_POS.y, STORED_MUT_POS.z, mutSpeed.x, mutSpeed.y, mutSpeed.z);
         }

         particleCount = particleCount / 4 + 1;
         Vector3d endVector = new Vector3d();

         for (int i = 0; i < particleCount; i++) {
            this.particlePositionUpdater.accept(STORED_MUT_POS, random);
            STORED_MUT_POS.add(origin);
            STORED_MUT_POS.fma(1.3 * this.getParticleRange() * Math.sqrt(random.method_43057()), this.thrustDirection, endVector);
            if (subLevel != null) {
               subLevel.logicalPose().transformPosition(STORED_MUT_POS);
               subLevel.logicalPose().transformPosition(endVector);
            }

            this.createHitParticle(subLevel, origin, STORED_MUT_POS, endVector);
         }
      }
   }

   private void createHitParticle(SubLevel subLevel, Vector3d origin, Vector3d start, Vector3d end) {
      class_3965 clip = this.getWorld()
         .method_17742(
            new class_3959(JOMLConversion.toMojang(start), JOMLConversion.toMojang(end), class_3960.field_17558, class_242.field_1347, (class_1297)null)
         );
      class_243 hitPos = clip.method_17784();
      if (clip.method_17783() != class_240.field_1333 && start.distanceSquared(hitPos.field_1352, hitPos.field_1351, hitPos.field_1350) > 1.0) {
         class_2680 hitState = this.getWorld().method_8320(clip.method_17777());
         class_3611 fluid = this.getWorld().method_8316(clip.method_17777()).method_15772();
         globalThrust.set(this.thrustDirection);
         relativeDiff.set(origin);
         if (subLevel != null) {
            subLevel.logicalPose().orientation().transform(globalThrust);
            subLevel.logicalPose().transformPosition(relativeDiff);
         }

         normal.set(clip.method_17780().method_10148(), clip.method_17780().method_10164(), clip.method_17780().method_10165());
         SubLevel other = Sable.HELPER.getContaining(this.getWorld(), clip.method_17777());
         if (other != null) {
            other.logicalPose().orientation().transform(normal);
         }

         start.sub(relativeDiff, relativeDiff).div(this.radius);
         this.projectVector(relativeDiff, globalThrust, 1.0);
         this.projectVector(globalThrust, normal, 1.2);
         this.projectVector(relativeDiff, normal, 1.0);
         relativeDiff.mul(Math.signum(-this.getAirflowTickSpeed()));
         globalThrust.sub(relativeDiff, particleVelocity).mul(this.getAirflowTickSpeed() * 0.8);
         if (other != null) {
            other.logicalPose().orientation().transformInverse(particleVelocity);
         }

         this.getWorld()
            .method_8406(
               class_2398.field_46763, hitPos.field_1352, hitPos.field_1351, hitPos.field_1350, particleVelocity.x, particleVelocity.y, particleVelocity.z
            );
         if (hitState.method_26164(class_3481.field_33716)) {
            this.getWorld()
               .method_8406(
                  new class_2388(class_2398.field_11217, hitState),
                  hitPos.field_1352,
                  hitPos.field_1351,
                  hitPos.field_1350,
                  particleVelocity.x,
                  particleVelocity.y,
                  particleVelocity.z
               );
         } else if (fluid.method_15780(class_3612.field_15910)) {
            this.getWorld().method_8406(class_2398.field_11202, hitPos.field_1352, hitPos.field_1351, hitPos.field_1350, 0.0, 0.0, 0.0);
            if (this.getWorld().method_8409().method_43058() < 0.2) {
               this.getWorld().method_8406(class_2398.field_11247, hitPos.field_1352, hitPos.field_1351, hitPos.field_1350, 0.0, 0.0, 0.0);
            }
         } else if (fluid.method_15780(class_3612.field_15908)) {
            this.getWorld().method_8406(class_2398.field_11251, hitPos.field_1352, hitPos.field_1351, hitPos.field_1350, 0.0, 0.0, 0.0);
            if (this.getWorld().method_8409().method_43058() < 0.2) {
               this.getWorld().method_8406(class_2398.field_11239, hitPos.field_1352, hitPos.field_1351, hitPos.field_1350, 0.0, 0.0, 0.0);
            }
         }
      }
   }

   private Vector3d projectVector(Vector3d x, Vector3d axis, double scale) {
      return x.fma(-scale * x.dot(axis), axis);
   }

   public int getParticleCount() {
      double count = this.updatedParticleAmount * this.getAirPressure();
      if (this.particleSmoothing > 0.0) {
         count = Math.log(count / this.particleSmoothing + 1.0) * this.particleSmoothing;
      }

      return Math.min((int)(count + this.getWorld().field_9229.method_43057()), this.maxParticleAmount);
   }

   public void setThrustDirection(Vector3dc thrustDirection) {
      this.thrustDirection = thrustDirection;
   }

   private double getAirPressure() {
      return DimensionPhysicsData.getAirPressure(this.getWorld(), Sable.HELPER.projectOutOfSubLevel(this.getWorld(), JOMLConversion.atCenterOf(this.getPos())));
   }

   public void setParticleAmountUpdater(Supplier<Double> supp) {
      this.particleAmountUpdater = supp;
   }

   public void setParticlePositionUpdater(BiConsumer<Vector3d, class_5819> cons) {
      this.particlePositionUpdater = cons;
   }

   public void setParticleCountProperties(int maxParticleAmount, double particleSmoothing) {
      this.maxParticleAmount = maxParticleAmount;
      this.particleSmoothing = particleSmoothing;
   }

   public boolean addToGoggleTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      if (this.propeller.isActive()) {
         AeroLang.emptyLine(tooltip);
         AeroLang.blockName(this.blockEntity.method_11010()).text(":").forGoggles(tooltip);
         class_5250 thrustComponent = AeroLang.pixelNewton(Math.abs(this.propeller.getScaledThrust())).style(class_124.field_1075).component();
         AeroLang.translate("propeller.thrust", thrustComponent).style(class_124.field_1080).forGoggles(tooltip, 1);
         class_5250 airflowComponent = AeroLang.translate("unit.meters_per_second", String.format("%.2f", Math.abs(this.propeller.getAirflow())))
            .style(class_124.field_1075)
            .component();
         AeroLang.translate("propeller.airflow", airflowComponent).style(class_124.field_1080).forGoggles(tooltip, 1);
         this.additionalTooltipInfo(tooltip, isPlayerSneaking);
         return true;
      } else {
         return false;
      }
   }

   public void additionalTooltipInfo(List<class_2561> tooltip, boolean isPlayerSneaking) {
   }

   public BehaviourType<?> getType() {
      return TYPE;
   }

   public record PropellerLayer(double offset, double innerRadius, double outerRadius) {
      public double innerRadiusSquared() {
         return this.innerRadius * this.innerRadius;
      }

      public double outerRadiusSquared() {
         return this.outerRadius * this.outerRadius;
      }
   }
}
