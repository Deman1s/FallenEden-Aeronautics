package dev.ryanhcode.offroad.index;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.foundation.data.AssetLookup;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import com.tterrag.registrate.util.entry.ItemEntry;
import dev.ryanhcode.offroad.Offroad;
import dev.ryanhcode.offroad.content.components.TireLike;
import dev.ryanhcode.offroad.content.items.tire.TireItem;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_2246;
import net.minecraft.class_2447;
import net.minecraft.class_2450;
import net.minecraft.class_7800;

public class OffroadItems {
   private static final SimulatedRegistrate REGISTRATE = Offroad.getRegistrate();
   public static final ItemEntry<TireItem> SMALL_TIRE = REGISTRATE.item("small_tire", TireItem::new)
      .properties(x -> x.method_57349(OffroadDataComponents.TIRE, TireLike.SMALL_TIRE))
      .recipe(
         (c, p) -> class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10454(AllBlocks.SHAFT)
            .method_10454(class_1802.field_8551)
            .method_10442("has_ingredient", RegistrateRecipeProvider.has((class_1935)AllBlocks.SHAFT.get()))
            .method_10431(p.getCallback())
      )
      .model(AssetLookup.itemModelWithPartials())
      .register();
   public static final ItemEntry<TireItem> TIRE = REGISTRATE.item("tire", TireItem::new)
      .properties(x -> x.method_57349(OffroadDataComponents.TIRE, TireLike.TIRE))
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10439(" K ")
            .method_10439("KSK")
            .method_10439(" K ")
            .method_10434('K', class_1802.field_8551.method_8389())
            .method_10434('S', AllBlocks.SHAFT.method_8389())
            .method_10429("has_ingredient", RegistrateRecipeProvider.has((class_1935)AllBlocks.SHAFT.get()))
            .method_10431(p.getCallback())
      )
      .model(AssetLookup.itemModelWithPartials())
      .register();
   public static final ItemEntry<TireItem> LARGE_TIRE = REGISTRATE.item("large_tire", TireItem::new)
      .properties(x -> x.method_57349(OffroadDataComponents.TIRE, TireLike.LARGE_TIRE))
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10439(" B ")
            .method_10439("BSB")
            .method_10439(" B ")
            .method_10434('B', AllBlocks.BELT.method_8389())
            .method_10434('S', AllBlocks.SHAFT.method_8389())
            .method_10429("has_ingredient", RegistrateRecipeProvider.has((class_1935)AllBlocks.SHAFT.get()))
            .method_10431(p.getCallback())
      )
      .model(AssetLookup.itemModelWithPartials())
      .register();
   public static final ItemEntry<TireItem> MONSTROUS_TIRE = REGISTRATE.item("monstrous_tire", TireItem::new)
      .properties(x -> x.method_57349(OffroadDataComponents.TIRE, TireLike.MONSTROUS_TIRE))
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10439(" K ")
            .method_10439("KSK")
            .method_10439(" K ")
            .method_10434('K', class_2246.field_10342.method_8389())
            .method_10434('S', AllBlocks.SHAFT.method_8389())
            .method_10429("has_ingredient", RegistrateRecipeProvider.has((class_1935)AllBlocks.SHAFT.get()))
            .method_10431(p.getCallback())
      )
      .model(AssetLookup.itemModelWithPartials())
      .register();

   public static void init() {
   }
}
