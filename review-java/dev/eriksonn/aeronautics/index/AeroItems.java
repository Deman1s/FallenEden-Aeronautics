package dev.eriksonn.aeronautics.index;

import com.simibubi.create.AllItems;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.tterrag.registrate.util.nullness.NonNullUnaryOperator;
import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.content.components.Levitating;
import dev.eriksonn.aeronautics.content.items.AviatorsGogglesItem;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import net.minecraft.class_1792;
import net.minecraft.class_1814;
import net.minecraft.class_1935;
import net.minecraft.class_2450;
import net.minecraft.class_3489;
import net.minecraft.class_5321;
import net.minecraft.class_6862;
import net.minecraft.class_7800;
import net.minecraft.class_7924;
import net.minecraft.class_1792.class_1793;

public class AeroItems {
   private static final SimulatedRegistrate REGISTRATE = Aeronautics.getRegistrate();
   public static final ItemEntry<AviatorsGogglesItem> AVIATORS_GOGGLES = REGISTRATE.item("aviators_goggles", AviatorsGogglesItem::new)
      .lang("Aviator's Goggles")
      .recipe(
         (c, p) -> class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10446(AeroTags.ItemTags.LEATHERS)
            .method_10454(AllItems.GOGGLES)
            .method_10442("has_ingredient", RegistrateRecipeProvider.has(AllItems.GOGGLES))
            .method_10431(p.getCallback())
      )
      .tag(new class_6862[]{AeroTags.ItemTags.ARMORS})
      .tag(new class_6862[]{AeroTags.ItemTags.HEAD_ARMOR})
      .tag(new class_6862[]{class_3489.field_28041})
      .register();
   public static ItemEntry<class_1792> MUSIC_DISC_CLOUD_SKIPPER = REGISTRATE.item("music_disc_cloud_skipper", class_1792::new)
      .properties(
         p -> p.method_7889(1)
            .method_7894(class_1814.field_8903)
            .method_60745(class_5321.method_29179(class_7924.field_52176, Aeronautics.path("cloud_skipper")))
            .method_57349(AeroDataComponents.LEVITATING, Levitating.DEFAULT)
      )
      .tag(new class_6862[]{AeroTags.ItemTags.MUSIC_DISCS})
      .lang("Music Disc")
      .register();
   public static ItemEntry<class_1792> ENDSTONE_POWDER = ingredient(
      "end_stone_powder", p -> p.method_57349(AeroDataComponents.LEVITATING, Levitating.END_STONE)
   );

   private static ItemEntry<class_1792> ingredient(String name, NonNullUnaryOperator<class_1793> poperator) {
      return REGISTRATE.item(name, class_1792::new).properties(poperator).register();
   }

   public static void init() {
   }
}
