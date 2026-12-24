package dev.simulated_team.simulated.content.blocks.redstone_magnet;

import net.minecraft.class_2338;
import org.jetbrains.annotations.NotNull;

public final class MagnetPairIdentifier {
   @NotNull
   private final class_2338 posA;
   @NotNull
   private final class_2338 posB;

   public MagnetPairIdentifier(class_2338 posA, class_2338 posB) {
      if (posA.method_10265(posB) > 0) {
         this.posA = posA;
         this.posB = posB;
      } else {
         this.posB = posA;
         this.posA = posB;
      }
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (o != null && this.getClass() == o.getClass()) {
         MagnetPairIdentifier that = (MagnetPairIdentifier)o;
         return this.posA.equals(that.posA) && this.posB.equals(that.posB);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int result = this.posA.hashCode();
      return 31 * result + this.posB.hashCode();
   }

   @Override
   public String toString() {
      return "MagnetPairIdentifier[posA=" + this.posA + ", posB=" + this.posB + "]";
   }
}
