package dev.simulated_team.simulated.data.advancements;

import com.tterrag.registrate.util.entry.ItemProviderEntry;
import dev.simulated_team.simulated.util.SimColors;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_175;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_184;
import net.minecraft.class_189;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2073;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_6862;
import net.minecraft.class_8779;
import net.minecraft.class_161.class_162;
import net.minecraft.class_2066.class_2068;
import net.minecraft.class_2073.class_2074;
import net.minecraft.class_4711.class_4712;

public class SimulatedAdvancement {
   static final String SECRET_SUFFIX = "\n§7(Hidden Advancement)";
   private final class_162 builder = class_162.method_707();
   private SimpleSimulatedTrigger builtinTrigger;
   private SimulatedAdvancement parent;
   class_8779 datagenResult;
   private final class_2960 background;
   private final String lang;
   private final String id;
   private final String modid;
   private String title;
   private String description;

   public SimulatedAdvancement(
      String id,
      UnaryOperator<SimulatedAdvancement.Builder> b,
      class_2960 background,
      String modid,
      BiFunction<String, String, SimpleSimulatedTrigger> triggerHandler
   ) {
      this.id = id;
      this.modid = modid;
      this.background = background;
      this.lang = "advancement." + modid + ".";
      SimulatedAdvancement.Builder t = new SimulatedAdvancement.Builder();
      b.apply(t);
      if (!t.externalTrigger) {
         this.builtinTrigger = triggerHandler.apply(modid, id + "_builtin");
         this.builder.method_705("0", this.builtinTrigger.method_53699(this.builtinTrigger.instance()));
      }

      this.builder
         .method_20416(
            t.icon,
            class_2561.method_43471(this.titleKey()),
            class_2561.method_43471(this.descriptionKey()).method_27694(s -> s.method_36139(SimColors.ADVANCABLE_GOLD)),
            id.equals("root") ? this.background : null,
            t.type.advancementType,
            t.type.toast,
            t.type.announce,
            t.type.hide
         );
      if (t.type == SimulatedAdvancement.TaskType.SECRET) {
         this.description = this.description + "\n§7(Hidden Advancement)";
      }
   }

   private String titleKey() {
      return this.lang + this.id;
   }

   private String descriptionKey() {
      return this.titleKey() + ".desc";
   }

   public boolean isAlreadyAwardedTo(class_1657 player) {
      if (player instanceof class_3222 sp) {
         class_8779 advancement = sp.method_5682().method_3851().method_12896(class_2960.method_60655(this.modid, this.id));
         return advancement == null ? true : sp.method_14236().method_12882(advancement).method_740();
      } else {
         return true;
      }
   }

   public void awardTo(class_1657 player) {
      if (!this.isAlreadyAwardedTo(player) && player instanceof class_3222 sp) {
         if (this.builtinTrigger == null) {
            throw new UnsupportedOperationException("Advancement " + this.id + " uses external Triggers, it cannot be awarded directly");
         }

         this.builtinTrigger.trigger(sp);
      }
   }

   public void awardToNearby(class_2338 pos, class_1937 level, int ticks, double radius) {
      if (level.method_8510() % ticks == 0L) {
         this.awardToNearby(pos, level, radius);
      }
   }

   public void awardToNearby(class_2338 pos, class_1937 level) {
      this.awardToNearby(pos, level, 10.0);
   }

   public void awardToNearby(class_2338 pos, class_1937 level, double radius) {
      class_238 aabb = new class_238(pos).method_1014(radius);

      for (class_1657 player : level.method_18467(class_1657.class, aabb)) {
         this.awardTo(player);
      }
   }

   public void save(Consumer<class_8779> t) {
      if (this.parent != null) {
         this.builder.method_701(this.parent.datagenResult);
      }

      this.datagenResult = this.builder.method_694(t, class_2960.method_60655(this.modid, this.id).toString());
   }

   public void provideLang(BiConsumer<String, String> consumer) {
      consumer.accept(this.titleKey(), this.title);
      consumer.accept(this.descriptionKey(), this.description);
   }

   public class Builder {
      private SimulatedAdvancement.TaskType type = SimulatedAdvancement.TaskType.NORMAL;
      private boolean externalTrigger;
      private int keyIndex;
      private class_1799 icon;

      public SimulatedAdvancement.Builder special(SimulatedAdvancement.TaskType type) {
         this.type = type;
         return this;
      }

      public SimulatedAdvancement.Builder after(SimulatedAdvancement other) {
         SimulatedAdvancement.this.parent = other;
         return this;
      }

      public SimulatedAdvancement.Builder icon(ItemProviderEntry<?> item) {
         return this.icon(item.asStack());
      }

      public SimulatedAdvancement.Builder icon(class_1935 item) {
         return this.icon(new class_1799(item));
      }

      public SimulatedAdvancement.Builder icon(class_1799 stack) {
         this.icon = stack;
         return this;
      }

      public SimulatedAdvancement.Builder title(String title) {
         SimulatedAdvancement.this.title = title;
         return this;
      }

      public SimulatedAdvancement.Builder description(String description) {
         SimulatedAdvancement.this.description = description;
         return this;
      }

      public SimulatedAdvancement.Builder whenBlockPlaced(class_2248 block) {
         return this.externalTrigger(class_4712.method_51710(block));
      }

      public SimulatedAdvancement.Builder whenIconCollected() {
         return this.externalTrigger(class_2068.method_8959(new class_1935[]{this.icon.method_7909()}));
      }

      public SimulatedAdvancement.Builder whenIconPlaced() {
         return this.icon.method_7909() instanceof class_1747 blockItem
            ? this.externalTrigger(class_4712.method_51710(blockItem.method_7711()))
            : this.whenIconCollected();
      }

      public SimulatedAdvancement.Builder whenItemCollected(ItemProviderEntry<?> item) {
         return this.whenItemCollected(item.asStack().method_7909());
      }

      public SimulatedAdvancement.Builder whenItemCollected(class_1935 itemProvider) {
         return this.externalTrigger(class_2068.method_8959(new class_1935[]{itemProvider}));
      }

      public SimulatedAdvancement.Builder whenItemCollected(class_6862<class_1792> tag) {
         return this.externalTrigger(class_2068.method_8957(new class_2073[]{class_2074.method_8973().method_8975(tag).method_8976()}));
      }

      public SimulatedAdvancement.Builder awardedForFree() {
         return this.externalTrigger(class_2068.method_8959(new class_1935[0]));
      }

      public SimulatedAdvancement.Builder externalTrigger(class_175<? extends class_184> trigger) {
         SimulatedAdvancement.this.builder.method_705(String.valueOf(this.keyIndex), trigger);
         this.externalTrigger = true;
         this.keyIndex++;
         return this;
      }
   }

   public static enum TaskType {
      SILENT(class_189.field_1254, false, false, false),
      NORMAL(class_189.field_1254, true, false, false),
      NOISY(class_189.field_1254, true, true, false),
      EXPERT(class_189.field_1249, true, true, false),
      SECRET(class_189.field_1249, true, true, true);

      private final class_189 advancementType;
      private final boolean toast;
      private final boolean announce;
      private final boolean hide;

      private TaskType(final class_189 advancementType, final boolean toast, final boolean announce, final boolean hide) {
         this.advancementType = advancementType;
         this.toast = toast;
         this.announce = announce;
         this.hide = hide;
      }
   }
}
