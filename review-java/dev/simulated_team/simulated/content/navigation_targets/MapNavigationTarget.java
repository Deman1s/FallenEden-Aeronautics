package dev.simulated_team.simulated.content.navigation_targets;

import dev.simulated_team.simulated.content.blocks.nav_table.NavTableBlockEntity;
import dev.simulated_team.simulated.content.blocks.nav_table.navigation_target.NavigationTarget;
import dev.simulated_team.simulated.index.SimTags;
import net.minecraft.class_17;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_22;
import net.minecraft.class_243;
import net.minecraft.class_9209;
import net.minecraft.class_9292;
import net.minecraft.class_9334;
import net.minecraft.class_9292.class_9293;
import org.jetbrains.annotations.Nullable;

public class MapNavigationTarget implements NavigationTarget {
   @Nullable
   @Override
   public class_243 getTarget(NavTableBlockEntity navBE, class_1799 self) {
      class_1937 level = navBE.method_10997();
      class_243 pos = navBE.getProjectedSelfPos();
      return getNearestDecorationPos(level, pos, self);
   }

   private static class_243 getNearestDecorationPos(class_1937 level, class_243 pos, class_1799 stack) {
      class_9292 decorations = (class_9292)stack.method_57353().method_57829(class_9334.field_49647);
      class_9209 mapId = (class_9209)stack.method_57353().method_57829(class_9334.field_49646);
      if (decorations != null && mapId != null) {
         double closestDist = Double.POSITIVE_INFINITY;
         class_243 closestPos = null;

         for (class_9293 decoration : decorations.comp_2404().values()) {
            if (decoration.comp_2405().method_40220(SimTags.Misc.NAV_TABLE_FINDABLE)) {
               double dist = pos.method_1028(decoration.comp_2406(), pos.method_10214(), decoration.comp_2407());
               if (dist < closestDist) {
                  closestPos = new class_243(decoration.comp_2406(), pos.method_10214(), decoration.comp_2407());
                  closestDist = dist;
               }
            }
         }

         class_22 mapData = level.method_17891(mapId);
         if (mapData != null) {
            for (class_17 banner : mapData.method_35503()) {
               class_243 bannerPos = banner.comp_2312().method_46558();
               double dist = pos.method_1028(bannerPos.method_10216(), pos.method_10214(), bannerPos.method_10215());
               if (dist < closestDist) {
                  closestPos = bannerPos;
                  closestDist = dist;
               }
            }
         }

         return closestPos;
      } else {
         return null;
      }
   }
}
