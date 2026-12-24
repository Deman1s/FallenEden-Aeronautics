package dev.simulated_team.simulated.content.blocks.redstone.redstone_inductor;

import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.content.equipment.clipboard.ClipboardCloneable;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import com.simibubi.create.foundation.utility.CreateLang;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.createmod.catnip.math.AngleHelper;
import net.minecraft.class_1657;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_4587;
import net.minecraft.class_7225.class_7874;

public class RedstoneInductorBlockEntity extends SmartBlockEntity implements IHaveGoggleInformation, ClipboardCloneable {
   protected ScrollValueBehaviour inputDelay;
   int delayTicks;
   int outputSignal;
   LerpedFloat lerpedState = LerpedFloat.linear();

   public RedstoneInductorBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.delayTicks = 0;
      this.outputSignal = 0;
   }

   public void initialize() {
      super.initialize();
      this.updateSignal();
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      this.inputDelay = new RedstoneInductorValueBehaviour(
         CreateLang.translateDirect("logistics.redstone_interval", new Object[0]), this, new RedstoneInductorBlockEntity.RedstoneInductorValueBoxTransform()
      );
      this.inputDelay.between(0, 72000);
      this.inputDelay.value = 10;
      this.inputDelay.withFormatter(this::format);
      this.inputDelay.withCallback(this::inputDelayChanged);
      behaviours.add(this.inputDelay);
   }

   private void inputDelayChanged(Integer integer) {
      this.updateSignal();
   }

   public void updateSignal() {
      this.updateFacingBlock((RedstoneInductorBlock)this.method_11010().method_26204(), this.method_10997());
      this.notifyUpdate();
   }

   public void tick() {
      super.tick();
      if (this.field_11863 != null) {
         RedstoneInductorBlock block = (RedstoneInductorBlock)this.method_11010().method_26204();
         int backSignal = block.getBackSignal(this.field_11863, this.field_11867, this.method_11010());
         int tempPower = this.outputSignal;
         boolean powered = (Boolean)this.method_11010().method_11654(RedstoneInductorBlock.field_10911);
         if (!this.field_11863.field_9236) {
            if (tempPower == 0 && !powered) {
               this.delayTicks = 0;
            }

            if (this.inputDelay.getValue() != 0 && this.delayTicks >= this.inputDelay.getValue()) {
               this.delayTicks = 0;
               if (tempPower > backSignal) {
                  tempPower--;
               }

               if (tempPower < backSignal) {
                  tempPower++;
               }
            } else if (this.inputDelay.getValue() == 0 && this.delayTicks > 2) {
               this.delayTicks = 0;
               tempPower = backSignal;
            }

            this.delayTicks++;
            if (this.outputSignal != tempPower) {
               this.outputSignal = tempPower;
               this.updateFacingBlock(block, this.field_11863);
               this.sendData();
            }
         }

         if (this.field_11863.field_9236) {
            this.lerpedState.tickChaser();
         }
      }
   }

   private void updateFacingBlock(RedstoneInductorBlock block, class_1937 levelIn) {
      levelIn.method_8452(this.field_11867, block);
      levelIn.method_8452(
         this.field_11867.method_10093(((class_2350)this.method_11010().method_11654(RedstoneInductorBlock.field_11177)).method_10153()), block
      );
   }

   private String format(int value) {
      if (value == 0) {
         return class_2561.method_43471(
               "block.simulated.redstone_inductor." + (this.method_11010().method_11654(RedstoneInductorBlock.INVERTED) ? "invert" : "copy")
            )
            .getString();
      } else if (value <= 60) {
         return value + "t";
      } else {
         return value < 1200 ? value / 20 + "s" : value / 20 / 60 + "m";
      }
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      this.outputSignal = tag.method_10550("OutputSignal");
      this.delayTicks = tag.method_10550("DelayTicks");
      this.lerpedState.chase(this.outputSignal, 0.4, Chaser.EXP);
      super.read(tag, registries, clientPacket);
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      tag.method_10569("OutputSignal", this.outputSignal);
      tag.method_10569("DelayTicks", this.delayTicks);
      super.write(tag, registries, clientPacket);
   }

   public String getClipboardKey() {
      return "Block";
   }

   public boolean readFromClipboard(class_2487 tag, class_1657 player, class_2350 direction, boolean simulate) {
      if (!tag.method_10545("Inverted")) {
         return false;
      } else if (simulate) {
         return true;
      } else {
         class_2680 blockState = this.method_11010();
         if ((Boolean)blockState.method_11654(RedstoneInductorBlock.INVERTED) != tag.method_10577("Inverted")) {
            this.field_11863.method_8501(this.field_11867, (class_2680)blockState.method_28493(RedstoneInductorBlock.INVERTED));
         }

         return true;
      }
   }

   public boolean writeToClipboard(class_2487 tag, class_2350 direction) {
      tag.method_10556("Inverted", this.method_11010().method_28500(RedstoneInductorBlock.INVERTED).orElse(false));
      return true;
   }

   private static class RedstoneInductorValueBoxTransform extends ValueBoxTransform {
      public class_243 getLocalOffset(class_1936 var1, class_2338 var2, class_2680 var3) {
         return new class_243(0.5, 0.34375, 0.5);
      }

      public void rotate(class_1936 var1, class_2338 var2, class_2680 var3, class_4587 var4) {
         float var5 = AngleHelper.horizontalAngle((class_2350)var3.method_11654(class_2741.field_12481)) + 180.0F;
         ((PoseTransformStack)TransformStack.of(var4).rotateYDegrees(var5)).rotateXDegrees(90.0F);
      }

      public float getScale() {
         return 0.5F;
      }
   }
}
