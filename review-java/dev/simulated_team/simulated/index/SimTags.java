package dev.simulated_team.simulated.index;

import com.simibubi.create.AllItems;
import com.simibubi.create.AllTags.AllBlockTags;
import com.simibubi.create.foundation.data.TagGen.CreateTagsProvider;
import com.tterrag.registrate.providers.ProviderType;
import com.tterrag.registrate.providers.RegistrateTagsProvider;
import dev.simulated_team.simulated.Simulated;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1299;
import net.minecraft.class_1767;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_3481;
import net.minecraft.class_6862;
import net.minecraft.class_7924;
import net.minecraft.class_9428;

public class SimTags {
   public static final Map<String, class_6862<class_1792>> DYE_MAP = new HashMap<>();

   public static void addGenerators() {
      SimTags.Blocks.addGenerators();
      SimTags.Items.addGenerators();
   }

   public static void register() {
   }

   static {
      for (class_1767 color : class_1767.values()) {
         DYE_MAP.put(color.method_7792(), class_6862.method_40092(class_7924.field_41197, class_2960.method_60655("c", "dyes/" + color.method_7792())));
      }
   }

   public static class Blocks {
      public static final class_6862<class_2248> AIRTIGHT = create("aeronautics", "airtight");
      public static final class_6862<class_2248> SUPER_LIGHT = create("sable", "super_light");
      public static final class_6862<class_2248> QUARTER_VOLUME = create("sable", "quarter_volume");
      public static final class_6862<class_2248> LIGHT = create("sable", "light");
      public static final class_6862<class_2248> DIODE = create("sable", "diode");
      public static final class_6862<class_2248> NON_MOVABLE = create("non_movable");
      public static final class_6862<class_2248> NAMEPLATE_BLOCKS = create("nameplate_blocks");
      public static final class_6862<class_2248> SYMMETRIC_SAILS = create("symmetric_sails");
      public static final class_6862<class_2248> HANDLES = create("handles");

      private static class_6862<class_2248> create(String path) {
         return class_6862.method_40092(class_7924.field_41254, Simulated.path(path));
      }

      private static class_6862<class_2248> create(String namespace, String path) {
         return class_6862.method_40092(class_7924.field_41254, class_2960.method_60655(namespace, path));
      }

      protected static void addGenerators() {
         Simulated.getRegistrate().addDataGenerator(ProviderType.BLOCK_TAGS, SimTags.Blocks::genBlockTags);
      }

      private static void genBlockTags(RegistrateTagsProvider<class_2248> provIn) {
         CreateTagsProvider<class_2248> prov = new CreateTagsProvider(provIn, class_2248::method_40142);
         prov.tag(NON_MOVABLE);
         prov.tag(SUPER_LIGHT).method_26792(NAMEPLATE_BLOCKS);
         prov.tag(SUPER_LIGHT).method_26792(HANDLES);
         prov.tag(AllBlockTags.BRITTLE.tag).method_26792(HANDLES);
         prov.tag(class_3481.field_33715).method_26792(HANDLES);
         prov.tag(AllBlockTags.SAFE_NBT.tag).method_26792(NAMEPLATE_BLOCKS);
      }
   }

   public static class Items {
      public static final class_6862<class_1792> STONE = class_6862.method_40092(class_7924.field_41197, class_2960.method_60655("c", "stones"));
      public static final class_6862<class_1792> REDSTONE_DUST = class_6862.method_40092(class_7924.field_41197, class_2960.method_60655("c", "dusts/redstone"));
      public static final class_6862<class_1792> SLIME_BALLS = class_6862.method_40092(class_7924.field_41197, class_2960.method_60655("c", "slime_balls"));
      public static final class_6862<class_1792> AMETHYST_SHARDS = class_6862.method_40092(
         class_7924.field_41197, class_2960.method_60655("c", "gems/amethyst")
      );
      public static final class_6862<class_1792> NAMEPLATE_ITEMS = create("nameplate_items");
      public static final class_6862<class_1792> ROTATE_WITH_NAV_ARROW = create("rotate_with_nav_arrow");
      public static final class_6862<class_1792> DESTROYS_ROPE = create("destroys_rope");
      public static final class_6862<class_1792> MERGING_GLUE = create("merging_glue");
      public static final class_6862<class_1792> LASER_POINTER_LENS = create("laser_point_lens");
      public static final class_6862<class_1792> LASER_POINTER_RAINBOW = create("laser_point_rainbow");
      public static final class_6862<class_1792> HANDLE_VARIANTS = create("handle_variants");
      public static final class_6862<class_1792> SPRING_ADJUSTER = create("spring_adjuster");

      private static class_6862<class_1792> create(String path) {
         return class_6862.method_40092(class_7924.field_41197, Simulated.path(path));
      }

      public static void addGenerators() {
         Simulated.getRegistrate().addDataGenerator(ProviderType.ITEM_TAGS, SimTags.Items::genItemTags);
      }

      private static void genItemTags(RegistrateTagsProvider<class_1792> provIn) {
         CreateTagsProvider<class_1792> prov = new CreateTagsProvider(provIn, class_1792::method_40131);
         prov.tag(ROTATE_WITH_NAV_ARROW)
            .add(new class_1792[]{class_1802.field_8251, class_1802.field_38747})
            .method_35922(class_2960.method_60655("naturescompass", "naturescompass"));
         prov.tag(ROTATE_WITH_NAV_ARROW).method_35922(class_2960.method_60655("explorerscompass", "explorerscompass"));
         prov.tag(DESTROYS_ROPE).add(class_1802.field_8868).add(AllItems.WRENCH.method_8389());
         prov.tag(MERGING_GLUE).method_26792(SLIME_BALLS);
         prov.tag(LASER_POINTER_LENS).method_26792(AMETHYST_SHARDS);
         prov.tag(LASER_POINTER_RAINBOW).add(class_1802.field_8137);
         prov.tag(SPRING_ADJUSTER).add(AllItems.IRON_SHEET.method_8389());
      }
   }

   public static class Misc {
      public static final class_6862<class_9428> NAV_TABLE_FINDABLE = class_6862.method_40092(class_7924.field_50082, Simulated.path("nav_table_findable"));
      public static final class_6862<class_1299<?>> ARMOR_STAND_IGNORE = class_6862.method_40092(class_7924.field_41266, Simulated.path("armor_stand_ignore"));
      public static final class_6862<class_1299<?>> LASER_BLACKLIST = class_6862.method_40092(class_7924.field_41266, Simulated.path("laser_entity_blacklist"));
   }
}
