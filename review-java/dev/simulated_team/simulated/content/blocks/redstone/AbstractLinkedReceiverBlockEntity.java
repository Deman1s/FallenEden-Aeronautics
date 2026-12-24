package dev.simulated_team.simulated.content.blocks.redstone;

import com.simibubi.create.Create;
import com.simibubi.create.content.redstone.link.IRedstoneLinkable;
import com.simibubi.create.content.redstone.link.LinkBehaviour;
import com.simibubi.create.content.redstone.link.RedstoneLinkBlock;
import com.simibubi.create.content.redstone.link.RedstoneLinkNetworkHandler.Frequency;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform.Dual;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.createmod.catnip.data.Couple;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3545;
import net.minecraft.class_7225.class_7874;
import org.apache.commons.lang3.tuple.Pair;
import org.joml.Vector3d;

public abstract class AbstractLinkedReceiverBlockEntity extends SmartBlockEntity {
   protected LinkBehaviour link;
   protected int lastCheckedStatus;
   public int receivedSignal;
   public double rawSignalValue;
   protected boolean receivedSignalChanged;

   public AbstractLinkedReceiverBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      this.createLink();
      behaviours.add(this.link);
   }

   protected void createLink() {
      Pair<ValueBoxTransform, ValueBoxTransform> slots = Dual.makeSlots(LinkedReceiverFrequencySlot::new);
      this.link = LinkBehaviour.receiver(this, slots, signal -> {});
   }

   public void setSignal(int power, double rawValue) {
      if (this.receivedSignal != power || rawValue != this.rawSignalValue) {
         this.receivedSignalChanged = true;
      }

      this.receivedSignal = power;
      this.rawSignalValue = rawValue;
   }

   public void tick() {
      super.tick();
      if (!this.field_11863.field_9236) {
         int networkStatus = Create.REDSTONE_LINK_NETWORK_HANDLER.globalPowerVersion.get();
         if (networkStatus != this.lastCheckedStatus) {
            this.lastCheckedStatus = networkStatus;
         }

         this.updateSignal();
         class_2680 blockState = this.method_11010();
         if (this.getReceivedSignal() > 0 != (Boolean)blockState.method_11654(RedstoneLinkBlock.POWERED)) {
            this.receivedSignalChanged = true;
            this.field_11863.method_8501(this.field_11867, (class_2680)blockState.method_28493(RedstoneLinkBlock.POWERED));
         }

         if (this.receivedSignalChanged) {
            class_2350 attachedFace = ((class_2350)blockState.method_11654(RedstoneLinkBlock.field_10927)).method_10153();
            class_2338 attachedPos = this.field_11867.method_10093(attachedFace);
            this.field_11863.method_8408(this.field_11867, this.field_11863.method_8320(this.field_11867).method_26204());
            this.field_11863.method_8408(attachedPos, this.field_11863.method_8320(attachedPos).method_26204());
            this.receivedSignalChanged = false;
         }
      }
   }

   public void updateSignal() {
      int newSignal = 0;
      double rawValue = 0.0;
      Map<Couple<Frequency>, Set<IRedstoneLinkable>> map = Create.REDSTONE_LINK_NETWORK_HANDLER.networksIn(this.field_11863);
      Couple<Frequency> freq = this.link.getNetworkKey();
      Set<IRedstoneLinkable> set = map.get(freq);
      if (set != null && !set.isEmpty()) {
         Vector3d currentPos = JOMLConversion.atCenterOf(this.method_11016());
         SubLevel subLevel = Sable.HELPER.getContaining(this);
         if (subLevel != null) {
            subLevel.logicalPose().transformPosition(currentPos);
         }

         for (IRedstoneLinkable link : set) {
            if (link.getTransmittedStrength() > 0) {
               Vector3d targetPos = JOMLConversion.atCenterOf(link.getLocation());
               SubLevel targetWs = Sable.HELPER.getContaining(this.field_11863, link.getLocation());
               if (targetWs != null) {
                  targetWs.logicalPose().transformPosition(targetPos);
               }

               Vector3d relativePos = targetPos.sub(currentPos);
               if (subLevel != null) {
                  subLevel.logicalPose().transformNormalInverse(relativePos);
               }

               class_3545<Integer, Double> signal = this.getSignalFromLink(JOMLConversion.toMojang(relativePos), link.getTransmittedStrength());
               if ((Integer)signal.method_15442() > newSignal) {
                  newSignal = (Integer)signal.method_15442();
                  rawValue = (Double)signal.method_15441();
               }
            }
         }
      }

      this.setSignal(newSignal, rawValue);
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   public void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      compound.method_10569("Receive", this.getReceivedSignal());
      compound.method_10549("ReceivedValue", this.rawSignalValue);
      compound.method_10556("ReceivedChanged", this.receivedSignalChanged);
      super.write(compound, registries, clientPacket);
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.read(compound, registries, clientPacket);
      this.receivedSignal = compound.method_10550("Receive");
      this.rawSignalValue = compound.method_10574("ReceivedValue");
      this.receivedSignalChanged = compound.method_10577("ReceivedChanged");
   }

   public int getReceivedSignal() {
      return this.receivedSignal;
   }

   public Couple<Frequency> getFrequency() {
      return this.link.getNetworkKey();
   }

   public abstract class_3545<Integer, Double> getSignalFromLink(class_243 var1, int var2);

   public void remove() {
      super.remove();
      class_2350 attachedFace = ((class_2350)this.method_11010().method_11654(RedstoneLinkBlock.field_10927)).method_10153();
      class_2338 attachedPos = this.field_11867.method_10093(attachedFace);
      this.field_11863.method_8408(this.field_11867, this.field_11863.method_8320(this.field_11867).method_26204());
      this.field_11863.method_8408(attachedPos, this.field_11863.method_8320(attachedPos).method_26204());
   }
}
