package dev.simulated_team.simulated.ponder.new_ponder_tooltip;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import dev.simulated_team.simulated.Simulated;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1792;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.jetbrains.annotations.NotNull;

public class NewPonderTooltipManager {
   private static final Codec<Set<class_2960>> CODEC = class_2960.field_25139.listOf().xmap(HashSet::new, set -> set.stream().toList());
   private static final HashMap<class_1792, Set<class_2960>> NEW_PONDER_SCENES = new HashMap<>();
   private static Set<class_2960> WATCHED_PONDER_SCENES = null;

   private static Path filePath() {
      return class_310.method_1551().field_1697.toPath().resolve("ponders_watched.json");
   }

   public static NewPonderTooltipManager.RegisterBuilder forItems(class_1792... item) {
      return new NewPonderTooltipManager.RegisterBuilder(item);
   }

   public static boolean hasWatchedAllScenes(class_1792 item) {
      load();
      if (NEW_PONDER_SCENES.containsKey(item)) {
         Set<class_2960> scenes = NEW_PONDER_SCENES.get(item);
         return WATCHED_PONDER_SCENES.containsAll(scenes);
      } else {
         return true;
      }
   }

   public static void setSceneWatched(class_2960 id) {
      load();
      if (WATCHED_PONDER_SCENES != null && !hasWatchedScene(id)) {
         WATCHED_PONDER_SCENES.add(id);
         save();
      }
   }

   public static boolean hasWatchedScene(class_2960 id) {
      load();
      return WATCHED_PONDER_SCENES.contains(id);
   }

   public static void save() {
      DataResult<JsonElement> result = CODEC.encode(WATCHED_PONDER_SCENES, JsonOps.INSTANCE, new JsonArray());
      if (!result.isError()) {
         try {
            String data = ((JsonElement)result.getOrThrow()).toString();
            Files.writeString(filePath(), data, StandardCharsets.UTF_8);
         } catch (IOException var2) {
         }
      }
   }

   public static void load() {
      if (WATCHED_PONDER_SCENES == null) {
         DataResult<Set<class_2960>> result = CODEC.parse(JsonOps.INSTANCE, getOrCreateFile());
         WATCHED_PONDER_SCENES = new HashSet<>();
         result.ifSuccess(set -> WATCHED_PONDER_SCENES.addAll(set));
      }
   }

   @NotNull
   private static JsonElement getOrCreateFile() {
      Path path = filePath();
      String jsonString = "[]";

      try {
         File file = path.toFile();
         if (file.exists()) {
            jsonString = Files.readString(path);
         } else {
            Files.writeString(path, jsonString);
         }
      } catch (IOException var5) {
         Simulated.LOGGER.info("There was an error reading ponders_watched.json.");
      }

      JsonElement element = new JsonArray();

      try {
         element = JsonParser.parseString(jsonString);
      } catch (JsonSyntaxException var4) {
         Simulated.LOGGER.info("ponders_watched.json was malformed.");
      }

      return element;
   }

   public record RegisterBuilder(class_1792... items) {
      public NewPonderTooltipManager.RegisterBuilder addScenes(class_2960... scenes) {
         Set<class_2960> sceneSet = new HashSet<>(List.of(scenes));

         for (class_1792 item : this.items) {
            NewPonderTooltipManager.NEW_PONDER_SCENES.computeIfAbsent(item, k -> new HashSet<>()).addAll(sceneSet);
         }

         return this;
      }
   }
}
