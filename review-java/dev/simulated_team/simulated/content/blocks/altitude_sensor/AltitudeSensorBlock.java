package dev.simulated_team.simulated.content.blocks.altitude_sensor;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.multiloader.CommonRedstoneBlock;
import java.util.Locale;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2341;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2738;
import net.minecraft.class_2741;
import net.minecraft.class_2754;
import net.minecraft.class_2769;
import net.minecraft.class_3542;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_8235;
import net.minecraft.class_9062;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class AltitudeSensorBlock extends class_2341 implements IBE<AltitudeSensorBlockEntity>, IWrenchable, CommonRedstoneBlock {
   public static final class_2754<AltitudeSensorBlock.FaceType> DIAL = class_2754.method_11850("dial", AltitudeSensorBlock.FaceType.class);
   public static final MapCodec<AltitudeSensorBlock> CODEC = method_54094(AltitudeSensorBlock::new);

   public AltitudeSensorBlock(class_2251 pProperties) {
      super(pProperties);
   }

   @NotNull
   protected MapCodec<? extends class_2341> method_53969() {
      return CODEC;
   }

   @Nullable
   public class_2680 method_9605(class_1750 context) {
      class_2350 facing = context.method_8042().method_10153();
      class_2738 face = class_2738.field_12475;
      if (context.method_8038() == class_2350.field_11033) {
         face = class_2738.field_12473;
      } else if (context.method_8038().method_10166().method_10179()) {
         face = class_2738.field_12471;
         facing = context.method_8038();
      }

      return (class_2680)((class_2680)((class_2680)this.method_9564().method_11657(class_2741.field_12481, facing)).method_11657(field_11007, face))
         .method_11657(DIAL, AltitudeSensorBlock.FaceType.LINEAR);
   }

   protected void method_9515(class_2690<class_2248, class_2680> pBuilder) {
      pBuilder.method_11667(new class_2769[]{field_11177, field_11007, DIAL});
      super.method_9515(pBuilder);
   }

   @NotNull
   public class_265 method_9530(class_2680 state, @NotNull class_1922 level, @NotNull class_2338 pos, @NotNull class_3726 context) {
      if (state.method_11654(field_11007) == class_2738.field_12475) {
         return SimBlockShapes.ALTITUDE_SENSOR_FLOOR.get((class_2350)state.method_11654(class_2741.field_12481));
      } else {
         return state.method_11654(field_11007) == class_2738.field_12473
            ? SimBlockShapes.ALTITUDE_SENSOR_CEILING.get((class_2350)state.method_11654(class_2741.field_12481))
            : SimBlockShapes.ALTITUDE_SENSOR_WALL.get((class_2350)state.method_11654(class_2741.field_12481));
      }
   }

   public Class<AltitudeSensorBlockEntity> getBlockEntityClass() {
      return AltitudeSensorBlockEntity.class;
   }

   public class_2591<? extends AltitudeSensorBlockEntity> getBlockEntityType() {
      return (class_2591<? extends AltitudeSensorBlockEntity>)SimBlockEntityTypes.ALTITUDE_SENSOR.get();
   }

   public boolean method_9506(class_2680 state) {
      return true;
   }

   public int method_9524(@NotNull class_2680 state, class_1922 level, @NotNull class_2338 pos, @NotNull class_2350 direction) {
      AltitudeSensorBlockEntity be = (AltitudeSensorBlockEntity)level.method_8321(pos);
      return be.signal;
   }

   protected int method_9603(class_2680 state, class_1922 level, class_2338 pos, class_2350 direction) {
      return direction != class_2350.field_11036 ? 0 : this.method_9524(state, level, pos, direction);
   }

   @Override
   public boolean commonConnectRedstone(class_2680 state, class_1922 level, class_2338 pos, @Nullable class_2350 direction) {
      return direction != null;
   }

   @Override
   public boolean commonCheckWeakPower(class_2680 state, class_8235 level, class_2338 pos, class_2350 side) {
      return true;
   }

   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      if (context.method_8038() == state.method_11654(class_2741.field_12481)) {
         this.playRotateSound(context.method_8045(), context.method_8037());
         AltitudeSensorBlock.FaceType faceType = (AltitudeSensorBlock.FaceType)state.method_11654(DIAL);
         if (faceType == AltitudeSensorBlock.FaceType.LINEAR) {
            faceType = AltitudeSensorBlock.FaceType.RADIAL;
         } else {
            faceType = AltitudeSensorBlock.FaceType.LINEAR;
         }

         context.method_8045().method_8652(context.method_8037(), (class_2680)state.method_11657(DIAL, faceType), 3);
         return class_1269.field_5812;
      } else {
         return super.onWrenched(state, context);
      }
   }

   @NotNull
   protected class_9062 method_55765(
      @NotNull class_1799 stack,
      @NotNull class_2680 state,
      @NotNull class_1937 level,
      @NotNull class_2338 pos,
      @NotNull class_1657 player,
      @NotNull class_1268 hand,
      @NotNull class_3965 hitResult
   ) {
      if (AllItems.WRENCH.isIn(stack)) {
         return class_9062.field_47731;
      } else {
         if (level.field_9236) {
            this.withBlockEntityDo(level, pos, AltitudeSensorScreen::open);
         }

         return class_9062.field_47728;
      }
   }

   public static enum FaceType implements class_3542 {
      LINEAR,
      RADIAL;

      @NotNull
      public String method_15434() {
         return this.toString().toLowerCase(Locale.ROOT);
      }
   }
}
