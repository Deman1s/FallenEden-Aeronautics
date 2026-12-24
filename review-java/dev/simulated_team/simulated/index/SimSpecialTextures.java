package dev.simulated_team.simulated.index;

import dev.simulated_team.simulated.Simulated;
import net.createmod.catnip.render.BindableTexture;
import net.minecraft.class_2960;

public enum SimSpecialTextures implements BindableTexture {
   HONEY_GLUE("honey_glue.png");

   public static final String ASSET_PATH = "textures/special/";
   private final class_2960 location;

   private SimSpecialTextures(final String filename) {
      this.location = Simulated.path("textures/special/" + filename);
   }

   public class_2960 getLocation() {
      return this.location;
   }
}
