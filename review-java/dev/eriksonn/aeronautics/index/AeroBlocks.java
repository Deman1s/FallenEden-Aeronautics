package dev.eriksonn.aeronautics.index;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.decoration.encasing.EncasingRegistry;
import com.simibubi.create.foundation.block.DyedBlockList;
import com.simibubi.create.foundation.block.connected.SimpleCTBehaviour;
import com.simibubi.create.foundation.data.AssetLookup;
import com.simibubi.create.foundation.data.BlockStateGen;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.ModelGen;
import com.simibubi.create.foundation.data.SharedProperties;
import com.simibubi.create.foundation.data.TagGen;
import com.simibubi.create.foundation.data.modelgen.BlockModelBuilder;
import com.simibubi.create.foundation.data.modelgen.ConfiguredModel;
import com.simibubi.create.foundation.data.recipe.CommonMetal;
import com.simibubi.create.foundation.utility.DyeHelper;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.providers.RegistrateLangProvider;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.nullness.NonNullUnaryOperator;
import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.config.server.AeroStress;
import dev.eriksonn.aeronautics.content.blocks.hot_air.envelope.EnvelopeBlock;
import dev.eriksonn.aeronautics.content.blocks.hot_air.envelope.EnvelopeEncasedShaftBlock;
import dev.eriksonn.aeronautics.content.blocks.hot_air.hot_air_burner.HotAirBurnerBlock;
import dev.eriksonn.aeronautics.content.blocks.hot_air.steam_vent.SteamVentBlock;
import dev.eriksonn.aeronautics.content.blocks.mounted_potato_cannon.MountedPotatoCannonBlock;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.gyroscopic_propeller_bearing.GyroscopicPropellerBearingBlock;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.propeller_bearing.PropellerBearingBlock;
import dev.eriksonn.aeronautics.content.blocks.propeller.small.andesite.AndesitePropellerBlock;
import dev.eriksonn.aeronautics.content.blocks.propeller.small.smart_propeller.SmartPropellerBlock;
import dev.eriksonn.aeronautics.content.blocks.propeller.small.wooden.WoodenPropellerBlock;
import dev.eriksonn.aeronautics.content.components.Levitating;
import dev.eriksonn.aeronautics.data.AeroBlockStateGen;
import dev.ryanhcode.sable.index.SableTags;
import dev.simulated_team.simulated.data.SimBlockStateGen;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.index.sounds.SimLazySoundType;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import dev.simulated_team.simulated.registrate.simulated_tab.CreativeTabItemTransforms;
import falleneden.aero.RegistryBridge;
import net.minecraft.class_1299;
import net.minecraft.class_1747;
import net.minecraft.class_1767;
import net.minecraft.class_1802;
import net.minecraft.class_1922;
import net.minecraft.class_1935;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2358;
import net.minecraft.class_2447;
import net.minecraft.class_2450;
import net.minecraft.class_2498;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3417;
import net.minecraft.class_3481;
import net.minecraft.class_3489;
import net.minecraft.class_44;
import net.minecraft.class_55;
import net.minecraft.class_6862;
import net.minecraft.class_77;
import net.minecraft.class_7800;
import net.minecraft.class_7924;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_4970.class_2251;
import net.minecraft.class_55.class_56;

public class AeroBlocks {
   private static final SimulatedRegistrate REGISTRATE = Aeronautics.getRegistrate();
   public static final BlockEntry<EnvelopeBlock> WHITE_ENVELOPE_BLOCK = ((BlockBuilder)((BlockBuilder)REGISTRATE.block(
               "white_envelope", p -> new EnvelopeBlock(p, class_1767.field_7952)
            )
            .lang("Hot Air Envelope")
            .initialProperties(SharedProperties::wooden)
            .properties(p -> p.method_26235(AeroBlocks::neverSpawn))
            .properties(
               p -> p.method_9626(
                  new SimLazySoundType(
                     1.0F,
                     1.0F,
                     AeroSoundEvents.ENVELOPE_BREAK::event,
                     () -> class_3417.field_15181,
                     AeroSoundEvents.ENVELOPE_PLACE::event,
                     AeroSoundEvents.ENVELOPE_HIT::event,
                     () -> class_3417.field_15048
                  )
               )
            )
            .properties(p -> p.method_51517(class_1767.field_7952))
            .blockstate(
               (c, p) -> p.simpleBlock(
                  (class_2248)c.get(), p.models().cubeAll(c.getName(), p.modLoc("block/envelope_block/envelope_" + class_1767.field_7952.method_7792()))
               )
            )
            .recipe(
               (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 4)
                  .method_10439("WS")
                  .method_10439("SW")
                  .method_10434('W', DyeHelper.getWoolOfDye(class_1767.field_7952))
                  .method_10434('S', class_1802.field_8600)
                  .method_10435("aeronautics:envelope")
                  .method_10429("has_ingredient", RegistrateRecipeProvider.has(class_3489.field_15544))
                  .method_10431(p.getCallback())
            )
            .tag(new class_6862[]{AeroTags.BlockTags.ENVELOPE})
            .tag(new class_6862[]{class_3481.field_33713})
            .transform(flammable(30, 60)))
         .item()
         .tag(new class_6862[]{AeroTags.ItemTags.ENVELOPE})
         .tag(new class_6862[]{AeroTags.ItemTags.SHAFTLESS_ENVELOPE})
         .build())
      .register();
   public static final DyedBlockList<EnvelopeBlock> DYED_ENVELOPE_BLOCKS = new DyedBlockList(
      color -> {
         String colorName = color.method_15434();
         return color == class_1767.field_7952
            ? WHITE_ENVELOPE_BLOCK
            : ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(colorName + "_envelope", p -> new EnvelopeBlock(p, color))
                        .lang(RegistrateLangProvider.toEnglishName(color.method_7792()) + " Hot Air Envelope")
                        .initialProperties(SharedProperties::wooden)
                        .properties(p -> p.method_26235(AeroBlocks::neverSpawn))
                        .properties(
                           p -> p.method_9626(
                              new SimLazySoundType(
                                 1.0F,
                                 1.0F,
                                 AeroSoundEvents.ENVELOPE_BREAK::event,
                                 () -> class_3417.field_15181,
                                 AeroSoundEvents.ENVELOPE_PLACE::event,
                                 AeroSoundEvents.ENVELOPE_HIT::event,
                                 () -> class_3417.field_15048
                              )
                           )
                        )
                        .properties(p -> p.method_51517(color))
                        .blockstate(
                           (c, p) -> p.simpleBlock((class_2248)c.get(), p.models().cubeAll(c.getName(), p.modLoc("block/envelope_block/envelope_" + colorName)))
                        )
                        .recipe(
                           (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 4)
                              .method_10439("WS")
                              .method_10439("SW")
                              .method_10434('W', DyeHelper.getWoolOfDye(color))
                              .method_10434('S', class_1802.field_8600)
                              .method_10435("aeronautics:envelope")
                              .method_10429("has_ingredient", RegistrateRecipeProvider.has(class_3489.field_15544))
                              .method_10431(p.getCallback())
                        )
                        .tag(new class_6862[]{AeroTags.BlockTags.ENVELOPE})
                        .tag(new class_6862[]{class_3481.field_33713})
                        .transform(CreativeTabItemTransforms.VisibilityType.SEARCH_ONLY.applyBlock()))
                     .transform(flammable(30, 60)))
                  .item()
                  .tag(new class_6862[]{AeroTags.ItemTags.ENVELOPE})
                  .tag(new class_6862[]{AeroTags.ItemTags.SHAFTLESS_ENVELOPE})
                  .build())
               .register();
      }
   );
   public static final DyedBlockList<EnvelopeEncasedShaftBlock> ENVELOPE_ENCASED_SHAFTS = new DyedBlockList(
      color -> {
         String colorName = color.method_15434();
         return ((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                              colorName + "_envelope_encased_shaft", p -> EnvelopeEncasedShaftBlock.withCanvas(p, color)
                           )
                           .initialProperties(SharedProperties::wooden)
                           .properties(p -> p.method_9626(class_2498.field_16498))
                           .properties(class_2251::method_22488)
                           .properties(
                              p -> p.method_9626(
                                 new SimLazySoundType(
                                    1.0F,
                                    1.0F,
                                    AeroSoundEvents.ENVELOPE_BREAK::event,
                                    () -> class_3417.field_15181,
                                    AeroSoundEvents.ENVELOPE_PLACE::event,
                                    AeroSoundEvents.ENVELOPE_HIT::event,
                                    () -> class_3417.field_15048
                                 )
                              )
                           )
                           .properties(p -> p.method_51517(color))
                           .transform(b -> (BlockBuilder)b.transform(EncasingRegistry.addVariantTo(AllBlocks.SHAFT))))
                        .blockstate(
                           (c, p) -> BlockStateGen.axisBlock(
                              c,
                              p,
                              blockState -> ((BlockModelBuilder)p.models()
                                    .withExistingParent(colorName + "_envelope_encased_shaft", p.modLoc("block/envelope_encased_shaft/block")))
                                 .texture("0", p.modLoc("block/envelope_block/envelope_" + colorName))
                           )
                        )
                        .loot(
                           (p, b) -> p.method_45988(
                              b,
                              p.method_45976(DYED_ENVELOPE_BLOCKS.get(color))
                                 .method_336(
                                    (class_56)p.method_45978(
                                       (class_1935)AllBlocks.SHAFT.get(),
                                       class_55.method_347()
                                          .method_352(class_44.method_32448(1.0F))
                                          .method_351(class_77.method_411((class_1935)AllBlocks.SHAFT.get()))
                                    )
                                 )
                           )
                        )
                        .tag(new class_6862[]{AeroTags.BlockTags.ENVELOPE})
                        .transform(TagGen.axeOnly()))
                     .transform(EncasingRegistry.addVariantTo(AllBlocks.SHAFT)))
                  .transform(CreativeTabItemTransforms.VisibilityType.INVISIBLE.applyBlock()))
               .item()
               .tag(new class_6862[]{AeroTags.ItemTags.ENVELOPE})
               .transform(
                  b -> (BlockBuilder)b.model(SimBlockStateGen.coloredBlockItemModel("envelope_block/envelope_" + colorName, "envelope_encased_shaft/item"))
                     .build()
               ))
            .register();
      }
   );
   public static final BlockEntry<HotAirBurnerBlock> HOT_AIR_BURNER = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "adjustable_burner", HotAirBurnerBlock::new
               )
               .lang("Hot Air Burner")
               .initialProperties(SharedProperties::stone)
               .properties(p -> p.method_9626(class_2498.field_22150))
               .properties(class_2251::method_22488)
               .properties(p -> p.method_9631(HotAirBurnerBlock::getLightPower))
               .blockstate(
                  (ctx, prov) -> BlockStateGen.simpleBlock(
                     ctx,
                     prov,
                     blockState -> prov.models()
                        .getExistingFile(
                           prov.modLoc(
                              "block/"
                                 + ctx.getName()
                                 + "/block_"
                                 + ((HotAirBurnerBlock.Variant)blockState.method_11654(HotAirBurnerBlock.VARIANT)).method_15434()
                           )
                        )
                  )
               )
               .onRegister(block -> RegistryBridge.assignBlock(AeroDisplaySources.GAS_DISPLAY, block)))
            .transform(TagGen.pickaxeOnly()))
         .item()
         .transform(ModelGen.customItemModel()))
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10439("S S")
            .method_10439("SCS")
            .method_10439("ARA")
            .method_10434('S', CommonMetal.IRON.plates)
            .method_10434('A', AllItems.ANDESITE_ALLOY)
            .method_10433('C', AeroTags.ItemTags.BURNER_FIRE)
            .method_10434('R', class_1802.field_8725)
            .method_10429("has_ingredient", RegistrateRecipeProvider.has(class_1802.field_8725))
            .method_10431(p.getCallback())
      )
      .register();
   public static final BlockEntry<SteamVentBlock> STEAM_VENT = ((BlockBuilder)((BlockBuilder)REGISTRATE.block("steam_vent", SteamVentBlock::new)
            .initialProperties(SharedProperties::stone)
            .properties(p -> p.method_9626(class_2498.field_22150))
            .properties(class_2251::method_22488)
            .blockstate(
               (ctx, prov) -> prov.horizontalBlock(
                  (class_2248)ctx.get(),
                  blockState -> prov.models()
                     .getExistingFile(
                        prov.modLoc(
                           "block/" + ctx.getName() + "/block_" + ((SteamVentBlock.Variant)blockState.method_11654(SteamVentBlock.VARIANT)).method_15434()
                        )
                     )
               )
            )
            .item()
            .transform(ModelGen.customItemModel()))
         .onRegister(block -> RegistryBridge.assignBlock(AeroDisplaySources.GAS_DISPLAY, block)))
      .tag(new class_6862[]{class_3481.field_33715})
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10439("G")
            .method_10439("C")
            .method_10433('G', AeroTags.ItemTags.GOLD_SHEET)
            .method_10434('C', class_2246.field_27119)
            .method_10429("has_ingredient", RegistrateRecipeProvider.has(CommonMetal.COPPER.ingots))
            .method_10431(p.getCallback())
      )
      .register();
   public static final BlockEntry<PropellerBearingBlock> PROPELLER_BEARING = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "propeller_bearing", PropellerBearingBlock::new
               )
               .initialProperties(SharedProperties::stone)
               .properties(p -> p.method_9626(class_2498.field_27204))
               .properties(class_2251::method_22488)
               .transform(AeroStress.setImpact(2.0)))
            .blockstate((ctx, prov) -> SimBlockStateGen.facingBlockstate(ctx, prov, "block/propeller_bearing/block"))
            .transform(TagGen.axeOrPickaxe()))
         .item()
         .transform(ModelGen.customItemModel()))
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10439(" A ")
            .method_10439(" S ")
            .method_10439(" B ")
            .method_10433('A', class_3489.field_15534)
            .method_10434('B', AllBlocks.BRASS_CASING)
            .method_10434('S', CommonMetal.IRON.plates)
            .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.BRASS_CASING))
            .method_10431(p.getCallback())
      )
      .register();
   public static final BlockEntry<GyroscopicPropellerBearingBlock> GYROSCOPIC_PROPELLER_BEARING = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "gyroscopic_propeller_bearing", GyroscopicPropellerBearingBlock::new
               )
               .initialProperties(SharedProperties::stone)
               .properties(p -> p.method_9626(class_2498.field_27204))
               .transform(AeroStress.setImpact(2.0)))
            .properties(class_2251::method_22488)
            .blockstate((ctx, prov) -> SimBlockStateGen.facingBlockstate(ctx, prov, "block/gyroscopic_propeller_bearing/block"))
            .transform(TagGen.axeOrPickaxe()))
         .item()
         .transform(ModelGen.customItemModel()))
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10439(" A ")
            .method_10439(" G ")
            .method_10439(" B ")
            .method_10433('A', class_3489.field_15534)
            .method_10434('B', AllBlocks.BRASS_CASING)
            .method_10434('G', SimItems.GYRO_MECHANISM)
            .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.BRASS_CASING))
            .method_10431(p.getCallback())
      )
      .register();
   public static final BlockEntry<SmartPropellerBlock> SMART_PROPELLER = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "smart_propeller", SmartPropellerBlock::new
               )
               .initialProperties(SharedProperties::softMetal)
               .transform(TagGen.axeOrPickaxe()))
            .transform(AeroStress.setImpact(4.0)))
         .blockstate(
            (ctx, prov) -> prov.getVariantBuilder((class_2248)ctx.getEntry())
               .forAllStates(
                  state -> ConfiguredModel.builder()
                     .modelFile(AssetLookup.partialBaseModel(ctx, prov, new String[0]))
                     .rotationY(state.method_11654(class_2741.field_12529) == class_2351.field_11048 ? 90 : 0)
                     .rotationX(state.method_11654(SmartPropellerBlock.CEILING) ? 180 : 0)
                     .build()
               )
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 2)
            .method_10439("P")
            .method_10439("G")
            .method_10439("B")
            .method_10434('P', AllItems.PROPELLER)
            .method_10434('G', SimItems.GYRO_MECHANISM)
            .method_10434('B', AllBlocks.BRASS_CASING)
            .method_10429("has_ingredient", RegistrateRecipeProvider.has(SimItems.GYRO_MECHANISM))
            .method_10431(p.getCallback())
      )
      .register();
   public static final BlockEntry<AndesitePropellerBlock> ANDESITE_PROPELLER = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "andesite_propeller", AndesitePropellerBlock::new
               )
               .initialProperties(SharedProperties::wooden)
               .transform(TagGen.axeOrPickaxe()))
            .properties(p -> p.method_9626(class_2498.field_11547))
            .transform(AeroStress.setImpact(4.0)))
         .blockstate(BlockStateGen.directionalBlockProvider(true))
         .item()
         .transform(ModelGen.customItemModel()))
      .recipe(
         (c, p) -> {
            class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10454((class_1935)AeroBlocks.WOODEN_PROPELLER.get())
               .method_10452("aeronautics:propeller_style")
               .method_10442("has_ingredient", RegistrateRecipeProvider.has((class_1935)AllItems.PROPELLER.get()))
               .method_17972(p.getCallback(), Aeronautics.path(c.getName() + "_from_andesite"));
            class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("P")
               .method_10439("C")
               .method_10439("S")
               .method_10434('P', AllItems.PROPELLER)
               .method_10433('C', class_3489.field_15534)
               .method_10434('S', AllBlocks.SHAFT)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has((class_1935)AllItems.PROPELLER.get()))
               .method_10431(p.getCallback());
         }
      )
      .register();
   public static final BlockEntry<WoodenPropellerBlock> WOODEN_PROPELLER = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "wooden_propeller", WoodenPropellerBlock::new
               )
               .initialProperties(SharedProperties::wooden)
               .transform(TagGen.axeOrPickaxe()))
            .properties(p -> p.method_9626(class_2498.field_11547))
            .transform(AeroStress.setImpact(4.0)))
         .blockstate(BlockStateGen.directionalBlockProvider(true))
         .recipe(
            (c, p) -> class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10454(ANDESITE_PROPELLER)
               .method_10452("aeronautics:propeller_style")
               .method_10442("has_ingredient", RegistrateRecipeProvider.has(AllItems.PROPELLER))
               .method_17972(p.getCallback(), Aeronautics.path(c.getName() + "_from_andesite"))
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<MountedPotatoCannonBlock> MOUNTED_POTATO_CANNON = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "mounted_potato_cannon", MountedPotatoCannonBlock::new
               )
               .initialProperties(SharedProperties::stone)
               .blockstate(AeroBlockStateGen::directionalPoweredAxisBlockstate)
               .properties(class_2251::method_22488)
               .transform(AeroStress.setImpact(2.0)))
            .transform(TagGen.pickaxeOnly()))
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<class_2248> LEVITITE = ((BlockBuilder)((BlockBuilder)REGISTRATE.block("levitite", class_2248::new)
            .properties(p -> p.method_9631($ -> 10))
            .properties(class_2251::method_42327)
            .properties(p -> p.method_9629(7.0F, 20.0F))
            .properties(
               p -> p.method_9626(
                  new SimLazySoundType(
                     1.0F,
                     1.0F,
                     AeroSoundEvents.LEVITITE_BREAK::event,
                     () -> class_3417.field_26941,
                     AeroSoundEvents.LEVITITE_PLACE::event,
                     () -> class_3417.field_26982,
                     () -> class_3417.field_26981
                  )
               )
            )
            .tag(new class_6862[]{class_3481.field_33715, AeroTags.BlockTags.LEVITITE})
            .onRegister(CreateRegistrate.connectedTextures(() -> new SimpleCTBehaviour(AeroSpriteShift.LEVITITE))))
         .tag(new class_6862[]{SableTags.ALWAYS_CHUNK_RENDERING})
         .item(class_1747::new)
         .tag(new class_6862[]{AeroTags.ItemTags.LEVITITE})
         .properties(p -> p.method_57349(AeroDataComponents.LEVITATING, Levitating.LEVITITE))
         .build())
      .register();
   public static final BlockEntry<class_2248> PEARLESCENT_LEVITITE = ((BlockBuilder)((BlockBuilder)REGISTRATE.block("pearlescent_levitite", class_2248::new)
            .properties(p -> p.method_9631($ -> 10))
            .properties(class_2251::method_42327)
            .properties(p -> p.method_9629(7.0F, 20.0F))
            .properties(
               p -> p.method_9626(
                  new SimLazySoundType(
                     1.0F,
                     1.0F,
                     AeroSoundEvents.LEVITITE_BREAK::event,
                     () -> class_3417.field_26941,
                     AeroSoundEvents.LEVITITE_PLACE::event,
                     () -> class_3417.field_26982,
                     () -> class_3417.field_26981
                  )
               )
            )
            .tag(new class_6862[]{class_3481.field_33715, AeroTags.BlockTags.LEVITITE})
            .onRegister(CreateRegistrate.connectedTextures(() -> new SimpleCTBehaviour(AeroSpriteShift.PEARLESCENT_LEVITITE))))
         .tag(new class_6862[]{SableTags.ALWAYS_CHUNK_RENDERING})
         .item(class_1747::new)
         .tag(new class_6862[]{AeroTags.ItemTags.LEVITITE})
         .properties(p -> p.method_57349(AeroDataComponents.LEVITATING, Levitating.PEARLESCENT_LEVITITE))
         .build())
      .register();

   private static Boolean neverSpawn(class_2680 state, class_1922 blockGetter, class_2338 pos, class_1299<?> entity) {
      return false;
   }

   private static <B extends class_2248, R> NonNullUnaryOperator<BlockBuilder<B, R>> flammable(int encouragement, int flamability) {
      return builder -> (BlockBuilder)builder.onRegisterAfter(
         class_7924.field_41254, block -> ((class_2358)class_2246.field_10036).method_10189(block, encouragement, flamability)
      );
   }

   public static void init() {
   }
}
