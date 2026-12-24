package dev.simulated_team.simulated.content.blocks.redstone.redstone_accumulator;

import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.content.equipment.clipboard.ClipboardCloneable;
import com.simibubi.create.content.redstone.diodes.BrassDiodeScrollValueBehaviour;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour.StepContext;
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
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_7225.class_7874;

public class RedstoneAccumulatorBlockEntity extends SmartBlockEntity implements IHaveGoggleInformation, ClipboardCloneable {
   protected ScrollValueBehaviour inputDelay;
   protected int delayTicks;
   protected int outputSignal;
   protected LerpedFloat lerpedState = LerpedFloat.linear();

   public RedstoneAccumulatorBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.delayTicks = 0;
      this.outputSignal = 0;
   }

   public void initialize() {
      super.initialize();
      this.updateSignal();
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      this.inputDelay = new BrassDiodeScrollValueBehaviour(
         class_2561.method_43471("block.simulated.redstone_accumulator.input_delay"),
         this,
         new RedstoneAccumulatorBlockEntity.RedstoneAccumulatorValueBoxTransform()
      );
      this.inputDelay.between(2, 72000);
      this.inputDelay.value = 10;
      this.inputDelay.withFormatter(this::format);
      this.inputDelay.withCallback(this::inputDelayChanged);
      behaviours.add(this.inputDelay);
   }

   public void tick() {
      super.tick();
      if (this.field_11863 != null) {
         class_2350 facing = (class_2350)this.method_11010().method_11654(RedstoneAccumulatorBlock.field_11177);
         boolean backSignal = (Boolean)this.method_11010().method_11654(RedstoneAccumulatorBlock.field_10911);
         boolean sideSignal = (Boolean)this.method_11010().method_11654(RedstoneAccumulatorBlock.SIDE_POWERED);
         if (!backSignal || !sideSignal) {
            if (!backSignal && !sideSignal) {
               this.delayTicks = 0;
            }

            int tempSignal = this.outputSignal;
            if (this.delayTicks == this.inputDelay.value) {
               if (backSignal) {
                  tempSignal++;
                  this.delayTicks = 0;
               } else if (sideSignal) {
                  tempSignal--;
                  this.delayTicks = 0;
               }

               if (tempSignal != this.outputSignal) {
                  this.setOutputSignal(tempSignal);
               }
            } else {
               this.delayTicks = Math.min(this.delayTicks + 1, this.inputDelay.value);
               this.field_11863.method_8452(this.field_11867, this.method_11010().method_26204());
               this.field_11863.method_8452(this.field_11867.method_10093(facing), this.method_11010().method_26204());
            }

            if (this.field_11863.field_9236) {
               this.lerpedState.tickChaser();
            }

            this.lerpedState.chase(this.outputSignal, 0.4, Chaser.EXP);
         }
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

   private void inputDelayChanged(Integer integer) {
      this.sendData();
   }

   public void updateSignal() {
      this.sendData();
   }

   public void setOutputSignal(int output) {
      boolean update = output != this.outputSignal;
      this.outputSignal = class_3532.method_15340(output, 0, 15);
      if (update) {
         this.updateFacingBlock(this.method_11010().method_26204(), this.field_11863);
      }
   }

   private void updateFacingBlock(class_2248 block, class_1937 levelIn) {
      levelIn.method_8452(this.field_11867, block);
      levelIn.method_8452(
         this.field_11867.method_10093(((class_2350)this.method_11010().method_11654(RedstoneAccumulatorBlock.field_11177)).method_10153()), block
      );
   }

   private int step(StepContext context) {
      int value = context.currentValue;
      if (!context.forward) {
         value--;
      }

      if (value < 20) {
         return 1;
      } else {
         return value < 1200 ? 20 : 1200;
      }
   }

   private String format(int value) {
      if (value < 20) {
         return value + "t";
      } else {
         return value < 1200 ? value / 20 + "s" : value / 20 / 60 + "m";
      }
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
         if ((Boolean)blockState.method_11654(RedstoneAccumulatorBlock.INVERTED) != tag.method_10577("Inverted")) {
            this.field_11863.method_8501(this.field_11867, (class_2680)blockState.method_28493(RedstoneAccumulatorBlock.INVERTED));
         }

         return true;
      }
   }

   public boolean writeToClipboard(class_2487 tag, class_2350 direction) {
      tag.method_10556("Inverted", this.method_11010().method_28500(RedstoneAccumulatorBlock.INVERTED).orElse(false));
      return true;
   }

   private static class RedstoneAccumulatorValueBoxTransform extends ValueBoxTransform {
      public class_243 getLocalOffset(class_1936 var1, class_2338 var2, class_2680 var3) {
         return new class_243(0.5, 0.4125F, 0.5);
      }

      public void rotate(class_1936 var1, class_2338 var2, class_2680 var3, class_4587 var4) {
         float var5 = AngleHelper.horizontalAngle((class_2350)var3.method_11654(RedstoneAccumulatorBlock.field_11177)) + 180.0F;
         ((PoseTransformStack)TransformStack.of(var4).rotateYDegrees(var5)).rotateXDegrees(90.0F);
      }
   }
}
