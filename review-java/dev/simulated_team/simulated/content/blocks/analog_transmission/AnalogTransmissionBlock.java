package dev.simulated_team.simulated.content.blocks.analog_transmission;

import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.RotatedPillarKineticBlock;
import com.simibubi.create.content.kinetics.simpleRelays.CogwheelBlockItem;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import dev.simulated_team.simulated.util.placement_helpers.CogwheelPlacementExtension;
import net.createmod.catnip.placement.IPlacementHelper;
import net.createmod.catnip.placement.PlacementHelpers;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class AnalogTransmissionBlock extends RotatedPillarKineticBlock implements IBE<AnalogTransmissionBlockEntity>, ExtraKinetics.ExtraKineticsBlock {
   public static final int placementHelperId = PlacementHelpers.register(
      new CogwheelPlacementExtension(i -> i.method_7909() instanceof CogwheelBlockItem, SimBlocks.ANALOG_TRANSMISSION::has)
   );
   public static final class_2746 POWERED = class_2741.field_12484;

   public AnalogTransmissionBlock(class_2251 properties) {
      super(properties);
   }

   protected class_9062 method_55765(
      class_1799 itemStack,
      class_2680 blockState,
      class_1937 level,
      class_2338 blockPos,
      class_1657 player,
      class_1268 interactionHand,
      class_3965 blockHitResult
   ) {
      class_1799 heldItem = player.method_5998(interactionHand);
      IPlacementHelper helper = PlacementHelpers.get(placementHelperId);
      return helper.matchesItem(heldItem)
         ? helper.getOffset(player, level, blockState, blockPos, blockHitResult)
            .placeInWorld(level, (class_1747)heldItem.method_7909(), player, interactionHand, blockHitResult)
         : super.method_55765(itemStack, blockState, level, blockPos, player, interactionHand, blockHitResult);
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder.method_11667(new class_2769[]{POWERED}));
   }

   public class_2680 method_9605(class_1750 context) {
      return (class_2680)super.method_9605(context).method_11657(POWERED, context.method_8045().method_49803(context.method_8037()));
   }

   @Override
   public IRotate getExtraKineticsRotationConfiguration() {
      return AnalogTransmissionBlockEntity.AnalogTransmissionCogwheel.EXTRA_COGWHEEL_CONFIG;
   }

   public class_2351 getRotationAxis(class_2680 state) {
      return (class_2351)state.method_11654(AXIS);
   }

   public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
      return face.method_10166() == state.method_11654(AXIS);
   }

   public Class<AnalogTransmissionBlockEntity> getBlockEntityClass() {
      return AnalogTransmissionBlockEntity.class;
   }

   public class_2591<? extends AnalogTransmissionBlockEntity> getBlockEntityType() {
      return (class_2591<? extends AnalogTransmissionBlockEntity>)SimBlockEntityTypes.SIMPLE_BE.get();
   }
}
