package dev.eriksonn.aeronautics.content.fluids;

import dev.eriksonn.aeronautics.index.AeroSoundEvents;
import java.util.Optional;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariantAttributeHandler;
import net.minecraft.class_1309;
import net.minecraft.class_1313;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3414;
import net.minecraft.class_3611;
import net.minecraft.class_6862;
import net.minecraft.class_7924;
import org.jetbrains.annotations.Nullable;

public final class LevititeBlendFluid {
   public static final class_6862<class_3611> TAG = class_6862.method_40092(class_7924.field_41270, class_2960.method_60655("c", "levitite_blend"));
   public static final double MOTION_SCALE = -0.0023333333F;
   public static final float FOG_RED = 0.0627451F;
   public static final float FOG_GREEN = 0.24313726F;
   public static final float FOG_BLUE = 0.26666668F;

   private LevititeBlendFluid() {
   }

   public static void move(class_1309 entity, class_243 movementVector, double gravity, double fluidHeight) {
      double originalY = entity.method_23318();
      boolean falling = entity.method_18798().field_1351 < 0.0;
      if (!entity.method_18276()) {
         gravity = Math.clamp(gravity * (1.0 - fluidHeight), 0.0, gravity);
      }

      entity.method_5724(0.02F, movementVector);
      entity.method_5784(class_1313.field_6308, entity.method_18798());
      if (fluidHeight <= entity.method_29241()) {
         entity.method_18799(entity.method_18798().method_18805(0.5, 0.7F, 0.5));
         entity.method_18799(entity.method_26317(gravity, falling, entity.method_18798()));
      } else {
         entity.method_18799(entity.method_18798().method_1021(0.5));
      }

      if (gravity != 0.0) {
         entity.method_18799(entity.method_18798().method_1031(0.0, -gravity / 4.0, 0.0));
      }

      class_243 interV = entity.method_18798();
      if (entity.field_5976 && entity.method_5654(interV.field_1352, interV.field_1351 + 0.6F - entity.method_23318() + originalY, interV.field_1350)) {
         entity.method_18800(interV.field_1352, 0.3F, interV.field_1350);
      }
   }

   public static final class AttributeHandler implements FluidVariantAttributeHandler {
      public class_2561 getName(FluidVariant fluidVariant) {
         return class_2561.method_43471("block.aeronautics.levitite_blend");
      }

      public Optional<class_3414> getFillSound(FluidVariant variant) {
         return Optional.of(AeroSoundEvents.LEVITITE_BLEND_FILL.event());
      }

      public Optional<class_3414> getEmptySound(FluidVariant variant) {
         return Optional.of(AeroSoundEvents.LEVITITE_BLEND_EMPTY.event());
      }

      public int getViscosity(FluidVariant variant, @Nullable class_1937 world) {
         return 7;
      }
   }
}
