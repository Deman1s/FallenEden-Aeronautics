package dev.ryanhcode.offroad.content.ponder;

import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.createmod.ponder.api.registration.PonderTagRegistrationHelper;
import net.minecraft.class_1935;
import net.minecraft.class_2960;

public class OffroadPonderTags {
   public static void register(PonderTagRegistrationHelper<class_2960> helper) {
      PonderTagRegistrationHelper<class_1935> itemHelper = helper.withKeyFunction(RegisteredObjectsHelper::getKeyOrThrow);
   }
}
