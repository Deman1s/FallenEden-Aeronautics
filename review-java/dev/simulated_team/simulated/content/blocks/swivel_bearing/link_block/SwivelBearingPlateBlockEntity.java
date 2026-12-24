package dev.simulated_team.simulated.content.blocks.swivel_bearing.link_block;

import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.content.blocks.swivel_bearing.SwivelBearingBlockEntity;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2512;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.Nullable;

public class SwivelBearingPlateBlockEntity extends KineticBlockEntity implements BlockEntitySubLevelActor {
   private class_2338 parent;
   private UUID parentSubLevelId;
   private boolean assembling;

   public SwivelBearingPlateBlockEntity(class_2591<?> typeIn, class_2338 pos, class_2680 state) {
      super(typeIn, pos, state);
   }

   public void beforeAssembly() {
      this.assembling = true;
   }

   public void remove() {
      if (!this.field_11863.field_9236 && !this.assembling) {
         this.destroyBearing();
      }

      super.remove();
   }

   private void destroyBearing() {
      if (this.parent != null && this.method_10997().method_8320(this.parent).method_27852((class_2248)SimBlocks.SWIVEL_BEARING.get())) {
         this.method_10997().method_22352(this.parent, false);
      }
   }

   public void setParent(SwivelBearingBlockEntity be) {
      SubLevel subLevel = Sable.HELPER.getContaining(be);
      this.parent = be.method_11016();
      this.parentSubLevelId = subLevel != null ? subLevel.getUniqueId() : null;
   }

   public void tick() {
      super.tick();
   }

   public float propagateRotationTo(
      KineticBlockEntity target, class_2680 stateFrom, class_2680 stateTo, class_2338 diff, boolean connectedViaAxes, boolean connectedViaCogs
   ) {
      return this.parent != null && target.equals(this.field_11863.method_8321(this.parent))
         ? 1.0F
         : super.propagateRotationTo(target, stateFrom, stateTo, diff, connectedViaAxes, connectedViaCogs);
   }

   public boolean isCustomConnection(KineticBlockEntity other, class_2680 state, class_2680 otherState) {
      return this.parent != null && other.equals(this.field_11863.method_8321(this.parent));
   }

   public List<class_2338> addPropagationLocations(IRotate block, class_2680 state, List<class_2338> neighbours) {
      if (this.parent != null) {
         neighbours.add(this.parent);
      }

      return super.addPropagationLocations(block, state, neighbours);
   }

   protected void write(class_2487 compound, boolean clientPacket) {
      this.write(compound, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.write(compound, registries, clientPacket);
      if (this.parent != null) {
         compound.method_10566("ParentPos", class_2512.method_10692(this.parent));
      }

      if (this.parentSubLevelId != null) {
         compound.method_25927("ParentSubLevelId", this.parentSubLevelId);
      }
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.read(compound, registries, clientPacket);
      if (compound.method_10545("parent")) {
         this.parent = (class_2338)class_2512.method_10691(compound, "parent").get();
      }

      if (compound.method_10545("ParentPos")) {
         this.parent = (class_2338)class_2512.method_10691(compound, "ParentPos").get();
      }

      if (compound.method_10545("ParentSubLevelId")) {
         this.parentSubLevelId = compound.method_25926("ParentSubLevelId");
      }
   }

   public void sable$physicsTick(ServerSubLevel subLevel, RigidBodyHandle handle, double timeStep) {
      if (this.parent != null && this.field_11863.method_8321(this.parent) instanceof SwivelBearingBlockEntity swivelBearingBlockEntity) {
         swivelBearingBlockEntity.updateServoCoefficients();
      }
   }

   @Nullable
   public Iterable<SubLevel> sable$getConnectionDependencies() {
      if (this.parent == null) {
         return null;
      } else {
         SubLevelContainer container = SubLevelContainer.getContainer(this.field_11863);
         if (this.parentSubLevelId != null) {
            SubLevel subLevel = container.getSubLevel(this.parentSubLevelId);
            if (subLevel != null) {
               return List.of(subLevel);
            }
         }

         return null;
      }
   }

   public void setParentAssembleNextTick() {
      if (this.field_11863.method_8321(this.parent) instanceof SwivelBearingBlockEntity sbe) {
         sbe.assembleNextTick = true;
      }
   }

   public void fixParentLinkingWhenMoved() {
      if (!this.field_11863.method_8608() && this.parent != null && this.field_11863.method_8321(this.parent) instanceof SwivelBearingBlockEntity sbe) {
         sbe.setPlatePos(this.method_11016());
         ServerSubLevel newSublevel = (ServerSubLevel)Sable.HELPER.getContaining(this);
         if (newSublevel != null) {
            UUID subLevelID = sbe.getSubLevelID();
            UUID newID = newSublevel.getUniqueId();
            if (newID != subLevelID) {
               sbe.setSubLevelID(newSublevel.getUniqueId());
               sbe.reattachConstraint(newSublevel, true);
            }
         } else {
            sbe.setSubLevelID(null);
            sbe.reattachConstraint(null, true);
         }
      }
   }
}
