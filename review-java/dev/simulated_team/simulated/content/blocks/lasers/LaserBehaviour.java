package dev.simulated_team.simulated.content.blocks.lasers;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BehaviourType;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.ryanhcode.sable.Sable;
import dev.simulated_team.simulated.index.SimTags;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import net.createmod.catnip.data.Couple;
import net.minecraft.class_1675;
import net.minecraft.class_1937;
import net.minecraft.class_2374;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.jetbrains.annotations.NotNull;

public class LaserBehaviour extends BlockEntityBehaviour {
   private static final BehaviourType<LaserBehaviour> TYPE = new BehaviourType();
   private BooleanSupplier shouldCast;
   private final Supplier<Couple<class_243>> laserPositions;
   private final Supplier<Float> range;
   private final Supplier<class_3959> context;
   private class_3965 blockHitResult;
   private class_3966 entityHitResult;
   private class_239 closestHitResult;
   private class_3960 blockCollide = class_3960.field_23142;
   private class_242 fluidCollide = class_242.field_1348;
   private class_243 virtualHitPos = class_243.field_1353;

   public LaserBehaviour(SmartBlockEntity be, Supplier<Couple<class_243>> positions, Supplier<Float> range) {
      super(be);
      this.shouldCast = () -> true;
      this.laserPositions = positions;
      this.range = range;
      this.context = () -> this.getClipContext((class_243)positions.get().getFirst(), (class_243)positions.get().getSecond());
   }

   public void tick() {
      if (!this.blockEntity.isVirtual() && this.shouldCast()) {
         this.castRay();
      }
   }

   public void initialize() {
      if (this.shouldCast()) {
         this.castRay();
      }
   }

   private void castRay() {
      class_1937 level = this.blockEntity.method_10997();
      if (level != null) {
         this.blockHitResult = level.method_17742(this.context.get());
         Couple<class_243> positions = this.laserPositions.get();
         class_243 start = (class_243)positions.getFirst();
         class_243 end = (class_243)positions.getSecond();
         class_238 checkingBB = new class_238(start, start).method_1014(0.5).method_18804(end.method_1020(start));
         class_3966 wrongHitResult = class_1675.method_37226(
            level, null, start, end, checkingBB, e -> !e.method_5864().method_20210(SimTags.Misc.LASER_BLACKLIST) && !e.method_7325(), 0.1F
         );
         if (wrongHitResult != null) {
            this.entityHitResult = new class_3966(wrongHitResult.method_17782(), wrongHitResult.method_17782().method_5829().method_1005());
         } else {
            this.entityHitResult = null;
         }

         if (this.entityHitResult != null
            && Sable.HELPER.distanceSquaredWithSubLevels(this.getWorld(), (class_2374)positions.getFirst(), this.entityHitResult.method_17784())
               < Sable.HELPER.distanceSquaredWithSubLevels(this.getWorld(), (class_2374)positions.getFirst(), this.blockHitResult.method_17784())) {
            this.closestHitResult = this.entityHitResult;
         } else {
            this.closestHitResult = this.blockHitResult;
         }
      } else {
         this.blockHitResult = null;
         this.entityHitResult = null;
         this.closestHitResult = null;
      }
   }

   @NotNull
   private class_3959 getClipContext(class_243 start, class_243 end) {
      return new class_3959(start, end, this.blockCollide, this.fluidCollide, class_3726.method_16194());
   }

   public void setBlockCollide(class_3960 blockCollide) {
      this.blockCollide = blockCollide;
   }

   public void setFluidCollide(class_242 fluidCollide) {
      this.fluidCollide = fluidCollide;
   }

   public void setShouldCast(BooleanSupplier shouldCast) {
      this.shouldCast = shouldCast;
   }

   public Supplier<Couple<class_243>> getLaserPositions() {
      return this.laserPositions;
   }

   public class_3965 getBlockHitResult() {
      return this.blockHitResult;
   }

   public float getRange() {
      return this.range.get();
   }

   public BehaviourType<?> getType() {
      return TYPE;
   }

   public void setVirtualHitPos(class_243 virtualHitPos) {
      this.virtualHitPos = virtualHitPos;
   }

   public class_243 getVirtualHitPos() {
      return this.virtualHitPos;
   }

   public boolean shouldCast() {
      return this.shouldCast.getAsBoolean();
   }

   public class_3966 getEntityHitResult() {
      return this.entityHitResult;
   }

   public class_239 getClosestHitResult() {
      return this.closestHitResult;
   }
}
