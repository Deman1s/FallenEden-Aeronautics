package dev.simulated_team.simulated.content.blocks.merging_glue;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor;
import dev.ryanhcode.sable.api.physics.constraint.FixedConstraintConfiguration;
import dev.ryanhcode.sable.api.physics.constraint.FixedConstraintHandle;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.util.SimAssemblyHelper;
import dev.simulated_team.simulated.util.SimMathUtils;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_2470;
import net.minecraft.class_2487;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaterniond;
import org.joml.Vector3d;

public class MergingGlueBlockEntity extends SmartBlockEntity implements BlockEntitySubLevelActor {
   private static final int DURATION = 10;
   private static final int WAIT_ASSEMBLE = 2;
   private final Quaterniond startPartnerOrientation = new Quaterniond();
   private final Quaterniond endPartnerOrientation = new Quaterniond();
   private final Vector3d endPartnerPosition = new Vector3d();
   private final Vector3d startPartnerPosition = new Vector3d();
   private boolean hasControllingValues = false;
   private class_2470 endRotation;
   @Nullable
   private class_2338 partnerPosition;
   private boolean isController;
   private int ageTicks;
   private FixedConstraintHandle lastConstraintHandle = null;

   public MergingGlueBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   public MergingGlueBlockEntity getPartnerGlue() {
      if (this.partnerPosition == null) {
         return null;
      } else {
         class_2586 be = this.field_11863.method_8321(this.partnerPosition);
         return be instanceof MergingGlueBlockEntity ? (MergingGlueBlockEntity)be : null;
      }
   }

   public void tick() {
      super.tick();
      boolean serverSide = !this.field_11863.method_8608();
      if (serverSide && this.isController && this.ageTicks > 12) {
         SubLevel subLevel = Sable.HELPER.getContaining(this);
         if (Sable.HELPER.getContaining(this.field_11863, this.partnerPosition) instanceof ServerSubLevel partnerServerSubLevel
            && partnerServerSubLevel.getMassTracker().getMass() < ((ServerSubLevel)subLevel).getMassTracker().getMass()) {
            MergingGlueBlockEntity partner = this.getPartnerGlue();
            if (partner != null) {
               this.breakGlue();

               partner.disassembleToPartner(switch (this.endRotation) {
                  case field_11467 -> class_2470.field_11467;
                  case field_11463 -> class_2470.field_11465;
                  case field_11465 -> class_2470.field_11463;
                  case field_11464 -> class_2470.field_11464;
                  default -> throw new MatchException(null, null);
               });
               return;
            }
         }

         this.breakGlue();
         this.disassembleToPartner(this.endRotation);
      } else {
         if (serverSide && (this.ageTicks > 200 || this.partnerPosition == null || !this.hasControllingValues && this.isController)) {
            this.breakGlue();
         }

         this.ageTicks++;
      }
   }

   private void disassembleToPartner(class_2470 rotation) {
      assert this.field_11863 != null;

      assert this.partnerPosition != null;

      SubLevel subLevel = Sable.HELPER.getContaining(this);
      class_2338 pos = this.method_11016().method_10093(((class_2350)this.method_11010().method_11654(MergingGlueBlock.field_10927)).method_10153());
      SimAssemblyHelper.disassembleSubLevel(this.field_11863, subLevel, pos, this.partnerPosition, rotation, false);
   }

   private void breakGlue() {
      if (this.field_11863.method_8320(this.method_11016()).method_27852((class_2248)SimBlocks.MERGING_GLUE.get())) {
         this.field_11863.method_22352(this.method_11016(), true);
      }

      if (this.partnerPosition != null && this.field_11863.method_8320(this.partnerPosition).method_27852((class_2248)SimBlocks.MERGING_GLUE.get())) {
         this.field_11863.method_22352(this.partnerPosition, true);
      }
   }

   public Vector3d getCenter(Vector3d dest) {
      class_2680 state = this.method_11010();
      class_2350 facing = (class_2350)state.method_11654(MergingGlueBlock.field_10927);
      return JOMLConversion.atCenterOf(this.field_11867, dest).sub(facing.method_10148() * 0.5, facing.method_10164() * 0.5, facing.method_10165() * 0.5);
   }

   public void sable$physicsTick(ServerSubLevel subLevel, RigidBodyHandle handle, double timeStep) {
      if (this.isController && this.hasControllingValues) {
         ServerSubLevelContainer container = SubLevelContainer.getContainer(subLevel.getLevel());
         SubLevelPhysicsSystem physicsSystem = container.physicsSystem();
         double partialPhysicsTick = physicsSystem.getPartialPhysicsTick();
         double physicsTime = this.ageTicks + partialPhysicsTick;
         double lerpFactor = class_3532.method_15350(Math.pow(physicsTime / 10.0, 5.0), 0.0, 1.0);
         double rotationLerpFactor = class_3532.method_15350(lerpFactor * 2.0, 0.0, 1.0);
         this.removeConstraint();
         MergingGlueBlockEntity partner = this.getPartnerGlue();
         if (partner != null && Sable.HELPER.getContaining(partner) instanceof ServerSubLevel partnerServerSubLevel) {
            RigidBodyHandle partnerHandle = RigidBodyHandle.of(partnerServerSubLevel);
            Vector3d localPartnerCenter = partner.getCenter(new Vector3d());
            this.lastConstraintHandle = (FixedConstraintHandle)physicsSystem.getPipeline()
               .addConstraint(
                  subLevel,
                  partnerServerSubLevel,
                  new FixedConstraintConfiguration(
                     this.startPartnerPosition.lerp(this.endPartnerPosition, lerpFactor, new Vector3d()),
                     localPartnerCenter,
                     this.startPartnerOrientation.slerp(this.endPartnerOrientation, rotationLerpFactor, new Quaterniond())
                  )
               );
         }
      }
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.write(tag, registries, clientPacket);
      tag.method_10556("Controller", this.isController);
      if (this.partnerPosition != null) {
         tag.method_10544("PartnerPosition", this.partnerPosition.method_10063());
      }
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.read(tag, registries, clientPacket);
      this.isController = tag.method_10577("Controller");
      if (tag.method_10545("PartnerPosition")) {
         this.partnerPosition = class_2338.method_10092(tag.method_10537("PartnerPosition"));
      }
   }

   public void removeConstraint() {
      if (this.lastConstraintHandle != null) {
         this.lastConstraintHandle.remove();
      }

      this.lastConstraintHandle = null;
   }

   public void remove() {
      super.remove();
      this.removeConstraint();
      this.breakGlue();
   }

   public boolean isController() {
      return this.isController;
   }

   public void setPartnerPos(class_2338 partnerPos) {
      this.partnerPosition = partnerPos;
   }

   public void startControlling(MergingGlueBlockEntity partner) {
      SubLevel subLevel = Sable.HELPER.getContaining(this);
      SubLevel otherSubLevel = Sable.HELPER.getContaining(partner);
      if (subLevel != null && otherSubLevel != null) {
         Vector3d center = this.getCenter(new Vector3d());
         Vector3d partnerCenter = partner.getCenter(new Vector3d());
         otherSubLevel.logicalPose().transformPosition(partnerCenter);
         subLevel.logicalPose().transformPositionInverse(partnerCenter);
         this.startPartnerPosition.set(partnerCenter);
         this.endPartnerPosition.set(center);
         Quaterniond startOrientation = otherSubLevel.logicalPose().orientation();
         subLevel.logicalPose().orientation().conjugate(new Quaterniond()).mul(startOrientation, startOrientation);
         this.startPartnerOrientation.set(startOrientation);
         this.endPartnerOrientation.set(new Quaterniond());
         class_2350 direction = (class_2350)this.method_11010().method_11654(MergingGlueBlock.field_10927);
         class_2350 partnerDirection = (class_2350)partner.method_11010().method_11654(MergingGlueBlock.field_10927);
         if (direction.method_10166().method_10178()) {
            double yRotation = SimMathUtils.getClosestYaw(startOrientation);
            double ninety = Math.PI / 2;
            int turns = -class_3532.method_15357(yRotation / (Math.PI / 2) + 0.5);
            this.endPartnerOrientation.rotateY(turns * (Math.PI / 2));
            this.endRotation = SimAssemblyHelper.rotationFrom90DegRots(-turns);
         } else {
            class_2382 normal = direction.method_10163();
            class_2382 partnerNormal = partnerDirection.method_10163();
            double angle = Math.atan2(partnerNormal.method_10263(), partnerNormal.method_10260()) - Math.atan2(normal.method_10263(), normal.method_10260());
            if (direction.method_10166() == partnerDirection.method_10166()) {
               angle += Math.PI;
            }

            double ninety = Math.PI / 2;
            int turns = -class_3532.method_15357(angle / (Math.PI / 2) + 0.5);
            this.endPartnerOrientation.rotateY(angle);
            this.endRotation = SimAssemblyHelper.rotationFrom90DegRots(turns);
         }

         this.isController = true;
         this.hasControllingValues = true;
      }
   }
}
