package dev.eriksonn.aeronautics.index;

import com.simibubi.create.api.contraption.BlockMovementChecks;
import com.simibubi.create.api.contraption.BlockMovementChecks.CheckResult;
import dev.eriksonn.aeronautics.content.blocks.hot_air.envelope.Envelope;
import dev.simulated_team.simulated.index.SimBlockMovementChecks;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import org.jetbrains.annotations.ApiStatus.Internal;

public class AeroBlockMovementChecks {
   private static CheckResult isBlockAttachedTowards(class_2680 state, class_1937 world, class_2338 pos, class_2350 direction) {
      return isBlockAttachedTowards(state, world, pos, class_2338.field_10980.method_10093(direction));
   }

   private static CheckResult isBlockAttachedTowards(class_2680 state, class_1937 world, class_2338 pos, class_2338 direction) {
      return state.method_26204() instanceof Envelope && world.method_8320(pos.method_10081(direction)).method_26204() instanceof Envelope
         ? CheckResult.SUCCESS
         : CheckResult.PASS;
   }

   @Internal
   public static void init() {
      BlockMovementChecks.registerAttachedCheck(AeroBlockMovementChecks::isBlockAttachedTowards);
      SimBlockMovementChecks.registerAttachedCheck(AeroBlockMovementChecks::isBlockAttachedTowards);
   }
}
