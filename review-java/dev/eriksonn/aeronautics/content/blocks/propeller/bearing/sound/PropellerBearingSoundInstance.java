package dev.eriksonn.aeronautics.content.blocks.propeller.bearing.sound;

import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.propeller_bearing.PropellerBearingBlockEntity;
import dev.eriksonn.aeronautics.content.blocks.propeller.behaviour.PropellerActorBehaviour;
import dev.eriksonn.aeronautics.index.AeroSoundEvents;
import net.minecraft.class_1101;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_5819;
import net.minecraft.class_1113.class_1114;

public class PropellerBearingSoundInstance extends class_1101 {
   public float largeCutoff = 14.0F;
   public float largeCutoffFallOff = 3.0F;
   public PropellerBearingBlockEntity be;

   public PropellerBearingSoundInstance(PropellerBearingBlockEntity be, boolean large) {
      super(
         large ? AeroSoundEvents.PROPELLER_LARGE_LOOP.event() : AeroSoundEvents.PROPELLER_SMALL_LOOP.event(), class_3419.field_15256, class_5819.method_43047()
      );
      this.be = be;
      this.field_5446 = true;
      this.field_5451 = 0;
      this.field_5442 = 0.01F;
      class_2338 bpos = be.method_11016();
      this.field_5439 = bpos.method_10263();
      this.field_5450 = bpos.method_10264();
      this.field_5449 = bpos.method_10260();
      double weight = 0.0;
      double total = 0.0;
      PropellerActorBehaviour behavior = (PropellerActorBehaviour)this.be.getBehaviour(PropellerActorBehaviour.TYPE);

      for (PropellerActorBehaviour.PropellerLayer layer : behavior.getLayers()) {
         double w = layer.outerRadiusSquared() - layer.innerRadiusSquared();
         total += layer.offset() * w;
         weight += w;
      }

      if (weight > 0.0) {
         total /= weight;
         class_2382 normal = be.getBlockDirection().method_10163();
         this.field_5439 = this.field_5439 + total * normal.method_10263();
         this.field_5450 = this.field_5450 + total * normal.method_10264();
         this.field_5449 = this.field_5449 + total * normal.method_10260();
      }
   }

   public float getLayerVolume() {
      double rad = ((PropellerActorBehaviour)this.be.getBehaviour(PropellerActorBehaviour.TYPE)).radius;
      double res = 0.0;
      if (rad > this.largeCutoff + this.largeCutoffFallOff) {
         res = 0.0;
      }

      if (rad > this.largeCutoff - this.largeCutoffFallOff) {
         res = (float)((rad - this.largeCutoff + this.largeCutoffFallOff) / (2.0F * this.largeCutoffFallOff));
      }

      if (rad < this.largeCutoff - this.largeCutoffFallOff) {
         res = 1.0;
      }

      return (float)res;
   }

   public void method_16896() {
      double rad = ((PropellerActorBehaviour)this.be.getBehaviour(PropellerActorBehaviour.TYPE)).radius;
      if (!this.be.method_11015() && this.be.getMovedContraption() != null) {
         float rpmFac = class_3532.method_15363(Math.abs(this.be.getAngularSpeed() / 64.0F), 0.0F, 1.0F);
         this.field_5442 = (float)(this.getLayerVolume() * (float)Math.pow(rpmFac, 2.0) * rad);
         this.field_5440 = class_1114.field_5476;
         this.field_5441 = 0.0F + 1.6F * rpmFac / class_3532.method_15363((float)rad / 5.0F, 1.0F, 5.0F);
      } else {
         this.method_24876();
      }
   }

   public boolean method_4785() {
      return true;
   }

   public boolean method_26273() {
      return true;
   }

   public void setVolume(float volume) {
      this.field_5442 = volume;
   }
}
