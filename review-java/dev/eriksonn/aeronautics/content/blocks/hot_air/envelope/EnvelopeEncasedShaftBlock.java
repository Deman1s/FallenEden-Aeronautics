package dev.eriksonn.aeronautics.content.blocks.hot_air.envelope;

import com.simibubi.create.api.schematic.requirement.SpecialBlockItemRequirement;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.simpleRelays.encased.EncasedShaftBlock;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import com.simibubi.create.content.schematics.requirement.ItemRequirement.ItemUseType;
import dev.eriksonn.aeronautics.index.AeroBlockEntityTypes;
import dev.eriksonn.aeronautics.index.AeroBlocks;
import dev.simulated_team.simulated.service.SimItemService;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1767;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_9062;
import net.minecraft.class_4970.class_2251;

public class EnvelopeEncasedShaftBlock extends EncasedShaftBlock implements IWrenchable, Envelope, SpecialBlockItemRequirement {
   protected final class_1767 color;

   protected EnvelopeEncasedShaftBlock(class_2251 properties, class_1767 color) {
      super(properties, () -> (class_2248)AeroBlocks.ENVELOPE_ENCASED_SHAFTS.get(color).get());
      this.color = color;
   }

   public static EnvelopeEncasedShaftBlock withCanvas(class_2251 properties, class_1767 color) {
      return new EnvelopeEncasedShaftBlock(properties, color);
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
      class_1767 color = SimItemService.getDyeColor(itemStack);
      if (color != null) {
         if (!level.method_8608()) {
            level.method_8396(null, blockPos, class_3417.field_28391, class_3419.field_15245, 1.0F, 1.1F - level.field_9229.method_43057() * 0.2F);
         }

         EnvelopeBlock.applyDye(blockState, level, blockPos, color);
         return class_9062.field_47728;
      } else {
         return class_9062.field_47731;
      }
   }

   public class_1269 onSneakWrenched(class_2680 state, class_1838 context) {
      super.onSneakWrenched(state, context);
      class_1937 world = context.method_8045();
      if (world instanceof class_3218) {
         class_1657 player = context.method_8036();
         if (player != null && !player.method_56992()) {
            player.method_31548().method_7398(AeroBlocks.WHITE_ENVELOPE_BLOCK.asStack());
         }
      }

      return class_1269.field_5812;
   }

   @Override
   public class_1767 getColor() {
      return this.color;
   }

   public class_2591<? extends KineticBlockEntity> getBlockEntityType() {
      return (class_2591<? extends KineticBlockEntity>)AeroBlockEntityTypes.ENVELOPE_ENCASED_SHAFT.get();
   }

   public class_2586 method_10123(class_2338 pos, class_2680 state) {
      return AeroBlockEntityTypes.ENVELOPE_ENCASED_SHAFT.create(pos, state);
   }

   public void method_9554(class_1937 pLevel, class_2680 pState, class_2338 pPos, class_1297 pEntity, float pFallDistance) {
      if (pEntity.method_21750()) {
         super.method_9554(pLevel, pState, pPos, pEntity, pFallDistance);
      } else {
         pEntity.method_5747(pFallDistance, 0.5F, pLevel.method_48963().method_48827());
      }
   }

   public void method_9502(class_1922 pLevel, class_1297 pEntity) {
      if (pEntity.method_21750()) {
         super.method_9502(pLevel, pEntity);
      } else {
         this.bounceUp(pEntity);
      }
   }

   public class_1799 getCloneItemStack(class_2680 state, class_239 target, class_4538 level, class_2338 pos, class_1657 player) {
      return this.getCasing().method_8389().method_7854();
   }

   public void bounceUp(class_1297 pEntity) {
      class_243 vec3 = pEntity.method_18798();
      if (vec3.field_1351 < 0.0) {
         double d0 = pEntity instanceof class_1309 ? 0.5 : 0.25;
         pEntity.method_18800(vec3.field_1352, -vec3.field_1351 * d0, vec3.field_1350);
      }
   }

   public class_2248 getCasing() {
      return (class_2248)AeroBlocks.DYED_ENVELOPE_BLOCKS.get(this.color).get();
   }

   public void handleEncasing(class_2680 state, class_1937 level, class_2338 pos, class_1799 heldItem, class_1657 player, class_1268 hand, class_3965 ray) {
      super.handleEncasing(state, level, pos, heldItem, player, hand, ray);
      if (!player.method_56992()) {
         player.method_5998(hand).method_7934(1);
      }
   }

   public ItemRequirement getRequiredItems(class_2680 state, class_2586 be) {
      class_1799 stack = AeroBlocks.WHITE_ENVELOPE_BLOCK.asStack();
      return super.getRequiredItems(state, be).union(new ItemRequirement(ItemUseType.CONSUME, stack));
   }
}
