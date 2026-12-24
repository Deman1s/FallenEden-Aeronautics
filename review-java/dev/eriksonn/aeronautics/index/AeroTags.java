package dev.eriksonn.aeronautics.index;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.foundation.data.TagGen.CreateTagsProvider;
import com.tterrag.registrate.providers.ProviderType;
import com.tterrag.registrate.providers.RegistrateTagsProvider;
import dev.eriksonn.aeronautics.Aeronautics;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_3481;
import net.minecraft.class_6862;
import net.minecraft.class_7924;

public class AeroTags {
   public static void addGenerators() {
      Aeronautics.getRegistrate().addDataGenerator(ProviderType.BLOCK_TAGS, AeroTags.BlockTags::genBlockTags);
      Aeronautics.getRegistrate().addDataGenerator(ProviderType.ITEM_TAGS, AeroTags.ItemTags::genItemTags);
   }

   public static class BlockTags {
      public static final class_6862<class_2248> AIRTIGHT = create("airtight");
      public static final class_6862<class_2248> ENVELOPE = create("envelope");
      public static final class_6862<class_2248> LEVITITE = create("levitite");
      public static final class_6862<class_2248> LEVITITE_BREAKABLE = create("levitite_breakable");
      public static final class_6862<class_2248> LEVITITE_CATALYZER = create("levitite_catalyzer");
      public static final class_6862<class_2248> LEVITITE_SOUL_CATALYZER = create("levitite_soul_catalyzer");
      public static final class_6862<class_2248> LEVITITE_ADJACENT_CATALYZER = create("levitite_adjacent_catalyzer");
      public static final class_6862<class_2248> LEVITITE_ADJACENT_SOUL_CATALYZER = create("levitite_adjacent_soul_catalyzer");

      private static class_6862<class_2248> create(String path) {
         return class_6862.method_40092(class_7924.field_41254, Aeronautics.path(path));
      }

      private static void genBlockTags(RegistrateTagsProvider<class_2248> provIn) {
         CreateTagsProvider<class_2248> prov = new CreateTagsProvider(provIn, class_2248::method_40142);
         prov.tag(AIRTIGHT).method_26792(ENVELOPE);
         prov.tag(AIRTIGHT).method_26792(class_3481.field_15481);
         prov.tag(class_3481.field_38835).method_26792(ENVELOPE);
         prov.tag(LEVITITE_BREAKABLE).add(new class_2248[]{class_2246.field_10460, class_2246.field_37576, class_2246.field_37556, class_2246.field_10253});
         prov.tag(LEVITITE_CATALYZER)
            .add(
               new class_2248[]{
                  class_2246.field_17350,
                  class_2246.field_10092,
                  class_2246.field_10336,
                  class_2246.field_10099,
                  (class_2248)AllBlocks.LIT_BLAZE_BURNER.get(),
                  class_2246.field_10036
               }
            );
         prov.tag(LEVITITE_ADJACENT_CATALYZER)
            .add(class_2246.field_10515)
            .method_26792(class_6862.method_40092(class_7924.field_41254, class_2960.method_60656("coal_ores")));
         prov.tag(LEVITITE_SOUL_CATALYZER)
            .add(new class_2248[]{class_2246.field_23860, class_2246.field_22092, class_2246.field_22093, class_2246.field_22089});
         prov.tag(LEVITITE_ADJACENT_SOUL_CATALYZER).method_26792(class_3481.field_23119);
      }
   }

   public static class ItemTags {
      public static final class_6862<class_1792> LEATHERS = class_6862.method_40092(class_7924.field_41197, class_2960.method_60655("c", "leathers"));
      public static final class_6862<class_1792> ARMORS = class_6862.method_40092(class_7924.field_41197, class_2960.method_60655("c", "armors"));
      public static final class_6862<class_1792> HEAD_ARMOR = class_6862.method_40092(class_7924.field_41197, class_2960.method_60656("head_armor"));
      public static final class_6862<class_1792> IRON_SHEET = class_6862.method_40092(class_7924.field_41197, class_2960.method_60655("c", "plates/iron"));
      public static final class_6862<class_1792> GOLD_SHEET = class_6862.method_40092(class_7924.field_41197, class_2960.method_60655("c", "plates/gold"));
      public static final class_6862<class_1792> MUSIC_DISCS = class_6862.method_40092(class_7924.field_41197, class_2960.method_60655("c", "music_discs"));
      public static final class_6862<class_1792> ENVELOPE = create("envelope");
      public static final class_6862<class_1792> SHAFTLESS_ENVELOPE = create("shaftless_envelope");
      public static final class_6862<class_1792> LEVITITE_CATALYZER = create("levitite_catalyzer");
      public static final class_6862<class_1792> LEVITITE_SOUL_CATALYZER = create("levitite_soul_catalyzer");
      public static final class_6862<class_1792> LEVITITE_CATALYZER_NO_CONSUME = create("levitite_catalyzer_no_consume");
      public static final class_6862<class_1792> LEVITITE = create("levitite");
      public static final class_6862<class_1792> BURNER_FIRE = create("burner_fire");
      public static final class_6862<class_1792> CONVERTS_TO_CLOUD_SKIPPER = create("converts_to_cloud_skipper");

      private static class_6862<class_1792> create(String path) {
         return class_6862.method_40092(class_7924.field_41197, Aeronautics.path(path));
      }

      public static void genItemTags(RegistrateTagsProvider provIn) {
         CreateTagsProvider<class_1792> prov = new CreateTagsProvider(provIn, class_1792::method_40131);
         prov.tag(LEVITITE_CATALYZER).add(new class_1792[]{class_1802.field_8884, class_1802.field_8814, class_1802.field_8810, class_1802.field_17346});
         prov.tag(LEVITITE_SOUL_CATALYZER).add(new class_1792[]{class_1802.field_22001, class_1802.field_23842});
         prov.tag(LEVITITE_CATALYZER_NO_CONSUME)
            .add(new class_1792[]{class_1802.field_8810, class_1802.field_17346, class_1802.field_22001, class_1802.field_23842});
         prov.tag(BURNER_FIRE).add(class_1802.field_8797);
      }
   }
}
