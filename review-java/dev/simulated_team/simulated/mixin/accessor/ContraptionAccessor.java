package dev.simulated_team.simulated.mixin.accessor;

import com.simibubi.create.content.contraptions.Contraption;
import com.simibubi.create.content.contraptions.MountedStorageManager;
import java.util.List;
import net.minecraft.class_238;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Contraption.class})
public interface ContraptionAccessor {
   @Accessor("superglue")
   List<class_238> getSuperGlue();

   @Accessor("storage")
   MountedStorageManager getStorage();
}
