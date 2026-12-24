package dev.simulated_team.simulated.content.blocks.redstone.redstone_inductor;

import com.simibubi.create.content.redstone.diodes.BrassDiodeScrollValueBehaviour;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBoard;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBehaviour.ValueSettings;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_2350;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_5250;

public class RedstoneInductorValueBehaviour extends BrassDiodeScrollValueBehaviour {
   public RedstoneInductorValueBehaviour(class_2561 label, SmartBlockEntity be, ValueBoxTransform slot) {
      super(label, be, slot);
   }

   public ValueSettingsBoard createBoard(class_1657 player, class_3965 hitResult) {
      return super.createBoard(player, hitResult);
   }

   public void onShortInteract(class_1657 player, class_1268 hand, class_2350 side) {
      this.onShortInteract(player, hand, side, null);
   }

   public void onShortInteract(class_1657 player, class_1268 hand, class_2350 side, class_3965 hitResult) {
      class_2680 blockState = this.blockEntity.method_11010();
      if (blockState.method_26204() instanceof RedstoneInductorBlock bdb) {
         bdb.toggle(this.getWorld(), this.getPos(), blockState, player, hand);
      }
   }

   public void setValueSettings(class_1657 player, ValueSettings valueSetting, boolean ctrlHeld) {
      int value = valueSetting.value();

      int multiplier = switch (valueSetting.row()) {
         case 0 -> 1;
         case 1 -> 20;
         default -> 1200;
      };
      if (!valueSetting.equals(this.getValueSettings())) {
         this.playFeedbackSound(this);
      }

      int clampingValue = valueSetting.row() == 0 ? 0 : 1;
      this.setValue(Math.max(clampingValue, Math.max(clampingValue, value) * multiplier));
   }

   public class_5250 formatSettings(ValueSettings settings) {
      class_2680 blockState = this.blockEntity.method_11010();
      Boolean inverted = (Boolean)blockState.method_11654(RedstoneInductorBlock.INVERTED);
      int row = settings.row();
      int column = settings.value();
      if (row == 0 && column == 0) {
         return class_2561.method_43471("block.simulated.redstone_inductor." + (inverted ? "invert" : "copy"));
      } else {
         return class_2561.method_43470(switch (settings.row()) {
            case 1 -> "0:" + (column < 10 ? "0" : "") + column;
            case 2 -> column + ":00";
            default -> column + "t";
         });
      }
   }
}
