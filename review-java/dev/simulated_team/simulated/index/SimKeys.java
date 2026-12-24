package dev.simulated_team.simulated.index;

import com.simibubi.create.AllKeys;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.createmod.catnip.client.ConflictSafeKeyMapping;
import net.minecraft.class_304;
import net.minecraft.class_3675;

public enum SimKeys {
   ROTATE_MODE("rotate_mode", 258, "Physics Staff Rotate Mode"),
   SCROLL_UP("scroll_up", class_3675.field_16237.method_1444(), "Scroll Up"),
   SCROLL_DOWN("scroll_down", class_3675.field_16237.method_1444(), "Scroll Down");

   private class_304 keybind;
   private final String description;
   private final String translation;
   private final int key;
   private final boolean modifiable;
   private final boolean conflictSafe;

   private SimKeys(final int defaultKey) {
      this("", defaultKey, "");
   }

   private SimKeys(final String description, final int defaultKey, final String translation) {
      this(description, defaultKey, translation, false);
   }

   private SimKeys(final String description, final int defaultKey, final String translation, final boolean conflictSafe) {
      this.description = "simulated.keyinfo." + description;
      this.key = defaultKey;
      this.modifiable = !description.isEmpty();
      this.translation = translation;
      this.conflictSafe = conflictSafe;
   }

   public static void provideLang(BiConsumer<String, String> consumer) {
      for (SimKeys key : values()) {
         if (key.modifiable) {
            consumer.accept(key.description, key.translation);
         }
      }
   }

   public static void registerTo(Consumer<class_304> consumer) {
      for (SimKeys key : values()) {
         if (key.conflictSafe) {
            key.keybind = new ConflictSafeKeyMapping(key.description, key.key, "Create Simulated");
         } else {
            key.keybind = new class_304(key.description, key.key, "Create Simulated");
         }

         if (key.modifiable) {
            consumer.accept(key.keybind);
         }
      }
   }

   public class_304 getKeybind() {
      return this.keybind;
   }

   public boolean isPressed() {
      return !this.modifiable ? AllKeys.isKeyDown(this.key) : this.keybind != null && this.keybind.method_1434();
   }

   public String getBoundKey() {
      return this.keybind.method_16007().getString().toUpperCase();
   }
}
