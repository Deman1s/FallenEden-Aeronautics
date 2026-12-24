package dev.eriksonn.aeronautics.content.blocks.hot_air.hot_air_burner;

import com.google.common.collect.ImmutableList;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBoard;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsFormatter;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBehaviour.ValueSettings;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import dev.eriksonn.aeronautics.data.AeroLang;
import java.util.function.Supplier;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_5250;

public class HotAirBurnerValueBehaviour extends ScrollValueBehaviour {
   private static final class_5250 TITLE = AeroLang.translate("generic.hot_air").component();
   private int interval = 5;
   private Supplier<Integer> minSupplier;
   private Supplier<Integer> maxSupplier;

   public HotAirBurnerValueBehaviour(class_2561 label, SmartBlockEntity be, ValueBoxTransform slot) {
      super(label, be, slot);
   }

   private void updateInterval() {
      this.interval = (this.maxSupplier.get() - this.minSupplier.get() + 250) / 500;
      this.interval *= 5;
      this.interval = Math.max(1, this.interval);
   }

   public ValueSettingsBoard createBoard(class_1657 player, class_3965 hitResult) {
      this.updateInterval();
      return new ValueSettingsBoard(this.label, this.maxSupplier.get() / this.interval, 10, ImmutableList.of(TITLE), new ValueSettingsFormatter(this::format));
   }

   private class_5250 format(ValueSettings valueSettings) {
      this.updateInterval();
      int value = class_3532.method_15340(valueSettings.value() * this.interval, this.minSupplier.get(), this.maxSupplier.get());
      return AeroLang.translate("unit.meter_cubed", value).component();
   }

   public ValueSettings getValueSettings() {
      return new ValueSettings(0, this.value / this.interval);
   }

   public void setValueSettings(class_1657 player, ValueSettings valueSetting, boolean ctrlDown) {
      if (!valueSetting.equals(this.getValueSettings())) {
         this.playFeedbackSound(this);
      }

      this.updateInterval();
      this.setValue(valueSetting.value() * this.interval);
   }

   public ScrollValueBehaviour between(Supplier<Integer> min, Supplier<Integer> max) {
      this.minSupplier = min;
      this.maxSupplier = max;
      this.between(min.get(), max.get());
      return this;
   }

   public void setValue(int value) {
      value = class_3532.method_15340(value, this.minSupplier.get(), this.maxSupplier.get());
      if (value != this.value) {
         this.value = value;
         this.blockEntity.method_5431();
         this.blockEntity.sendData();
      }
   }

   public String getClipboardKey() {
      return "Hot Air";
   }
}
