package dev.simulated_team.simulated.content.blocks.redstone_magnet;

import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.block.WrenchableDirectionalBlock;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import net.minecraft.class_1750;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class RedstoneMagnetBlock extends WrenchableDirectionalBlock implements IBE<RedstoneMagnetBlockEntity> {
   public static final class_2746 POWERED = class_2741.field_12484;

   public RedstoneMagnetBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)this.method_9564().method_11657(POWERED, false));
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{POWERED});
      super.method_9515(builder);
   }

   public class_2680 method_9605(class_1750 context) {
      class_2350 nearestLookingDirection = context.method_7715();
      if (context.method_8036().method_5715()) {
         nearestLookingDirection = nearestLookingDirection.method_10153();
      }

      return (class_2680)((class_2680)super.method_9605(context).method_11657(POWERED, context.method_8045().method_49803(context.method_8037())))
         .method_11657(field_10927, nearestLookingDirection.method_10153());
   }

   public void method_9612(class_2680 state, class_1937 level, class_2338 pos, class_2248 blockIn, class_2338 fromPos, boolean isMoving) {
      if (!level.field_9236) {
         this.withBlockEntityDo(level, pos, RedstoneMagnetBlockEntity::updateSignal);
         boolean previouslyPowered = (Boolean)state.method_11654(POWERED);
         if (previouslyPowered != level.method_49803(pos)) {
            level.method_8652(pos, (class_2680)state.method_28493(POWERED), 2);
         }

         if ((Boolean)state.method_11654(POWERED)) {
            SimAdvancements.OPPOSITES_ATTRACT.awardToNearby(pos, level);
         }
      }
   }

   public Class<RedstoneMagnetBlockEntity> getBlockEntityClass() {
      return RedstoneMagnetBlockEntity.class;
   }

   public class_2591<? extends RedstoneMagnetBlockEntity> getBlockEntityType() {
      return (class_2591<? extends RedstoneMagnetBlockEntity>)SimBlockEntityTypes.REDSTONE_MAGNET.get();
   }
}
