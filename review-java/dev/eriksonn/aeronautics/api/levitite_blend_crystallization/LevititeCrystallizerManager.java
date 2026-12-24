package dev.eriksonn.aeronautics.api.levitite_blend_crystallization;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_3218;

public class LevititeCrystallizerManager {
   private static final Map<class_1936, List<LevititeBlendTicker>> tickers = new HashMap<>();
   private static final List<LevititeBlendTicker> queuedTickers = new ArrayList<>();
   private static Map<class_1936, List<LevititeBlendTicker>> fe$pending;

   public static void tick(class_1937 level) {
      if (tickers.containsKey(level)) {
         fe$removed(tickers.get(level).removeIf(LevititeBlendTicker::tick), level);
      }

      addQueued(level);
   }

   public static Set<class_2338> getTickedPositions(class_1937 level) {
      Set<class_2338> tickedPositions = new HashSet<>();
      tickers.putIfAbsent(level, new ArrayList<>());
      tickers.get(level).forEach(t -> tickedPositions.add(t.getPos()));
      return tickedPositions;
   }

   public static void loadData(class_2487 tag, class_1937 level) {
      tickers.putIfAbsent(level, new ArrayList<>());
      class_2499 data = tag.method_10554("Levitite Manager Data", 10);
      List<LevititeBlendTicker> newTickers = new ArrayList<>();

      for (int i = 0; i < data.size(); i++) {
         newTickers.add(new LevititeBlendTicker(data.method_10602(i), level));
      }

      tickers.put(level, newTickers);
   }

   public static void addTicker(class_1937 var0, class_2338 var1, int var2, boolean var3, boolean var4, CrystalPropagationContext var5) {
      if (fe$pending == null) {
         fe$pending = new IdentityHashMap<>();
      }

      Object var6 = fe$pending.get(var0);
      if (var6 == null) {
         var6 = new ArrayList();
         fe$pending.put(var0, (List<LevititeBlendTicker>)var6);
      }

      var6.add(new LevititeBlendTicker(var2, var1, var0, var3, var4, var5));
      CrystallizationWorldSaveData.get((class_3218)var0).method_80();
   }

   private static void fe$removed(boolean var0, class_1937 var1) {
      if (var0) {
         CrystallizationWorldSaveData.get((class_3218)var1).method_80();
      }
   }

   private static void addQueued(class_1937 var0) {
      CrystallizationWorldSaveData var1 = CrystallizationWorldSaveData.get((class_3218)var0);
      Object var2 = tickers.get(var0);
      if (var2 != null && !var2.isEmpty()) {
         var1.method_80();
      }

      List var3 = fe$pending == null ? null : fe$pending.remove(var0);
      if (var3 != null) {
         if (var2 == null) {
            var2 = new ArrayList();
            tickers.put(var0, (List<LevititeBlendTicker>)var2);
         }

         HashSet var4 = new HashSet();

         for (LevititeBlendTicker var6 : var2) {
            var4.add(var6.getPos());
         }

         for (LevititeBlendTicker var8 : var3) {
            if (var4.add(var8.getPos())) {
               var2.add(var8);
               var8.getContext().onCrystallizationInitialize(var0, var8.getPos(), var8.isDormant);
            }
         }

         var1.method_80();
      }
   }

   public static void saveData(class_2499 var0, class_1937 var1) {
      HashSet var2 = new HashSet();
      List var3 = tickers.get(var1);
      if (var3 != null) {
         for (LevititeBlendTicker var5 : var3) {
            if (var2.add(var5.getPos())) {
               var0.add(var5.serialize());
            }
         }
      }

      List var7 = fe$pending == null ? null : fe$pending.get(var1);
      if (var7 != null) {
         for (LevititeBlendTicker var6 : var7) {
            if (var2.add(var6.getPos())) {
               var0.add(var6.serialize());
            }
         }
      }
   }

   public static void clearLevel(class_1936 var0) {
      tickers.remove(var0);
      if (fe$pending != null) {
         fe$pending.remove(var0);
      }
   }
}
