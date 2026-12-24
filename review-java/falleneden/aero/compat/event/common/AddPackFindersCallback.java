package falleneden.aero.compat.event.common;

import java.util.function.Consumer;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.class_3285;

public interface AddPackFindersCallback {
   Event<AddPackFindersCallback> EVENT = EventFactory.createArrayBacked(AddPackFindersCallback.class, callbacks -> sources -> {
      for (AddPackFindersCallback e : callbacks) {
         e.addPack(sources);
      }
   });

   void addPack(Consumer<class_3285> var1);
}
