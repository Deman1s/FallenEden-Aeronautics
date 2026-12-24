package falleneden.aero.compat.mixin.common;

import falleneden.aero.compat.event.common.AddPackFindersCallback;
import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraft.class_3283;
import net.minecraft.class_3285;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_3283.class})
public abstract class PackRepositoryMixin {
   @Shadow
   private Set<class_3285> field_14227;

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   public void port_lib$addModdedPacks(class_3285[] repositorySources, CallbackInfo ci) {
      if (!(this.field_14227 instanceof LinkedHashSet)) {
         this.field_14227 = new LinkedHashSet<>(this.field_14227);
      }

      ((AddPackFindersCallback)AddPackFindersCallback.EVENT.invoker()).addPack(this.field_14227::add);
   }
}
