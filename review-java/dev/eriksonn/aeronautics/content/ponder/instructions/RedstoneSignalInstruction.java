package dev.eriksonn.aeronautics.content.ponder.instructions;

import com.simibubi.create.content.redstone.analogLever.AnalogLeverBlockEntity;
import com.simibubi.create.content.redstone.nixieTube.NixieTubeBlockEntity;
import dev.eriksonn.aeronautics.content.blocks.hot_air.hot_air_burner.HotAirBurnerBlockEntity;
import dev.eriksonn.aeronautics.content.blocks.hot_air.steam_vent.SteamVentBlockEntity;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import net.createmod.ponder.api.level.PonderLevel;
import net.createmod.ponder.api.scene.Selection;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.WorldModifyInstruction;
import net.minecraft.class_2246;
import net.minecraft.class_2459;
import net.minecraft.class_2487;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_2741;

public class RedstoneSignalInstruction extends WorldModifyInstruction {
   protected final int signal;

   public RedstoneSignalInstruction(Selection selection, int signal) {
      super(selection);
      this.signal = signal;
   }

   protected void runModification(Selection selection, PonderScene scene) {
      PonderLevel level = scene.getWorld();
      selection.forEach(pos -> {
         if (level.getBounds().method_14662(pos)) {
            class_2586 BE = level.method_8321(pos);
            if (BE instanceof NixieTubeBlockEntity nixie) {
               nixie.updateRedstoneStrength(this.signal);
               nixie.updateDisplayedStrings();
            }

            if (BE instanceof AnalogLeverBlockEntity lever) {
               class_2487 tag = new class_2487();
               lever.write(tag, SimRegistryAccess.of(level), false);
               tag.method_10569("State", this.signal);
               lever.method_58690(tag, level.method_30349());
            }

            class_2680 state = level.method_8320(pos);
            class_2680 newState = null;
            if (state != class_2246.field_10124.method_9564()) {
               if (state.method_28498(class_2741.field_12511)) {
                  newState = (class_2680)state.method_11657(class_2741.field_12511, this.signal);
               }

               if (state.method_28498(class_2741.field_12484)) {
                  newState = (class_2680)state.method_11657(class_2741.field_12484, this.signal > 0);
               }

               if (state.method_28498(class_2459.field_11446)) {
                  newState = (class_2680)state.method_11657(class_2459.field_11446, this.signal > 0);
               }

               if (BE instanceof HotAirBurnerBlockEntity burner) {
                  burner.setSignalStrength(this.signal);
               }

               if (BE instanceof SteamVentBlockEntity vent) {
                  vent.updateSignal(this.signal);
               }

               if (newState != null) {
                  level.method_8501(pos, newState);
               }
            }
         }
      });
   }

   protected boolean needsRedraw() {
      return true;
   }
}
