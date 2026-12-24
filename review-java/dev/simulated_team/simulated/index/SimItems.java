package dev.simulated_team.simulated.index;

import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;
import com.simibubi.create.foundation.data.AssetLookup;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.recipe.CommonMetal;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import com.tterrag.registrate.util.entry.ItemEntry;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.entities.diagram.DiagramItem;
import dev.simulated_team.simulated.content.entities.honey_glue.HoneyGlueItem;
import dev.simulated_team.simulated.content.items.plunger_launcher.PlungerLauncherItem;
import dev.simulated_team.simulated.content.items.rope.RopeItem.RopeItem;
import dev.simulated_team.simulated.content.items.spring.SpringItem;
import dev.simulated_team.simulated.content.physics_staff.PhysicsStaffItem;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import dev.simulated_team.simulated.registrate.simulated_tab.CreativeTabItemTransforms;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_1814;
import net.minecraft.class_1935;
import net.minecraft.class_2447;
import net.minecraft.class_2450;
import net.minecraft.class_2960;
import net.minecraft.class_3489;
import net.minecraft.class_6862;
import net.minecraft.class_7800;

public class SimItems {
   public static final SimulatedRegistrate REGISTRATE = Simulated.getRegistrate();
   public static final ItemEntry<DiagramItem> CONTRAPTION_DIAGRAM = REGISTRATE.item("contraption_diagram", DiagramItem::new)
      .recipe(
         (c, p) -> class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10454(class_1802.field_8407)
            .method_10454(SimBlocks.PHYSICS_ASSEMBLER)
            .method_10442("has_ingredient", RegistrateRecipeProvider.has(SimBlocks.PHYSICS_ASSEMBLER))
            .method_10431(p.getCallback())
      )
      .register();
   public static final ItemEntry<SpringItem> SPRING = REGISTRATE.item("spring", SpringItem::new)
      .properties(p -> p.method_57349(SimDataComponents.BOUNCINESS, 1.0F))
      .recipe(
         (ctx, prov) -> class_2447.method_10436(class_7800.field_40642, (class_1935)ctx.get(), 2)
            .method_10439("S")
            .method_10439("N")
            .method_10439("S")
            .method_10434('S', CommonMetal.IRON.plates)
            .method_10434('N', CommonMetal.IRON.nuggets)
            .method_10429("has_ingredient", RegistrateRecipeProvider.has(CommonMetal.IRON.plates))
            .method_10431(prov.getCallback())
      )
      .register();
   public static ItemEntry<RopeItem> ROPE_COUPLING = REGISTRATE.item("rope_coupling", RopeItem::new)
      .recipe(
         (ctx, prov) -> class_2447.method_10436(class_7800.field_40642, (class_1935)ctx.get(), 1)
            .method_10439(" S ")
            .method_10439("NSN")
            .method_10439(" S ")
            .method_10434('S', class_1802.field_8276)
            .method_10434('N', class_1802.field_8675)
            .method_10429("has_ingredient", RegistrateRecipeProvider.has(class_1802.field_8276))
            .method_10431(prov.getCallback())
      )
      .register();
   public static ItemEntry<class_1792> GYRO_MECHANISM = ingredient("gyroscopic_mechanism");
   public static ItemEntry<SequencedAssemblyItem> INCOMPLETE_GYRO_MECHANISM = ((ItemBuilder)REGISTRATE.item(
            "incomplete_gyroscopic_mechanism", SequencedAssemblyItem::new
         )
         .transform(CreativeTabItemTransforms.VisibilityType.INVISIBLE.applyItem()))
      .register();
   public static final ItemEntry<class_1792> ENGINE_ASSEMBLY = ingredient("engine_assembly");
   public static final ItemEntry<SequencedAssemblyItem> INCOMPLETE_ENGINE_ASSEMBLY = ((ItemBuilder)REGISTRATE.item(
            "incomplete_engine_assembly", SequencedAssemblyItem::new
         )
         .transform(CreativeTabItemTransforms.VisibilityType.INVISIBLE.applyItem()))
      .register();
   public static final ItemEntry<HoneyGlueItem> HONEY_GLUE = REGISTRATE.item("honey_glue", HoneyGlueItem::new)
      .properties(p -> p.method_7889(1).method_7895(100))
      .tag(new class_6862[]{class_3489.field_48310})
      .register();
   public static final ItemEntry<PhysicsStaffItem> PHYSICS_STAFF = REGISTRATE.item("creative_physics_staff", PhysicsStaffItem::new)
      .properties(p -> p.method_7894(class_1814.field_8904).method_7889(1))
      .model(AssetLookup.itemModelWithPartials())
      .register();
   public static final ItemEntry<PlungerLauncherItem> PLUNGER_LAUNCHER = REGISTRATE.item("plunger_launcher", PlungerLauncherItem::new)
      .properties(p -> p.method_7889(1).method_7895(200))
      .model(AssetLookup.itemModelWithPartials())
      .tag(new class_6862[]{class_3489.field_48310, class_3489.field_48310})
      .register();

   private static ItemEntry<class_1792> ingredient(String name) {
      return REGISTRATE.item(name, class_1792::new).register();
   }

   private static ItemBuilder<class_1792, CreateRegistrate> ingredientNoRegister(String name) {
      return REGISTRATE.item(name, class_1792::new);
   }

   public static void register() {
   }

   static {
      REGISTRATE.addExtraItem(class_2960.method_60656("slime_ball"));
   }
}
