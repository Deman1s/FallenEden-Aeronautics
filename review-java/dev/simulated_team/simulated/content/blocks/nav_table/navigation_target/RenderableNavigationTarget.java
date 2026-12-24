package dev.simulated_team.simulated.content.blocks.nav_table.navigation_target;

import dev.simulated_team.simulated.content.blocks.nav_table.NavTableBlockEntity;
import net.minecraft.class_1799;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_811;
import net.minecraft.class_918;

public interface RenderableNavigationTarget extends NavigationTarget {
   default void renderInNavTable(
      class_1799 self, NavTableBlockEntity navBE, class_2680 navState, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay
   ) {
      class_918 itemRenderer = class_310.method_1551().method_1480();
      itemRenderer.method_23178(self, class_811.field_4319, light, overlay, ms, buffer, navBE.method_10997(), 0);
   }
}
