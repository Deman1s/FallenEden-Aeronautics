package dev.ryanhcode.offroad.index;

import dev.ryanhcode.offroad.Offroad;
import dev.ryanhcode.offroad.data.OffroadAdvancementTriggers;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.data.advancements.SimulatedAdvancement;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.UnaryOperator;
import net.minecraft.class_7784;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.NotNull;

public class OffroadAdvancements extends SimAdvancements {
   public static final List<SimulatedAdvancement> OFFROAD_ADVANCEMENTS = new ArrayList<>();

   public OffroadAdvancements(class_7784 output, CompletableFuture<class_7874> registries) {
      super(output, registries);
   }

   @Override
   public List<SimulatedAdvancement> getAdvancementsArray() {
      return OFFROAD_ADVANCEMENTS;
   }

   @NotNull
   @Override
   public String method_10321() {
      return "Create Offroad Advancements";
   }

   public static void provideLang(BiConsumer<String, String> consumer) {
      for (SimulatedAdvancement advancement : OFFROAD_ADVANCEMENTS) {
         advancement.provideLang(consumer);
      }
   }

   private static SimulatedAdvancement create(String id, UnaryOperator<SimulatedAdvancement.Builder> b) {
      SimulatedAdvancement advancement = new SimulatedAdvancement(
         id, b, Offroad.path("textures/gui/advancement.png"), "offroad", OffroadAdvancementTriggers::addSimple
      );
      OFFROAD_ADVANCEMENTS.add(advancement);
      return advancement;
   }

   public static void init() {
   }
}
