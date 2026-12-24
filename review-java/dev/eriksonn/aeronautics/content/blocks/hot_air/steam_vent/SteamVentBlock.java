package dev.eriksonn.aeronautics.content.blocks.hot_air.steam_vent;

import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.fluids.tank.FluidTankBlock;
import com.simibubi.create.content.kinetics.steamEngine.SteamEngineBlock;
import com.simibubi.create.foundation.block.IBE;
import dev.eriksonn.aeronautics.index.AeroBlockEntityTypes;
import dev.eriksonn.aeronautics.index.AeroBlockShapes;
import dev.eriksonn.aeronautics.index.AeroTags;
import java.util.Locale;
import net.createmod.catnip.data.Iterate;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2753;
import net.minecraft.class_2754;
import net.minecraft.class_2769;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3542;
import net.minecraft.class_3610;
import net.minecraft.class_3612;
import net.minecraft.class_3726;
import net.minecraft.class_3737;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.NotNull;

public class SteamVentBlock extends class_2248 implements IBE<SteamVentBlockEntity>, class_3737, IWrenchable {
   public static final class_2746 POWERED = class_2741.field_12484;
   public static final class_2753 FACING = class_2741.field_12481;
   public static final class_2754<SteamVentBlock.Variant> VARIANT = class_2754.method_11850("variant", SteamVentBlock.Variant.class);

   public SteamVentBlock(class_2251 pProperties) {
      super(pProperties);
      this.method_9590(
         (class_2680)((class_2680)((class_2680)this.field_10647.method_11664()).method_11657(class_2741.field_12508, false)).method_11657(POWERED, false)
      );
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder.method_11667(new class_2769[]{POWERED, class_2741.field_12508, VARIANT, FACING}));
   }

   @NotNull
   protected class_9062 method_55765(
      class_1799 itemStack,
      @NotNull class_2680 blockState,
      @NotNull class_1937 level,
      @NotNull class_2338 blockPos,
      @NotNull class_1657 player,
      @NotNull class_1268 interactionHand,
      @NotNull class_3965 blockHitResult
   ) {
      SteamVentBlock.Variant conversion = SteamVentBlock.Variant.getConversionFromItem(itemStack.method_7909());
      if (conversion != null) {
         SteamVentBlock.Variant current = (SteamVentBlock.Variant)blockState.method_11654(VARIANT);
         if (conversion != current) {
            level.method_8501(blockPos, (class_2680)blockState.method_11657(VARIANT, conversion));
            level.method_8486(
               blockPos.method_10263(), blockPos.method_10264(), blockPos.method_10260(), class_3417.field_26962, class_3419.field_15245, 1.0F, 1.0F, false
            );
            return class_9062.field_47728;
         }
      }

      return class_9062.field_47731;
   }

   public void method_9615(@NotNull class_2680 pState, @NotNull class_1937 pLevel, class_2338 pPos, @NotNull class_2680 pOldState, boolean pIsMoving) {
      FluidTankBlock.updateBoilerState(pState, pLevel, pPos.method_10093(class_2350.field_11033));
      this.withBlockEntityDo(pLevel, pPos, SteamVentBlockEntity::getAndCacheTank);
      this.withBlockEntityDo(pLevel, pPos, x -> {
         if (!x.updateRawSignal()) {
            x.signalSync();
         }
      });
   }

   public void method_9536(class_2680 pState, @NotNull class_1937 level, @NotNull class_2338 pos, @NotNull class_2680 newState, boolean pIsMoving) {
      this.withBlockEntityDo(level, pos, x -> x.rawSignalStrength = 0);
      if (pState.method_31709() && (!pState.method_27852(newState.method_26204()) || !newState.method_31709())) {
         level.method_8544(pos);
      }

      for (class_2350 dir : Iterate.directions) {
         if (level.method_8321(pos.method_10093(dir)) instanceof SteamVentBlockEntity vent) {
            vent.signalSync();
         }
      }

      FluidTankBlock.updateBoilerState(pState, level, pos.method_10093(class_2350.field_11033));
   }

   public class_2680 method_9605(class_1750 context) {
      class_1937 level = context.method_8045();
      class_2338 pos = context.method_8037();
      return (class_2680)((class_2680)((class_2680)super.method_9605(context).method_11657(POWERED, level.method_49803(pos)))
            .method_11657(class_2741.field_12508, level.method_8316(pos).method_15772() == class_3612.field_15910))
         .method_11657(FACING, context.method_8036().method_5715() ? context.method_8042().method_10153() : context.method_8042());
   }

   public void method_9612(class_2680 state, class_1937 level, class_2338 pos, class_2248 blockIn, class_2338 fromPos, boolean isMoving) {
      if (!level.field_9236) {
         this.withBlockEntityDo(level, pos, SteamVentBlockEntity::updateRawSignal);
      }
   }

   public boolean method_9558(class_2680 pState, class_4538 pLevel, class_2338 pPos) {
      return SteamEngineBlock.canAttach(pLevel, pPos, class_2350.field_11033);
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return AeroBlockShapes.STEAM_VENT.get(class_2351.field_11052);
   }

   public class_3610 method_9545(class_2680 state) {
      return state.method_11654(class_2741.field_12508) ? class_3612.field_15910.method_15729(false) : class_3612.field_15906.method_15785();
   }

   public Class<SteamVentBlockEntity> getBlockEntityClass() {
      return SteamVentBlockEntity.class;
   }

   public class_2591<? extends SteamVentBlockEntity> getBlockEntityType() {
      return (class_2591<? extends SteamVentBlockEntity>)AeroBlockEntityTypes.STEAM_VENT.get();
   }

   public static enum Variant implements class_3542 {
      GOLD,
      IRON;

      public static SteamVentBlock.Variant getConversionFromItem(class_1792 item) {
         if (item.method_40131().method_40220(AeroTags.ItemTags.GOLD_SHEET)) {
            return GOLD;
         } else {
            return item.method_40131().method_40220(AeroTags.ItemTags.IRON_SHEET) ? IRON : null;
         }
      }

      public String method_15434() {
         return this.toString().toLowerCase(Locale.ROOT);
      }
   }
}
