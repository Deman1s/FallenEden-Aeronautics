package dev.simulated_team.simulated.multiloader.tanks;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DataResult.Error;
import dev.simulated_team.simulated.Simulated;
import net.minecraft.class_2487;
import net.minecraft.class_2509;
import net.minecraft.class_2520;
import net.minecraft.class_2960;
import net.minecraft.class_3611;
import net.minecraft.class_3612;
import net.minecraft.class_7923;
import net.minecraft.class_9326;

public record CFluidType(class_3611 fluid, class_9326 data) {
   public static final CFluidType BLANK = new CFluidType(class_3612.field_15906, class_9326.field_49588);

   public boolean isBlank() {
      return this.equals(BLANK);
   }

   public class_2487 write() {
      class_2487 tag = new class_2487();
      tag.method_10582("Fluid", class_7923.field_41173.method_10221(this.fluid).toString());
      DataResult<class_2520> result = class_9326.field_49589.encodeStart(class_2509.field_11560, this.data);
      if (result.isError()) {
         Simulated.LOGGER.warn(((Error)result.error().get()).message());
      } else {
         tag.method_10566("data", (class_2520)result.result().get());
      }

      return tag;
   }

   public static CFluidType read(class_2487 tag) {
      class_3611 fluid = (class_3611)class_7923.field_41173.method_10223(class_2960.method_60654(tag.method_10558("Fluid")));
      class_9326 data = class_9326.field_49588;
      if (tag.method_10545("data")) {
         DataResult<Pair<class_9326, class_2520>> result = class_9326.field_49589.decode(class_2509.field_11560, tag.method_10562("data"));
         if (result.isError()) {
            Simulated.LOGGER.warn(((Error)result.error().get()).message());
         } else {
            data = (class_9326)((Pair)result.result().get()).getFirst();
         }
      }

      return new CFluidType(fluid, data);
   }

   @Override
   public boolean equals(Object obj) {
      if (this == obj) {
         return true;
      } else {
         return obj instanceof CFluidType(class_3611 var5, class_9326 var8) ? this.fluid.method_15780(var5) && this.data.equals(var8) : false;
      }
   }
}
