package dev.simulated_team.simulated.content.entities.honey_glue;

import net.minecraft.class_2960;
import net.minecraft.class_4604;
import net.minecraft.class_897;
import net.minecraft.class_5617.class_5618;

public class HoneyGlueRenderer extends class_897<HoneyGlueEntity> {
   public HoneyGlueRenderer(class_5618 context) {
      super(context);
   }

   public class_2960 getTextureLocation(HoneyGlueEntity entity) {
      return class_2960.method_60654("");
   }

   public boolean shouldRender(HoneyGlueEntity entity, class_4604 frustum, double x, double y, double z) {
      return false;
   }
}
