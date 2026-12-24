package dev.ryanhcode.offroad.index;

import com.simibubi.create.foundation.ponder.PonderItemKeys;
import com.tterrag.registrate.util.entry.ItemProviderEntry;
import dev.ryanhcode.offroad.content.ponder.scenes.BoreheadBearingScenes;
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.minecraft.class_1935;
import net.minecraft.class_2960;

public class OffroadPonderScenes {
   public static void register(PonderSceneRegistrationHelper<class_2960> registry) {
      PonderSceneRegistrationHelper<class_1935> helper = registry.withKeyFunction(PonderItemKeys::getId);
      helper.forComponents(new ItemProviderEntry[]{OffroadBlocks.BOREHEAD_BEARING_BLOCK, OffroadBlocks.ROCK_CUTTER_BLOCK})
         .addStoryBoard("borehead_bearing/intro", BoreheadBearingScenes::boreheadIntro)
         .addStoryBoard("borehead_bearing/excavating", BoreheadBearingScenes::boreheadExcavating)
         .addStoryBoard("borehead_bearing/efficiency", BoreheadBearingScenes::boreheadEfficiency);
   }
}
