package dev.simulated_team.simulated.registrate.simulated_tab;

import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.util.nullness.NonNullUnaryOperator;
import java.util.HashMap;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_7924;

public class CreativeTabItemTransforms {
   private static final HashMap<class_1792, CreativeTabItemTransforms.VisibilityType> ITEM_VISIBILITY = new HashMap<>();
   private static final HashMap<class_1792, Function<class_1792, class_1799>> STACK_TRANSFORM = new HashMap<>();

   public static class_1799 applyTransform(class_1799 item) {
      Function<class_1792, class_1799> transform = STACK_TRANSFORM.get(item.method_7909());
      return transform == null ? item : transform.apply(item.method_7909());
   }

   public static <B extends class_1792, R> NonNullUnaryOperator<ItemBuilder<B, R>> transformItem(Function<class_1792, class_1799> func) {
      return builder -> (ItemBuilder)builder.onRegisterAfter(class_7924.field_41197, i -> STACK_TRANSFORM.put(i.method_8389(), func));
   }

   public static enum VisibilityType {
      INVISIBLE,
      SEARCH_ONLY;

      public boolean has(class_1792 item) {
         return this == CreativeTabItemTransforms.ITEM_VISIBILITY.get(item);
      }

      public <B extends class_2248, R> NonNullUnaryOperator<BlockBuilder<B, R>> applyBlock() {
         return builder -> (BlockBuilder)builder.onRegisterAfter(
            class_7924.field_41197, b -> CreativeTabItemTransforms.ITEM_VISIBILITY.put(b.method_8389(), this)
         );
      }

      public <B extends class_2248, R> NonNullUnaryOperator<BlockBuilder<B, R>> conditionalApplyBlock(Supplier<Boolean> visibiltySup) {
         return builder -> (BlockBuilder)builder.onRegisterAfter(class_7924.field_41197, b -> {
            if (visibiltySup.get()) {
               CreativeTabItemTransforms.ITEM_VISIBILITY.put(b.method_8389(), this);
            }
         });
      }

      public <B extends class_1792, R> NonNullUnaryOperator<ItemBuilder<B, R>> applyItem() {
         return builder -> (ItemBuilder)builder.onRegisterAfter(
            class_7924.field_41197, b -> CreativeTabItemTransforms.ITEM_VISIBILITY.put(b.method_8389(), this)
         );
      }
   }
}
