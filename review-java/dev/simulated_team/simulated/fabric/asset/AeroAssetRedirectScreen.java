package dev.simulated_team.simulated.fabric.asset;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_437;

public class AeroAssetRedirectScreen extends class_437 {
   private static final String ASSET_PAGE = "https://www.curseforge.com/minecraft/mc-mods/create-aeronautics";
   private final class_437 parent;

   public AeroAssetRedirectScreen(class_437 parent) {
      super(class_2561.method_43470("Create Aeronautics: Assets Notice"));
      this.parent = parent;
   }

   protected void method_25426() {
      int width = 280;
      int height = 20;
      int x = this.field_22789 / 2 - width / 2;
      int y = this.field_22790 / 2 + 10;
      this.method_37063(class_4185.method_46430(class_2561.method_43470("Open official mod page"), button -> {
         try {
            class_156.method_668().method_673(URI.create("https://www.curseforge.com/minecraft/mc-mods/create-aeronautics"));
         } catch (Exception var2x) {
         }
      }).method_46434(x, y, width, height).method_46431());
      this.method_37063(class_4185.method_46430(class_2561.method_43470("Open resourcepacks folder"), button -> {
         try {
            Path resourcepacks = FabricLoader.getInstance().getGameDir().resolve("resourcepacks");
            Files.createDirectories(resourcepacks);
            class_156.method_668().method_672(resourcepacks.toFile());
         } catch (Exception var2x) {
         }
      }).method_46434(x, y + 26, width, height).method_46431());
      this.method_37063(class_4185.method_46430(class_2561.method_43470("Continue"), button -> {
         if (this.field_22787 != null) {
            this.field_22787.method_1507(this.parent);
         }
      }).method_46434(x, y + 54, width, height).method_46431());
   }

   public void method_25394(class_332 graphics, int mouseX, int mouseY, float partialTick) {
      this.method_57735(graphics);
      graphics.method_25296(0, 0, this.field_22789, this.field_22790, -1072689136, -804253680);
      super.method_25394(graphics, mouseX, mouseY, partialTick);
      graphics.method_25300(this.field_22793, "Create Aeronautics Reforged", this.field_22789 / 2, this.field_22790 / 2 - 86, -22016);
      graphics.method_25300(
         this.field_22793,
         "To respect the original ARR license, no textures, models, sounds or lang files are bundled.",
         this.field_22789 / 2,
         this.field_22790 / 2 - 62,
         -1
      );
      graphics.method_25300(
         this.field_22793,
         "Place the official Create Aeronautics jar (or an extracted resource pack) in your resourcepacks folder.",
         this.field_22789 / 2,
         this.field_22790 / 2 - 48,
         -5592406
      );
      graphics.method_25300(
         this.field_22793,
         "The mod will mount assets/aeronautics, assets/simulated and assets/offroad automatically.",
         this.field_22789 / 2,
         this.field_22790 / 2 - 34,
         -11141291
      );
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.parent);
      }
   }
}
