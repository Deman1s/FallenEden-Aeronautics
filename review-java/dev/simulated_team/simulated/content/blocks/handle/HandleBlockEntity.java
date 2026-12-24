package dev.simulated_team.simulated.content.blocks.handle;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor;
import dev.ryanhcode.sable.api.physics.constraint.ConstraintJointAxis;
import dev.ryanhcode.sable.api.physics.constraint.FreeConstraintConfiguration;
import dev.ryanhcode.sable.api.physics.constraint.PhysicsConstraintHandle;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import dev.simulated_team.simulated.service.SimConfigService;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaterniond;
import org.joml.Vector3d;

public class HandleBlockEntity extends SmartBlockEntity implements BlockEntitySubLevelActor {
   static final double MAX_HANDLE_RANGE = 5.0;
   private final Map<UUID, HandleBlockEntity.HandleConstraint> players = new Object2ObjectOpenHashMap();

   public HandleBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
   }

   public void tick() {
      super.tick();
      this.checkPlayers();
   }

   public boolean hasPlayer() {
      return !this.players.isEmpty();
   }

   private void checkPlayers() {
      assert this.field_11863 != null;

      Iterator<Entry<UUID, HandleBlockEntity.HandleConstraint>> it = this.players.entrySet().iterator();

      while (it.hasNext()) {
         Entry<UUID, HandleBlockEntity.HandleConstraint> entry = it.next();
         class_1657 player = this.field_11863.method_18470(entry.getKey());
         HandleBlockEntity.HandleConstraint constraint = entry.getValue();
         if (player != null && !player.method_29504()) {
            if (constraint == null || !constraint.hasJoint() && class_3532.method_15347(-1.0F, constraint.scrollDistance)) {
               player.method_38785();
            }
         } else {
            if (constraint != null) {
               constraint.removeJoint();
            }

            it.remove();
            this.method_5431();
         }
      }
   }

   public void sable$physicsTick(ServerSubLevel subLevel, RigidBodyHandle handle, double timeStep) {
      this.checkPlayers();

      for (HandleBlockEntity.HandleConstraint constraint : this.players.values()) {
         constraint.physicsTick(subLevel, handle);
      }
   }

   public void startGrabbingServer(UUID player, float desiredRange) {
      if (this.players.containsKey(player)) {
         this.players.get(player).setScrollDistance(desiredRange);
      } else {
         HandleBlockEntity.HandleConstraint handle = new HandleBlockEntity.HandleConstraint(player, desiredRange, null);
         this.players.put(player, handle);
         this.method_5431();
      }
   }

   public void stopGrabbingServer(UUID player) {
      HandleBlockEntity.HandleConstraint constraint = this.players.remove(player);
      this.method_5431();
      if (constraint != null) {
         constraint.removeJoint();
      }
   }

   public void remove() {
      super.remove();
      this.players.values().forEach(HandleBlockEntity.HandleConstraint::removeJoint);
      this.players.clear();
      this.method_5431();
   }

   @Contract(
      value = "->new",
      pure = true
   )
   public Vector3d getGrabCenter() {
      class_2350 facing = (class_2350)this.method_11010().method_11654(HandleBlock.field_10927);
      return JOMLConversion.atCenterOf(this.method_11016()).fma(-0.1875, JOMLConversion.atLowerCornerOf(facing.method_10163()));
   }

   private class HandleConstraint {
      private static final double CONSTRAINT_DAMPING = 30.0;
      private static final double CONSTRAINT_STIFFNESS = 240.0;
      private final UUID playerId;
      private float scrollDistance;
      @Nullable
      private PhysicsConstraintHandle constraintHandle;

      public HandleConstraint(final UUID playerId, final float scrollDistance, final PhysicsConstraintHandle constraintHandle) {
         this.playerId = playerId;
         this.scrollDistance = scrollDistance;
         this.constraintHandle = constraintHandle;
      }

      public void physicsTick(ServerSubLevel subLevel, RigidBodyHandle handle) {
         this.removeJoint();
         class_1657 player = HandleBlockEntity.this.field_11863.method_18470(this.playerId);
         if (player != null && (player.method_24828() || player.method_5799() || player.method_31549().field_7479 || player.method_6101())) {
            SubLevel standingSubLevel = Sable.HELPER.getTrackingSubLevel(player);
            if (standingSubLevel != subLevel) {
               Vector3d constraintGoal = JOMLConversion.toJOML(
                  player.method_33571().method_1019(player.method_5720().method_1021(Math.max(2.0, (double)this.scrollDistance)))
               );
               Vector3d constraintPosition = HandleBlockEntity.this.getGrabCenter();
               double validRange = player.method_5996(class_5134.field_47758).method_6194() + 2.0;
               double currentDistance = Sable.HELPER.distanceSquaredWithSubLevels(HandleBlockEntity.this.field_11863, constraintGoal, constraintPosition);
               if (!class_3532.method_15347(-1.0F, this.scrollDistance) && !(currentDistance > validRange * validRange)) {
                  ServerSubLevelContainer container = SubLevelContainer.getContainer(subLevel.getLevel());

                  assert container != null;

                  SubLevelPhysicsSystem physicsSystem = container.physicsSystem();
                  this.constraintHandle = physicsSystem.getPipeline()
                     .addConstraint(null, subLevel, new FreeConstraintConfiguration(constraintGoal, constraintPosition, new Quaterniond()));
                  double maxForce = SimConfigService.INSTANCE.server().physics.handleMaxForce.getF();

                  for (ConstraintJointAxis axis : ConstraintJointAxis.LINEAR) {
                     this.constraintHandle.setMotor(axis, 0.0, 240.0, 30.0, true, maxForce);
                  }

                  for (ConstraintJointAxis axis : ConstraintJointAxis.ANGULAR) {
                     this.constraintHandle.setMotor(axis, 0.0, 0.0, 4.5, true, maxForce);
                  }
               }
            }
         }
      }

      public boolean hasJoint() {
         return this.constraintHandle != null;
      }

      public void removeJoint() {
         if (this.constraintHandle != null) {
            this.constraintHandle.remove();
            this.constraintHandle = null;
         }
      }

      public void setScrollDistance(float desiredRange) {
         this.scrollDistance = (float)Math.min((double)desiredRange, 2.5);
      }
   }
}
