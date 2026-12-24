package dev.simulated_team.simulated.index;

import dev.simulated_team.simulated.service.SimEntityDataSerialization;
import net.minecraft.class_243;
import net.minecraft.class_2941;
import net.minecraft.class_9129;
import net.minecraft.class_9139;

public class SimEntityDataSerializers {
   public static final class_2941<class_243> VEC3 = new class_2941<class_243>() {
      public class_9139<? super class_9129, class_243> codec() {
         return new class_9139<class_9129, class_243>() {
            public class_243 decode(class_9129 object) {
               return object.method_52996();
            }

            public void encode(class_9129 object, class_243 object2) {
               object.method_52955(object2);
            }
         };
      }

      public class_243 copy(class_243 object) {
         return new class_243(object.field_1352, object.field_1351, object.field_1350);
      }
   };

   public static void register() {
      SimEntityDataSerialization.INSTANCE.registerDataSerializer("vec3", VEC3);
   }
}
