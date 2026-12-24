package dev.eriksonn.aeronautics.content.blocks.propeller.small;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.eriksonn.aeronautics.content.blocks.propeller.FabricBlockEntityPropellerBridge;
import dev.eriksonn.aeronautics.content.blocks.propeller.behaviour.PropellerActorBehaviour;
import dev.eriksonn.aeronautics.index.AeroAdvancements;
import dev.ryanhcode.sable.api.block.propeller.BlockEntityPropeller;
import dev.ryanhcode.sable.api.block.propeller.BlockEntitySubLevelPropellerActor;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3532;
import net.minecraft.class_7225.class_7874;
import org.joml.Quaternionf;

public abstract class BasePropellerBlockEntity extends KineticBlockEntity implements BlockEntitySubLevelPropellerActor, FabricBlockEntityPropellerBridge {
   private final Quaternionf rot = new Quaternionf();
   public float rotationSpeed = 0.0F;
   public PropellerActorBehaviour prop;
   private float previousAngle;
   private float angle;

   public BasePropellerBlockEntity(class_2591<?> typeIn, class_2338 pos, class_2680 state) {
      super(typeIn, pos, state);
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      super.addBehaviours(behaviours);
      this.prop = this.createBehavior();
      behaviours.add(this.prop);
   }

   public PropellerActorBehaviour createBehavior() {
      PropellerActorBehaviour prop = new PropellerActorBehaviour(this, this);
      prop.setThrustDirection(JOMLConversion.toJOML(class_243.method_24954(this.getBlockDirection().method_10163())));
      prop.setParticleAmountUpdater(() -> 0.12 * Math.abs(this.rotationSpeed));
      prop.setParticleCountProperties(5, 2.0);
      prop.addSimpleLayer(this.getOffset(), this.getRadius());
      prop.setParticlePositionUpdater((v, random) -> {
         PropellerActorBehaviour.PropellerLayer layer = prop.getLayers().get(random.method_43048(prop.getLayers().size()));
         double R = Math.sqrt(class_3532.method_16436(random.method_43057(), layer.innerRadiusSquared(), layer.outerRadiusSquared()));
         double angle = (Math.PI * 2) * random.method_43057();
         v.set(Math.cos(angle) * R, layer.offset(), Math.sin(angle) * R);
         this.rot.transform(v);
      });
      return prop;
   }

   public BlockEntityPropeller getPropeller() {
      return this;
   }

   public abstract double getConfigThrust();

   public abstract double getConfigAirflow();

   public abstract float getRadius();

   public float getOffset() {
      return 0.0F;
   }

   public void tick() {
      this.updateRotationSpeed();
      this.setPreviousAngle(this.getAngle());
      this.setAngle(this.getAngle() + this.rotationSpeed);
      this.rot.set(this.getBlockDirection().method_23224());
      super.tick();
      if (this.isActive() && !this.isVirtual()) {
         this.onActiveTick();
      }
   }

   public void onActiveTick() {
      this.prop.pushEntities();
      this.prop.spawnParticles();
   }

   protected float getDirectionIndependentSpeed() {
      return this.getBlockDirection().method_10171().method_10181()
         * this.rotationSpeed
         * 3.3333333F
         * (this.method_11010().method_11654(BasePropellerBlock.REVERSED) ? -1 : 1);
   }

   private void updateRotationSpeed() {
      float nextSpeed = convertToAngular(this.getSpeed());
      if (this.getSpeed() == 0.0F) {
         nextSpeed = 0.0F;
      }

      float lerpAmount = 0.15F;
      this.rotationSpeed = class_3532.method_16439(0.15F, this.rotationSpeed, nextSpeed);
   }

   public void onSpeedChanged(float previousSpeed) {
      super.onSpeedChanged(previousSpeed);
      if (Math.abs(this.getSpeed()) > 0.0F) {
         AeroAdvancements.FOR_EVERY_ACTION.awardToNearby(this.method_11016(), this.method_10997());
      }
   }

   protected void write(class_2487 compound, boolean clientPacket) {
      this.write(compound, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.write(compound, registries, clientPacket);
      compound.method_10548("RotationSpeed", this.rotationSpeed);
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.read(compound, registries, clientPacket);
      this.rotationSpeed = compound.method_10583("RotationSpeed");
   }

   public float getPreviousAngle() {
      return this.previousAngle;
   }

   public void setPreviousAngle(float previousAngle) {
      this.previousAngle = previousAngle;
   }

   public float getAngle() {
      return this.angle;
   }

   public void setAngle(float angle) {
      this.angle = angle;
   }

   public class_2350 getBlockDirection() {
      return (class_2350)this.method_11010().method_11654(class_2741.field_12525);
   }

   public double getAirflow() {
      return this.getConfigAirflow() * this.getDirectionIndependentSpeed();
   }

   public double getThrust() {
      return this.getConfigThrust() * this.getDirectionIndependentSpeed();
   }

   public boolean isActive() {
      return Math.abs(this.rotationSpeed) > 0.01F;
   }

   public boolean addToGoggleTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      return !super.addToGoggleTooltip(tooltip, isPlayerSneaking) ? false : this.prop.addToGoggleTooltip(tooltip, isPlayerSneaking);
   }
}
