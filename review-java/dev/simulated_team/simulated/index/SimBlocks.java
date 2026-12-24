package dev.simulated_team.simulated.index;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.Create;
import com.simibubi.create.AllTags.AllBlockTags;
import com.simibubi.create.api.behaviour.movement.MovementBehaviour;
import com.simibubi.create.foundation.block.DyedBlockList;
import com.simibubi.create.foundation.block.ItemUseOverrides;
import com.simibubi.create.foundation.data.AssetLookup;
import com.simibubi.create.foundation.data.BlockStateGen;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.ModelGen;
import com.simibubi.create.foundation.data.SharedProperties;
import com.simibubi.create.foundation.data.TagGen;
import com.simibubi.create.foundation.data.modelgen.BlockModelBuilder;
import com.simibubi.create.foundation.data.modelgen.ItemModelBuilder;
import com.simibubi.create.foundation.data.recipe.CommonMetal;
import com.simibubi.create.foundation.item.ItemDescription;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import com.tterrag.registrate.util.entry.BlockEntry;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.config.server.blocks.SimStress;
import dev.simulated_team.simulated.content.blocks.altitude_sensor.AltitudeSensorBlock;
import dev.simulated_team.simulated.content.blocks.altitude_sensor.AltitudeSensorMovementBehaviour;
import dev.simulated_team.simulated.content.blocks.analog_transmission.AnalogTransmissionBlock;
import dev.simulated_team.simulated.content.blocks.auger_shaft.AugerCogBlock;
import dev.simulated_team.simulated.content.blocks.auger_shaft.AugerShaftBlock;
import dev.simulated_team.simulated.content.blocks.directional_gearshift.DirectionalGearshiftBlock;
import dev.simulated_team.simulated.content.blocks.directional_gearshift.DirectionalGearshiftGenerator;
import dev.simulated_team.simulated.content.blocks.docking_connector.DockingConnectorBlock;
import dev.simulated_team.simulated.content.blocks.docking_connector.PairedDockingConnectorBlock;
import dev.simulated_team.simulated.content.blocks.gimbal_sensor.GimbalSensorBlock;
import dev.simulated_team.simulated.content.blocks.handle.HandleBlock;
import dev.simulated_team.simulated.content.blocks.lasers.laser_pointer.LaserPointerBlock;
import dev.simulated_team.simulated.content.blocks.lasers.laser_sensor.LaserSensorBlock;
import dev.simulated_team.simulated.content.blocks.lasers.optical_sensor.OpticalSensorBlock;
import dev.simulated_team.simulated.content.blocks.merging_glue.MergingGlueBlock;
import dev.simulated_team.simulated.content.blocks.nameplate.NameplateBlock;
import dev.simulated_team.simulated.content.blocks.nameplate.NameplateBlockTarget;
import dev.simulated_team.simulated.content.blocks.nav_table.NavTableBlock;
import dev.simulated_team.simulated.content.blocks.physics_assembler.PhysicsAssemblerBlock;
import dev.simulated_team.simulated.content.blocks.portable_engine.PortableEngineBlock;
import dev.simulated_team.simulated.content.blocks.redstone.directional_receiver.DirectionalLinkedReceiverBlock;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterBlock;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterItem;
import dev.simulated_team.simulated.content.blocks.redstone.modulating_receiver.ModulatingLinkedReceiverBlock;
import dev.simulated_team.simulated.content.blocks.redstone.redstone_accumulator.RedstoneAccumulatorBlock;
import dev.simulated_team.simulated.content.blocks.redstone.redstone_accumulator.RedstoneAccumulatorBlockStateGen;
import dev.simulated_team.simulated.content.blocks.redstone.redstone_inductor.RedstoneInductorBlock;
import dev.simulated_team.simulated.content.blocks.redstone_magnet.RedstoneMagnetBlock;
import dev.simulated_team.simulated.content.blocks.rope.rope_connector.RopeConnectorBlock;
import dev.simulated_team.simulated.content.blocks.rope.rope_winch.RopeWinchBlock;
import dev.simulated_team.simulated.content.blocks.spring.SpringBlock;
import dev.simulated_team.simulated.content.blocks.steering_wheel.SteeringWheelBlock;
import dev.simulated_team.simulated.content.blocks.steering_wheel.SteeringWheelGenerator;
import dev.simulated_team.simulated.content.blocks.swivel_bearing.SwivelBearingBlock;
import dev.simulated_team.simulated.content.blocks.swivel_bearing.link_block.SwivelBearingPlateBlock;
import dev.simulated_team.simulated.content.blocks.symmetric_sail.SymmetricSailBlock;
import dev.simulated_team.simulated.content.blocks.throttle_lever.ThrottleLeverBlock;
import dev.simulated_team.simulated.content.blocks.torsion_spring.TorsionSpringBlock;
import dev.simulated_team.simulated.content.blocks.velocity_sensor.VelocitySensorBlock;
import dev.simulated_team.simulated.data.SimBlockStateGen;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import dev.simulated_team.simulated.registrate.simulated_tab.CreativeTabItemTransforms;
import dev.simulated_team.simulated.service.SimBlockStateService;
import falleneden.aero.RegistryBridge;
import net.minecraft.class_1747;
import net.minecraft.class_1767;
import net.minecraft.class_1769;
import net.minecraft.class_1802;
import net.minecraft.class_1921;
import net.minecraft.class_1922;
import net.minecraft.class_1935;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2447;
import net.minecraft.class_2450;
import net.minecraft.class_2498;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2960;
import net.minecraft.class_3481;
import net.minecraft.class_3489;
import net.minecraft.class_3619;
import net.minecraft.class_3620;
import net.minecraft.class_6862;
import net.minecraft.class_7800;
import net.minecraft.class_7924;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;

public class SimBlocks {
   private static final SimulatedRegistrate REGISTRATE = Simulated.getRegistrate();
   public static final BlockEntry<PhysicsAssemblerBlock> PHYSICS_ASSEMBLER = ((BlockBuilder)REGISTRATE.block("physics_assembler", PhysicsAssemblerBlock::new)
         .initialProperties(SharedProperties::wooden)
         .tag(new class_6862[]{class_3481.field_33715})
         .tag(new class_6862[]{class_3481.field_33713})
         .blockstate((c, p) -> p.horizontalFaceBlock((class_2248)c.get(), AssetLookup.partialBaseModel(c, p, new String[0])))
         .item()
         .transform(ModelGen.customItemModel()))
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10439("   ")
            .method_10439(" N ")
            .method_10439("ARA")
            .method_10434('A', AllItems.ANDESITE_ALLOY)
            .method_10434('N', class_1802.field_8865)
            .method_10434('R', AllBlocks.ANDESITE_CASING)
            .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.ANDESITE_CASING))
            .method_10431(p.getCallback())
      )
      .register();
   public static final BlockEntry<SwivelBearingBlock> SWIVEL_BEARING = ((BlockBuilder)((BlockBuilder)REGISTRATE.block("swivel_bearing", SwivelBearingBlock::new)
            .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag})
            .tag(new class_6862[]{AllBlockTags.NON_MOVABLE.tag})
            .initialProperties(SharedProperties::netheriteMetal)
            .properties(properties -> properties.method_36557(5.0F))
            .addLayer(() -> class_1921::method_23579)
            .blockstate(
               (ctx, prov) -> prov.directionalBlock(
                  (class_2248)ctx.getEntry(),
                  blockState -> prov.models()
                     .getExistingFile(prov.modLoc("block/swivel_bearing/block" + (blockState.method_11654(SwivelBearingBlock.ASSEMBLED) ? "_assembled" : "")))
               )
            )
            .transform(SimStress.setImpact(4.0)))
         .tag(new class_6862[]{class_3481.field_33715})
         .properties(class_2251::method_22488)
         .item()
         .transform(ModelGen.customItemModel(new String[]{"swivel_bearing", "item"})))
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10439(" A ")
            .method_10439(" B ")
            .method_10439(" C ")
            .method_10433('A', class_3489.field_15534)
            .method_10434('B', AllBlocks.INDUSTRIAL_IRON_BLOCK)
            .method_10434('C', AllBlocks.COGWHEEL)
            .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.ANDESITE_CASING))
            .method_10431(p.getCallback())
      )
      .register();
   public static final BlockEntry<SwivelBearingPlateBlock> SWIVEL_BEARING_LINK_BLOCK = REGISTRATE.block(
         "swivel_bearing_link_block", SwivelBearingPlateBlock::new
      )
      .tag(new class_6862[]{AllBlockTags.NON_MOVABLE.tag})
      .blockstate(
         (ctx, prov) -> prov.directionalBlock(
            (class_2248)ctx.getEntry(), blockState -> prov.models().getExistingFile(prov.modLoc("block/swivel_bearing/bearing_plate"))
         )
      )
      .initialProperties(SharedProperties::netheriteMetal)
      .properties(properties -> properties.method_36557(5.0F))
      .loot((p, b) -> p.method_46006(b, (class_1935)SWIVEL_BEARING.get()))
      .tag(new class_6862[]{class_3481.field_33715, SimTags.Blocks.SUPER_LIGHT})
      .register();
   public static final BlockEntry<MergingGlueBlock> MERGING_GLUE = REGISTRATE.block("merging_glue", MergingGlueBlock::new)
      .blockstate(
         (ctx, prov) -> prov.directionalBlock((class_2248)ctx.getEntry(), blockState -> prov.models().getExistingFile(prov.modLoc("block/merging_glue/block")))
      )
      .properties(p -> p.method_22488().method_9618().method_31710(class_3620.field_15999).method_9628(0.8F).method_9626(class_2498.field_11545))
      .addLayer(() -> class_1921::method_23579)
      .register();
   public static final BlockEntry<RopeWinchBlock> ROPE_WINCH = ((BlockBuilder)((BlockBuilder)REGISTRATE.block("rope_winch", RopeWinchBlock::new)
            .tag(new class_6862[]{AllBlockTags.NON_MOVABLE.tag})
            .initialProperties(SharedProperties::stone)
            .addLayer(() -> class_1921::method_23579)
            .blockstate(SimBlockStateGen::directionalKineticAxisBlockstate)
            .properties(class_2251::method_22488)
            .transform(SimStress.setImpact(4.0)))
         .tag(new class_6862[]{class_3481.field_33715})
         .tag(new class_6862[]{class_3481.field_33713})
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("I")
               .method_10439("H")
               .method_10439("S")
               .method_10434('I', CommonMetal.IRON.plates)
               .method_10434('H', AllBlocks.SHAFT)
               .method_10434('S', AllBlocks.INDUSTRIAL_IRON_BLOCK)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(SimItems.ROPE_COUPLING))
               .method_10431(p.getCallback())
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<RopeConnectorBlock> ROPE_CONNECTOR = ((BlockBuilder)REGISTRATE.block("rope_connector", RopeConnectorBlock::new)
         .tag(new class_6862[]{AllBlockTags.NON_MOVABLE.tag})
         .initialProperties(SharedProperties::stone)
         .addLayer(() -> class_1921::method_23579)
         .blockstate(SimBlockStateGen::directionalAxisBlock)
         .properties(p -> p.method_22488().method_51369())
         .tag(new class_6862[]{class_3481.field_33715, class_3481.field_33713, AllBlockTags.BRITTLE.tag, SimTags.Blocks.SUPER_LIGHT})
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("I")
               .method_10439("S")
               .method_10434('I', CommonMetal.IRON.plates)
               .method_10434('S', AllBlocks.INDUSTRIAL_IRON_BLOCK)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(SimItems.ROPE_COUPLING))
               .method_10431(p.getCallback())
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<HandleBlock> IRON_HANDLE = createHandle(null, HandleBlock.Variant.IRON)
      .recipe(
         (c, p) -> {
            class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("N")
               .method_10439("A")
               .method_10434('N', CommonMetal.IRON.nuggets)
               .method_10434('A', AllItems.ANDESITE_ALLOY)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllItems.ANDESITE_ALLOY))
               .method_10431(p.getCallback());
            class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10446(SimTags.Items.HANDLE_VARIANTS)
               .method_10452("simulated:handle_variants")
               .method_10442("has_ingredient", RegistrateRecipeProvider.has(SimTags.Items.HANDLE_VARIANTS))
               .method_17972(p.getCallback(), Simulated.path("handle_undye"));
         }
      )
      .register();
   public static final BlockEntry<HandleBlock> COPPER_HANDLE = ((BlockBuilder)createHandle(null, HandleBlock.Variant.COPPER)
         .recipe(
            (c, p) -> class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10454(IRON_HANDLE)
               .method_10454(CommonMetal.COPPER.nuggets)
               .method_10442("has_ingredient", RegistrateRecipeProvider.has(IRON_HANDLE))
               .method_10452("simulated:handle_variants")
               .method_10431(p.getCallback())
         )
         .transform(CreativeTabItemTransforms.VisibilityType.SEARCH_ONLY.applyBlock()))
      .register();
   public static final DyedBlockList<HandleBlock> DYED_HANDLES = new DyedBlockList(
      color -> ((BlockBuilder)createHandle(color, HandleBlock.Variant.DYED)
            .recipe(
               (c, p) -> class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 1)
                  .method_10454(IRON_HANDLE)
                  .method_10454(class_1769.method_7803(color))
                  .method_10442("has_ingredient", RegistrateRecipeProvider.has(IRON_HANDLE))
                  .method_10452("simulated:handle_variants")
                  .method_10431(p.getCallback())
            )
            .transform(CreativeTabItemTransforms.VisibilityType.SEARCH_ONLY.applyBlock()))
         .register()
   );
   public static final BlockEntry<DirectionalGearshiftBlock> DIRECTIONAL_GEARSHIFT = ((BlockBuilder)((BlockBuilder)REGISTRATE.block(
               "directional_gearshift", DirectionalGearshiftBlock::new
            )
            .initialProperties(SharedProperties::stone)
            .properties(p -> p.method_22488().method_26236(SimBlocks::never).method_31710(class_3620.field_16017))
            .addLayer(() -> class_1921::method_23579)
            .transform(TagGen.axeOrPickaxe()))
         .recipe(
            (c, p) -> class_2450.method_10447(class_7800.field_40642, (class_1935)c.get())
               .method_10454(AllBlocks.ANDESITE_CASING)
               .method_10454(AllBlocks.COGWHEEL)
               .method_10454(class_1802.field_8530)
               .method_10454(AllBlocks.SHAFT)
               .method_10442("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.ANDESITE_CASING))
               .method_10431(p.getCallback())
         )
         .blockstate(DirectionalGearshiftGenerator::generate)
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<TorsionSpringBlock> TORSION_SPRING = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "torsion_spring", TorsionSpringBlock::new
               )
               .initialProperties(SharedProperties::stone)
               .properties(class_2251::method_22488)
               .addLayer(() -> class_1921::method_23579)
               .blockstate((c, p) -> p.directionalBlock((class_2248)c.get(), blockState -> p.models().getExistingFile(p.modLoc("block/torsion_spring/block"))))
               .tag(new class_6862[]{class_3481.field_33715})
               .tag(new class_6862[]{class_3481.field_33713})
               .transform(SimStress.setImpact(16.0)))
            .transform(SimStress.setCapacity(8.0)))
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("A")
               .method_10439("S")
               .method_10439("C")
               .method_10434('A', AllBlocks.SHAFT)
               .method_10434('S', SimItems.SPRING)
               .method_10434('C', AllBlocks.ANDESITE_CASING)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.ANDESITE_CASING))
               .method_10431(p.getCallback())
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<AugerShaftBlock> AUGER_SHAFT = ((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                     "auger_shaft", AugerShaftBlock::new
                  )
                  .initialProperties(SharedProperties::softMetal)
                  .blockstate(SimBlockStateService.INSTANCE.augerShaftGenerate("auger_shaft", false))
                  .transform(TagGen.pickaxeOnly()))
               .transform(SimStress.setImpact(0.5)))
            .recipe(
               (c, p) -> {
                  class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 2)
                     .method_10454(AllBlocks.CHUTE)
                     .method_10454(AllBlocks.SHAFT)
                     .method_10454(CommonMetal.IRON.plates)
                     .method_10442("has_ingredient", RegistrateRecipeProvider.has(CommonMetal.IRON.plates))
                     .method_10431(p.getCallback());
                  class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 1)
                     .method_10454(SimBlocks.AUGER_COG)
                     .method_10452("simulated:auger_swap")
                     .method_10442("has_ingredient", RegistrateRecipeProvider.has(CommonMetal.IRON.plates))
                     .method_17972(p.getCallback(), Simulated.path(c.getName() + "_from_auger_cogwheel"));
               }
            )
            .properties(p -> p.method_9626(class_2498.field_22150))
            .properties(class_2251::method_22488)
            .addLayer(() -> class_1921::method_23579)
            .onRegister(block -> RegistryBridge.assignBlock(SimDisplaySources.AUGER_DISPLAY, block)))
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<AugerCogBlock> AUGER_COG = ((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                     "auger_cog", AugerCogBlock::new
                  )
                  .initialProperties(SharedProperties::softMetal)
                  .blockstate(SimBlockStateService.INSTANCE.augerShaftGenerate("auger_cog", true))
                  .lang("Auger Cogwheel")
                  .transform(TagGen.pickaxeOnly()))
               .transform(SimStress.setImpact(0.5)))
            .recipe(
               (c, p) -> class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 1)
                  .method_10454((class_1935)AUGER_SHAFT.get())
                  .method_10452("simulated:auger_swap")
                  .method_10442("has_ingredient", RegistrateRecipeProvider.has(CommonMetal.IRON.plates))
                  .method_17972(p.getCallback(), Simulated.path(c.getName() + "_from_auger_shaft"))
            )
            .properties(p -> p.method_9626(class_2498.field_22150))
            .properties(class_2251::method_22488)
            .addLayer(() -> class_1921::method_23579)
            .onRegister(block -> RegistryBridge.assignBlock(SimDisplaySources.AUGER_DISPLAY, block)))
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final DyedBlockList<PortableEngineBlock> PORTABLE_ENGINES = new DyedBlockList(
      color -> {
         String colorName = color.method_15434();
         return color == class_1767.field_7964
            ? ((BlockBuilder)createPortableEngine(color)
                  .recipe(
                     (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
                        .method_10439("G")
                        .method_10439("E")
                        .method_10439("B")
                        .method_10434('G', CommonMetal.IRON.plates)
                        .method_10434('E', SimItems.ENGINE_ASSEMBLY)
                        .method_10434('B', class_2246.field_16333)
                        .method_10429("has_ingredient", RegistrateRecipeProvider.has(CommonMetal.IRON.plates))
                        .method_10431(p.getCallback())
                  )
                  .item()
                  .model(
                     (c, p) -> ((ItemModelBuilder)((ItemModelBuilder)p.withExistingParent(
                              colorName + "_portable_engine", p.modLoc("block/portable_engine/item")
                           ))
                           .texture("0", p.modLoc("block/portable_engine/" + colorName)))
                        .texture("particle", p.modLoc("block/portable_engine/" + colorName))
                  )
                  .build())
               .register()
            : ((BlockBuilder)((BlockBuilder)createPortableEngine(color).transform(CreativeTabItemTransforms.VisibilityType.SEARCH_ONLY.applyBlock()))
                  .item()
                  .model(
                     (c, p) -> ((ItemModelBuilder)((ItemModelBuilder)p.withExistingParent(
                              colorName + "_portable_engine", p.modLoc("block/portable_engine/item")
                           ))
                           .texture("0", p.modLoc("block/portable_engine/" + colorName)))
                        .texture("particle", p.modLoc("block/portable_engine/" + colorName))
                  )
                  .build())
               .register();
      }
   );
   public static final class_1935 RED_PORTABLE_ENGINE = PORTABLE_ENGINES.get(class_1767.field_7964);
   public static final BlockEntry<LaserPointerBlock> LASER_POINTER = ((BlockBuilder)REGISTRATE.block("laser_pointer", LaserPointerBlock::new)
         .initialProperties(SharedProperties::softMetal)
         .addLayer(() -> class_1921::method_23579)
         .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag})
         .blockstate(SimBlockStateGen::facingPoweredAxisBlockstate)
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("A")
               .method_10439("T")
               .method_10439("C")
               .method_10433('A', SimTags.Items.LASER_POINTER_LENS)
               .method_10434('T', class_1802.field_8530)
               .method_10434('C', AllBlocks.ANDESITE_CASING)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.ANDESITE_CASING))
               .method_10431(p.getCallback())
         )
         .tag(new class_6862[]{class_3481.field_33715})
         .tag(new class_6862[]{class_3481.field_33713})
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<LaserSensorBlock> LASER_SENSOR = ((BlockBuilder)((BlockBuilder)REGISTRATE.block("laser_sensor", LaserSensorBlock::new)
            .initialProperties(SharedProperties::wooden)
            .properties(class_2251::method_22488)
            .blockstate(
               (c, p) -> SimBlockStateService.INSTANCE.genericModelBuilder(c, p, SimBlockStateGen::xyLaser, state -> AssetLookup.forPowered(c, p).apply(state))
            )
            .onRegister(block -> RegistryBridge.assignBlock(SimDisplaySources.LASER_SENSOR_DISPLAY, block)))
         .tag(new class_6862[]{class_3481.field_33715})
         .tag(new class_6862[]{class_3481.field_33713})
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("G")
               .method_10439("A")
               .method_10439("C")
               .method_10434('G', class_2246.field_27115)
               .method_10433('A', SimTags.Items.LASER_POINTER_LENS)
               .method_10434('C', AllBlocks.ANDESITE_CASING)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.ANDESITE_CASING))
               .method_10431(p.getCallback())
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<VelocitySensorBlock> VELOCITY_SENSOR = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "velocity_sensor", VelocitySensorBlock::new
               )
               .initialProperties(SharedProperties::wooden)
               .transform(TagGen.axeOrPickaxe()))
            .properties(class_2251::method_22488)
            .blockstate(SimBlockStateGen::directionalAxisBlock)
            .onRegister(block -> RegistryBridge.assignBlock(SimDisplaySources.VELO_DISPLAY, block)))
         .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag})
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("P")
               .method_10439("B")
               .method_10439("A")
               .method_10434('P', AllItems.PROPELLER)
               .method_10434('B', class_2246.field_16328)
               .method_10434('A', AllBlocks.ANDESITE_CASING)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.ANDESITE_CASING))
               .method_10431(p.getCallback())
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .addLayer(() -> class_1921::method_23579)
      .register();
   public static final BlockEntry<AltitudeSensorBlock> ALTITUDE_SENSOR = ((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                     "altitude_sensor", AltitudeSensorBlock::new
                  )
                  .initialProperties(SharedProperties::wooden)
                  .transform(TagGen.axeOrPickaxe()))
               .addLayer(() -> class_1921::method_23579)
               .properties(class_2251::method_22488)
               .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag})
               .blockstate(
                  (c, p) -> SimBlockStateService.INSTANCE
                     .genericModelBuilder(
                        c, p, SimBlockStateGen::xyAltitudeSensor, state -> p.models().getExistingFile(p.modLoc("block/" + c.getName() + "/block"))
                     )
               )
               .onRegister(block -> RegistryBridge.assignBlock(SimDisplaySources.ALTITUDE_SENSOR_DISPLAY, block)))
            .onRegister(MovementBehaviour.movementBehaviour(new AltitudeSensorMovementBehaviour())))
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("P")
               .method_10439("S")
               .method_10439("A")
               .method_10434('P', class_1802.field_8407)
               .method_10434('S', CommonMetal.IRON.plates)
               .method_10434('A', AllBlocks.ANDESITE_CASING)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.ANDESITE_CASING))
               .method_10431(p.getCallback())
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<GimbalSensorBlock> GIMBAL_SENSOR = ((BlockBuilder)((BlockBuilder)REGISTRATE.block("gimbal_sensor", GimbalSensorBlock::new)
            .addLayer(() -> class_1921::method_23579)
            .properties(class_2251::method_22488)
            .initialProperties(SharedProperties::softMetal)
            .properties(p -> p.method_31710(class_3620.field_16013))
            .tag(new class_6862[]{class_3481.field_33715})
            .tag(new class_6862[]{class_3481.field_33713})
            .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag})
            .onRegister(block -> RegistryBridge.assignBlock(SimDisplaySources.GIMBAL_DISPLAY, block)))
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("C")
               .method_10439("G")
               .method_10439("B")
               .method_10434('C', class_1802.field_8251)
               .method_10434('G', SimItems.GYRO_MECHANISM)
               .method_10434('B', AllBlocks.BRASS_CASING)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(SimItems.GYRO_MECHANISM))
               .method_10431(p.getCallback())
         )
         .blockstate(BlockStateGen.horizontalAxisBlockProvider(true))
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<NavTableBlock> NAVIGATION_TABLE = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "navigation_table", NavTableBlock::new
               )
               .initialProperties(SharedProperties::wooden)
               .transform(TagGen.axeOrPickaxe()))
            .addLayer(() -> class_1921::method_23579)
            .properties(class_2251::method_22488)
            .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag})
            .blockstate((c, p) -> p.directionalBlock((class_2248)c.get(), blockState -> p.models().getExistingFile(p.modLoc("block/navigation_table/block"))))
            .onRegister(block -> RegistryBridge.assignBlock(SimDisplaySources.NAV_TABLE_DISPLAY, block)))
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("S")
               .method_10439("P")
               .method_10439("B")
               .method_10434('S', AllItems.BRASS_SHEET)
               .method_10434('P', AllItems.PRECISION_MECHANISM)
               .method_10434('B', AllBlocks.BRASS_CASING)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllItems.PRECISION_MECHANISM))
               .method_10431(p.getCallback())
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<OpticalSensorBlock> OPTICAL_SENSOR = ((BlockBuilder)((BlockBuilder)REGISTRATE.block("optical_sensor", OpticalSensorBlock::new)
            .initialProperties(SharedProperties::softMetal)
            .properties(class_2251::method_22488)
            .blockstate(
               (c, p) -> SimBlockStateService.INSTANCE.genericModelBuilder(c, p, SimBlockStateGen::xyLaser, state -> AssetLookup.forPowered(c, p).apply(state))
            )
            .onRegister(block -> RegistryBridge.assignBlock(SimDisplaySources.OPTICAL_SENSOR_DISPLAY, block)))
         .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag})
         .tag(new class_6862[]{class_3481.field_33715})
         .tag(new class_6862[]{class_3481.field_33713})
         .item()
         .transform(ModelGen.customItemModel()))
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10439(" A ")
            .method_10439(" C ")
            .method_10439(" B ")
            .method_10434('A', class_1802.field_27063)
            .method_10434('B', AllBlocks.BRASS_CASING)
            .method_10434('C', AllItems.ELECTRON_TUBE)
            .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.BRASS_CASING))
            .method_10431(p.getCallback())
      )
      .register();
   public static final BlockEntry<DockingConnectorBlock> DOCKING_CONNECTOR = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "docking_connector", DockingConnectorBlock::new
               )
               .tag(new class_6862[]{AllBlockTags.NON_MOVABLE.tag})
               .initialProperties(SharedProperties::stone)
               .transform(TagGen.pickaxeOnly()))
            .properties(p -> p.method_9626(class_2498.field_22150).method_26236(SimBlocks::never).method_51369())
            .addLayer(() -> class_1921::method_23579)
            .onRegister(block -> RegistryBridge.assignBlock(SimDisplaySources.DOCKING_CONNECTOR_DISPLAY, block)))
         .properties(class_2251::method_22488)
         .properties(class_2251::method_9624)
         .blockstate(SimBlockStateGen::facingPoweredAxisBlockstate)
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<PairedDockingConnectorBlock> PAIRED_DOCKING_CONNECTOR = ((BlockBuilder)REGISTRATE.block(
            "paired_docking_connector", PairedDockingConnectorBlock::new
         )
         .tag(new class_6862[]{AllBlockTags.NON_MOVABLE.tag})
         .initialProperties(SharedProperties::stone)
         .blockstate((c, p) -> p.simpleBlock((class_2248)c.get(), p.models().getExistingFile(p.modLoc("block/docking_connector/block"))))
         .transform(TagGen.pickaxeOnly()))
      .properties(p -> p.method_9626(class_2498.field_22150))
      .properties(properties -> properties.method_22488().method_42327().method_50012(class_3619.field_15972).method_51370())
      .register();
   public static final BlockEntry<AnalogTransmissionBlock> ANALOG_TRANSMISSION = ((BlockBuilder)REGISTRATE.block(
            "analog_transmission", AnalogTransmissionBlock::new
         )
         .initialProperties(SharedProperties::stone)
         .properties(p -> p.method_22488().method_26236(SimBlocks::never))
         .addLayer(() -> class_1921::method_23579)
         .blockstate((c, p) -> BlockStateGen.axisBlock(c, p, s -> {
            String suffix = s.method_11654(AnalogTransmissionBlock.POWERED) ? "_on" : "";
            class_2960 path = Simulated.path("block/" + c.getName() + "/block" + suffix);
            return p.models().getExistingFile(path);
         }))
         .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag})
         .tag(new class_6862[]{class_3481.field_33715})
         .tag(new class_6862[]{class_3481.field_33713})
         .item()
         .transform(ModelGen.customItemModel()))
      .recipe(
         (c, p) -> class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10454(AllBlocks.BRASS_CASING)
            .method_10454(AllBlocks.SHAFT)
            .method_10454(AllBlocks.COGWHEEL)
            .method_10454(AllItems.ELECTRON_TUBE)
            .method_10442("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.BRASS_CASING))
            .method_10431(p.getCallback())
      )
      .register();
   public static final BlockEntry<SteeringWheelBlock> STEERING_WHEEL = ((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                        "steering_wheel", SteeringWheelBlock::new
                     )
                     .initialProperties(SharedProperties::wooden)
                     .properties(p -> p.method_31710(class_3620.field_16017))
                     .addLayer(() -> class_1921::method_23579)
                     .transform(TagGen.axeOrPickaxe()))
                  .blockstate(new SteeringWheelGenerator()::generate)
                  .onRegister(ItemUseOverrides::addBlock))
               .transform(SimStress.setCapacity(16.0)))
            .transform(SimStress.setGeneratorSpeed(16)))
         .tag(new class_6862[]{SimTags.Blocks.LIGHT})
         .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag})
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("C")
               .method_10439("A")
               .method_10439("S")
               .method_10434('C', AllBlocks.LARGE_COGWHEEL)
               .method_10434('A', AllBlocks.ANDESITE_CASING)
               .method_10434('S', AllBlocks.SHAFT)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.ANDESITE_CASING))
               .method_10431(p.getCallback())
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<ThrottleLeverBlock> THROTTLE_LEVER = ((BlockBuilder)((BlockBuilder)REGISTRATE.block("throttle_lever", ThrottleLeverBlock::new)
            .initialProperties(() -> class_2246.field_10363)
            .transform(TagGen.axeOrPickaxe()))
         .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag})
         .blockstate((c, p) -> p.horizontalFaceBlock((class_2248)c.get(), AssetLookup.partialBaseModel(c, p, new String[0])))
         .addLayer(() -> class_1921::method_23579)
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439("S")
               .method_10439("B")
               .method_10434('S', class_1802.field_8600)
               .method_10434('B', AllBlocks.BRASS_CASING)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.BRASS_CASING))
               .method_10431(p.getCallback())
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .register();
   public static final BlockEntry<LinkedTypewriterBlock> LINKED_TYPEWRITER = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                  "linked_typewriter", LinkedTypewriterBlock::new
               )
               .initialProperties(SharedProperties::softMetal)
               .blockstate(
                  (ctx, prov) -> prov.horizontalBlock(
                     (class_2248)ctx.get(),
                     blockState -> prov.models()
                        .getExistingFile(prov.modLoc("block/" + ctx.getName() + "/block" + (blockState.method_11654(class_2741.field_12484) ? "_powered" : "")))
                  )
               )
               .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag})
               .onRegister(block -> RegistryBridge.assignBlock(SimDisplaySources.LINKED_TYPEWRITER__DISPLAY, block)))
            .transform(TagGen.axeOrPickaxe()))
         .item(LinkedTypewriterItem::new)
         .transform(ModelGen.customItemModel()))
      .addLayer(() -> class_1921::method_23579)
      .register();
   public static final BlockEntry<DirectionalLinkedReceiverBlock> DIRECTIONAL_LINKED_RECEIVER = ((BlockBuilder)((BlockBuilder)REGISTRATE.block(
               "directional_linked_receiver", DirectionalLinkedReceiverBlock::new
            )
            .initialProperties(SharedProperties::stone)
            .properties(p -> p.method_22488().method_51369())
            .blockstate(SimBlockStateGen::facingPoweredAxisBlockstate)
            .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag, AllBlockTags.BRITTLE.tag, SimTags.Blocks.SUPER_LIGHT, SimTags.Blocks.QUARTER_VOLUME})
            .transform(TagGen.axeOrPickaxe()))
         .item()
         .transform(ModelGen.customItemModel()))
      .addLayer(() -> class_1921::method_23579)
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10439("A")
            .method_10439("B")
            .method_10439("C")
            .method_10434('A', class_1802.field_8725)
            .method_10434('B', CommonMetal.IRON.plates)
            .method_10434('C', AllBlocks.BRASS_CASING)
            .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.BRASS_CASING))
            .method_10431(p.getCallback())
      )
      .register();
   public static final BlockEntry<ModulatingLinkedReceiverBlock> MODULATING_LINKED_RECEIVER = ((BlockBuilder)((BlockBuilder)REGISTRATE.block(
               "modulating_linked_receiver", ModulatingLinkedReceiverBlock::new
            )
            .initialProperties(SharedProperties::stone)
            .properties(p -> p.method_22488().method_51369())
            .blockstate(SimBlockStateGen::facingPoweredAxisBlockstate)
            .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag, AllBlockTags.BRITTLE.tag, SimTags.Blocks.SUPER_LIGHT, SimTags.Blocks.QUARTER_VOLUME})
            .transform(TagGen.axeOrPickaxe()))
         .item()
         .transform(ModelGen.customItemModel()))
      .addLayer(() -> class_1921::method_23579)
      .recipe(
         (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10439("A")
            .method_10439("B")
            .method_10439("C")
            .method_10434('A', class_1802.field_8725)
            .method_10434('B', CommonMetal.GOLD.plates)
            .method_10434('C', AllBlocks.BRASS_CASING)
            .method_10429("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.BRASS_CASING))
            .method_10431(p.getCallback())
      )
      .register();
   public static final BlockEntry<RedstoneAccumulatorBlock> REDSTONE_ACCUMULATOR = ((BlockBuilder)REGISTRATE.block(
            "redstone_accumulator", RedstoneAccumulatorBlock::new
         )
         .initialProperties(() -> class_2246.field_10450)
         .blockstate(RedstoneAccumulatorBlockStateGen.generate())
         .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag, SimTags.Blocks.DIODE})
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439(" Q ")
               .method_10439("RBT")
               .method_10439("SSS")
               .method_10434('T', class_2246.field_10523)
               .method_10434('B', CommonMetal.BRASS.plates)
               .method_10433('R', SimTags.Items.REDSTONE_DUST)
               .method_10434('Q', AllItems.POLISHED_ROSE_QUARTZ)
               .method_10433('S', SimTags.Items.STONE)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(SimTags.Items.REDSTONE_DUST))
               .method_10431(p.getCallback())
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .addLayer(() -> class_1921::method_23579)
      .register();
   public static final BlockEntry<RedstoneInductorBlock> REDSTONE_INDUCTOR = ((BlockBuilder)REGISTRATE.block("redstone_inductor", RedstoneInductorBlock::new)
         .initialProperties(() -> class_2246.field_10450)
         .blockstate(SimBlockStateGen::redstoneInductorBlockstate)
         .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag, SimTags.Blocks.DIODE})
         .recipe(
            (c, p) -> class_2447.method_10436(class_7800.field_40642, (class_1935)c.get(), 1)
               .method_10439(" C ")
               .method_10439("RBT")
               .method_10439("SSS")
               .method_10434('T', class_2246.field_10523)
               .method_10433('R', SimTags.Items.REDSTONE_DUST)
               .method_10434('B', CommonMetal.BRASS.plates)
               .method_10434('C', CommonMetal.COPPER.plates)
               .method_10433('S', SimTags.Items.STONE)
               .method_10429("has_ingredient", RegistrateRecipeProvider.has(SimTags.Items.REDSTONE_DUST))
               .method_10431(p.getCallback())
         )
         .item()
         .transform(ModelGen.customItemModel()))
      .addLayer(() -> class_1921::method_23579)
      .register();
   public static final BlockEntry<RedstoneMagnetBlock> REDSTONE_MAGNET = ((BlockBuilder)((BlockBuilder)REGISTRATE.block(
               "redstone_magnet", RedstoneMagnetBlock::new
            )
            .initialProperties(SharedProperties::stone)
            .addLayer(() -> class_1921::method_23579)
            .transform(TagGen.pickaxeOnly()))
         .properties(p -> p.method_9626(class_2498.field_22150))
         .properties(class_2251::method_22488)
         .blockstate(SimBlockStateGen::facingPoweredAxisBlockstate)
         .item()
         .tag(new class_6862[]{SimTags.Items.ROTATE_WITH_NAV_ARROW})
         .transform(ModelGen.customItemModel()))
      .recipe(
         (c, p) -> class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 1)
            .method_10446(SimTags.Items.REDSTONE_DUST)
            .method_10454(CommonMetal.COPPER.plates)
            .method_10454(AllBlocks.INDUSTRIAL_IRON_BLOCK)
            .method_10442("has_ingredient", RegistrateRecipeProvider.has(CommonMetal.COPPER.ingots))
            .method_10431(p.getCallback())
      )
      .register();
   public static final BlockEntry<SymmetricSailBlock> WHITE_SYMMETRIC_SAIL = ((BlockBuilder)REGISTRATE.block(
            "white_symmetric_sail", prov -> SymmetricSailBlock.withCanvas(prov, class_1767.field_7952)
         )
         .initialProperties(SharedProperties::wooden)
         .properties(p -> p.method_9626(class_2498.field_16498))
         .properties(class_2251::method_22488)
         .lang("Symmetric Sail")
         .blockstate(
            (c, p) -> SimBlockStateService.INSTANCE
               .genericModelBuilder(c, p, SimBlockStateGen::xySymmetricSail, state -> p.models().getExistingFile(Simulated.path("block/symmetric_sail/block")))
         )
         .recipe(
            (c, p) -> {
               class_2450.method_10448(class_7800.field_40642, (class_1935)c.get(), 2)
                  .method_10454(AllBlocks.SAIL)
                  .method_10454(AllBlocks.SAIL)
                  .method_10442("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.SAIL))
                  .method_10431(p.getCallback());
               class_2450.method_10448(class_7800.field_40642, AllBlocks.SAIL, 1)
                  .method_10452("simulated:sail_asymmetry")
                  .method_10454((class_1935)c.get())
                  .method_10442("has_ingredient", RegistrateRecipeProvider.has((class_1935)c.get()))
                  .method_10431(p.getCallback());
            }
         )
         .tag(new class_6862[]{class_3481.field_33713, AllBlockTags.WINDMILL_SAILS.tag, SimTags.Blocks.SYMMETRIC_SAILS})
         .item()
         .transform(ModelGen.customItemModel(new String[]{"symmetric_sail/item"})))
      .register();
   public static final DyedBlockList<SymmetricSailBlock> DYED_SYMMETRIC_SAILS = new DyedBlockList(
      colour -> {
         if (colour == class_1767.field_7952) {
            return WHITE_SYMMETRIC_SAIL;
         } else {
            String colorName = colour.method_15434();
            return REGISTRATE.block(colorName + "_symmetric_sail", p -> SymmetricSailBlock.withCanvas(p, colour))
               .initialProperties(SharedProperties::wooden)
               .properties(p -> p.method_9626(class_2498.field_16498))
               .blockstate(
                  (c, p) -> BlockStateGen.axisBlock(
                     c,
                     p,
                     blockState -> ((BlockModelBuilder)((BlockModelBuilder)((BlockModelBuilder)p.models()
                                 .withExistingParent(colorName + "_symmetric_sail", p.modLoc("block/symmetric_sail/block")))
                              .texture("0", Create.asResource("block/sail/canvas_" + colorName)))
                           .texture("1", p.modLoc("block/symmetric_sail/side_" + colorName)))
                        .texture("particle", Create.asResource("block/sail/canvas_" + colorName))
                  )
               )
               .tag(new class_6862[]{class_3481.field_33713, AllBlockTags.WINDMILL_SAILS.tag, SimTags.Blocks.SYMMETRIC_SAILS})
               .loot((p, b) -> p.method_46006(b, WHITE_SYMMETRIC_SAIL.method_8389()))
               .register();
         }
      }
   );
   public static final DyedBlockList<NameplateBlock> NAMEPLATES = new DyedBlockList(
      color -> {
         String colorName = color.method_15434();
         return ((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(
                                 colorName + "_nameplate", p -> new NameplateBlock(p, color)
                              )
                              .initialProperties(SharedProperties::wooden)
                              .properties(p -> p.method_51369())
                              .transform(TagGen.axeOnly()))
                           .tag(new class_6862[]{SimTags.Blocks.NAMEPLATE_BLOCKS})
                           .addLayer(() -> class_1921::method_23579)
                           .onRegister(block -> RegistryBridge.assignBlock(NameplateBlockTarget.NAMEPLATE, block)))
                        .blockstate(
                           (ctx, prov) -> prov.horizontalBlock(
                              (class_2248)ctx.get(),
                              state -> {
                                 NameplateBlock.Position position = (NameplateBlock.Position)state.method_11654(NameplateBlock.POSITION);
                                 return ((BlockModelBuilder)((BlockModelBuilder)prov.models()
                                          .withExistingParent(
                                             colorName + "_nameplate_" + position.method_15434(),
                                             prov.modLoc("block/nameplate/block_" + position.method_15434())
                                          ))
                                       .texture("0", Simulated.path("block/nameplate/" + colorName + "_nameplate")))
                                    .texture("particle", Simulated.path("block/nameplate/" + colorName + "_nameplate"));
                              }
                           )
                        )
                        .transform(
                           x -> x.recipe(
                              (c, p) -> {
                                 if (color == class_1767.field_7952) {
                                    class_2450.method_10448(class_7800.field_40634, (class_1935)c.get(), 4)
                                       .method_10454(class_1802.field_8407)
                                       .method_10454(class_1802.field_8600)
                                       .method_10454(AllItems.ANDESITE_ALLOY)
                                       .method_10442("has_ingredient", RegistrateRecipeProvider.has(AllItems.ANDESITE_ALLOY))
                                       .method_10431(p.getCallback());
                                 }

                                 class_2450.method_10447(class_7800.field_40634, (class_1935)c.get())
                                    .method_10446(SimTags.DYE_MAP.get(colorName))
                                    .method_10446(SimTags.Items.NAMEPLATE_ITEMS)
                                    .method_10452("simualted:nameplate_dyeing")
                                    .method_10442("has_nameplate", RegistrateRecipeProvider.has(SimTags.Items.NAMEPLATE_ITEMS))
                                    .method_17972(p.getCallback(), Simulated.path("crafting/" + c.getName() + "_from_other_nameplate"));
                              }
                           )
                        ))
                     .onRegisterAfter(class_7924.field_41197, v -> ItemDescription.useKey(v, "block.simulated.nameplate")))
                  .item()
                  .tag(new class_6862[]{SimTags.Items.NAMEPLATE_ITEMS})
                  .transform(
                     b -> (BlockBuilder)b.model(SimBlockStateGen.coloredBlockItemModel("nameplate/" + colorName + "_nameplate", "nameplate/item")).build()
                  ))
               .transform(
                  CreativeTabItemTransforms.VisibilityType.SEARCH_ONLY.conditionalApplyBlock(() -> !colorName.equals(class_1767.field_7952.method_15434()))
               ))
            .register();
      }
   );
   public static final BlockEntry<SpringBlock> SPRING = ((BlockBuilder)REGISTRATE.block("spring", SpringBlock::new).transform(TagGen.pickaxeOnly()))
      .initialProperties(SharedProperties::softMetal)
      .properties(p -> p.method_51369())
      .blockstate(
         (ctx, prov) -> prov.directionalBlock(
            (class_2248)ctx.getEntry(),
            blockState -> prov.models()
               .getExistingFile(
                  prov.modLoc(
                     "block/spring/"
                        + (
                           blockState.method_11654(SpringBlock.SIZE) == SpringBlock.Size.MEDIUM
                              ? ""
                              : ((SpringBlock.Size)blockState.method_11654(SpringBlock.SIZE)).method_15434() + "_"
                        )
                        + "block"
                  )
               )
         )
      )
      .tag(new class_6862[]{AllBlockTags.SAFE_NBT.tag, AllBlockTags.BRITTLE.tag, AllBlockTags.NON_MOVABLE.tag, SimTags.Blocks.LIGHT})
      .loot((tables, block) -> tables.method_45988(block, tables.method_45976(SimItems.SPRING)))
      .register();

   private static BlockBuilder<PortableEngineBlock, CreateRegistrate> createPortableEngine(class_1767 color) {
      String colorName = color.method_15434();
      return ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(colorName + "_portable_engine", p -> new PortableEngineBlock(p, color))
                  .initialProperties(SharedProperties::stone)
                  .properties(p -> p.method_9626(class_2498.field_22150).method_9631(state -> PortableEngineBlock.isLitState(state) ? 6 : 0))
                  .properties(class_2251::method_22488)
                  .addLayer(() -> class_1921::method_23579)
                  .blockstate(
                     (c, p) -> p.horizontalBlock(
                        (class_2248)c.get(),
                        blockState -> ((BlockModelBuilder)((BlockModelBuilder)p.models()
                                 .withExistingParent(colorName + "_portable_engine", p.modLoc("block/portable_engine/block")))
                              .texture("0", p.modLoc("block/portable_engine/" + colorName)))
                           .texture("particle", p.modLoc("block/portable_engine/" + colorName))
                     )
                  )
                  .transform(SimStress.setCapacity(64.0)))
               .onRegister(block -> RegistryBridge.assignBlock(SimDisplaySources.PORTABLE_ENGINE_DISPLAY, block)))
            .transform(SimStress.setGeneratorSpeed(32)))
         .tag(new class_6862[]{class_3481.field_33715});
   }

   private static BlockBuilder<HandleBlock, CreateRegistrate> createHandle(@Nullable class_1767 color, HandleBlock.Variant variant) {
      String prefix;
      if (variant == HandleBlock.Variant.DYED && color != null) {
         prefix = color.method_15434();
      } else {
         prefix = variant.method_15434();
      }

      String name = prefix + "_handle";
      BlockBuilder<HandleBlock, CreateRegistrate> builder = (BlockBuilder<HandleBlock, CreateRegistrate>)REGISTRATE.block(
            name, p -> new HandleBlock(p, color, variant)
         )
         .initialProperties(SharedProperties::stone)
         .properties(p -> p.method_9626(class_2498.field_27204).method_22488().method_51369())
         .tag(new class_6862[]{SimTags.Blocks.HANDLES})
         .onRegister(ItemUseOverrides::addBlock);
      builder.blockstate(
         (ctx, prov) -> SimBlockStateService.INSTANCE
            .directionalAxisBlock(
               ctx,
               prov,
               (blockState, vertical) -> {
                  String suffix = vertical ? "vertical" : "horizontal";
                  return variant == HandleBlock.Variant.IRON
                     ? prov.models().getExistingFile(prov.modLoc("block/handle/block_" + suffix))
                     : ((BlockModelBuilder)prov.models().withExistingParent(ctx.getName() + "_" + suffix, prov.modLoc("block/handle/block_" + suffix)))
                        .texture("0", prov.modLoc("block/handle/" + name));
               }
            )
      );
      builder.onRegisterAfter(class_7924.field_41197, v -> ItemDescription.useKey(v, "block.simulated.handle"));
      ItemBuilder<class_1747, BlockBuilder<HandleBlock, CreateRegistrate>> itemBuilder = builder.item();
      itemBuilder.model(
         (ctx, prov) -> ((ItemModelBuilder)prov.withExistingParent(ctx.getName(), prov.modLoc("block/handle/item")))
            .texture("0", prov.modLoc("block/handle/" + name))
      );
      if (variant != HandleBlock.Variant.IRON) {
         itemBuilder.tag(new class_6862[]{SimTags.Items.HANDLE_VARIANTS});
      }

      itemBuilder.build();
      return builder;
   }

   private static Boolean never(class_2680 state, class_1922 blockGetter, class_2338 pos) {
      return false;
   }

   public static void register() {
   }
}
