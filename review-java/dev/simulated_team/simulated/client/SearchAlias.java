package dev.simulated_team.simulated.client;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.simulated_team.simulated.index.SimResourceManagers;
import dev.simulated_team.simulated.util.SimCodecUtil;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_5699;
import net.minecraft.class_6862;
import net.minecraft.class_6880;
import net.minecraft.class_7923;
import net.minecraft.class_7924;
import net.minecraft.class_5699.class_7476;

public record SearchAlias(List<String> terms, List<class_7476> results) {
   public static final Codec<List<String>> TERM_CODEC = SimCodecUtil.withAlternative(Codec.STRING.xmap(List::of, List::getFirst), Codec.STRING.listOf());
   public static final Codec<SearchAlias> CODEC = RecordCodecBuilder.create(
      instance -> instance.group(
            TERM_CODEC.fieldOf("term").forGetter(SearchAlias::terms), class_5699.field_39274.listOf().fieldOf("results").forGetter(SearchAlias::results)
         )
         .apply(instance, SearchAlias::new)
   );

   public static List<String> getAliases(class_1799 stack) {
      List<String> aliases = new ArrayList<>();

      for (SearchAlias entry : SimResourceManagers.SEARCH_ALIAS.entries()) {
         if (entry.match(stack)) {
            aliases.addAll(entry.terms());
         }
      }

      return aliases;
   }

   public boolean match(class_1799 stack) {
      for (class_7476 result : this.results()) {
         if (result.comp_814()) {
            class_6862<class_1792> tag = class_6862.method_40092(class_7924.field_41197, result.comp_813());
            if (stack.method_31573(tag)) {
               return true;
            }
         } else {
            class_2960 key = class_7923.field_41178.method_10221(stack.method_7909());
            if (key.equals(result.comp_813())) {
               return true;
            }
         }
      }

      return false;
   }

   public List<class_1799> getItems() {
      List<class_1799> list = new ArrayList<>();

      for (class_7476 result : this.results()) {
         if (result.comp_814()) {
            class_6862<class_1792> tag = class_6862.method_40092(class_7924.field_41197, result.comp_813());
            class_7923.field_41178.method_40266(tag).ifPresent(set -> {
               for (class_6880<class_1792> holder : set) {
                  if (holder.method_40227()) {
                     list.add(((class_1792)holder.comp_349()).method_7854());
                  }
               }
            });
         } else {
            class_1792 item = (class_1792)class_7923.field_41178.method_10223(result.comp_813());
            list.add(item.method_7854());
         }
      }

      return list;
   }
}
