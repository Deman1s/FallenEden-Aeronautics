package dev.ryanhcode.offroad.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.simibubi.create.foundation.utility.FilesHelper;
import com.tterrag.registrate.providers.RegistrateLangProvider;
import dev.ryanhcode.offroad.index.OffroadAdvancements;
import dev.ryanhcode.offroad.index.OffroadSoundEvents;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import net.createmod.catnip.lang.Lang;
import net.createmod.catnip.lang.LangBuilder;
import net.createmod.catnip.lang.LangNumberFormat;
import net.minecraft.class_2561;
import net.minecraft.class_2680;

public class OffroadLang {
   public static LangBuilder builder() {
      return Lang.builder("offroad");
   }

   public static LangBuilder text(String text) {
      return builder().text(text);
   }

   public static LangBuilder translate(String key, Object... args) {
      return builder().translate(key, args);
   }

   public static LangBuilder number(double number) {
      return builder().text(LangNumberFormat.format(number));
   }

   public static LangBuilder space() {
      return builder().space();
   }

   public static void emptyLine(List<class_2561> tooltip) {
      builder().text("").forGoggles(tooltip);
   }

   public static LangBuilder blockName(class_2680 blockState) {
      return builder().add(blockState.method_26204().method_9518());
   }

   public static List<class_2561> translatedOptions(String prefix, String... keys) {
      List<class_2561> result = new ArrayList<>(keys.length);

      for (String key : keys) {
         result.add(translate((prefix != null ? prefix + "." : "") + key).component());
      }

      return result;
   }

   public static LangBuilder kilopixelGram(double value) {
      return kilopixelGram(value, "%.2f");
   }

   public static LangBuilder kilopixelGram(double value, String format) {
      return getPrefixedUnit("pg", value, format);
   }

   public static LangBuilder kilopixelNewton(double value) {
      return kilopixelNewton(value, "%.2f");
   }

   public static LangBuilder kilopixelNewton(double value, String format) {
      return getPrefixedUnit("pn", value, format);
   }

   private static LangBuilder getPrefixedUnit(String unit, double value, String format) {
      String[] prefixes = new String[]{"k", "m", "g"};

      int index;
      for (index = 0; value >= 1000.0 && index < prefixes.length - 1; index++) {
         value /= 1000.0;
      }

      return translate("unit." + prefixes[index] + unit, format.formatted(value));
   }

   public static void registrateLang(RegistrateLangProvider provider) {
      BiConsumer<String, String> consumer = provider::add;
      Map<String, String> lang = getLangMap("en_us");
      lang.forEach(consumer);
      OffroadAdvancements.provideLang(consumer);
      OffroadSoundEvents.REGISTRY.provideLang(consumer);
   }

   private static Map<String, String> getLangMap(String lang) {
      String filepath = "datagen/lang/%s.json".formatted(lang);
      JsonObject langObject = FilesHelper.loadJsonResource(filepath).getAsJsonObject();
      Map<String, String> langMap = new HashMap<>();
      flattenJson(langMap, langObject, null);
      return langMap;
   }

   private static void flattenJson(Map<String, String> outputMap, JsonElement element, String currentPath) {
      if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
         String string = element.getAsJsonPrimitive().getAsString();
         outputMap.put(currentPath, string);
      } else if (element.isJsonObject()) {
         JsonObject object = element.getAsJsonObject();

         for (String key : object.keySet()) {
            JsonElement value = object.get(key);
            String path = currentPath != null ? currentPath + "." + key : key;
            flattenJson(outputMap, value, path);
         }
      }
   }
}
