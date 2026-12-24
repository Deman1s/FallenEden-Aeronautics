package dev.simulated_team.simulated.index.sounds;

import java.util.function.Supplier;
import net.minecraft.class_2498;
import net.minecraft.class_3414;

public class SimLazySoundType extends class_2498 {
   private final SimLazySoundType.LazySupplier<class_3414> lazyBreak;
   private final SimLazySoundType.LazySupplier<class_3414> lazyStep;
   private final SimLazySoundType.LazySupplier<class_3414> lazyPlace;
   private final SimLazySoundType.LazySupplier<class_3414> lazyHit;
   private final SimLazySoundType.LazySupplier<class_3414> lazyFall;

   public SimLazySoundType(
      float volume,
      float pitch,
      Supplier<class_3414> lazyBreak,
      Supplier<class_3414> lazyStep,
      Supplier<class_3414> lazyPlace,
      Supplier<class_3414> lazyHit,
      Supplier<class_3414> lazyFall
   ) {
      super(volume, pitch, null, null, null, null, null);
      this.lazyBreak = SimLazySoundType.LazySupplier.of(lazyBreak);
      this.lazyStep = SimLazySoundType.LazySupplier.of(lazyStep);
      this.lazyPlace = SimLazySoundType.LazySupplier.of(lazyPlace);
      this.lazyHit = SimLazySoundType.LazySupplier.of(lazyHit);
      this.lazyFall = SimLazySoundType.LazySupplier.of(lazyFall);
   }

   public class_3414 method_10595() {
      return this.lazyBreak.cast();
   }

   public class_3414 method_10594() {
      return this.lazyStep.cast();
   }

   public class_3414 method_10598() {
      return this.lazyPlace.cast();
   }

   public class_3414 method_10596() {
      return this.lazyHit.cast();
   }

   public class_3414 method_10593() {
      return this.lazyFall.cast();
   }

   public static class LazySupplier<T> {
      T nullableLazy;
      Supplier<T> lazyGetter;

      public static <T> SimLazySoundType.LazySupplier<T> of(Supplier<T> getter) {
         return new SimLazySoundType.LazySupplier<>(getter);
      }

      public LazySupplier(Supplier<T> getter) {
         this.lazyGetter = getter;
      }

      public T cast() {
         if (this.nullableLazy == null) {
            this.nullableLazy = this.lazyGetter.get();
         }

         return this.nullableLazy;
      }
   }
}
