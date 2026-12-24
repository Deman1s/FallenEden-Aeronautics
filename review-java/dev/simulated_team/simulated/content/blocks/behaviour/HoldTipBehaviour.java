package dev.simulated_team.simulated.content.blocks.behaviour;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BehaviourType;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_5250;
import org.jetbrains.annotations.Nullable;

public class HoldTipBehaviour extends BlockEntityBehaviour {
   public static final BehaviourType<HoldTipBehaviour> TYPE = new BehaviourType();
   private HoldTipBehaviour.HoldTipGetter hoverTip;

   public HoldTipBehaviour(SmartBlockEntity be, class_5250 hoverTip) {
      super(be);
      this.setHoverTip(hoverTip);
   }

   public HoldTipBehaviour(SmartBlockEntity be, HoldTipBehaviour.HoldTipGetter hoverTip) {
      super(be);
      this.setHoverTip(hoverTip);
   }

   public void setHoverTip(class_5250 hoverTip) {
      this.hoverTip = (player, pos, state) -> hoverTip;
   }

   public void setHoverTip(HoldTipBehaviour.HoldTipGetter hoverTip) {
      this.hoverTip = hoverTip;
   }

   public class_5250 getHoverTip(class_1657 player, class_2338 pos, class_2680 state) {
      return this.hoverTip.getTip(player, pos, state);
   }

   public BehaviourType<?> getType() {
      return TYPE;
   }

   @FunctionalInterface
   public interface HoldTipGetter {
      @Nullable
      class_5250 getTip(class_1657 var1, class_2338 var2, class_2680 var3);
   }
}
