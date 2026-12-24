package dev.simulated_team.simulated.data.advancements;

import com.google.common.collect.Maps;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.class_179;
import net.minecraft.class_184;
import net.minecraft.class_2960;
import net.minecraft.class_2985;
import net.minecraft.class_3222;
import net.minecraft.class_6328;
import net.minecraft.class_179.class_180;
import org.jetbrains.annotations.Nullable;

@ParametersAreNonnullByDefault
@class_6328
public abstract class SimulatedCriterionTriggerBase<T extends SimulatedCriterionTriggerBase.Instance> implements class_179<T> {
   private final class_2960 id;
   protected final Map<class_2985, Set<class_180<T>>> listeners = Maps.newHashMap();

   public SimulatedCriterionTriggerBase(class_2960 id) {
      this.id = id;
   }

   public void method_792(class_2985 pPlayerAdvancements, class_180<T> pListener) {
      Set<class_180<T>> playerListeners = this.listeners.computeIfAbsent(pPlayerAdvancements, k -> new HashSet<>());
      playerListeners.add(pListener);
   }

   public void method_793(class_2985 pPlayerAdvancements, class_180<T> pListener) {
      Set<class_180<T>> playerListeners = this.listeners.get(pPlayerAdvancements);
      if (playerListeners != null) {
         playerListeners.remove(pListener);
         if (playerListeners.isEmpty()) {
            this.listeners.remove(pPlayerAdvancements);
         }
      }
   }

   public void method_791(class_2985 pPlayerAdvancements) {
      this.listeners.remove(pPlayerAdvancements);
   }

   public class_2960 getId() {
      return this.id;
   }

   protected void trigger(class_3222 player, @Nullable List<Supplier<Object>> suppliers) {
      class_2985 playerAdvancements = player.method_14236();
      Set<class_180<T>> playerListeners = this.listeners.get(playerAdvancements);
      if (playerListeners != null) {
         List<class_180<T>> list = new LinkedList<>();

         for (class_180<T> listener : playerListeners) {
            if (((SimulatedCriterionTriggerBase.Instance)listener.comp_1925()).test(suppliers)) {
               list.add(listener);
            }
         }

         list.forEach(listenerx -> listenerx.method_796(playerAdvancements));
      }
   }

   public abstract static class Instance implements class_184 {
      private final class_2960 id;

      public Instance(class_2960 id) {
         this.id = id;
      }

      public class_2960 getId() {
         return this.id;
      }

      protected abstract boolean test(@Nullable List<Supplier<Object>> var1);
   }
}
