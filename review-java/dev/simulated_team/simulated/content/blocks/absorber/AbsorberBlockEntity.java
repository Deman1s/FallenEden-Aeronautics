package dev.simulated_team.simulated.content.blocks.absorber;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.ryanhcode.sable.physics.chunk.VoxelNeighborhoodState;
import dev.ryanhcode.sable.sublevel.water_occlusion.WaterOcclusionContainer;
import dev.ryanhcode.sable.sublevel.water_occlusion.WaterOcclusionRegion;
import dev.ryanhcode.sable.util.BoundedBitVolume3i;
import dev.ryanhcode.sable.util.LevelAccelerator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.List;
import java.util.Set;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2398;
import net.minecraft.class_2404;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import org.jetbrains.annotations.Nullable;

public class AbsorberBlockEntity extends SmartBlockEntity {
   private static final class_2350[] DIRECTION_PRIORITY = new class_2350[]{
      class_2350.field_11036, class_2350.field_11043, class_2350.field_11035, class_2350.field_11039, class_2350.field_11034, class_2350.field_11033
   };
   @Nullable
   private WaterOcclusionRegion currentRegion;
   public LerpedFloat animationTimer = LerpedFloat.linear();

   public AbsorberBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.animationTimer.chase(0.0, 0.04, Chaser.LINEAR);
   }

   private static boolean dfs(LevelAccelerator accelerator, class_2338 pos, Set<class_2338> visited, Set<class_2338> enclosed) {
      boolean safe = pos.method_10264() <= accelerator.method_31600();
      visited.add(pos);
      class_2680 state = accelerator.method_8320(pos);
      boolean isEnclosed = !VoxelNeighborhoodState.isSolid(accelerator, pos, state);
      if (!isEnclosed) {
         return safe;
      } else {
         enclosed.add(pos);

         for (class_2350 dir : DIRECTION_PRIORITY) {
            class_2338 relative = pos.method_10093(dir);
            enclosed.add(relative);
            if (!visited.contains(relative)) {
               safe = safe && dfs(accelerator, relative, visited, enclosed);
            }
         }

         return safe;
      }
   }

   public void tick() {
      super.tick();
      boolean powered = (Boolean)this.method_11010().method_11654(AbsorberBlock.POWERED);
      if (this.currentRegion != null && this.currentRegion.isDirty()) {
         this.removeRegionIfExists();
      }

      this.animationTimer.tickChaser();
      if (this.animationTimer.settled()) {
         this.animationTimer.updateChaseTarget(powered ? 1.0F : 0.0F);
      }

      if (this.animationTimer.settled() && !this.field_11863.field_9236) {
         if (powered) {
            if (this.currentRegion == null) {
               this.buildRegion();
            }

            boolean doWet = false;

            for (class_2350 dir : class_2350.values()) {
               class_2338 newPos = this.method_11016().method_10093(dir);
               class_2680 blockstate = this.field_11863.method_8320(newPos);
               class_3610 fluidstate = this.field_11863.method_8316(newPos);
               if (fluidstate.method_15767(class_3486.field_15517) && blockstate.method_26204() instanceof class_2404) {
                  this.field_11863.method_8652(newPos, class_2246.field_10124.method_9564(), 3);
                  doWet = true;
               }
            }

            if (doWet && !(Boolean)this.method_11010().method_11654(AbsorberBlock.WET)) {
               this.field_11863.method_8652(this.method_11016(), (class_2680)this.method_11010().method_28493(AbsorberBlock.WET), 2);
            }
         } else {
            this.removeRegionIfExists();
            if ((Boolean)this.method_11010().method_11654(AbsorberBlock.WET)) {
               this.field_11863.method_8652(this.method_11016(), (class_2680)this.method_11010().method_28493(AbsorberBlock.WET), 2);
            }
         }
      }

      if (this.field_11863.field_9236
         && this.animationTimer.getChaseTarget() < this.animationTimer.getValue()
         && (Boolean)this.method_11010().method_11654(AbsorberBlock.WET)) {
         class_2338 pos = this.method_11016();
         float t = this.animationTimer.getValue();
         float offset = 0.5F + t * t * 0.5F;

         for (int i = 0; i < 2; i++) {
            this.field_11863
               .method_8406(
                  class_2398.field_11202,
                  pos.method_10263() + this.field_11863.field_9229.method_43057(),
                  pos.method_10264() + offset,
                  pos.method_10260() + this.field_11863.field_9229.method_43057(),
                  0.0,
                  0.0,
                  0.0
               );
         }
      }
   }

   private void buildRegion() {
      if (this.currentRegion != null) {
         throw new IllegalStateException("EvaporatorBlockEntity already has a region assigned.");
      } else {
         WaterOcclusionContainer<?> container = WaterOcclusionContainer.getContainer(this.field_11863);
         ObjectOpenHashSet<class_2338> visited = new ObjectOpenHashSet();
         ObjectOpenHashSet<class_2338> enclosed = new ObjectOpenHashSet();
         if (dfs(new LevelAccelerator(this.field_11863), this.field_11867.method_10084(), visited, enclosed) && !enclosed.isEmpty()) {
            this.currentRegion = container.addRegion(BoundedBitVolume3i.fromBlocks(enclosed));
         }
      }
   }

   public void invalidate() {
      super.invalidate();
      this.removeRegionIfExists();
   }

   private void removeRegionIfExists() {
      if (this.currentRegion != null) {
         WaterOcclusionContainer container = WaterOcclusionContainer.getContainer(this.field_11863);
         if (container != null) {
            container.removeRegion(this.currentRegion);
         }

         this.currentRegion = null;
      }
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
   }
}
