package falleneden.aero.compat.event.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;

@Environment(EnvType.CLIENT)
public interface KeyInputCallback {
   Event<KeyInputCallback> EVENT = EventFactory.createArrayBacked(KeyInputCallback.class, callbacks -> (key, scancode, action, mods) -> {
      for (KeyInputCallback callback : callbacks) {
         callback.onKeyInput(key, scancode, action, mods);
      }
   });

   void onKeyInput(int var1, int var2, int var3, int var4);
}
