package dev.ryanhcode.offroad.content.ponder;

import com.simibubi.create.foundation.ponder.CreatePonderPlugin;
import dev.ryanhcode.offroad.index.OffroadPonderScenes;
import net.createmod.ponder.api.level.PonderLevel;
import net.createmod.ponder.api.registration.IndexExclusionHelper;
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.createmod.ponder.api.registration.PonderTagRegistrationHelper;
import net.createmod.ponder.api.registration.SharedTextRegistrationHelper;
import net.minecraft.class_2960;

public class OffroadPonderPlugin extends CreatePonderPlugin {
   public String getModId() {
      return "offroad";
   }

   public void registerScenes(PonderSceneRegistrationHelper<class_2960> helper) {
      OffroadPonderScenes.register(helper);
   }

   public void registerTags(PonderTagRegistrationHelper<class_2960> helper) {
      OffroadPonderTags.register(helper);
   }

   public void registerSharedText(SharedTextRegistrationHelper helper) {
   }

   public void onPonderLevelRestore(PonderLevel ponderLevel) {
   }

   public void indexExclusions(IndexExclusionHelper helper) {
   }
}
