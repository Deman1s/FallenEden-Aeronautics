package dev.ryanhcode.offroad.data;

import com.simibubi.create.foundation.data.TagGen.CreateTagsProvider;
import com.tterrag.registrate.providers.ProviderType;
import com.tterrag.registrate.providers.RegistrateTagsProvider;
import dev.ryanhcode.offroad.Offroad;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_6862;
import net.minecraft.class_7924;

public class OffroadTags {
   public static void addGenerators() {
      OffroadTags.Blocks.addGenerators();
   }

   public static class Blocks {
      public static final class_6862<class_2248> BOREHEAD_EFFECTIVE = create("borehead_effective");
      public static final class_6862<class_2248> BOREHEAD_SUPER_EFFECTIVE = create("borehead_super_effective");

      private static class_6862<class_2248> create(String path) {
         return class_6862.method_40092(class_7924.field_41254, Offroad.path(path));
      }

      private static class_6862<class_2248> create(String namespace, String path) {
         return class_6862.method_40092(class_7924.field_41254, class_2960.method_60655(namespace, path));
      }

      protected static void addGenerators() {
         Offroad.getRegistrate().addDataGenerator(ProviderType.BLOCK_TAGS, OffroadTags.Blocks::genBlockTags);
      }

      private static void genBlockTags(RegistrateTagsProvider<class_2248> provIn) {
         CreateTagsProvider<class_2248> prov = new CreateTagsProvider(provIn, class_2248::method_40142);
         prov.tag(BOREHEAD_EFFECTIVE).method_26792(class_6862.method_40092(class_7924.field_41254, class_2960.method_60655("c", "ores")));
         prov.tag(BOREHEAD_SUPER_EFFECTIVE).add(class_2246.field_22109);
      }
   }
}
