package dev.simulated_team.simulated.content.blocks.rope.rope_winch;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.redstone.thresholdSwitch.ThresholdSwitchObservable;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.config.server.blocks.SimBlockConfigs;
import dev.simulated_team.simulated.content.blocks.rope.RopeStrandHolderBehavior;
import dev.simulated_team.simulated.content.blocks.rope.RopeStrandHolderBlockEntity;
import dev.simulated_team.simulated.content.blocks.rope.strand.client.ClientRopeStrand;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.ServerRopeStrand;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import net.createmod.catnip.animation.LerpedFloat;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import net.minecraft.class_7225.class_7874;
import org.joml.Vector3d;

public class RopeWinchBlockEntity extends KineticBlockEntity implements RopeStrandHolderBlockEntity, ThresholdSwitchObservable {
   private RopeStrandHolderBehavior ropeHolder;
   private int stretchTimer = 0;
   private boolean stretched;
   private boolean stretchedLastTick;
   protected LerpedFloat clientAngle = LerpedFloat.linear();

   public float getPercent() {
      int range = this.getMaxValue() - this.getMinValue();
      return range <= 0 ? 0.0F : 100.0F * (this.getCurrentValue() - this.getMinValue()) / range;
   }

   public RopeWinchBlockEntity(class_2591<?> typeIn, class_2338 pos, class_2680 state) {
      super(typeIn, pos, state);
   }

   public RopeStrandHolderBehavior getRopeHolder() {
      return this.ropeHolder;
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      super.addBehaviours(behaviours);
      behaviours.add(this.ropeHolder = new RopeStrandHolderBehavior(this));
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.read(compound, registries, clientPacket);
   }

   protected void write(class_2487 compound, boolean clientPacket) {
      this.write(compound, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.write(compound, registries, clientPacket);
   }

   public void tick() {
      super.tick();
      ServerRopeStrand strand = this.ropeHolder.getOwnedStrand();
      boolean hasRope = strand != null;
      if (this.field_11863.field_9236) {
         this.invalidateRenderBoundingBox();
         this.clientAngle.setValue(this.clientAngle.getValue() + this.getMovementSpeed());
      }

      if (!this.field_11863.field_9236 && hasRope && this.ropeHolder.ownsRope()) {
         this.updateRopeStrandExtension(strand);
      }

      if (this.stretchTimer > 0) {
         this.stretchTimer--;
      }
   }

   private void updateRopeStrandExtension(ServerRopeStrand strand) {
      SimBlockConfigs config = SimConfigService.INSTANCE.server().blocks;
      float movementSpeed = this.getMovementSpeed();
      double desiredExtension = strand.getExtension() + (strand.getPoints().size() - 2) * 1.0;
      double currentExtension = strand.getCurrentExtension();
      this.stretched = currentExtension > desiredExtension * (1.0 + (Double)config.maxRopeStretchAllowed.get() / 100.0);
      if (this.stretched) {
         if (!this.stretchedLastTick) {
            this.effects.triggerOverStressedEffect();
         }

         if (this.stretchTimer == 0) {
            this.stretchTimer = this.field_11863.field_9229.method_39332(100, 300);
            this.field_11863
               .method_8396(
                  null,
                  this.method_11016(),
                  SimSoundEvents.ROPE_WINCH_STRETCH.event(),
                  class_3419.field_15245,
                  0.1F,
                  0.8F + this.field_11863.field_9229.method_43057() * 0.2F
               );
         }

         movementSpeed = Math.max(0.0F, movementSpeed);
      }

      this.stretchedLastTick = this.stretched;
      if (currentExtension > (Double)config.maxRopeRange.get()) {
         movementSpeed = Math.min(0.0F, movementSpeed);
      }

      double extension = strand.getExtension();
      extension += movementSpeed;
      int minPointCount = 2;
      if (extension < 1.0 && strand.getPoints().size() == 2) {
         extension = 1.0;
      } else {
         while (extension < 0.0) {
            strand.removeFirstPoint();
            if (++extension < 1.0 && strand.getPoints().size() == 2) {
               extension = 1.0;
               break;
            }
         }

         while (extension > 1.0) {
            Vector3d point = JOMLConversion.toJOML(Sable.HELPER.projectOutOfSubLevel(this.field_11863, this.ropeHolder.getAttachmentPoint()));
            strand.addPoint(point);
            extension--;
         }

         if (extension < 1.0 && strand.getPoints().size() <= 2) {
            extension = 1.0;
         }
      }

      strand.updateFirstSegmentExtension(extension);
   }

   public class_238 getRenderBoundingBox() {
      ClientRopeStrand rope = this.ropeHolder.getClientStrand();
      if (rope != null && this.ropeHolder.ownsRope()) {
         class_238 bounds = rope.getBounds();
         return bounds == null ? super.getRenderBoundingBox() : bounds.method_1014(3.0);
      } else {
         return super.getRenderBoundingBox();
      }
   }

   public float getMovementSpeed() {
      return class_3532.method_15363(convertToLinear(this.getSpeed()), -0.49F, 0.49F);
   }

   @Override
   public RopeStrandHolderBehavior getBehavior() {
      return this.ropeHolder;
   }

   @Override
   public class_243 getAttachmentPoint(class_2338 pos, class_2680 state) {
      return pos.method_46558();
   }

   public int getMaxValue() {
      return (int)SimConfigService.INSTANCE.server().blocks.maxRopeRange.getF();
   }

   public int getMinValue() {
      return 0;
   }

   public int getCurrentValue() {
      ServerRopeStrand strand = this.ropeHolder.getOwnedStrand();
      return strand != null ? (int)strand.getCurrentExtension() : 0;
   }

   public class_5250 format(int value) {
      return SimLang.translate("gui.threshold_switch.rope_winch_length", value).component();
   }
}
