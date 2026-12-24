package dev.eriksonn.aeronautics.content.blocks.propeller.bearing.gyroscopic_propeller_bearing;

import dev.eriksonn.aeronautics.content.blocks.propeller.behaviour.PropellerActorBehaviour;
import dev.eriksonn.aeronautics.data.AeroLang;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysicsData;
import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_5250;

public class GyroActorBehaviour<T extends GyroscopicPropellerBearingBlockEntity> extends PropellerActorBehaviour {
   public GyroActorBehaviour(T be) {
      super(be, be);
   }

   @Override
   public void additionalTooltipInfo(List<class_2561> tooltip, boolean isPlayerSneaking) {
      double gravStrength = DimensionPhysicsData.getGravity(this.getWorld(), JOMLConversion.toJOML(this.getPos().method_46558())).length();
      class_5250 canLiftComponent = AeroLang.kilopixelGram(Math.abs(this.propeller.getScaledThrust()) / gravStrength).style(class_124.field_1075).component();
      AeroLang.translate("propeller.can_lift", canLiftComponent).style(class_124.field_1080).forGoggles(tooltip, 1);
   }
}
