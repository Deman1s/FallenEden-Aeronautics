package dev.simulated_team.simulated.data.advancements;

import com.mojang.serialization.Codec;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_8944;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SimpleSimulatedTrigger extends SimulatedCriterionTriggerBase<SimulatedCriterionTriggerBase.Instance> {
   public SimpleSimulatedTrigger(class_2960 id) {
      super(id);
   }

   public void trigger(class_3222 player) {
      super.trigger(player, null);
   }

   public SimpleSimulatedTrigger.Instance instance() {
      return new SimpleSimulatedTrigger.Instance(this.getId());
   }

   @NotNull
   public Codec<SimulatedCriterionTriggerBase.Instance> method_54937() {
      return class_2960.field_25139.xmap(SimpleSimulatedTrigger.Instance::new, SimulatedCriterionTriggerBase.Instance::getId);
   }

   public static class Instance extends SimulatedCriterionTriggerBase.Instance {
      public Instance(class_2960 id) {
         super(id);
      }

      @Override
      protected boolean test(@Nullable List<Supplier<Object>> suppliers) {
         return true;
      }

      public void method_54938(@NotNull class_8944 criterionValidator) {
      }
   }
}
