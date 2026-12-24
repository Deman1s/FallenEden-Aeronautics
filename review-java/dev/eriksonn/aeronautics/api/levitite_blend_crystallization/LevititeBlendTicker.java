package dev.eriksonn.aeronautics.api.levitite_blend_crystallization;

import dev.eriksonn.aeronautics.index.AeroRegistries;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2487;
import net.minecraft.class_2512;
import net.minecraft.class_2960;
import net.minecraft.class_3610;
import org.jetbrains.annotations.NotNull;

public class LevititeBlendTicker {
   private final class_2338 pos;
   private final class_1937 level;
   private final CrystalPropagationContext context;
   public int age;
   public int attempts = 0;
   public boolean isDormant;
   private boolean requiresCatalyst;

   public LevititeBlendTicker(class_2487 toDeserialize, class_1937 level) {
      this.level = level;
      this.pos = (class_2338)class_2512.method_10691(toDeserialize, "pos").get();
      this.context = (CrystalPropagationContext)AeroRegistries.LEVITITE_CRYSTAL_PROPAGATION_CONTEXT
         .asVanillaRegistry()
         .method_10223(class_2960.method_60654(toDeserialize.method_10558("context")));
      this.deserialize(toDeserialize);
   }

   public LevititeBlendTicker(
      int age, @NotNull class_2338 pos, @NotNull class_1937 level, boolean requiresCatalyst, boolean isDormant, @NotNull CrystalPropagationContext context
   ) {
      this.age = age;
      this.pos = pos;
      this.level = level;
      this.requiresCatalyst = requiresCatalyst;
      this.context = context;
      this.isDormant = isDormant;
   }

   public boolean tick() {
      if (this.age > 0) {
         if (this.checkSurroundingCatalyst()) {
            return true;
         }

         this.age--;
      } else {
         class_3610 state = this.level.method_8320(this.pos).method_26227();
         if (!(state.method_15772() instanceof LevititeBlendDummyInterface)) {
            return true;
         }

         if (this.context.shouldCrystallize(this.level, this.attempts, this.isDormant)) {
            LevititeBlendHelper.crystallizeLevititeBlend(this.level, this.pos, this.context);
            return true;
         }

         this.context.onCrystallizationFail(this.level, this.pos, this.attempts, this.isDormant);
         this.age = this.context.getNewAge(this.level, this.attempts, this.isDormant);
         this.attempts++;
      }

      return false;
   }

   private boolean checkSurroundingCatalyst() {
      if (this.requiresCatalyst) {
         for (class_2350 dir : class_2350.values()) {
            CrystalPropagationContext ctx = LevititeBlendHelper.getContextFromBlock(this.level, this.pos.method_10093(dir));
            if (ctx == this.context) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public class_2338 getPos() {
      return this.pos;
   }

   public class_1936 getLevel() {
      return this.level;
   }

   public CrystalPropagationContext getContext() {
      return this.context;
   }

   public class_2487 serialize() {
      class_2487 tag = new class_2487();
      tag.method_10569("age", this.age);
      tag.method_10569("attempts", this.attempts);
      tag.method_10556("requiresCatalyst", this.requiresCatalyst);
      tag.method_10566("pos", class_2512.method_10692(this.getPos()));
      class_2960 resourceLocation = AeroRegistries.LEVITITE_CRYSTAL_PROPAGATION_CONTEXT.asVanillaRegistry().method_10221(this.context);
      tag.method_10582("context", resourceLocation.toString());
      tag.method_10556("isDormant", this.isDormant);
      return tag;
   }

   public void deserialize(class_2487 tag) {
      this.age = tag.method_10550("age");
      this.attempts = tag.method_10550("attempts");
      this.requiresCatalyst = tag.method_10577("requiresCatalyst");
      this.isDormant = tag.method_10577("isDormant");
   }
}
