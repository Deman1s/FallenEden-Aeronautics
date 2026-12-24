package dev.ryanhcode.offroad.mixin_interface.level_renderer;

import dev.ryanhcode.offroad.handlers.client.MultiMiningClientHandler;
import java.util.Map;
import net.minecraft.class_2338;

public interface MultiMiningDestructionExtension {
   void offroad$manuallyAddMultiDestructionProgress(int var1, Map<class_2338, MultiMiningClientHandler.ClientBlockBreakingData> var2);
}
