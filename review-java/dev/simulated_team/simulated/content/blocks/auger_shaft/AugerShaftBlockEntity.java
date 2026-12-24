package dev.simulated_team.simulated.content.blocks.auger_shaft;

import com.simibubi.create.content.kinetics.base.KineticBlock;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.base.KineticEffectHandler;
import com.simibubi.create.content.kinetics.base.IRotate.SpeedLevel;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkBlock;
import com.simibubi.create.content.redstone.displayLink.source.ItemThroughputDisplaySource;
import com.simibubi.create.foundation.utility.CreateLang;
import dev.ryanhcode.sable.util.LevelAccelerator;
import dev.simulated_team.simulated.content.blocks.auger_shaft.auger_groups.AugerDistributor;
import dev.simulated_team.simulated.content.particle.AugerIndicatorParticleData;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.multiloader.inventory.ContainerSlot;
import dev.simulated_team.simulated.multiloader.inventory.InventoryLoaderWrapper;
import dev.simulated_team.simulated.multiloader.inventory.ItemInfoWrapper;
import dev.simulated_team.simulated.service.SimInventoryService;
import dev.simulated_team.simulated.util.Observable;
import dev.simulated_team.simulated.util.SimDirectionUtil;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_124;
import net.minecraft.class_1264;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3532;
import net.minecraft.class_3829;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.ApiStatus.Internal;

public class AugerShaftBlockEntity extends KineticBlockEntity implements ItemReciever, Observable, class_3829 {
   private static final float MAX_AUGER_SPEED_TICKS = 8.0F;
   private LevelAccelerator accelerator;
   private AugerDistributor attachedGroup;
   public AugerActorInventory actorInventory;
   public AugerInventory inventory;
   private final LerpedFloat updateTracker = LerpedFloat.linear();
   public int intDirection;
   public class_2350 flowDirection;
   @Internal
   public boolean beingWrenched;
   private int itemsMoved;
   private boolean maxSpeed;
   private boolean observed = false;
   private int particleCooldown = 100;

   public AugerShaftBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.inventory = new AugerInventory(this);
      this.actorInventory = new AugerActorInventory(this, 8);
      this.setLazyTickRate(20);
      this.updateTracker.chase(1.0, 0.0, Chaser.LINEAR);
      this.effects = new AugerShaftBlockEntity.AugerKineticEffectHandler(this);
   }

   public void tick() {
      assert this.field_11863 != null;

      if (this.accelerator == null) {
         this.accelerator = new LevelAccelerator(this.field_11863);
      }

      this.intDirection = class_3532.method_17822(this.getSpeed());
      this.flowDirection = class_2350.method_10156(
         this.intDirection == 1 ? class_2352.field_11056 : class_2352.field_11060, (class_2351)this.method_11010().method_11654(AugerShaftBlock.AXIS)
      );
      super.tick();
      this.handleUpdateTracking();
      this.accelerator.clearCache();
      if (this.field_11863.field_9236) {
         this.particleCooldown--;
         if (this.observed && this.particleCooldown < 0) {
            this.particleCooldown = 100;
            this.effects.spawnRotationIndicators();
         }

         this.observed = false;
      }
   }

   private void handleUpdateTracking() {
      assert this.field_11863 != null;

      if (this.getSpeed() == 0.0F) {
         this.resetUpdateTracker();
      } else {
         if (this.inventory.method_5442()) {
            if (!this.field_11863.field_9236) {
               this.extract();
            }

            if (this.inventory.method_5442()) {
               this.resetUpdateTracker();
               return;
            }
         }

         this.updateTracker.chase(1.0, this.getItemSpeed(), Chaser.LINEAR);
         this.updateTracker.tickChaser();
         if (this.updateTracker.settled()) {
            this.handleItemPassed();
            this.resetUpdateTracker();
         }
      }
   }

   private void extract() {
      assert this.field_11863 != null;

      if (!this.actorInventory.method_5442()) {
         ContainerSlot largestSlot = null;

         for (ContainerSlot populatedSlot : this.actorInventory.getPopulatedSlots()) {
            if (largestSlot == null || largestSlot.getStack().method_7947() < populatedSlot.getStack().method_7947()) {
               largestSlot = populatedSlot;
            }
         }

         if (largestSlot != null) {
            class_1799 extracted = this.actorInventory.extractSlot(largestSlot.getIndex(), largestSlot.getStack().method_7947(), false);
            this.inventory.insertSlot(extracted, 0, false);
         }
      }

      if (this.inventory.method_5442()) {
         class_2350 antiFlowDir = this.flowDirection.method_10153();
         class_2338 antiFlowPos = this.field_11867.method_10093(antiFlowDir);
         if (!(this.accelerator.method_8320(antiFlowPos).method_26204() instanceof AugerShaftBlock)) {
            InventoryLoaderWrapper wrapped = SimInventoryService.INSTANCE.getInventory(this.field_11863.method_8321(antiFlowPos), antiFlowDir);
            if (wrapped != null) {
               class_1799 extracted = wrapped.extractAny(16, true, false);
               if (!extracted.method_7960()) {
                  this.inventory.insertSlot(wrapped.extractAny(16, false, false), 0, false);
               }
            }
         }
      }
   }

   private void handleItemPassed() {
      assert this.field_11863 != null && !this.field_11863.field_9236;

      if (this.field_11863.method_8321(this.field_11867.method_10093(this.flowDirection)) instanceof AugerShaftBlockEntity abe) {
         int beforeCount = this.inventory.method_5438(0).method_7947();
         this.inventory.slot.setStack(abe.inventory.insertSlot(this.inventory.slot.getStack(), 0, false));
         int totalMoved = beforeCount - this.inventory.slot.getStack().method_7947();
         this.itemsMoved += totalMoved;
         if (totalMoved != 0) {
            this.notifyUpdate();
         }
      }
   }

   private float getItemSpeed() {
      float totalTicks = 8.0F / (Math.abs(this.getSpeed()) / 256.0F);
      this.maxSpeed = totalTicks == 8.0F;
      return 1.0F / totalTicks;
   }

   private void resetUpdateTracker() {
      this.updateTracker.startWithValue(0.0);
   }

   public void lazyTick() {
      super.lazyTick();
      if (!this.field_11863.field_9236 && this.getSpeed() != 0.0F) {
         this.refreshActors();
      }

      if (!this.field_11863.field_9236) {
         DisplayLinkBlock.sendToGatherers(
            this.field_11863, this.method_11016(), (dlbe, a) -> a.itemReceived(dlbe, this.itemsMoved), ItemThroughputDisplaySource.class
         );
         this.itemsMoved = 0;
      }

      if (this.field_11863.field_9236 && this.maxSpeed && this.itemsMoved > 0) {
         this.sendObserved(this.method_11016());
      }
   }

   private void refreshActors() {
      class_2350 dir = this.flowDirection.method_10153();
      class_2351 axis = dir.method_10166();
      class_2338 relPos = this.method_11016().method_10093(dir);
      if (this.accelerator.method_8320(relPos).method_31709()) {
         if (this.field_11863.method_8321(relPos) instanceof BlockHarvester harvester) {
            if (this.attachedGroup != null) {
               this.attachedGroup.removeReceiver(this);
            }

            AugerDistributor distributor = harvester.simulated$getAssociatedDistributor();
            if (distributor != null) {
               this.attachedGroup = distributor;
               this.attachedGroup.addReceiver(this);
            } else {
               this.attachedGroup = new AugerDistributor();
               this.attachedGroup.addReceiver(this);
            }
         }

         if (this.attachedGroup != null) {
            this.attachedGroup.gatherAndAssociateHarvesters(SimDirectionUtil.getSurroundingDirections(axis), relPos, this.method_10997(), this.accelerator);
         }
      }
   }

   public void destroy() {
      super.destroy();
      if (!this.field_11863.field_9236 && !this.beingWrenched) {
         class_1264.method_5451(this.field_11863, this.field_11867, this.inventory);
         this.inventory.method_5448();
         this.actorInventory.clearAndDropContents(this.field_11863, this.field_11867);
         this.resetUpdateTracker();
      }
   }

   protected void write(class_2487 compound, boolean clientPacket) {
      this.write(compound, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.write(compound, registries, clientPacket);
      compound.method_10566("Inventory", this.inventory.write(registries));
      compound.method_10566("ActorInventory", this.actorInventory.write(registries));
      if (!clientPacket) {
         compound.method_10548("Progress", this.updateTracker.getValue());
      }
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.read(compound, registries, clientPacket);
      this.inventory.read(registries, compound.method_10562("Inventory"));
      this.actorInventory.read(registries, compound.method_10562("ActorInventory"));
      if (!clientPacket) {
         this.updateTracker.setValue(compound.method_10583("Progress"));
      }
   }

   public AugerInventory getInventory() {
      return this.inventory;
   }

   public boolean addToGoggleTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      boolean added = super.addToGoggleTooltip(tooltip, isPlayerSneaking);
      if (this.getSpeed() > 0.0F) {
         float perTickSpeed = this.getItemSpeed();
         float perSecondSpeed = perTickSpeed * 20.0F;
         SimLang.translate("auger_shaft.item_flow", Math.floor(perSecondSpeed * 100.0F) / 100.0).style(class_124.field_1054).forGoggles(tooltip);
         added = true;
      }

      int actorItems = this.actorInventory.storedItemCount;
      if (actorItems > 0) {
         SimLang.translate("auger_shaft.actor_items", actorItems).style(class_124.field_1080).forGoggles(tooltip);
         added = true;
      }

      int count = this.inventory.slot.getStack().method_7947();
      if (count > 0) {
         CreateLang.translate("tooltip.chute.contains", new Object[]{class_2561.method_43471(this.inventory.slot.getStack().method_7922()).getString(), count})
            .style(class_124.field_1060)
            .forGoggles(tooltip);
         added = true;
      }

      this.observed = true;
      return added;
   }

   @Override
   public class_1799 onRecieveItem(class_1799 item, class_2338 fromPos) {
      if (this.isSpeedRequirementFulfilled() && !this.isOverStressed()) {
         ItemInfoWrapper info = ItemInfoWrapper.generateFromStack(item);
         long amountInserted = this.actorInventory.insertGeneral(info, item.method_7947(), true);
         if (amountInserted > 0L) {
            this.actorInventory.insertGeneral(info, item.method_7947(), false);
            item = item.method_7972();
            item.method_7934((int)amountInserted);
            return item;
         } else {
            return item;
         }
      } else {
         return item;
      }
   }

   @Override
   public boolean removed() {
      return this.method_11015();
   }

   @Override
   public boolean isActive() {
      return this.getSpeed() != 0.0F;
   }

   public void method_5448() {
      this.inventory.method_5448();
      this.actorInventory.method_5448();
   }

   public class AugerKineticEffectHandler extends KineticEffectHandler {
      public AugerKineticEffectHandler(final KineticBlockEntity kte) {
         super(kte);
      }

      public void spawnRotationIndicators() {
         AugerShaftBlockEntity auger = AugerShaftBlockEntity.this;
         float speed = auger.getSpeed();
         if (speed != 0.0F) {
            class_2680 state = auger.method_11010();
            if (state.method_26204() instanceof KineticBlock kb) {
               float radius1 = kb.getParticleInitialRadius();
               float radius2 = kb.getParticleTargetRadius();
               class_2350 direction = auger.flowDirection;
               class_2338 pos = auger.method_11016();
               class_1937 level = auger.method_10997();
               if (direction != null && auger.speed != 0.0F && level != null) {
                  class_243 vec = VecHelper.getCenterOf(pos);
                  SpeedLevel speedLevel = SpeedLevel.of(speed);
                  int color = speedLevel.getColor();
                  int particleSpeed = speedLevel.getParticleSpeed();
                  particleSpeed *= (int)Math.signum(speed);

                  for (int i = 0; i < 3; i++) {
                     AugerIndicatorParticleData particleData = new AugerIndicatorParticleData(color, particleSpeed, radius1, radius2, i / 3.0F, 10, direction);
                     if (level instanceof class_3218 serverLevel) {
                        serverLevel.method_14199(particleData, vec.field_1352, vec.field_1351, vec.field_1350, 20, 0.0, 0.0, 0.0, 1.0);
                     } else {
                        for (int j = 0; j < 20; j++) {
                           level.method_8406(particleData, vec.field_1352, vec.field_1351, vec.field_1350, 0.0, 0.0, 0.0);
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
