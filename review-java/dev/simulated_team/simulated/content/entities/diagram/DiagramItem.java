package dev.simulated_team.simulated.content.entities.diagram;

import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_1792.class_1793;

public class DiagramItem extends class_1792 {
   public DiagramItem(class_1793 p_i48487_1_) {
      super(p_i48487_1_);
   }

   public class_1269 method_7884(class_1838 ctx) {
      class_2350 face = ctx.method_8038();
      class_1657 player = ctx.method_8036();
      class_1799 stack = ctx.method_8041();
      class_2338 pos = ctx.method_8037().method_10093(face);
      if (player != null && !player.method_7343(pos, face, stack)) {
         return class_1269.field_5814;
      } else {
         class_1937 world = ctx.method_8045();
         DiagramEntity diagram = new DiagramEntity(world, pos, face, face.method_10166().method_10179() ? class_2350.field_11033 : ctx.method_8042());
         if (!diagram.method_6888()) {
            return class_1269.field_21466;
         } else {
            if (!world.field_9236) {
               diagram.method_6894();
               world.method_8649(diagram);
            }

            stack.method_7934(1);
            return class_1269.method_29236(world.field_9236);
         }
      }
   }
}
