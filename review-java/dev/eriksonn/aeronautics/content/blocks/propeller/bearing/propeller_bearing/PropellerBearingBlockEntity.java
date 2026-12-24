package dev.eriksonn.aeronautics.content.blocks.propeller.bearing.propeller_bearing;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllSoundEvents;
import com.simibubi.create.AllTags.AllBlockTags;
import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.api.stress.BlockStressValues;
import com.simibubi.create.content.contraptions.AssemblyException;
import com.simibubi.create.content.contraptions.ControlledContraptionEntity;
import com.simibubi.create.content.contraptions.bearing.BearingBlock;
import com.simibubi.create.content.contraptions.bearing.BearingContraption;
import com.simibubi.create.content.contraptions.bearing.MechanicalBearingBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.INamedIconOptions;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollOptionBehaviour;
import com.simibubi.create.foundation.gui.AllIcons;
import com.simibubi.create.foundation.utility.ServerSpeedProvider;
import dev.eriksonn.aeronautics.config.AeroConfig;
import dev.eriksonn.aeronautics.content.blocks.propeller.FabricBlockEntityPropellerBridge;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.contraption.PropellerBearingContraptionEntity;
import dev.eriksonn.aeronautics.content.blocks.propeller.behaviour.PropellerActorBehaviour;
import dev.eriksonn.aeronautics.data.AeroLang;
import dev.eriksonn.aeronautics.index.AeroAdvancements;
import dev.eriksonn.aeronautics.util.AeroSoundDistUtil;
import dev.ryanhcode.sable.api.block.propeller.BlockEntityPropeller;
import dev.ryanhcode.sable.api.block.propeller.BlockEntitySubLevelPropellerActor;
import dev.simulated_team.simulated.api.BearingSlowdownController;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2512;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3532;
import net.minecraft.class_3545;
import net.minecraft.class_5250;
import net.minecraft.class_5819;
import net.minecraft.class_3499.class_3501;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

public class PropellerBearingBlockEntity
   extends MechanicalBearingBlockEntity
   implements MechanicalBearingTileEntityExtension,
   BlockEntitySubLevelPropellerActor,
   IHaveGoggleInformation,
   FabricBlockEntityPropellerBridge {
   private static final class_5250 SCROLL_OPTION_TITLE = AeroLang.translate("scroll_option.thrust_direction").component();
   public final Vector3d thrustDirection;
   public final Vector3d facingDirection = new Vector3d();
   public float totalSailPower;
   public boolean disassemblySlowdown = false;
   public float prevAngle;
   public BearingSlowdownController slowdownController = new BearingSlowdownController();
   protected PropellerActorBehaviour behavior;
   protected List<class_2338> sailPositions;
   protected float lastGeneratedSpeed;
   private ScrollOptionBehaviour<PropellerBearingBlockEntity.ThrustDirection> thrustDirectionOption;
   private float rotationSpeed = 0.0F;
   private boolean insideMainTick = false;
   @Nullable
   private Object currentSoundInstance;

   public PropellerBearingBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.sailPositions = new ArrayList<>();
      this.thrustDirection = new Vector3d();
      this.behavior.setThrustDirection(this.thrustDirection);
   }

   private static double getConfigAirflowMult() {
      return (Double)AeroConfig.server().physics.propellerBearingAirflowMult.get();
   }

   private static double getConfigThrust() {
      return (Double)AeroConfig.server().physics.propellerBearingThrust.get();
   }

   public float calculateStressApplied() {
      if (this.running && !this.disassemblySlowdown) {
         int sails = 0;
         if (this.movedContraption != null) {
            sails = ((BearingContraption)this.movedContraption.getContraption()).getSailBlocks();
         }

         sails = Math.max(sails, 2);
         float stress = sails * (float)BlockStressValues.getImpact(this.getStressConfigKey());
         this.lastStressApplied = stress;
         return stress;
      } else {
         this.lastStressApplied = 0.0F;
         return 0.0F;
      }
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      super.addBehaviours(behaviours);
      this.movementMode.setValue(2);
      behaviours.remove(this.movementMode);
      this.thrustDirectionOption = new ScrollOptionBehaviour(
         PropellerBearingBlockEntity.ThrustDirection.class, SCROLL_OPTION_TITLE, this, this.getMovementModeSlot()
      );
      this.getThrustDirectionOption().withCallback($ -> this.onDirectionChanged());
      behaviours.add(this.getThrustDirectionOption());
      behaviours.add(this.behavior = this.getAndPreparePropBehaviour());
   }

   public PropellerActorBehaviour createProp() {
      return new PropellerActorBehaviour(this, this);
   }

   public PropellerActorBehaviour getAndPreparePropBehaviour() {
      PropellerActorBehaviour prop = this.createProp();
      prop.setParticleAmountUpdater(() -> 0.02 * Math.abs(this.getClampedRotationRate()) * this.totalSailPower);
      prop.setParticleCountProperties(50, 10.0);
      prop.setParticlePositionUpdater((v, random) -> this.getRandomSailPosition(random, v).add(this.facingDirection));
      return prop;
   }

   public class_2350 getBlockDirection() {
      return (class_2350)this.method_11010().method_11654(PropellerBearingBlock.FACING);
   }

   public double getThrust() {
      return Math.pow(this.totalSailPower, 1.5) * this.getDirectionIndependentSpeed() * getConfigThrust();
   }

   public boolean isActive() {
      return Math.abs(this.rotationSpeed) > 0.01F && this.movedContraption != null;
   }

   public double getAirflow() {
      return Math.sqrt(this.totalSailPower) * this.getDirectionIndependentSpeed() * getConfigAirflowMult();
   }

   public float getDirectionIndependentSpeed() {
      return ((class_2350)this.method_11010().method_11654(class_2741.field_12525)).method_10171().method_10181()
         * this.getClampedRotationRate()
         * 3.3333333F
         * (this.getThrustDirectionOption().value == 1 ? -1 : 1);
   }

   public BlockEntityPropeller getPropeller() {
      return this;
   }

   public void tick() {
      this.prevAngle = this.angle;
      class_2382 normal = ((class_2350)this.method_11010().method_11654(class_2741.field_12525)).method_10163();
      this.facingDirection.set(normal.method_10263(), normal.method_10264(), normal.method_10260());
      if (this.disassemblySlowdown) {
         this.updateSlowdownSpeed();
      } else {
         this.updateRotationSpeed();
      }

      this.insideMainTick = true;
      super.tick();
      this.insideMainTick = false;
      if (this.movedContraption != null && !this.movedContraption.method_5805()) {
         this.movedContraption = null;
      }

      if (this.movedContraption == null && !this.isVirtual()) {
         this.angle = 0.0F;
         this.setRotationSpeed(0.0F);
         this.disassemblySlowdown = false;
      }

      if (this.speed != 0.0F) {
         this.lastGeneratedSpeed = this.speed;
      }

      if (this.isActive()) {
         this.activeTick();
      }
   }

   public void activeTick() {
      this.behavior.pushEntities();
      if (this.field_11863.field_9236) {
         this.behavior.spawnParticles();
      }
   }

   public void onDirectionChanged() {
      if (!this.field_11863.field_9236 && this.running) {
         this.updateGeneratedRotation();
      }
   }

   public void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   public void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      compound.method_10548("LastGenerated", this.lastGeneratedSpeed);
      compound.method_10548("RotationSpeed", this.getRotationSpeed());
      compound.method_10556("DisassemblySlowdown", this.disassemblySlowdown);
      if (this.disassemblySlowdown) {
         this.slowdownController.serializeIntoNBT(compound);
      }

      super.write(compound, registries, clientPacket);
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      if (!this.wasMoved) {
         this.lastGeneratedSpeed = compound.method_10583("LastGenerated");
      }

      this.setRotationSpeed(compound.method_10583("RotationSpeed"));
      this.disassemblySlowdown = compound.method_10577("DisassemblySlowdown");
      if (this.disassemblySlowdown) {
         this.slowdownController.deserializeFromNBT(compound);
      }

      super.read(compound, registries, clientPacket);
   }

   public float getInterpolatedAngle(float partialTicks) {
      if (this.isVirtual()) {
         return class_3532.method_16439(partialTicks + 0.5F, this.prevAngle, this.angle);
      } else {
         if (this.movedContraption == null || this.movedContraption.isStalled() || !this.running) {
            partialTicks = 0.0F;
         }

         return this.disassemblySlowdown
            ? this.slowdownController.getAngle(partialTicks)
            : class_3532.method_16439(partialTicks, this.angle, this.angle + this.getAngularSpeed());
      }
   }

   public float getAngularSpeed() {
      float speed = this.getRotationSpeed();
      if (this.insideMainTick && this.disassemblySlowdown) {
         speed = this.slowdownController.getSpeed(1.0F);
      }

      if (this.field_11863.field_9236) {
         speed *= ServerSpeedProvider.get();
         speed += this.clientAngleDiff / 3.0F;
      }

      return speed;
   }

   private void updateRotationSpeed() {
      float nextSpeed = convertToAngular(this.getSpeed());
      if (this.isVirtual()) {
         this.setRotationSpeed(nextSpeed);
      }

      if (this.getSpeed() == 0.0F) {
         nextSpeed = 0.0F;
      }

      if (this.totalSailPower > 0.0F) {
         this.setRotationSpeed(class_3532.method_16439(0.4F / (float)Math.sqrt(this.totalSailPower), this.getRotationSpeed(), nextSpeed));
      } else {
         this.setRotationSpeed(nextSpeed);
      }
   }

   private void updateSlowdownSpeed() {
      if (this.slowdownController.stepGoal() && !this.field_11863.field_9236) {
         this.disassemble();
      } else {
         this.setRotationSpeed(this.slowdownController.getSpeed(0.0F));
         this.angle = this.slowdownController.getAngle(0.0F);
      }
   }

   public void attach(ControlledContraptionEntity contraption) {
      super.attach(contraption);
      this.contraptionInitialize();
      if (this.field_11863.field_9236) {
         this.currentSoundInstance = AeroSoundDistUtil.tickPropellerSounds(this, this.currentSoundInstance);
      }
   }

   public void assemble() {
      if (this.field_11863.method_8320(this.field_11867).method_26204() instanceof BearingBlock) {
         class_2350 direction = (class_2350)this.method_11010().method_11654(PropellerBearingBlock.FACING);
         BearingContraption contraption = new BearingContraption(this.isWindmill(), direction);

         try {
            if (this.isPropeller()) {
               ((BearingContraptionExtension)contraption).aeronautics$setPropeller();
            }

            if (!contraption.assemble(this.field_11863, this.field_11867)) {
               return;
            }

            this.lastException = null;
         } catch (AssemblyException var4) {
            this.lastException = var4;
            this.sendData();
            return;
         }

         contraption.removeBlocksFromWorld(this.field_11863, class_2338.field_10980);
         this.movedContraption = PropellerBearingContraptionEntity.create(this.field_11863, this, contraption);
         class_2338 anchor = this.field_11867.method_10093(direction);
         this.movedContraption.method_5814(anchor.method_10263(), anchor.method_10264(), anchor.method_10260());
         this.movedContraption.setRotationAxis(direction.method_10166());
         this.field_11863.method_8649(this.movedContraption);
         AllSoundEvents.CONTRAPTION_ASSEMBLE.playOnServer(this.field_11863, this.field_11867);
         AeroAdvancements.IN_THRUST_WE_TRUST.awardToNearby(this.method_11016(), this.method_10997());
         this.running = true;
         this.angle = 0.0F;
         this.updateGeneratedRotation();
         this.setRotationSpeed(0.0F);
         this.contraptionInitialize();
         this.sendData();
      }
   }

   public void disassemble() {
      if (this.running && this.movedContraption != null) {
         this.angle = 0.0F;
         this.behavior.getLayers().clear();
         this.applyRotation();
         super.disassemble();
      }
   }

   public void setAssembleNextTick(boolean value) {
      this.assembleNextTick = value;
   }

   public void startDisassemblySlowdown() {
      if (!this.disassemblySlowdown && this.movedContraption != null) {
         this.slowdownController
            .generate(
               1.0F + 3.5F * (float)Math.sqrt(this.totalSailPower),
               this.getInterpolatedAngle(0.0F),
               this.getRotationSpeed(),
               (class_2350)this.method_11010().method_11654(PropellerBearingBlock.FACING),
               this.getMovedContraption().getContraption()
            );
         this.disassemblySlowdown = true;
         this.updateGeneratedRotation();
         this.sendData();
      }
   }

   public void contraptionInitialize() {
      class_2350 direction = (class_2350)this.method_11010().method_11654(PropellerBearingBlock.FACING);
      this.thrustDirection.set(direction.method_10148(), direction.method_10164(), direction.method_10165());
      this.findSails();
   }

   public float getSailPower(class_3501 info) {
      class_2680 state = info.comp_1342();
      if (AllBlocks.COPYCAT_PANEL.has(state)) {
         class_2680 newState = class_2512.method_10681(this.blockHolderGetter(), info.comp_1343().method_10562("Material"));
         if (!newState.method_26215()) {
            state = newState;
         }
      }

      float power = 0.0F;
      if (state.method_26164(AllBlockTags.WINDMILL_SAILS.tag)) {
         power++;
      }

      return power;
   }

   public void findSails() {
      this.sailPositions = new ArrayList<>();
      this.totalSailPower = 0.0F;
      this.behavior.getLayers().clear();
      if (this.movedContraption != null) {
         Map<class_2338, class_3501> Blocks = this.movedContraption.getContraption().getBlocks();
         class_2382 direction = ((class_2350)this.method_11010().method_11654(PropellerBearingBlock.FACING)).method_10163();
         HashMap<Integer, class_3545<Integer, Integer>> layerHashMap = new HashMap<>();

         for (Entry<class_2338, class_3501> entry : Blocks.entrySet()) {
            float sailPower = this.getSailPower(entry.getValue());
            if (sailPower > 0.0F) {
               class_2338 currentPos = entry.getKey();
               this.sailPositions.add(currentPos);
               int offset = direction.method_10263() * currentPos.method_10263()
                  + direction.method_10264() * currentPos.method_10264()
                  + direction.method_10260() * currentPos.method_10260();
               this.totalSailPower += sailPower;
               currentPos = currentPos.method_10081(direction.method_35862(-offset));
               int radius = currentPos.method_10263() * currentPos.method_10263()
                  + currentPos.method_10264() * currentPos.method_10264()
                  + currentPos.method_10260() * currentPos.method_10260();
               if (layerHashMap.containsKey(offset)) {
                  class_3545<Integer, Integer> tuple = layerHashMap.get(offset);
                  if (radius < (Integer)tuple.method_15442()) {
                     tuple.method_34964(radius);
                  }

                  if (radius > (Integer)tuple.method_15441()) {
                     tuple.method_34965(radius);
                  }
               } else {
                  layerHashMap.put(offset, new class_3545(radius, radius));
               }
            }
         }

         for (Entry<Integer, class_3545<Integer, Integer>> entryx : layerHashMap.entrySet()) {
            class_3545<Integer, Integer> tuplex = entryx.getValue();
            double inner = Math.max(Math.sqrt(((Integer)tuplex.method_15442()).intValue()) - 0.5, 0.0);
            double outer = Math.sqrt(((Integer)tuplex.method_15441()).intValue()) + 0.5;
            this.behavior.addPropellerLayer(new PropellerActorBehaviour.PropellerLayer(entryx.getKey() + 1, inner, outer));
         }
      }
   }

   private Vector3d getRandomSailPosition(class_5819 random, Vector3d pos) {
      class_2338 sailPos = this.sailPositions.get(random.method_43048(this.sailPositions.size()));
      class_243 floatPos = new class_243(sailPos.method_10263(), sailPos.method_10264(), sailPos.method_10260());
      floatPos = this.movedContraption.applyRotation(floatPos, 0.0F);
      pos.set(random.method_43058() * 2.0 - 1.0, random.method_43058() * 2.0 - 1.0, random.method_43058() * 2.0 - 1.0).mul(0.5);
      pos.fma(-this.thrustDirection.dot(pos), this.thrustDirection);
      pos.add(floatPos.field_1352, floatPos.field_1351, floatPos.field_1350);
      return pos;
   }

   public float getClampedRotationRate() {
      if (this.disassemblySlowdown) {
         float max = Math.max(this.slowdownController.getInitialVelocity(), 0.0F);
         float min = Math.min(this.slowdownController.getInitialVelocity(), 0.0F);
         return Math.min(Math.max(this.getRotationSpeed(), min), max);
      } else {
         return this.getRotationSpeed();
      }
   }

   public boolean isWoodenTop() {
      return false;
   }

   @Override
   public boolean isPropeller() {
      return true;
   }

   public float getRotationSpeed() {
      return this.rotationSpeed;
   }

   public void setRotationSpeed(float rotationSpeed) {
      this.rotationSpeed = rotationSpeed;
   }

   public ScrollOptionBehaviour<PropellerBearingBlockEntity.ThrustDirection> getThrustDirectionOption() {
      return this.thrustDirectionOption;
   }

   public boolean addToGoggleTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      return !super.addToGoggleTooltip(tooltip, isPlayerSneaking) ? false : this.behavior.addToGoggleTooltip(tooltip, isPlayerSneaking);
   }

   public PropellerBearingContraptionEntity getMovedContraption() {
      return this.movedContraption instanceof PropellerBearingContraptionEntity propellerBearingContraptionEntity ? propellerBearingContraptionEntity : null;
   }

   public static enum ThrustDirection implements INamedIconOptions {
      RIGHT_HANDED(AllIcons.I_REFRESH, "pull_when_clockwise"),
      LEFT_HANDED(AllIcons.I_ROTATE_CCW, "push_when_clockwise");

      private final String translationKey;
      private final AllIcons icon;

      private ThrustDirection(final AllIcons icon, final String name) {
         this.icon = icon;
         this.translationKey = "aeronautics.generic." + name;
      }

      public AllIcons getIcon() {
         return this.icon;
      }

      public String getTranslationKey() {
         return this.translationKey;
      }
   }
}
