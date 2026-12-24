package falleneden.aero;

import org.joml.Vector3d;

public final class FlightMath {
   private FlightMath() {
   }

   public static Vector3d center(Vector3d var0, double var1) {
      return var1 > 0.0 ? var0.div(var1) : var0.zero();
   }

   public static double ratio(double var0, double var2) {
      return var2 > 0.0 ? var0 / var2 : 0.0;
   }

   public static boolean skip(double var0) {
      return var0 == 0.0 || !Double.isFinite(var0);
   }
}
