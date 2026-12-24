package dev.simulated_team.simulated.client.sections;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_2960;
import net.minecraft.class_3300;
import net.minecraft.class_3695;
import net.minecraft.class_4309;

public class SimulatedSectionManager {
   private static final Map<class_2960, SimulatedSection> SECTIONS = new HashMap<>();
   private static final Map<SimulatedSection, class_2960> BY_SECTION = new HashMap<>();
   private static List<SimulatedSection> sortedSections = new ArrayList<>();

   public static SimulatedSection getSection(class_2960 id) {
      return SECTIONS.get(id);
   }

   public static class_2960 getId(SimulatedSection section) {
      return BY_SECTION.get(section);
   }

   public static List<SimulatedSection> getSections() {
      return sortedSections;
   }

   public static class ReloadListener extends class_4309 {
      private static final Gson GSON = new Gson();

      public ReloadListener() {
         super(GSON, "simulated_sections");
      }

      protected void apply(Map<class_2960, JsonElement> map, class_3300 resourceManager, class_3695 profilerFiller) {
         SimulatedSectionManager.SECTIONS.clear();
         SimulatedSectionManager.BY_SECTION.clear();

         for (Entry<class_2960, JsonElement> entry : map.entrySet()) {
            DataResult<SimulatedSection> result = SimulatedSection.CODEC.parse(JsonOps.INSTANCE, entry.getValue());
            if (result.isSuccess()) {
               SimulatedSection tab = (SimulatedSection)result.getOrThrow();
               SimulatedSectionManager.SECTIONS.put(entry.getKey(), tab);
               SimulatedSectionManager.BY_SECTION.put(tab, entry.getKey());
            }
         }

         SimulatedSectionManager.sortedSections = SimulatedSectionManager.SECTIONS.values().stream().sorted().toList();
      }
   }
}
