package dev.ryanhcode.offroad.content.blocks.borehead_bearing;

import com.simibubi.create.content.contraptions.AssemblyException;
import com.simibubi.create.content.contraptions.ControlledContraptionEntity;
import com.simibubi.create.content.contraptions.bearing.BearingContraption;
import com.simibubi.create.content.contraptions.bearing.MechanicalBearingBlockEntity;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.content.kinetics.KineticNetwork;
import com.simibubi.create.content.kinetics.base.BlockBreakingKineticBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.item.TooltipHelper;
import com.simibubi.create.foundation.utility.ServerSpeedProvider;
import com.simibubi.create.infrastructure.config.AllConfigs;
import dev.ryanhcode.offroad.config.OffroadConfig;
import dev.ryanhcode.offroad.content.blocks.rock_cutting_wheel.RockCuttingWheelBlock;
import dev.ryanhcode.offroad.content.contraptions.borehead_contraption.BoreheadBearingContraption;
import dev.ryanhcode.offroad.content.entities.BoreheadContraptionEntity;
import dev.ryanhcode.offroad.data.OffroadLang;
import dev.ryanhcode.offroad.data.OffroadTags;
import dev.ryanhcode.offroad.handlers.server.MultiMiningServerManager;
import dev.ryanhcode.offroad.handlers.server.MultiMiningSupplier;
import dev.ryanhcode.sable.companion.math.BoundingBox3d;
import dev.ryanhcode.sable.companion.math.BoundingBox3i;
import dev.ryanhcode.sable.util.LevelAccelerator;
import dev.simulated_team.simulated.api.BearingSlowdownController;
import dev.simulated_team.simulated.mixin.accessor.ContraptionAccessor;
import dev.simulated_team.simulated.multiloader.inventory.InventoryLoaderWrapper;
import dev.simulated_team.simulated.multiloader.inventory.ItemInfoWrapper;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.Nullable;
import net.createmod.catnip.lang.FontHelper.Palette;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2520;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3532;
import net.minecraft.class_5244;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_3499.class_3501;
import net.minecraft.class_7225.class_7874;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class BoreheadBearingBlockEntity extends MechanicalBearingBlockEntity implements MultiMiningSupplier {
   private static final Vector3dc IMMUT_ZERO = new Vector3d();
   private static final BoundingBox3d TEMP_BOUNDING_BOX_DOUBLE = new BoundingBox3d();
   private static final BoundingBox3i TEMP_BOUNDING_BOX_INT = new BoundingBox3i();
   private static final class_2339 TEMP_CURSOR = new class_2339();
   private static final Vector3d TEMP_POSITION = new Vector3d();
   private final BearingSlowdownController slowdownController = new BearingSlowdownController();
   private final ObjectArrayList<Vector3d> centerMiningPositions = new ObjectArrayList();
   private final Set<class_2338> visitedPositions = new ObjectOpenHashSet();
   private int nextAvailableIndex;
   private boolean disassemblySlowdown = false;
   private float rotationSpeed;
   private LevelAccelerator accelerator;
   private int clientRockCutters = 0;
   private boolean initialized = false;
   private boolean stalled = false;
   private int stalledRecoveryTimer = 0;
   private boolean insideMainTick;

   public BoreheadBearingBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      super.addBehaviours(behaviours);
      this.movementMode.setValue(2);
      behaviours.remove(this.movementMode);
   }

   public float calculateStressApplied() {
      float stress = super.calculateStressApplied() * Math.max(this.getRockCuttingAmount(0), 1);
      this.lastStressApplied = stress;
      return stress;
   }

   public void initialize() {
      super.initialize();
      this.accelerator = new LevelAccelerator(this.method_10997());
   }

   public void tick() {
      this.updateSpeed();
      this.insideMainTick = true;
      super.tick();
      this.insideMainTick = false;
      if (this.isVirtual()) {
         float angularSpeed = this.getAngularSpeed();
         float newAngle = this.angle + angularSpeed;
         this.angle = newAngle % 360.0F;
      } else {
         if (this.movedContraption != null && !this.movedContraption.method_5805()) {
            this.movedContraption = null;
         }

         if (!this.field_11863.field_9236) {
            this.visitedPositions.clear();
         }

         if (this.movedContraption == null) {
            this.angle = 0.0F;
            this.setRotationSpeed(0.0F);
            this.disassemblySlowdown = false;
         } else if (!this.field_11863.field_9236) {
            this.updateMiningBlocks();
         }
      }
   }

   public void updateMiningBlocks() {
      assert this.method_10997() != null;

      assert this.field_11863 != null;

      int timerBefore = this.stalledRecoveryTimer;
      if (this.stalledRecoveryTimer > 0) {
         this.stalledRecoveryTimer--;
      }

      if (this.stalledRecoveryTimer == 0 && timerBefore != this.stalledRecoveryTimer) {
         this.sendData();
      }

      if (this.isActive() && Math.abs(this.getSpeed()) > 0.1F) {
         double searchRadius = (Double)OffroadConfig.server().blocks.boreheadBearingSearchRadius.get();
         Vector3d localPoint = new Vector3d();
         ObjectListIterator var5 = this.centerMiningPositions.iterator();

         while (var5.hasNext()) {
            Vector3d pos = (Vector3d)var5.next();
            TEMP_BOUNDING_BOX_DOUBLE.set(
               pos.x - searchRadius * 2.0,
               pos.y - searchRadius * 2.0,
               pos.z - searchRadius * 2.0,
               pos.x + searchRadius * 2.0,
               pos.y + searchRadius * 2.0,
               pos.z + searchRadius * 2.0
            );
            TEMP_BOUNDING_BOX_INT.set(TEMP_BOUNDING_BOX_DOUBLE);

            for (int x = TEMP_BOUNDING_BOX_INT.minX(); x <= TEMP_BOUNDING_BOX_INT.maxX(); x++) {
               for (int z = TEMP_BOUNDING_BOX_INT.minZ(); z <= TEMP_BOUNDING_BOX_INT.maxZ(); z++) {
                  for (int y = TEMP_BOUNDING_BOX_INT.minY(); y <= TEMP_BOUNDING_BOX_INT.maxY(); y++) {
                     double r = 1.0;
                     TEMP_POSITION.set(x + 0.5, y + 0.5, z + 0.5).sub(pos, TEMP_POSITION);
                     TEMP_POSITION.absolute(localPoint).sub(searchRadius, searchRadius, searchRadius, localPoint).add(1.0, 1.0, 1.0);
                     double boxSDF = localPoint.max(IMMUT_ZERO, TEMP_POSITION).length()
                        + Math.min(Math.max(localPoint.x, Math.max(localPoint.y, localPoint.z)), 0.0);
                     if (!(boxSDF - 1.0 > 0.0)) {
                        TEMP_CURSOR.method_10103(x, y, z);
                        class_2680 state = this.accelerator.method_8320(TEMP_CURSOR);
                        if (BlockBreakingKineticBlockEntity.isBreakable(state, state.method_26214(this.accelerator, TEMP_CURSOR))
                           && !state.method_26220(this.accelerator, TEMP_CURSOR).method_1110()) {
                           class_2338 cursor = TEMP_CURSOR.method_10062();
                           MultiMiningServerManager.addOrRefreshPos(this.field_11863, cursor, this);
                           this.visitedPositions.add(cursor);
                        }
                     }
                  }
               }
            }
         }
      }

      this.accelerator.clearCache();
   }

   @Override
   public float getBreakingSpeed(class_1937 level, class_2338 pos, class_2680 state) {
      if (this.isActive()) {
         int multiplier;
         if (state.method_26164(OffroadTags.Blocks.BOREHEAD_SUPER_EFFECTIVE)) {
            multiplier = 100;
         } else if (state.method_26164(OffroadTags.Blocks.BOREHEAD_EFFECTIVE)) {
            multiplier = 10;
         } else {
            multiplier = 5;
         }

         double baseMiningSpeed = Math.clamp(Math.abs(this.getRotationSpeed() * multiplier) / 100.0, 0.01, 16.0);
         float blockAmount = this.visitedPositions.size() / 50.0F;
         if (blockAmount != 0.0F) {
            float inversePercentage = Math.abs(this.getSpeed() / ((Integer)AllConfigs.server().kinetics.maxRotationSpeed.get()).intValue());
            baseMiningSpeed /= Math.max(blockAmount * inversePercentage, 1.0F);
         }

         return (float)baseMiningSpeed;
      } else {
         return 0.0F;
      }
   }

   @Override
   public class_2338 getLocation() {
      return this.isActive() ? this.field_11867 : null;
   }

   @Override
   public boolean isActive() {
      return this.initialized && this.getSpeed() != 0.0F && !this.isSlowingDown() && !this.method_11015() && !this.isStalled();
   }

   @Override
   public void itemCallback(class_1799 stack) {
      BoreheadContraptionEntity bce = this.getContraptionEntity();
      if (!stack.method_7960() && bce != null) {
         BoreheadBearingContraption contraption = bce.getContraption();
         BoreheadAttachedStorage attachedStorage = (BoreheadAttachedStorage)((ContraptionAccessor)contraption).getStorage();
         attachedStorage.setInsertAllowed(true);
         int inserted = this.getContraptionWrappedInventory().insertGeneral(ItemInfoWrapper.generateFromStack(stack), stack.method_7947(), false);
         if (inserted == 0 && (Boolean)OffroadConfig.server().blocks.boreheadBearingStallingEnabled.get()) {
            this.setStalled(true);
         } else {
            stack.method_7934(inserted);
         }

         attachedStorage.setInsertAllowed(false);
      }
   }

   public void updateSpeed() {
      assert this.field_11863 != null;

      if (this.isSlowingDown()) {
         if (this.slowdownController.stepGoal() && !this.field_11863.field_9236) {
            this.disassemble();
            return;
         }

         this.setRotationSpeed(this.slowdownController.getSpeed(0.0F));
         this.angle = this.slowdownController.getAngle(0.0F);
      } else {
         float targetSpeed;
         if (this.isVirtual()) {
            targetSpeed = super.getAngularSpeed() / 4.0F;
         } else {
            targetSpeed = super.getAngularSpeed() / OffroadConfig.server().blocks.boreheadBearingRotationDivisor.getF();
         }

         int currentRockCutters = this.getRockCuttingAmount(10);
         float fullMass = currentRockCutters * 5;
         if (this.isStalled()) {
            targetSpeed /= 4.0F;
            fullMass = currentRockCutters;
         } else if (this.getSpeed() == 0.0F) {
            targetSpeed = 0.0F;
            fullMass = currentRockCutters;
         }

         if (Math.abs(this.rotationSpeed) <= 0.05 && this.getSpeed() == 0.0F) {
            this.rotationSpeed = 0.0F;
            return;
         }

         this.rotationSpeed = class_3532.method_16439(1.0F / fullMass, this.rotationSpeed, targetSpeed);
      }
   }

   private int getRockCuttingAmount(int minimumRockcuttingWheelAmount) {
      assert this.field_11863 != null;

      int rockCuttingWheelAmount = this.field_11863.field_9236 ? this.clientRockCutters : this.centerMiningPositions.size();
      if (minimumRockcuttingWheelAmount > 0) {
         rockCuttingWheelAmount = Math.max(rockCuttingWheelAmount, minimumRockcuttingWheelAmount);
      }

      return rockCuttingWheelAmount;
   }

   public float getInterpolatedAngle(float partialTicks) {
      if (!this.isVirtual() && this.isSlowingDown()) {
         return this.slowdownController.getAngle(partialTicks);
      } else if (this.isVirtual()) {
         float angSpeed = this.getAngularSpeed();
         return class_3532.method_16439(partialTicks, this.angle, this.angle + angSpeed);
      } else {
         return super.getInterpolatedAngle(partialTicks);
      }
   }

   public float getAngularSpeed() {
      assert this.field_11863 != null;

      if (this.insideMainTick && this.disassemblySlowdown) {
         float slowDownSpeed = this.slowdownController.getSpeed(1.0F);
         if (this.field_11863.field_9236) {
            slowDownSpeed *= ServerSpeedProvider.get();
            slowDownSpeed += this.clientAngleDiff / 3.0F;
         }

         return slowDownSpeed;
      } else {
         return this.rotationSpeed;
      }
   }

   public void startUnstalling() {
      if (this.stalled) {
         this.setStalled(false);
         this.stalledRecoveryTimer = (Integer)OffroadConfig.server().blocks.boreheadBearingStallRecoveryTicks.get();
      }
   }

   public BoreheadContraptionEntity getContraptionEntity() {
      return this.movedContraption instanceof BoreheadContraptionEntity bce ? bce : null;
   }

   @Nullable
   public InventoryLoaderWrapper getContraptionWrappedInventory() {
      return this.movedContraption instanceof BoreheadContraptionEntity bce ? bce.getContraption().getSimWrappedStorage() : null;
   }

   public void setAssembleNextTick(boolean assembleNextTick) {
      this.assembleNextTick = assembleNextTick;
   }

   public void assemble() {
      if (this.field_11863.method_8320(this.field_11867).method_26204() instanceof BoreheadBearingBlock) {
         class_2350 direction = (class_2350)this.method_11010().method_11654(class_2741.field_12525);
         BoreheadBearingContraption contraption = new BoreheadBearingContraption(direction);

         try {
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
         this.movedContraption = BoreheadContraptionEntity.create(this.field_11863, this, contraption);
         class_2338 anchor = this.field_11867.method_10093(direction);
         this.movedContraption.method_5814(anchor.method_10263(), anchor.method_10264(), anchor.method_10260());
         this.movedContraption.setRotationAxis(direction.method_10166());
         this.field_11863.method_8649(this.movedContraption);
         this.running = true;
         this.angle = 0.0F;
         this.setRotationSpeed(0.0F);
         this.initializeContraption();
         this.updateGeneratedRotation();
         this.sendData();
      }
   }

   public void attach(ControlledContraptionEntity contraption) {
      assert this.field_11863 != null;

      class_2680 blockState = this.method_11010();
      if (contraption.getContraption() instanceof BearingContraption && blockState.method_28498(class_2741.field_12525)) {
         this.movedContraption = contraption;
         this.method_5431();
         class_2338 anchor = this.field_11867.method_10093((class_2350)blockState.method_11654(class_2741.field_12525));
         this.movedContraption.method_5814(anchor.method_10263(), anchor.method_10264(), anchor.method_10260());
         if (!this.field_11863.field_9236) {
            this.running = true;
            this.sendData();
         }

         this.initializeContraption();
      }
   }

   public void initializeContraption() {
      assert this.field_11863 != null;

      if (!this.field_11863.field_9236 && this.movedContraption instanceof BoreheadContraptionEntity bce) {
         ((BoreheadAttachedStorage)((ContraptionAccessor)bce.getContraption()).getStorage()).attachBlockEntity(this);
      }

      if (!this.initialized && this.movedContraption != null && !this.field_11863.field_9236) {
         this.resetCenterMiningInfo();
         Map<class_2338, class_3501> blocks = this.movedContraption.getContraption().getBlocks();

         for (Entry<class_2338, class_3501> set : blocks.entrySet()) {
            if (set.getValue().comp_1342().method_26204() instanceof RockCuttingWheelBlock) {
               this.centerMiningPositions.add(new Vector3d());
            }
         }

         this.initialized = true;
      }
   }

   public void disassemble() {
      this.assembleNextTick = false;
      if (this.running && this.movedContraption != null) {
         this.angle = 0.0F;
         this.applyRotation();
         super.disassemble();
      }

      this.resetCenterMiningInfo();
      this.initialized = false;
      this.setStalled(false);
      KineticNetwork network = this.getOrCreateNetwork();
      if (network != null) {
         network.updateStressFor(this, this.calculateStressApplied());
      }

      this.sendData();
   }

   private void resetCenterMiningInfo() {
      this.centerMiningPositions.clear();
      this.nextAvailableIndex = 0;
      this.visitedPositions.clear();
   }

   public void startDisassemblySlowdown() {
      if (!this.isSlowingDown() && this.movedContraption != null) {
         int rockCuttingAmount = this.getRockCuttingAmount(12);
         this.slowdownController
            .generate(
               1.0F + 3.5F * (rockCuttingAmount * rockCuttingAmount),
               this.getInterpolatedAngle(0.0F),
               this.getRotationSpeed(),
               (class_2350)this.method_11010().method_11654(class_2741.field_12525),
               this.getMovedContraption().getContraption()
            );
         this.disassemblySlowdown = true;
         this.sendData();
      }
   }

   public float getRotationSpeed() {
      return this.rotationSpeed;
   }

   public void setRotationSpeed(float rotationSpeed) {
      this.rotationSpeed = rotationSpeed;
   }

   public boolean isSlowingDown() {
      return this.disassemblySlowdown;
   }

   public int requestNewIndexAndIncrement(MovementContext context) {
      return context.state.method_26204() instanceof RockCuttingWheelBlock && this.nextAvailableIndex < this.centerMiningPositions.size()
         ? this.nextAvailableIndex++
         : -1;
   }

   public void updatePosition(int index, class_243 originPosition) {
      if (index < this.centerMiningPositions.size()) {
         ((Vector3d)this.centerMiningPositions.get(index)).set(originPosition.field_1352, originPosition.field_1351, originPosition.field_1350);
      }
   }

   public void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   public void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.write(compound, registries, clientPacket);
      compound.method_10548("RotationSpeed", this.getRotationSpeed());
      if (clientPacket) {
         compound.method_10569("BlockBreakingAmount", this.visitedPositions.size());
      }

      compound.method_10556("DisassemblySlowdown", this.disassemblySlowdown);
      if (this.disassemblySlowdown) {
         this.slowdownController.serializeIntoNBT(compound);
      }

      compound.method_10556("ContraptionInitialized", this.initialized);
      compound.method_10556("Stalled", this.stalled);
      compound.method_10569("StalledRecoveryTimer", this.stalledRecoveryTimer);
      if (this.initialized) {
         if (clientPacket) {
            compound.method_10569("ClientRockCutterAmount", this.centerMiningPositions.size());
         } else {
            compound.method_10569("OriginPositionSize", this.centerMiningPositions.size());
            class_2499 originListTag = new class_2499();
            ObjectListIterator var5 = this.centerMiningPositions.iterator();

            while (var5.hasNext()) {
               Vector3d originPos = (Vector3d)var5.next();
               class_2487 originCompoundTag = new class_2487();
               originCompoundTag.method_10549("x", originPos.x);
               originCompoundTag.method_10549("y", originPos.y);
               originCompoundTag.method_10549("z", originPos.z);
               originCompoundTag.method_10569("indexPosition", this.centerMiningPositions.indexOf(originPos));
               originListTag.add(originCompoundTag);
            }

            compound.method_10566("OriginPositions", originListTag);
            compound.method_10569("NextAvailableIndex", this.nextAvailableIndex);
         }
      }
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.read(compound, registries, clientPacket);
      this.setRotationSpeed(compound.method_10583("RotationSpeed"));
      this.disassemblySlowdown = compound.method_10577("DisassemblySlowdown");
      if (this.disassemblySlowdown) {
         this.slowdownController.deserializeFromNBT(compound);
      }

      this.initialized = compound.method_10577("ContraptionInitialized");
      this.setStalled(compound.method_10577("Stalled"));
      this.stalledRecoveryTimer = compound.method_10550("StalledRecoveryTimer");
      if (this.initialized) {
         if (clientPacket) {
            this.clientRockCutters = compound.method_10550("ClientRockCutterAmount");
         } else {
            for (int i = 0; i < compound.method_10550("OriginPositionSize"); i++) {
               this.centerMiningPositions.add(new Vector3d());
            }

            for (class_2520 tag : compound.method_10554("OriginPositions", 10)) {
               class_2487 originCompoundTag = (class_2487)tag;
               int indexPos = originCompoundTag.method_10550("indexPosition");
               Vector3d originPos = (Vector3d)this.centerMiningPositions.get(indexPos);
               originPos.set(originCompoundTag.method_10574("x"), originCompoundTag.method_10574("y"), originCompoundTag.method_10574("z"));
            }

            this.nextAvailableIndex = compound.method_10550("NextAvailableIndex");
         }
      }
   }

   public BoreheadContraptionEntity getMovedContraption() {
      return (BoreheadContraptionEntity)this.movedContraption;
   }

   public float handleAxisModification(class_2350 direction) {
      return direction.method_10171().method_10181();
   }

   public boolean isStalled() {
      return this.stalled || this.stalledRecoveryTimer > 0;
   }

   public void setStalled(boolean stalled) {
      this.stalled = stalled;
   }

   public boolean addExceptionToTooltip(List<class_2561> tooltip) {
      boolean original = super.addExceptionToTooltip(tooltip);
      if (!original && this.isStalled()) {
         if (!tooltip.isEmpty()) {
            tooltip.add(class_5244.field_39003);
         }

         OffroadLang.translate("exceptions.borehead_bearing.too_many_items").style(class_124.field_1065).forGoggles(tooltip);
         Arrays.stream(OffroadLang.translate("exceptions.borehead_bearing.too_many_items_description").component().getString().split("\n"))
            .forEach(l -> TooltipHelper.cutStringTextComponent(l, Palette.GRAY_AND_WHITE).forEach(c -> OffroadLang.builder().add(c).forGoggles(tooltip)));
         return true;
      } else {
         return original;
      }
   }
}
