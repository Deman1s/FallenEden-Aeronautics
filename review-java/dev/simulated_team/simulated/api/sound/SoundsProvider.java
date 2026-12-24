package dev.simulated_team.simulated.api.sound;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_2405;
import net.minecraft.class_7403;
import net.minecraft.class_7784;

public class SoundsProvider implements class_2405 {
   private static final Codec<Map<String, SoundDefinition>> CODEC = Codec.unboundedMap(Codec.STRING, SoundDefinition.CODEC);
   private final String modId;
   private final class_7784 output;
   private final Map<String, SoundDefinition> definitionMap;

   public SoundsProvider(String modId, class_7784 output, Map<String, SoundDefinition> definitionMap) {
      this.modId = modId;
      this.output = output;
      this.definitionMap = definitionMap;
   }

   public CompletableFuture<?> method_10319(class_7403 cache) {
      return this.generate(this.output.method_45971(), cache);
   }

   private CompletableFuture<?> generate(Path path, class_7403 cache) {
      path = path.resolve("assets").resolve(this.modId);
      JsonObject json = new JsonObject();
      DataResult<JsonElement> result = CODEC.encode(this.definitionMap, JsonOps.INSTANCE, new JsonObject());
      if (result.isSuccess()) {
         json = ((JsonElement)result.getOrThrow()).getAsJsonObject();
      }

      return class_2405.method_10320(cache, json, path.resolve("sounds.json"));
   }

   public String method_10321() {
      return this.modId + " sounds.json";
   }
}
