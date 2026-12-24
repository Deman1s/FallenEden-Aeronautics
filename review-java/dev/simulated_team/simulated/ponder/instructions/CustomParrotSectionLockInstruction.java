package dev.simulated_team.simulated.ponder.instructions;

import dev.simulated_team.simulated.mixin.accessor.WorldSectionElementAccessor;
import dev.simulated_team.simulated.util.SimMathUtils;
import java.util.Objects;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.ParrotElement;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.TickingInstruction;
import net.minecraft.class_243;
import org.joml.Quaternionf;

public class CustomParrotSectionLockInstruction extends TickingInstruction {
   protected ElementLink<WorldSectionElement> link;
   protected ElementLink<ParrotElement> parrotLink;
   protected final class_243 position;
   protected WorldSectionElement element;
   protected ParrotElement parrot;

   public CustomParrotSectionLockInstruction(ElementLink<WorldSectionElement> link, ElementLink<ParrotElement> parrotLink, class_243 position, int ticks) {
      super(false, ticks);
      this.link = link;
      this.parrotLink = parrotLink;
      this.position = position;
   }

   protected void firstTick(PonderScene scene) {
      super.firstTick(scene);
      this.element = Objects.requireNonNull((WorldSectionElement)scene.resolve(this.link), "element");
      this.parrot = Objects.requireNonNull((ParrotElement)scene.resolve(this.parrotLink), "parrot");
   }

   public void tick(PonderScene scene) {
      super.tick(scene);
      class_243 totalOffset = this.position;
      Quaternionf elementRot = new Quaternionf();
      if (this.link != null) {
         class_243 elementOffset = this.element.getAnimatedOffset();
         class_243 rotation = new class_243(
            Math.toRadians(this.element.getAnimatedRotation().field_1352),
            Math.toRadians(this.element.getAnimatedRotation().field_1351),
            Math.toRadians(this.element.getAnimatedRotation().field_1350)
         );
         elementRot.mul(new Quaternionf((float)Math.sin(rotation.field_1352 / 2.0), 0.0F, 0.0F, (float)Math.cos(rotation.field_1352 / 2.0)));
         elementRot.mul(new Quaternionf(0.0F, 0.0F, (float)Math.sin(rotation.field_1350 / 2.0), (float)Math.cos(rotation.field_1350 / 2.0)));
         elementRot.mul(new Quaternionf(0.0F, (float)Math.sin(rotation.field_1351 / 2.0), 0.0F, (float)Math.cos(rotation.field_1351 / 2.0)));
         totalOffset = totalOffset.method_1020(((WorldSectionElementAccessor)this.element).getCenterOfRotation());
         totalOffset = SimMathUtils.rotateQuatReverse(totalOffset, elementRot);
         totalOffset = totalOffset.method_1019(((WorldSectionElementAccessor)this.element).getCenterOfRotation());
         totalOffset = totalOffset.method_1019(elementOffset);
      }

      this.parrot.setPositionOffset(totalOffset.method_1020(this.position), this.remainingTicks >= this.totalTicks - 2);
   }
}
