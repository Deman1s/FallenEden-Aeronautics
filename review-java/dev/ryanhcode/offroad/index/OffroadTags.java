package dev.ryanhcode.offroad.index;

import com.simibubi.create.foundation.data.TagGen.CreateTagsProvider;
import com.tterrag.registrate.providers.ProviderType;
import com.tterrag.registrate.providers.RegistrateTagsProvider;
import dev.ryanhcode.offroad.Offroad;
import net.minecraft.class_1792;
import net.minecraft.class_2248;
import net.minecraft.class_6862;
import net.minecraft.class_7924;

public class OffroadTags {
   public static void addGenerators() {
      Offroad.getRegistrate().addDataGenerator(ProviderType.BLOCK_TAGS, OffroadTags.BlockTags::genBlockTags);
      Offroad.getRegistrate().addDataGenerator(ProviderType.ITEM_TAGS, OffroadTags.ItemTags::genItemTags);
   }

   public static class BlockTags {
      private static class_6862<class_2248> create(String path) {
         return class_6862.method_40092(class_7924.field_41254, Offroad.path(path));
      }

      private static void genBlockTags(RegistrateTagsProvider<class_2248> provIn) {
         new CreateTagsProvider(provIn, class_2248::method_40142);
      }
   }

   public static class ItemTags {
      private static class_6862<class_1792> create(String path) {
         return class_6862.method_40092(class_7924.field_41197, Offroad.path(path));
      }

      public static void genItemTags(RegistrateTagsProvider provIn) {
         new CreateTagsProvider(provIn, class_1792::method_40131);
      }
   }
}
