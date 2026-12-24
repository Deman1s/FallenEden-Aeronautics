package com.simibubi.create.foundation.ponder;

import com.tterrag.registrate.util.entry.RegistryEntry;
import net.minecraft.class_1792;
import net.minecraft.class_1935;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public final class PonderItemKeys {
   private PonderItemKeys() {
   }

   public static class_2960 getId(class_1935 component) {
      if (component instanceof RegistryEntry<?> entry) {
         return entry.getId();
      } else if (component instanceof class_1792 item) {
         return class_7923.field_41178.method_10221(item);
      } else if (component instanceof class_2248 block) {
         return class_7923.field_41175.method_10221(block);
      } else {
         class_2960 key = class_7923.field_41178.method_10221(component.method_8389());
         if (key == null) {
            throw new IllegalArgumentException("Could not get key for ponder component " + component);
         } else {
            return key;
         }
      }
   }
}
