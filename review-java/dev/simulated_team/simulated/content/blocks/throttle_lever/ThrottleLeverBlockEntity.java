package dev.simulated_team.simulated.content.blocks.throttle_lever;

import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.utility.CreateLang;
import dev.simulated_team.simulated.content.blocks.behaviour.HoldTipBehaviour;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimClickInteractions;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import net.minecraft.class_7225.class_7874;

public class ThrottleLeverBlockEntity extends SmartBlockEntity implements IHaveGoggleInformation {
   protected int state = 0;
   protected int lastChange;
   protected LerpedFloat clientAngle;
   public final LerpedFloat clientPressedLerp = LerpedFloat.linear().chase(0.0, 0.45, Chaser.EXP);
   private static final class_5250 HOLD_TIP = SimLang.translate("gui.hold_tip.hold_to_adjust").component();

   public ThrottleLeverBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.clientAngle = LerpedFloat.linear();
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   public void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      compound.method_10569("State", this.state);
      compound.method_10569("ChangeTimer", this.lastChange);
      super.write(compound, registries, clientPacket);
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      this.state = compound.method_10550("State");
      this.lastChange = compound.method_10550("ChangeTimer");
      this.clientAngle.chase(this.method_11010().method_11654(ThrottleLeverBlock.INVERTED) ? 15 - this.state : this.state, 0.5, Chaser.EXP);
      super.read(compound, registries, clientPacket);
   }

   public void tick() {
      super.tick();
      if (this.lastChange > 0) {
         this.lastChange--;
         if (this.lastChange == 0) {
            this.updateOutput();
         }
      }

      if (this.field_11863.field_9236) {
         this.clientAngle.tickChaser();
         boolean pressed = SimClickInteractions.THROTTLE_LEVER_MANAGER.isBlockActive(this.method_11016());
         this.clientPressedLerp.updateChaseTarget(pressed ? 1.0F : 0.0F);
         this.clientPressedLerp.tickChaser();
         ThrottleLeverClientGripHandler.tickGrip(this);
      }
   }

   public void initialize() {
      super.initialize();
   }

   private void updateOutput() {
      ThrottleLeverBlock.updateNeighbors(this.method_11010(), this.field_11863, this.field_11867);
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      behaviours.add(new HoldTipBehaviour(this, HOLD_TIP));
   }

   public void changeState(boolean back) {
      int prevState = this.state;
      this.state += back ? -1 : 1;
      this.state = class_3532.method_15340(this.state, 0, 15);
      if (prevState != this.state) {
         this.lastChange = 15;
      }

      this.sendData();
   }

   public boolean addToGoggleTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      CreateLang.builder().add(CreateLang.translateDirect("tooltip.analogStrength", new Object[]{this.state})).forGoggles(tooltip);
      return true;
   }

   public class_238 getRenderBoundingBox() {
      return class_238.method_30048(this.method_11016().method_46558(), 1.5, 1.5, 1.5);
   }

   public int getState() {
      return this.state;
   }

   public void setSignal(int signal) {
      this.state = this.method_11010().method_11654(ThrottleLeverBlock.INVERTED) ? 15 - signal : signal;
      this.lastChange = 2;
      this.field_11863.method_8396(null, this.method_11016(), class_3417.field_14962, class_3419.field_15245, 0.2F, 0.25F + (signal + 5) / 15.0F * 0.5F);
      this.sendData();
   }
}
