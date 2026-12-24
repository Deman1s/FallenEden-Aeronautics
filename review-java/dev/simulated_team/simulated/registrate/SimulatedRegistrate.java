package dev.simulated_team.simulated.registrate;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.builders.Builder;
import com.tterrag.registrate.util.entry.RegistryEntry;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.client.BlockPropertiesTooltip;
import dev.simulated_team.simulated.content.blocks.nav_table.navigation_target.NavigationTarget;
import dev.simulated_team.simulated.index.SimDataComponents;
import dev.simulated_team.simulated.index.SimRegistries;
import foundry.veil.platform.registry.RegistrationProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_1792;
import net.minecraft.class_1935;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_7923;
import net.minecraft.class_7924;
import net.minecraft.class_9326.class_9327;
import org.jetbrains.annotations.NotNull;

public class SimulatedRegistrate extends CreateRegistrate {
   public static final Set<String> MODS = new HashSet<>();
   public static final List<Supplier<class_1792>> TAB_ITEMS = Collections.synchronizedList(new ArrayList<>());
   public static final Map<class_2960, class_2960> ITEM_TO_SECTION = new ConcurrentHashMap<>();
   private static final Map<class_2960, Supplier<class_1935>> NAVIGATION_TARGET_ITEMS = new ConcurrentHashMap<>();
   private class_2960 currentSection;

   public SimulatedRegistrate(class_2960 initialSection, String modId) {
      super(modId);
      this.currentSection = initialSection;
      MODS.add(modId);
   }

   public SimulatedRegistrate inSection(class_2960 section) {
      this.currentSection = section;
      return this;
   }

   public <T> Codec<T> byNameCodecExpanded(class_5321<? extends class_2378<T>> key) {
      return class_2960.field_25139.flatXmap(resourceLoc -> {
         for (RegistryEntry<T> entry : this.getAll(key)) {
            if (entry.getId().equals(resourceLoc)) {
               return DataResult.success(entry.get());
            }
         }

         return DataResult.error(() -> "Unknown registry element in " + key + ":" + resourceLoc);
      }, value -> {
         for (RegistryEntry<T> entry : this.getAll(key)) {
            if (entry.is(value)) {
               return DataResult.success(entry.getId());
            }
         }

         return DataResult.error(() -> "Unknown registry element in " + key + ":" + value);
      });
   }

   public static class_2960 sectionOf(class_1792 item) {
      return ITEM_TO_SECTION.get(class_7923.field_41178.method_10221(item));
   }

   @NotNull
   protected <R, T extends R> RegistryEntry<T> accept(
      String name,
      class_5321<? extends class_2378<R>> type,
      Builder<R, T, ?, ?> builder,
      NonNullSupplier<? extends T> creator,
      NonNullFunction<class_2960<T>, ? extends RegistryEntry<T>> entryFactory
   ) {
      RegistryEntry<T> entry = super.accept(name, type, builder, creator, entryFactory);
      if (type.equals(class_7924.field_41197)) {
         TAB_ITEMS.add(entry::get);
         ITEM_TO_SECTION.put(entry.getId(), this.currentSection);
      }

      return entry;
   }

   public void addExtraItem(class_2960 item) {
      TAB_ITEMS.add(() -> (class_1792)class_7923.field_41178.method_10223(item));
      ITEM_TO_SECTION.put(item, this.currentSection);
   }

   public <T extends BlockPropertiesTooltip.Entry> T propertyTooltip(String name, NonNullSupplier<T> tooltipFunction) {
      T value = (T)tooltipFunction.get();
      RegistrationProvider.get(SimRegistries.Keys.PROPERTY_TOOLTIP, "simulated").register(Simulated.path(name), () -> value);
      return value;
   }

   public <T extends NavigationTarget> T navTarget(String name, NonNullSupplier<T> navTableItem, Supplier<class_1935> itemSupplier) {
      T value = (T)navTableItem.get();
      RegistrationProvider.get(SimRegistries.Keys.NAVIGATION_TARGET, "simulated").register(Simulated.path(name), () -> value);
      NAVIGATION_TARGET_ITEMS.put(Simulated.path(name), itemSupplier);
      return value;
   }

   public <T extends NavigationTarget> T navTarget(String name, NonNullSupplier<T> navTableItem, class_1935 item) {
      return this.navTarget(name, navTableItem, (Supplier<class_1935>)(() -> item));
   }

   public static void onAddDefaultComponents(BiConsumer<class_1935, Consumer<class_9327>> modify) {
      for (Entry<class_2960, Supplier<class_1935>> entry : NAVIGATION_TARGET_ITEMS.entrySet()) {
         NavigationTarget target = (NavigationTarget)SimRegistries.NAVIGATION_TARGET.method_10223(entry.getKey());
         class_1935 item = entry.getValue().get();
         modify.accept(item, builder -> builder.method_57854(SimDataComponents.TARGET, target));
      }
   }
}
