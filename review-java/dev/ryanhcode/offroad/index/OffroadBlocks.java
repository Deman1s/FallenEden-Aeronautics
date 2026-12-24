package dev.ryanhcode.offroad.index;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllTags.AllBlockTags;
import com.simibubi.create.api.behaviour.movement.MovementBehaviour;
import com.simibubi.create.content.contraptions.actors.roller.RollerBlockItem;
import com.simibubi.create.foundation.data.BlockStateGen;
import com.simibubi.create.foundation.data.ModelGen;
import com.simibubi.create.foundation.data.SharedProperties;
import com.simibubi.create.foundation.data.TagGen;
import com.simibubi.create.foundation.data.recipe.CommonMetal;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import com.tterrag.registrate.util.entry.BlockEntry;
import dev.ryanhcode.offroad.Offroad;
import dev.ryanhcode.offroad.config.server.OffroadStress;
import dev.ryanhcode.offroad.content.blocks.borehead_bearing.BoreheadBearingBlock;
import dev.ryanhcode.offroad.content.blocks.rock_cutting_wheel.RockCuttingWheelBlock;
import dev.ryanhcode.offroad.content.blocks.rock_cutting_wheel.RockCuttingWheelMovementBehaviour;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlock;
import dev.ryanhcode.offroad.content.components.TireLike;
import dev.simulated_team.simulated.data.SimBlockStateGen;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import net.minecraft.class_1921;
import net.minecraft.class_1935;
import net.minecraft.class_2447;
import net.minecraft.class_2498;
import net.minecraft.class_3489;
import net.minecraft.class_3620;
import net.minecraft.class_6862;
import net.minecraft.class_7800;
import net.minecraft.class_4970.class_2251;

public class OffroadBlocks {
   private static final SimulatedRegistrate REGISTRATE = Offroad.getRegistrate();
   public static final BlockEntry<BoreheadBearingBlock> BOREHEAD_BEARING_BLOCK = ((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                     "borehead_bearing", BoreheadBearingBlock::new
                  )
                  .initialProperties(SharedProperties::softMetal)
                  .properties(p -> p.method_31710(class_3620.field_15978).method_9626(class_2498.field_22150).method_29292().method_22488())
                  .transform(TagGen.pickaxeOnly()))
               .properties(p -> p.method_31710(class_3620.field_15978).method_22488().method_26236((state, level, pos) -> false))
               .transform(TagGen.pickaxeOnly()))
            .transform(OffroadStress.setImpact(8.0)))
         .addLayer(() -> class_1921::method_23579)
         .blockstate(BlockStateGen.directionalAxisBlockProvider())
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("S")
               .method_10439("G")
               .method_10439("I")
               .method_10433('S', class_3489.field_15534)
               .method_10434('G', AllBlocks.GEARBOX)
               .method_10434('I', AllBlocks.INDUSTRIAL_IRON_BLOCK)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.INDUSTRIAL_IRON_BLOCK))
               .method_10431(p.getCallback())
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<RockCuttingWheelBlock> ROCK_CUTTER_BLOCK = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "rockcutting_wheel", RockCuttingWheelBlock::new
               )
               .initialProperties(SharedProperties::softMetal)
               .properties(p -> p.method_31710(class_3620.field_15978).method_9626(class_2498.field_22150).method_29292().method_22488())
               .transform(TagGen.pickaxeOnly()))
            .onRegister(MovementBehaviour.movementBehaviour(new RockCuttingWheelMovementBehaviour())))
         .properties(class_2251::method_22488)
         .addLayer(() -> class_1921::method_23579)
         .blockstate(SimBlockStateGen::directionalAxisBlock)
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("C")
               .method_10439("G")
               .method_10439("S")
               .method_10434('C', AllBlocks.CRUSHING_WHEEL)
               .method_10434('G', AllBlocks.INDUSTRIAL_IRON_BLOCK)
               .method_10434('S', CommonMetal.IRON.plates)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.INDUSTRIAL_IRON_BLOCK))
               .method_10431(p.getCallback())
         )
         .item()
         .properties(x -> x.method_57349(OffroadDataComponents.TIRE, TireLike.ROCKCUTTING_WHEEL))
         .transform(ModelGen.customItemModel()))
      .lang("Rock Cutting Wheel")
      .register();
   public static final BlockEntry<WheelMountBlock> WHEEL_MOUNT = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "wheel_mount", WheelMountBlock::new
               )
               .initialProperties(SharedProperties::stone)
               .properties(p -> p.method_31710(class_3620.field_15978).method_22488().method_26236((state, level, pos) -> false))
               .transform(TagGen.axeOrPickaxe()))
            .addLayer(() -> class_1921::method_23579)
            .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag})
            .blockstate(BlockStateGen.horizontalBlockProvider(true))
            .transform(OffroadStress.setImpact(16.0)))
         .item(RollerBlockItem::new)
         .transform(ModelGen.customItemModel()))
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10439("C")
            .method_10439("S")
            .method_10439("P")
            .method_10434('C', AllBlocks.ANDESITE_CASING)
            .method_10434('S', SimItems.SPRING)
            .method_10434('P', CommonMetal.IRON.plates)
            .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.ANDESITE_CASING))
            .method_10431(p.getCallback())
      )
      .register();

   public static void init() {
   }
}
