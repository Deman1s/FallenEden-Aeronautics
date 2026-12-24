package dev.eriksonn.aeronautics.mixin.item_converter;

import dev.eriksonn.aeronautics.content.components.Converter;
import dev.eriksonn.aeronautics.content.components.Levitating;
import dev.eriksonn.aeronautics.index.AeroDataComponents;
import dev.eriksonn.aeronautics.index.AeroTags;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_9326;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1542.class})
public abstract class ItemEntityMixin {
   @Inject(
      method = {"method_5773()V"},
      at = {@At("TAIL")}
   )
   private void aeronautics$tick(CallbackInfo ci) {
      class_1542 entity = (class_1542)this;
      if (!entity.method_6983().method_7960() && !entity.method_31481()) {
         class_1799 item = entity.method_6983();
         class_1937 level = entity.method_37908();
         if (item.method_57826(AeroDataComponents.CONVERTER)) {
            Converter converter = (Converter)item.method_57824(AeroDataComponents.CONVERTER);
            Converter.tick(level, entity, item, converter);
         }

         if (level.method_27983().equals(class_1937.field_25179)
            && item.method_31573(AeroTags.ItemTags.CONVERTS_TO_CLOUD_SKIPPER)
            && entity.method_23318() >= 192.0
            && entity.method_23318() <= 196.0
            && !item.method_57826(AeroDataComponents.CONVERTER)) {
            class_9326 patch = class_9326.method_57841()
               .method_57854(AeroDataComponents.CONVERTER, Converter.cloudSkipper())
               .method_57854(AeroDataComponents.LEVITATING, Levitating.DEFAULT)
               .method_57852();
            item.method_57366(patch);
            entity.method_18799(entity.method_18798().method_1021(0.5));
         }
      }
   }
}
