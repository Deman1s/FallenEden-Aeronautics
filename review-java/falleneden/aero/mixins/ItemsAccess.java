package falleneden.aero.mixins;

import java.util.Map;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   targets = {"com.simibubi.create.content.contraptions.MountedStorageManager"},
   remap = false
)
public interface ItemsAccess {
   @Accessor("itemsBuilder")
   Map<?, ?> falleneden$itemsBuilder();
}
