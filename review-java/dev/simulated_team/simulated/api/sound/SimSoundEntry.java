package dev.simulated_team.simulated.api.sound;

import foundry.veil.platform.registry.RegistryObject;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_3414;
import net.minecraft.class_3419;

public record SimSoundEntry(class_2960 id, RegistryObject<class_3414> registryObject, class_3419 category) {
   public class_3414 event() {
      return (class_3414)this.registryObject().get();
   }

   public void playFrom(class_1297 entity) {
      this.playFrom(entity, 1.0F, 1.0F);
   }

   public void playFrom(class_1297 entity, float volume, float pitch) {
      if (!entity.method_5701()) {
         this.play(entity.method_37908(), null, entity.method_24515(), volume, pitch);
      }
   }

   public void play(class_1937 world, class_1657 entity, class_2382 pos, float volume, float pitch) {
      this.play(world, entity, pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5, volume, pitch);
   }

   public void play(class_1937 world, class_1657 entity, class_243 pos, float volume, float pitch) {
      this.play(world, entity, pos.method_10216(), pos.method_10214(), pos.method_10215(), volume, pitch);
   }

   public void playAt(class_1937 world, class_2382 pos, float volume, float pitch, boolean fade) {
      this.playAt(world, pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5, volume, pitch, fade);
   }

   public void playAt(class_1937 world, class_243 pos, float volume, float pitch, boolean fade) {
      this.playAt(world, pos.method_10216(), pos.method_10214(), pos.method_10215(), volume, pitch, fade);
   }

   public void play(class_1937 world, class_1657 entity, double x, double y, double z, float volume, float pitch) {
      world.method_43128(entity, x, y, z, this.event(), this.category, volume, pitch);
   }

   public void playAt(class_1937 world, double x, double y, double z, float volume, float pitch, boolean fade) {
      world.method_8486(x, y, z, this.event(), this.category, volume, pitch, fade);
   }
}
