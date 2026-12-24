package dev.simulated_team.simulated.content.blocks.redstone_magnet;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.content.particle.MagnetFieldParticleData;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.util.SimMovementContext;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3218;
import net.minecraft.class_7225.class_7874;
import org.joml.Matrix3d;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class RedstoneMagnetBlockEntity extends SmartBlockEntity implements SimMagnet {
   public static MagnetMap<RedstoneMagnetBlockEntity> GLOBAL_REDSTONE_MAGNET_MAP = new MagnetMap();
   private final HashSet<RedstoneMagnetBlockEntity.MagnetParticleEmitter> particleEmitters = new HashSet<>();
   public SubLevel latestSubLevel;
   public MagnetBehaviour magnet;
   public HashMap<Vector3d, Vector3d> nearbyMagnetPositions = new HashMap<>();
   protected boolean powered;
   protected int signalStrength;

   public RedstoneMagnetBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   public void initialize() {
      super.initialize();
      this.updateSignal();
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      this.magnet = new MagnetBehaviour(this, GLOBAL_REDSTONE_MAGNET_MAP);
      behaviours.add(this.magnet);
   }

   public void updateSignal() {
      boolean shouldPower = this.field_11863.method_49803(this.field_11867);
      int newSignalStrength = this.field_11863.method_49804(this.field_11867);
      if (newSignalStrength != this.signalStrength) {
         this.signalStrength = newSignalStrength;
         this.powered = shouldPower;
         this.sendData();
      }
   }

   public void tick() {
      super.tick();
      this.latestSubLevel = Sable.HELPER.getContaining(this);
      if (this.latestSubLevel != null) {
         MagnetMap<RedstoneMagnetBlockEntity> map = GLOBAL_REDSTONE_MAGNET_MAP;
         SimMovementContext context = SimMovementContext.getMovementContext(this.method_10997(), this.method_11016().method_46558());

         for (SimMovementContext movementContext : map.findNearby(context)) {
            if (movementContext.subLevel() != this.latestSubLevel) {
               map.tryAddPair(this.method_10997(), this.method_11016(), movementContext.localBlockPos(), MagnetPair::new);
            }
         }
      }

      if (!this.field_11863.method_8608()) {
         this.spawnParticles();

         for (RedstoneMagnetBlockEntity.MagnetParticleEmitter emitter : this.particleEmitters) {
            emitter.update();
         }

         this.particleEmitters.removeIf(x -> x.time < 0);
      }
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   public void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      compound.method_10556("IsPowered", this.powered);
      compound.method_10569("SignalStrength", this.signalStrength);
      super.write(compound, registries, clientPacket);
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      this.powered = compound.method_10577("IsPowered");
      this.signalStrength = compound.method_10550("SignalStrength");
      super.read(compound, registries, clientPacket);
   }

   private void spawnParticles() {
      float probability = 0.1F * (this.signalStrength / 15.0F);
      if (probability > 0.0F && this.field_11863.field_9229.method_43057() < probability) {
         boolean negative = this.field_11863.field_9229.method_43056();
         class_2382 dir = ((class_2350)this.method_11010().method_11654(RedstoneMagnetBlock.field_10927)).method_10163();
         if (negative) {
            dir = dir.method_35862(-1);
         }

         class_2338 blockpos = this.method_11016().method_10081(dir);
         if (this.field_11863.method_8320(blockpos).method_26216(this.field_11863, blockpos)) {
            return;
         }

         Vector3d offset = JOMLConversion.toJOML(VecHelper.offsetRandomly(new class_243(0.0, 0.0, 0.0), this.field_11863.field_9229, 0.35F));
         Vector3d pos = JOMLConversion.toJOML(class_243.method_24954(dir));
         offset.fma(-pos.dot(offset), pos);
         pos.mul(0.55);
         pos.add(offset);
         SimMovementContext context = SimMovementContext.getMovementContext(this.field_11863, class_243.method_24953(this.method_11016()));
         context.orientation().transform(pos);
         pos.add(JOMLConversion.toJOML(context.globalPosition()));
         this.nearbyMagnetPositions.clear();
         List<SimMovementContext> contexts = GLOBAL_REDSTONE_MAGNET_MAP.findNearby(context);
         contexts.add(context);
         class_1937 level = context.level();

         for (SimMovementContext movementContext : contexts) {
            RedstoneMagnetBlockEntity otherMagnet = (RedstoneMagnetBlockEntity)level.method_8321(movementContext.localBlockPos());
            if (otherMagnet != null) {
               Vector3d otherMagneticMoment = otherMagnet.setMagneticMoment(new Vector3d());
               movementContext.orientation().transform(otherMagneticMoment);
               this.nearbyMagnetPositions.put(JOMLConversion.toJOML(movementContext.globalPosition()), otherMagneticMoment);
            }
         }

         int steps = 4 + (int)(20.0F * (this.signalStrength / 15.0F) * this.field_11863.field_9229.method_43057());
         this.particleEmitters.add(new RedstoneMagnetBlockEntity.MagnetParticleEmitter(pos, this.nearbyMagnetPositions, steps, this.field_11863, negative));
      }
   }

   public Quaternionf getOrientation() {
      return ((class_2350)this.method_11010().method_11654(class_2741.field_12525)).method_23224();
   }

   @Override
   public SubLevel getLatestSubLevel() {
      if (this.latestSubLevel != null && this.latestSubLevel.isRemoved()) {
         this.latestSubLevel = null;
      }

      return this.latestSubLevel;
   }

   @Override
   public Vector3d setMagneticMoment(Vector3d v) {
      v.set(JOMLConversion.toJOML(class_243.method_24954(((class_2350)this.method_11010().method_11654(RedstoneMagnetBlock.field_10927)).method_10163())));
      v.mul(this.signalStrength / 15.0 * Math.sqrt((Double)SimConfigService.INSTANCE.server().physics.redstoneMagnetStrength.get()));
      return v;
   }

   @Override
   public class_243 getMagnetPosition() {
      return class_243.method_24953(this.method_11016());
   }

   @Override
   public boolean magnetActive() {
      return this.signalStrength > 0;
   }

   private static class MagnetParticleEmitter {
      protected final HashMap<Vector3d, Vector3d> nearbyMagnets;
      protected final Vector3d pos;
      protected final Vector3d oldNudge = new Vector3d();
      protected final Vector3d newNudge = new Vector3d();
      protected int time;
      protected final int startTime;
      protected final class_1937 level;
      protected final boolean negative;
      static final Vector3d k1 = new Vector3d();
      static final Vector3d k2 = new Vector3d();
      static final Vector3d k3 = new Vector3d();
      static final Vector3d k4 = new Vector3d();
      static final Vector3d posTemp = new Vector3d();
      static final Vector3d currentField = new Vector3d();
      static final Vector3d relativePos = new Vector3d();
      static final Vector3d moment = new Vector3d();

      public MagnetParticleEmitter(Vector3d startPos, HashMap<Vector3d, Vector3d> nearbyMagnets, int maxTime, class_1937 level, boolean negative) {
         this.pos = new Vector3d(startPos);
         this.nearbyMagnets = nearbyMagnets;
         this.time = maxTime;
         this.startTime = maxTime;
         this.level = level;
         this.negative = negative;
         this.rk4(this.pos, this.newNudge);
      }

      public void update() {
         this.time--;
         if (this.time >= 0) {
            if (!this.level.method_8320(class_2338.method_49637(this.pos.x, this.pos.y, this.pos.z)).method_26215()) {
               this.time = -1;
            } else {
               this.pos.add(this.newNudge);
               this.oldNudge.set(this.newNudge);
               this.rk4(this.pos, this.newNudge);
               ((class_3218)this.level).method_14199(new MagnetFieldParticleData(this.negative), this.pos.x, this.pos.y, this.pos.z, 1, 0.01, 0.01, 0.01, 0.0);
            }
         }
      }

      void rk4(Vector3d pos, Vector3d nudgeOut) {
         double dt = 0.2;
         this.getField(pos, k1);
         this.getField(pos.fma(0.1, k1, posTemp), k2);
         this.getField(pos.fma(0.1, k2, posTemp), k3);
         this.getField(pos.fma(0.2, k3, posTemp), k4);
         nudgeOut.set(k1).fma(2.0, k2).fma(2.0, k3).add(k4).mul(0.03333333333333333);
      }

      void getField(Vector3d pos, Vector3d field) {
         field.zero();

         for (Entry<Vector3d, Vector3d> entry : this.nearbyMagnets.entrySet()) {
            relativePos.set(pos).sub((Vector3dc)entry.getKey());
            moment.set((Vector3dc)entry.getValue()).mul(this.negative ? -1.0 : 1.0);
            if (moment.lengthSquared() != 0.0) {
               double distanceSq = relativePos.lengthSquared();
               if (distanceSq < 0.2) {
                  this.time = -1;
                  return;
               }

               double d = moment.dot(relativePos) / distanceSq;
               currentField.set(relativePos).mul(3.0 * d);
               currentField.sub(moment);
               currentField.div(distanceSq);
               field.add(currentField);
            }
         }

         field.normalize();
      }

      private Matrix3d generateOuterProduct(Vector3d v1, Vector3d v2) {
         return new Matrix3d(v1.x * v2.x, v1.x * v2.y, v1.x * v2.z, v1.y * v2.x, v1.y * v2.y, v1.y * v2.z, v1.z * v2.x, v1.z * v2.y, v1.z * v2.z);
      }
   }
}
