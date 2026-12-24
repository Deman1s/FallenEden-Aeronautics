package dev.simulated_team.simulated.multiloader;

import com.simibubi.create.foundation.extension.IBlockExtension;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_8235;
import org.jetbrains.annotations.Nullable;

public interface CommonRedstoneBlock extends IBlockExtension {
   default boolean commonConnectRedstone(class_2680 state, class_1922 level, class_2338 pos, @Nullable class_2350 direction) {
      return false;
   }

   default boolean commonCheckWeakPower(class_2680 state, class_8235 level, class_2338 pos, class_2350 side) {
      return false;
   }

   default boolean canConnectRedstone(class_2680 state, class_1922 level, class_2338 pos, @Nullable class_2350 direction) {
      return this.commonConnectRedstone(state, level, pos, direction);
   }

   default boolean shouldCheckWeakPower(class_2680 state, class_8235 level, class_2338 pos, class_2350 side) {
      return this.commonCheckWeakPower(state, level, pos, side);
   }
}
