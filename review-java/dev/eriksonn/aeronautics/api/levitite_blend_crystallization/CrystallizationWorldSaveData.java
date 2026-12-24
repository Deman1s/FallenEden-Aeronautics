package dev.eriksonn.aeronautics.api.levitite_blend_crystallization;

import net.minecraft.class_18;
import net.minecraft.class_1937;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_3218;
import net.minecraft.class_18.class_8645;
import net.minecraft.class_7225.class_7874;

public class CrystallizationWorldSaveData extends class_18 {
   public static final String ID = "aeronautics_levitite_data";
   class_1937 level;

   public class_2487 method_75(class_2487 tag, class_7874 provider) {
      class_2499 list = new class_2499();
      LevititeCrystallizerManager.saveData(list, this.level);
      tag.method_10566("Levitite Manager Data", list);
      return tag;
   }

   public static CrystallizationWorldSaveData load(class_3218 level, class_2487 tag, class_7874 registries) {
      CrystallizationWorldSaveData data = new CrystallizationWorldSaveData();
      data.level = level;
      LevititeCrystallizerManager.loadData(tag, level);
      return data;
   }

   public static CrystallizationWorldSaveData get(class_3218 level) {
      CrystallizationWorldSaveData data = (CrystallizationWorldSaveData)level.method_14178()
         .method_17981()
         .method_17924(new class_8645(CrystallizationWorldSaveData::new, (nbt, lookup) -> load(level, nbt, lookup), null), "aeronautics_levitite_data");
      data.level = level;
      return data;
   }
}
