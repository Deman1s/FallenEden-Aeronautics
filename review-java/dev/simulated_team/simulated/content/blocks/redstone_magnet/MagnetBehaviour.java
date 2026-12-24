package dev.simulated_team.simulated.content.blocks.redstone_magnet;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BehaviourType;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.simulated_team.simulated.util.SimMovementContext;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_4076;

public class MagnetBehaviour extends BlockEntityBehaviour {
   public static final BehaviourType<MagnetBehaviour> TYPE = new BehaviourType();
   private class_4076 currentSection;
   private final MagnetMap<?> map;

   public MagnetBehaviour(SmartBlockEntity te, MagnetMap<?> map) {
      super(te);
      this.map = map;
   }

   public BehaviourType<?> getType() {
      return TYPE;
   }

   public void initialize() {
      super.initialize();
      if (!this.getWorld().field_9236) {
         this.currentSection = this.getCurrentSection();
         this.map.addMagnet(this.blockEntity.method_10997(), this.currentSection, this.blockEntity.method_11016());
      }
   }

   public void tick() {
      super.tick();
      if (!this.getWorld().field_9236) {
         SimMovementContext context = SimMovementContext.getMovementContext(this.getWorld(), class_243.method_24953(this.blockEntity.method_11016()));
         class_4076 newSection = class_4076.method_18680(context.globalPosition());
         if (newSection.method_18674() != this.currentSection.method_18674()
            || newSection.method_18683() != this.currentSection.method_18683()
            || newSection.method_18687() != this.currentSection.method_18687()) {
            this.map.removeMagnet(this.blockEntity.method_10997(), this.currentSection, this.blockEntity.method_11016());
            this.currentSection = newSection;
            this.map.addMagnet(this.blockEntity.method_10997(), this.currentSection, this.blockEntity.method_11016());
         }
      }
   }

   public void unload() {
      super.unload();
      if (!this.getWorld().field_9236) {
         this.map.removeMagnet(this.blockEntity.method_10997(), this.currentSection, this.blockEntity.method_11016());
      }
   }

   private class_4076 getCurrentSection() {
      SimMovementContext context = SimMovementContext.getMovementContext(
         this.blockEntity.method_10997(), class_243.method_24953(this.blockEntity.method_11016())
      );
      return class_4076.method_18682(class_2338.method_49638(context.globalPosition()));
   }
}
