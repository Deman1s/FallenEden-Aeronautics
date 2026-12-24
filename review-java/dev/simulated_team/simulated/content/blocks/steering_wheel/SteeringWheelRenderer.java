package dev.simulated_team.simulated.content.blocks.steering_wheel;

import com.simibubi.create.content.kinetics.waterwheel.WaterWheelRenderer;
import com.simibubi.create.foundation.model.BakedModelHelper;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap;
import java.util.List;
import java.util.Map;
import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperBufferFactory;
import net.createmod.catnip.render.SuperByteBuffer;
import net.createmod.catnip.render.SuperByteBufferCache;
import net.createmod.catnip.render.SuperByteBufferCache.Compartment;
import net.createmod.catnip.theme.Color;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_1921;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5819;
import net.minecraft.class_777;
import net.minecraft.class_5614.class_5615;
import org.jetbrains.annotations.Nullable;

public class SteeringWheelRenderer extends SimKineticBlockEntityRenderer<SteeringWheelBlockEntity> {
   public static final Compartment<SteeringWheelRenderer.ModelKey> STEERING_WHEEL = new Compartment();

   public SteeringWheelRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(SteeringWheelBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      be.method_10997();
      if (true) {
         boolean floor = (Boolean)be.method_11010().method_11654(SteeringWheelBlock.ON_FLOOR);
         class_2350 facing = (class_2350)be.method_11010().method_11654(SteeringWheelBlock.field_11177);
         if (be.shouldRenderShaft()) {
            class_2680 state = this.getRenderedBlockState(be);
            class_1921 type = this.getRenderType(be, state);
            renderRotatingBuffer(
               be,
               CachedBuffers.partialFacing(
                  SimKineticBlockEntityRenderer.createShaftHalf(), be.method_11010(), floor ? class_2350.field_11033 : class_2350.field_11036
               ),
               ms,
               buffer.getBuffer(type),
               light
            );
         }

         SuperByteBuffer model = this.getWheelModel(be);
         model.rotateCentered(facing.method_23224());
         if (floor) {
            model.translate(0.0, 0.40625, -0.3125);
         } else {
            model.translate(0.0, 0.40625, 0.3125);
         }

         model.rotateCentered(be.getRenderAngle(partialTicks), class_2350.field_11036);
         model.light(light);
         model.color(Color.WHITE);
         model.renderInto(ms, buffer.getBuffer(class_1921.method_23577()));
      }
   }

   private SuperByteBuffer getWheelModel(SteeringWheelBlockEntity be) {
      SteeringWheelRenderer.ModelKey key = new SteeringWheelRenderer.ModelKey(be.material);
      return SuperByteBufferCache.getInstance().get(STEERING_WHEEL, key, () -> {
         class_1087 model = generateModel(SimPartialModels.STEERING_WHEEL.get(), be.material);
         return SuperBufferFactory.getInstance().createForBlock(model, class_2246.field_10124.method_9564(), new class_4587());
      });
   }

   public static class_1087 generateModel(class_1087 template, class_2680 planksBlockState) {
      class_2248 planksBlock = planksBlockState.method_26204();
      class_2960 id = RegisteredObjectsHelper.getKeyOrThrow(planksBlock);
      String wood = plankStateToWoodName(planksBlockState);
      if (wood == null) {
         return BakedModelHelper.generateModel(template, sprite -> null);
      } else {
         Map<class_1058, class_1058> map = new Reference2ReferenceOpenHashMap();
         map.put(WaterWheelRenderer.OAK_PLANKS_TEMPLATE.get(), getSpriteOnSide(planksBlockState, class_2350.field_11036));
         return BakedModelHelper.generateModel(template, map::get);
      }
   }

   @Nullable
   private static String plankStateToWoodName(class_2680 planksBlockState) {
      class_2248 planksBlock = planksBlockState.method_26204();
      class_2960 id = RegisteredObjectsHelper.getKeyOrThrow(planksBlock);
      String path = id.method_12832();
      if (path.endsWith("_planks")) {
         return (path.startsWith("archwood") ? "blue_" : "") + path.substring(0, path.length() - 7);
      } else {
         return path.contains("wood/planks/") ? path.substring(12) : null;
      }
   }

   private static class_1058 getSpriteOnSide(class_2680 state, class_2350 side) {
      class_1087 model = class_310.method_1551().method_1541().method_3349(state);
      if (model == null) {
         return null;
      } else {
         class_5819 random = class_5819.method_43047();
         random.method_43052(42L);
         List<class_777> quads = model.method_4707(state, side, random);
         if (!quads.isEmpty()) {
            return quads.get(0).method_35788();
         } else {
            random.method_43052(42L);
            quads = model.method_4707(state, null, random);
            if (!quads.isEmpty()) {
               for (class_777 quad : quads) {
                  if (quad.method_3358() == side) {
                     return quad.method_35788();
                  }
               }
            }

            return model.method_4711();
         }
      }
   }

   public record ModelKey(class_2680 material) {
   }
}
