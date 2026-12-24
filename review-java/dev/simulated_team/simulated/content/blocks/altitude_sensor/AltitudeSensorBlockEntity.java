package dev.simulated_team.simulated.content.blocks.altitude_sensor;

import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.content.equipment.clipboard.ClipboardCloneable;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysicsData;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.util.Observable;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_7225.class_7874;
import org.joml.Vector3d;

public class AltitudeSensorBlockEntity extends SmartBlockEntity implements IHaveGoggleInformation, Observable, ClipboardCloneable {
   public float highSignal = 1.0F;
   public float lowSignal = 0.0F;
   public int signal = 0;
   public int tickCount = 0;
   public float visualHeight = 0.0F;
   public float previousVisualHeight = 0.0F;
   public boolean updateVisualHeight = true;

   public AltitudeSensorBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   public int getSignal() {
      return Math.round(this.getValue() * 15.0F);
   }

   public float getValue() {
      float y = this.getNormalHeight();
      float value = (y - this.lowSignal) / (this.highSignal - this.lowSignal);
      return class_3532.method_15363(value, 0.0F, 1.0F);
   }

   public float getWorldHeight() {
      Vector3d pos = Sable.HELPER.projectOutOfSubLevel(this.method_10997(), JOMLConversion.atCenterOf(this.method_11016()));
      return (float)pos.y;
   }

   public float getNormalHeight() {
      return this.toNormalHeight(this.getWorldHeight());
   }

   public float toWorldHeight(float normalHeight) {
      return class_3532.method_37959(normalHeight, 0.0F, 1.0F, this.method_10997().method_31607(), this.method_10997().method_31600());
   }

   public float toNormalHeight(float worldHeight) {
      return class_3532.method_37959(worldHeight, this.method_10997().method_31607(), this.method_10997().method_31600(), 0.0F, 1.0F);
   }

   public double getAirPressure() {
      return DimensionPhysicsData.getAirPressure(
         this.method_10997(), Sable.HELPER.projectOutOfSubLevel(this.method_10997(), JOMLConversion.atCenterOf(this.method_11016()))
      );
   }

   public float getVisualHeight(float partialTick) {
      return this.previousVisualHeight * (1.0F - partialTick) + this.visualHeight * partialTick;
   }

   public float getValue(float partialTick) {
      float y = this.getVisualHeight(partialTick);
      float value = (y - this.lowSignal) / (this.highSignal - this.lowSignal);
      return class_3532.method_15363(value, 0.0F, 1.0F);
   }

   public void updateSignal() {
      this.method_10997().method_8501(this.method_11016(), this.method_11010());
      this.method_10997().method_8452(this.method_11016(), this.method_11010().method_26204());
      this.method_10997().method_8452(this.method_11016().method_10074(), this.method_11010().method_26204());
   }

   public void tick() {
      super.tick();
      this.tickCount++;
      int lastSignal = this.signal;
      this.signal = this.getSignal();
      if (this.signal != lastSignal) {
         this.updateSignal();
      }

      if (this.method_10997().method_8608()) {
         float worldHeight = this.getWorldHeight();
         if (this.visualHeight == 0.0F) {
            this.visualHeight = worldHeight;
         }

         float step = 0.15F;
         this.previousVisualHeight = this.visualHeight;
         if (this.updateVisualHeight) {
            this.visualHeight = this.visualHeight * 0.85F + worldHeight * 0.15F;
         }
      }
   }

   public void notifyUpdate() {
      super.notifyUpdate();
      this.updateSignal();
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.read(tag, registries, clientPacket);
      this.highSignal = tag.method_10583("high_signal");
      this.lowSignal = tag.method_10583("low_signal");
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.write(tag, registries, clientPacket);
      tag.method_10548("high_signal", this.highSignal);
      tag.method_10548("low_signal", this.lowSignal);
   }

   public boolean addToGoggleTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      float height = this.getWorldHeight();
      float airPressure = (float)this.getAirPressure() * 100.0F;
      SimLang.blockName(this.method_11010()).forGoggles(tooltip, 1);
      SimLang.translate("altitude_sensor.height", SimLang.text(String.format("%.2f", height)).style(class_124.field_1075))
         .style(class_124.field_1080)
         .forGoggles(tooltip, 2);
      SimLang.translate("altitude_sensor.air_pressure", SimLang.text(String.format("%.2f%%", airPressure)).style(class_124.field_1075))
         .style(class_124.field_1080)
         .forGoggles(tooltip, 2);
      this.sendObserved(this.method_11016());
      return true;
   }

   @Override
   public void onObserved(class_1657 player) {
      if (this.getAirPressure() <= 0.0) {
         SimAdvancements.CAN_WE_GET_MUCH_HIGHER.awardTo(player);
      }
   }

   public String getClipboardKey() {
      return "Altitude";
   }

   public boolean writeToClipboard(class_2487 tag, class_2350 side) {
      tag.method_10548("high_signal", this.highSignal);
      tag.method_10548("low_signal", this.lowSignal);
      return true;
   }

   public boolean readFromClipboard(class_2487 tag, class_1657 player, class_2350 side, boolean simulate) {
      if (simulate) {
         return true;
      } else {
         this.highSignal = tag.method_10583("high_signal");
         this.lowSignal = tag.method_10583("low_signal");
         this.method_5431();
         this.sendData();
         return true;
      }
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
   }
}
