package dev.eriksonn.aeronautics.mixin.custom_situational_music;

import net.minecraft.class_1113;
import net.minecraft.class_1142;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1142.class})
public interface MusicManagerAccessor {
   @Accessor("field_5572")
   int getNextSongDelay();

   @Accessor("field_5572")
   void setNextSongDelay(int var1);

   @Accessor("field_5574")
   class_1113 getCurrentMusic();
}
