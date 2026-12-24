package dev.simulated_team.simulated.ponder.instructions;

import dev.simulated_team.simulated.content.blocks.steering_wheel.SteeringWheelBlockEntity;
import dev.simulated_team.simulated.content.blocks.torsion_spring.TorsionSpringBlockEntity;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;
import net.createmod.ponder.api.level.PonderLevel;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.TickingInstruction;
import net.minecraft.class_2338;
import net.minecraft.class_2586;

public class SimAnimateBEInstruction extends TickingInstruction {
   private final class_2338 location;
   private final float totalDelta;
   private final BiConsumer<PonderLevel, Float> setter;
   private final Function<PonderLevel, Float> getter;
   private float startValue;
   private float deltaPerTick;

   protected SimAnimateBEInstruction(
      class_2338 location, float totalDelta, int ticks, BiConsumer<PonderLevel, Float> setter, Function<PonderLevel, Float> getter
   ) {
      super(false, ticks);
      this.location = location;
      this.totalDelta = totalDelta;
      this.setter = setter;
      this.getter = getter;
   }

   public static SimAnimateBEInstruction torsionSpring(class_2338 location, float totalDelta, int ticks) {
      return new SimAnimateBEInstruction(
         location,
         totalDelta,
         ticks,
         (level, value) -> castIfPresent(level, location, TorsionSpringBlockEntity.class).ifPresent(be -> be.setAngle(value)),
         level -> castIfPresent(level, location, TorsionSpringBlockEntity.class).map(TorsionSpringBlockEntity::getAngle).orElse(0.0F)
      );
   }

   public static SimAnimateBEInstruction steeringWheel(class_2338 location, float totalDelta, int ticks) {
      return new SimAnimateBEInstruction(
         location,
         totalDelta,
         ticks,
         (level, value) -> castIfPresent(level, location, SteeringWheelBlockEntity.class).ifPresent(be -> be.targetAngleToUpdate = value),
         level -> castIfPresent(level, location, SteeringWheelBlockEntity.class).map(be -> be.targetAngleToUpdate).orElse(0.0F)
      );
   }

   protected void firstTick(PonderScene scene) {
      super.firstTick(scene);
      this.startValue = this.getter.apply(scene.getWorld());
      this.deltaPerTick = this.totalTicks == 0 ? this.totalDelta : this.totalDelta / this.totalTicks;
   }

   public void tick(PonderScene scene) {
      super.tick(scene);
      int elapsed = this.totalTicks - this.remainingTicks;
      this.setter.accept(scene.getWorld(), this.startValue + this.deltaPerTick * elapsed);
   }

   public static <T> Optional<T> castIfPresent(PonderLevel world, class_2338 pos, Class<T> beType) {
      class_2586 blockEntity = world.method_8321(pos);
      return beType.isInstance(blockEntity) ? Optional.of(beType.cast(blockEntity)) : Optional.empty();
   }
}
