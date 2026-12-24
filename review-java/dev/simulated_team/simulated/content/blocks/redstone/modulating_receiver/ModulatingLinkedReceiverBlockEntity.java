package dev.simulated_team.simulated.content.blocks.redstone.modulating_receiver;

import com.simibubi.create.content.equipment.clipboard.ClipboardCloneable;
import dev.simulated_team.simulated.content.blocks.redstone.AbstractLinkedReceiverBlockEntity;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3545;
import net.minecraft.class_7225.class_7874;

public class ModulatingLinkedReceiverBlockEntity extends AbstractLinkedReceiverBlockEntity implements ClipboardCloneable {
   public static int RANGE_LIMIT = 256;
   public int minRange;
   public int maxRange;
   private double distanceToClosest = 0.0;
   private double oldDistanceToClosest = 0.0;
   private double clientDistance = 0.0;
   private double clientOldDistance = 0.0;

   public ModulatingLinkedReceiverBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.minRange = 8;
      this.maxRange = 64;
      this.setLazyTickRate(20);
   }

   public void lazyTick() {
      super.lazyTick();
      if (this.distanceToClosest != this.oldDistanceToClosest) {
         this.sendData();
      }
   }

   @Override
   public void tick() {
      super.tick();
      if (this.field_11863.method_8608()) {
         if (this.clientDistance == 0.0 && this.distanceToClosest != 0.0) {
            this.clientDistance = this.distanceToClosest;
            this.clientOldDistance = this.distanceToClosest;
         } else {
            double targetDelta = (this.distanceToClosest - this.clientDistance) / this.lazyTickRate;
            double delta = Math.min(Math.abs(this.distanceToClosest - this.clientDistance), Math.abs(targetDelta));
            double sign = class_3532.method_17822(targetDelta);
            this.clientOldDistance = this.clientDistance;
            this.clientDistance += delta * sign;
         }
      }
   }

   public double getClientDistance(float pt) {
      return class_3532.method_16436(pt, this.clientOldDistance, this.clientDistance);
   }

   @Override
   public void updateSignal() {
      this.oldDistanceToClosest = this.distanceToClosest;
      this.distanceToClosest = RANGE_LIMIT;
      super.updateSignal();
   }

   @Override
   public class_3545<Integer, Double> getSignalFromLink(class_243 relativePosition, int transmittedStrength) {
      double distance = relativePosition.method_1033();
      if (this.distanceToClosest > distance) {
         this.distanceToClosest = distance;
      }

      if (distance > this.maxRange) {
         return new class_3545(0, 0.0);
      } else if (this.minRange == this.maxRange) {
         return new class_3545(transmittedStrength, distance);
      } else {
         double strengthScalar = Math.clamp((distance - this.maxRange) / (this.minRange - this.maxRange), 0.0, 1.0);
         return new class_3545((int)Math.ceil(strengthScalar * transmittedStrength), distance);
      }
   }

   @Override
   public void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      compound.method_10569("MinRange", this.minRange);
      compound.method_10569("MaxRange", this.maxRange);
      compound.method_10549("DistanceToClosest", this.distanceToClosest);
      super.write(compound, registries, clientPacket);
   }

   @Override
   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      this.distanceToClosest = compound.method_10574("DistanceToClosest");
      if (!clientPacket || !(class_310.method_1551().field_1755 instanceof ModulatingLinkedReceiverScreen screen && screen.isThisBlock(this.method_11016()))) {
         this.minRange = compound.method_10550("MinRange");
         this.maxRange = compound.method_10550("MaxRange");
      }

      super.read(compound, registries, clientPacket);
   }

   public String getClipboardKey() {
      return "LinkRange";
   }

   public boolean writeToClipboard(class_2487 tag, class_2350 direction) {
      tag.method_10569("minRange", this.minRange);
      tag.method_10569("maxRange", this.maxRange);
      return true;
   }

   public boolean readFromClipboard(class_2487 tag, class_1657 player, class_2350 direction, boolean simulate) {
      if (!tag.method_10545("minRange")) {
         return false;
      } else if (simulate) {
         return true;
      } else {
         this.minRange = tag.method_10550("minRange");
         this.maxRange = tag.method_10550("maxRange");
         this.sendData();
         return true;
      }
   }

   public double getDistanceToClosest() {
      return this.distanceToClosest;
   }
}
