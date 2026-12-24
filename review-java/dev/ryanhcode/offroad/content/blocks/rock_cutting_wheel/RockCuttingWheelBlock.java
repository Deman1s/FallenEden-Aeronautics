package dev.ryanhcode.offroad.content.blocks.rock_cutting_wheel;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.api.contraption.BlockMovementChecks;
import com.simibubi.create.api.contraption.BlockMovementChecks.CheckResult;
import com.simibubi.create.foundation.block.IBE;
import dev.ryanhcode.offroad.index.OffroadBlockEntityTypes;
import dev.simulated_team.simulated.content.blocks.util.AbstractDirectionalAxisBlock;
import net.minecraft.class_2318;
import net.minecraft.class_2591;
import net.minecraft.class_2741;
import net.minecraft.class_4970.class_2251;

public class RockCuttingWheelBlock extends AbstractDirectionalAxisBlock implements IBE<RockCuttingWheelBlockEntity> {
   public static final MapCodec<RockCuttingWheelBlock> CODEC = method_54094(RockCuttingWheelBlock::new);

   public RockCuttingWheelBlock(class_2251 properties) {
      super(properties);
   }

   protected MapCodec<? extends class_2318> method_53969() {
      return CODEC;
   }

   public Class<RockCuttingWheelBlockEntity> getBlockEntityClass() {
      return RockCuttingWheelBlockEntity.class;
   }

   public class_2591<? extends RockCuttingWheelBlockEntity> getBlockEntityType() {
      return (class_2591<? extends RockCuttingWheelBlockEntity>)OffroadBlockEntityTypes.ROCKCUTTING_WHEEL_BLOCK_ENTITY.get();
   }

   static {
      BlockMovementChecks.registerAttachedCheck((state, world, pos, direction) -> {
         if (state.method_26204() instanceof RockCuttingWheelBlock) {
            return direction != state.method_11654(class_2741.field_12525) ? CheckResult.SUCCESS : CheckResult.FAIL;
         } else {
            return CheckResult.PASS;
         }
      });
      BlockMovementChecks.registerNotSupportiveCheck(
         (state, direction) -> state.method_26204() instanceof RockCuttingWheelBlock && direction.equals(state.method_11654(class_2741.field_12525))
            ? CheckResult.FAIL
            : CheckResult.PASS
      );
   }
}
