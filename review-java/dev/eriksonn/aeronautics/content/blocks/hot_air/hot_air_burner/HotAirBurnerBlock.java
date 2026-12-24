package dev.eriksonn.aeronautics.content.blocks.hot_air.hot_air_burner;

import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.IBE;
import dev.eriksonn.aeronautics.index.AeroBlockEntityTypes;
import dev.eriksonn.aeronautics.index.AeroBlockShapes;
import dev.eriksonn.aeronautics.index.AeroTags;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.math.LevelReusedVectors;
import dev.ryanhcode.sable.api.math.OrientedBoundingBox3d;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.mixinterface.entity.entity_sublevel_collision.LevelExtension;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2464;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2754;
import net.minecraft.class_2769;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3489;
import net.minecraft.class_3542;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_9062;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.joml.Quaterniondc;
import org.joml.Vector3d;

public class HotAirBurnerBlock extends class_2248 implements IBE<HotAirBurnerBlockEntity>, IWrenchable {
   public static final class_2746 POWERED = class_2741.field_12484;
   public static final class_2754<HotAirBurnerBlock.Variant> VARIANT = class_2754.method_11850("variant", HotAirBurnerBlock.Variant.class);

   public HotAirBurnerBlock(class_2251 properties) {
      super(properties);
   }

   public static int getLightPower(class_2680 state) {
      return state.method_11654(POWERED) ? 15 : 0;
   }

   public void method_9548(class_2680 state, class_1937 level, class_2338 pos, class_1297 entity) {
      if (level.method_8321(pos) instanceof HotAirBurnerBlockEntity be) {
         if (!entity.method_5753() && (Boolean)state.method_11654(POWERED) && entity instanceof class_1309) {
            LevelReusedVectors jomlSink = ((LevelExtension)level).sable$getJOMLSink();
            SubLevel subLevel = Sable.HELPER.getContaining(level, pos);
            Vector3d burnerCubePos = JOMLConversion.atCenterOf(pos).add(0.0, 0.25, 0.0);
            if (subLevel != null) {
               subLevel.logicalPose().transformPosition(burnerCubePos);
            }

            class_238 entityAABB = entity.method_5829();
            Vector3d entityCenter = JOMLConversion.toJOML(entityAABB.method_1005());
            Vector3d sideLengths = new Vector3d(entityAABB.method_17939(), entityAABB.method_17940(), entityAABB.method_17941());
            OrientedBoundingBox3d burnerBounds = new OrientedBoundingBox3d(
               burnerCubePos,
               new Vector3d(0.625),
               (Quaterniondc)(subLevel != null ? subLevel.logicalPose().orientation() : JOMLConversion.QUAT_IDENTITY),
               jomlSink
            );
            OrientedBoundingBox3d entityBounds = new OrientedBoundingBox3d(entityCenter, sideLengths, JOMLConversion.QUAT_IDENTITY, jomlSink);
            if (OrientedBoundingBox3d.sat(burnerBounds, entityBounds).lengthSquared() > 0.0) {
               entity.method_5643(level.method_48963().method_48794(), be.getSignalStrength() / 7.5F);
            }
         }

         super.method_9548(state, level, pos, entity);
      }
   }

   public Class<HotAirBurnerBlockEntity> getBlockEntityClass() {
      return HotAirBurnerBlockEntity.class;
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{POWERED, VARIANT});
      super.method_9515(builder);
   }

   protected class_9062 method_55765(
      class_1799 stack, class_2680 state, class_1937 level, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hitResult
   ) {
      HotAirBurnerBlock.Variant conversion = HotAirBurnerBlock.Variant.getConversionFromItem(stack.method_7909());
      if (conversion != null) {
         HotAirBurnerBlock.Variant current = (HotAirBurnerBlock.Variant)state.method_11654(VARIANT);
         if (conversion != current) {
            level.method_8501(pos, (class_2680)state.method_11657(VARIANT, conversion));
            level.method_8486(pos.method_10263(), pos.method_10264(), pos.method_10260(), conversion.sound, class_3419.field_15245, 1.0F, 1.0F, false);
            return class_9062.field_47728;
         }
      }

      return class_9062.field_47731;
   }

   public class_2680 method_9605(class_1750 context) {
      return (class_2680)super.method_9605(context).method_11657(POWERED, context.method_8045().method_49803(context.method_8037()));
   }

   public void method_9612(class_2680 state, class_1937 level, class_2338 pos, class_2248 blockIn, class_2338 fromPos, boolean isMoving) {
      if (!level.field_9236) {
         this.withBlockEntityDo(level, pos, HotAirBurnerBlockEntity::updateSignal);
         boolean previouslyPowered = (Boolean)state.method_11654(POWERED);
         if (previouslyPowered != level.method_49803(pos)) {
            level.method_8652(pos, (class_2680)state.method_28493(POWERED), 2);
         }
      }
   }

   public class_2591<? extends HotAirBurnerBlockEntity> getBlockEntityType() {
      return (class_2591<? extends HotAirBurnerBlockEntity>)AeroBlockEntityTypes.HOT_AIR_BURNER.get();
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return pContext == class_3726.method_16194() ? AeroBlockShapes.HOT_AIR_BURNER_SMOKE_CLIP : AeroBlockShapes.HOT_AIR_BURNER;
   }

   public class_2464 method_9604(class_2680 pState) {
      return class_2464.field_11458;
   }

   public class_265 method_9549(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return AeroBlockShapes.HOT_AIR_BURNER_PLAYER_COLLISION;
   }

   public class_265 method_26159(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return AeroBlockShapes.HOT_AIR_BURNER;
   }

   public static enum Variant implements class_3542 {
      FIRE("fire", class_3417.field_21926),
      SOUL_FIRE("soulful", class_3417.field_21951);

      public final String name;
      public final class_3414 sound;

      private Variant(final String name, final class_3414 sound) {
         this.name = name;
         this.sound = sound;
      }

      public static HotAirBurnerBlock.Variant getConversionFromItem(class_1792 item) {
         if (item.method_40131().method_40220(AeroTags.ItemTags.BURNER_FIRE)) {
            return FIRE;
         } else {
            return item.method_40131().method_40220(class_3489.field_23801) ? SOUL_FIRE : null;
         }
      }

      public String method_15434() {
         return this.name;
      }
   }
}
