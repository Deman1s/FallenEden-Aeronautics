package dev.simulated_team.simulated.content.blocks.util;

import com.simibubi.create.api.contraption.transformable.TransformableBlock;
import com.simibubi.create.content.contraptions.StructureTransform;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import net.minecraft.class_1750;
import net.minecraft.class_2248;
import net.minecraft.class_2318;
import net.minecraft.class_2350;
import net.minecraft.class_2415;
import net.minecraft.class_2470;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractDirectionalAxisBlock extends class_2318 implements TransformableBlock, IWrenchable {
   public static final class_2746 AXIS_ALONG_FIRST_COORDINATE = class_2746.method_11825("axis_along_first");

   public AbstractDirectionalAxisBlock(class_2251 properties) {
      super(properties);
   }

   protected void method_9515(class_2690<class_2248, class_2680> pBuilder) {
      pBuilder.method_11667(new class_2769[]{AXIS_ALONG_FIRST_COORDINATE, field_10927});
      super.method_9515(pBuilder);
   }

   @Nullable
   public class_2680 method_9605(class_1750 context) {
      boolean shift = context.method_8046();
      class_2350 facing = this.getFacingForPlacement(context);
      boolean alongFirst = false;
      class_2351 faceAxis = facing.method_10166();
      if (faceAxis.method_10179()) {
         alongFirst = faceAxis == class_2351.field_11051;
      }

      if (faceAxis.method_10178()) {
         alongFirst = this.getAxisAlignmentForPlacement(context);
      }

      return (class_2680)((class_2680)this.method_9564().method_11657(field_10927, facing)).method_11657(AXIS_ALONG_FIRST_COORDINATE, shift != alongFirst);
   }

   protected boolean getAxisAlignmentForPlacement(class_1750 context) {
      return context.method_8042().method_10166() == class_2351.field_11051;
   }

   public static class_2351 getAxis(class_2680 state) {
      if (state.method_26204() instanceof AbstractDirectionalAxisBlock) {
         class_2350 facing = (class_2350)state.method_11654(field_10927);
         class_2351 gatheredAxis;
         if (facing.method_10166().method_10178()) {
            gatheredAxis = state.method_11654(AXIS_ALONG_FIRST_COORDINATE) ? class_2351.field_11048 : class_2351.field_11051;
         } else {
            boolean facingUp = (Boolean)state.method_11654(AXIS_ALONG_FIRST_COORDINATE) != (facing.method_10148() == 0);
            gatheredAxis = facingUp ? class_2351.field_11052 : facing.method_10170().method_10166();
         }

         return gatheredAxis;
      } else {
         return class_2351.field_11052;
      }
   }

   public class_2680 getRotatedBlockState(class_2680 originalState, class_2350 targetedFace) {
      return targetedFace == originalState.method_11654(field_10927)
         ? (class_2680)super.getRotatedBlockState(originalState, targetedFace)
            .method_11657(AXIS_ALONG_FIRST_COORDINATE, !(Boolean)originalState.method_11654(AXIS_ALONG_FIRST_COORDINATE))
         : super.getRotatedBlockState(originalState, targetedFace);
   }

   @Nullable
   public static class_2350 getDirectionOfAxis(class_2680 state) {
      if (state.method_26204() instanceof AbstractDirectionalAxisBlock) {
         class_2351 axis = getAxis(state);
         return class_2350.method_10156(class_2352.field_11056, axis);
      } else {
         return null;
      }
   }

   protected class_2350 getFacingForPlacement(class_1750 context) {
      return context.method_8038();
   }

   public class_2680 method_9598(class_2680 state, class_2470 rot) {
      if (rot.ordinal() % 2 == 1) {
         state = (class_2680)state.method_28493(AXIS_ALONG_FIRST_COORDINATE);
      }

      return (class_2680)state.method_11657(field_10927, rot.method_10503((class_2350)state.method_11654(field_10927)));
   }

   public class_2680 method_9569(class_2680 state, class_2415 mirrorIn) {
      return state.method_26186(mirrorIn.method_10345((class_2350)state.method_11654(field_10927)));
   }

   public class_2680 transform(class_2680 state, StructureTransform transform) {
      if (transform.mirror != null) {
         state = this.method_9569(state, transform.mirror);
      }

      if (transform.rotationAxis == class_2351.field_11052) {
         return this.method_9598(state, transform.rotation);
      } else {
         class_2350 newFacing = transform.rotateFacing((class_2350)state.method_11654(field_10927));
         if (transform.rotationAxis == newFacing.method_10166() && transform.rotation.ordinal() % 2 == 1) {
            state = (class_2680)state.method_28493(AXIS_ALONG_FIRST_COORDINATE);
         }

         return (class_2680)state.method_11657(field_10927, newFacing);
      }
   }
}
