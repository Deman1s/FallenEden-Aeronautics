package dev.ryanhcode.offroad.data;

import dev.simulated_team.simulated.data.advancements.SimpleSimulatedTrigger;
import dev.simulated_team.simulated.data.advancements.SimulatedCriterionTriggerBase;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public class OffroadAdvancementTriggers {
   private static final List<SimulatedCriterionTriggerBase<?>> TRIGGERS = new LinkedList<>();

   public static SimpleSimulatedTrigger addSimple(String modid, String id) {
      return add(new SimpleSimulatedTrigger(class_2960.method_60655(modid, id)));
   }

   private static <T extends SimulatedCriterionTriggerBase<?>> T add(T instance) {
      TRIGGERS.add(instance);
      return instance;
   }

   public static void register() {
      TRIGGERS.forEach(trigger -> class_2378.method_10230(class_7923.field_47496, trigger.getId(), trigger));
   }
}
