package dev.simulated_team.simulated.api;

import com.mojang.serialization.Codec;
import dev.simulated_team.simulated.service.ServiceUtil;
import foundry.veil.api.CodecReloadListener;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_2960;
import net.minecraft.class_3300;
import net.minecraft.class_3302;
import net.minecraft.class_3695;
import net.minecraft.class_7654;

public class SimpleResourceManager<T> extends CodecReloadListener<T> {
   private static final SimpleResourceManager.Registry REGISTRY = ServiceUtil.load(SimpleResourceManager.Registry.class);
   private final Map<class_2960, T> entries = new Object2ObjectOpenHashMap();
   private final Map<T, class_2960> toId = new Object2ObjectOpenHashMap();
   private final List<T> sortedValues = new ObjectArrayList();
   private boolean canSort = false;

   public static <T> SimpleResourceManager<T> create(Codec<T> codec, class_2960 path) {
      SimpleResourceManager<T> manager = new SimpleResourceManager<>(codec, path.method_12836() + "/" + path.method_12832());
      REGISTRY.registerListener(manager);
      return manager;
   }

   private SimpleResourceManager(Codec<T> codec, String path) {
      super(codec, class_7654.method_45114(path));
   }

   public SimpleResourceManager<T> sorted() {
      this.canSort = true;
      return this;
   }

   public T get(class_2960 id) {
      return this.entries.get(id);
   }

   public class_2960 getId(T t) {
      return this.toId.get(t);
   }

   public Set<Entry<class_2960, T>> entrySet() {
      return this.entries.entrySet();
   }

   public Collection<T> entries() {
      return this.entries.values();
   }

   public List<T> sortedEntries() {
      return this.sortedValues;
   }

   protected void apply(Map<class_2960, T> map, class_3300 manager, class_3695 profiler) {
      this.entries.clear();
      this.entries.putAll(map);
      this.toId.clear();
      map.forEach((key, value) -> this.toId.put((T)value, key));
      if (this.canSort) {
         this.sortedValues.clear();
         this.sortedValues.addAll(map.values().stream().sorted().toList());
      }
   }

   public interface Registry {
      void registerListener(class_3302 var1);
   }
}
