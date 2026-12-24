package dev.simulated_team.simulated.content.blocks.steering_wheel;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.block.IHaveBigOutline;
import com.simibubi.create.foundation.block.ProperWaterloggedBlock;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.api.IDirectionalAnalogOutput;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimClickInteractions;
import dev.simulated_team.simulated.util.QuietUse;
import java.util.Arrays;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2383;
import net.minecraft.class_243;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_3726;
import net.minecraft.class_3727;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;

public class SteeringWheelBlock
   extends class_2383
   implements IBE<SteeringWheelBlockEntity>,
   ProperWaterloggedBlock,
   IRotate,
   IHaveBigOutline,
   QuietUse,
   IDirectionalAnalogOutput {
   public static final class_2746 ON_FLOOR = class_2746.method_11825("on_floor");
   public static final MapCodec<SteeringWheelBlock> CODEC = method_54094(SteeringWheelBlock::new);

   public SteeringWheelBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)((class_2680)this.method_9564().method_11657(WATERLOGGED, false)).method_11657(ON_FLOOR, true));
   }

   protected MapCodec<? extends class_2383> method_53969() {
      return CODEC;
   }

   public class_265 method_9530(class_2680 state, class_1922 worldIn, class_2338 pos, class_3726 context) {
      boolean onFloor = (Boolean)state.method_11654(ON_FLOOR);
      class_2350 facing = (class_2350)state.method_11654(field_11177);
      if (context instanceof class_3727 entityContext && entityContext.method_32480() instanceof class_1657 player && player.method_7340()) {
         class_265 wheel = (onFloor ? SimBlockShapes.STEERING_WHEEL_FLOOR : SimBlockShapes.STEERING_WHEEL_CEILING).get(facing);
         class_265 mount = SimBlockShapes.STEERING_WHEEL_MOUNT.get(facing);
         return lookingAtWheel(player, pos, class_310.method_1551().method_60646().method_60637(true), wheel, mount) ? wheel : mount;
      } else {
         return state.method_11654(ON_FLOOR) ? SimBlockShapes.STEERING_WHEEL_FULL_FLOOR.get(facing) : SimBlockShapes.STEERING_WHEEL_FULL_CEILING.get(facing);
      }
   }

   public static boolean lookingAtWheel(class_1657 player, class_2338 pos, float pt, class_2680 state) {
      boolean onFloor = (Boolean)state.method_11654(ON_FLOOR);
      class_2350 facing = (class_2350)state.method_11654(field_11177);
      class_265 wheel = (onFloor ? SimBlockShapes.STEERING_WHEEL_FLOOR : SimBlockShapes.STEERING_WHEEL_CEILING).get(facing);
      class_265 mount = SimBlockShapes.STEERING_WHEEL_MOUNT.get(facing);
      return lookingAtWheel(player, pos, pt, wheel, mount);
   }

   public static boolean lookingAtWheel(class_1657 player, class_2338 pos, float pt, class_265 wheel, class_265 mount) {
      class_243 from = player.method_5836(pt);
      class_243 to = from.method_1019(player.method_5828(pt).method_1021(player.method_55754()));
      SubLevel subLevel = Sable.HELPER.getContaining(player.method_37908(), pos);
      if (subLevel != null) {
         Pose3dc pose;
         if (subLevel instanceof ClientSubLevel clientSubLevel) {
            pose = clientSubLevel.renderPose(pt);
         } else {
            pose = subLevel.logicalPose();
         }

         from = pose.transformPositionInverse(from);
         to = pose.transformPositionInverse(to);
      }

      class_3965 wheelResult = wheel.method_1092(from, to, pos);
      class_3965 mountResult = mount.method_1092(from, to, pos);
      if (wheelResult != null && wheelResult.method_17783() != class_240.field_1333) {
         return mountResult != null && mountResult.method_17783() != class_240.field_1333
            ? wheelResult.method_17784().method_1022(from) < mountResult.method_17784().method_1022(from)
            : true;
      } else {
         return false;
      }
   }

   protected class_265 method_9584(class_2680 state, class_1922 level, class_2338 pos) {
      return state.method_11654(ON_FLOOR)
         ? SimBlockShapes.STEERING_WHEEL_FULL_FLOOR.get((class_2350)state.method_11654(field_11177))
         : SimBlockShapes.STEERING_WHEEL_FULL_CEILING.get((class_2350)state.method_11654(field_11177));
   }

   @Deprecated
   public class_265 method_9549(class_2680 state, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return SimBlockShapes.STEERING_WHEEL_MOUNT.get((class_2350)state.method_11654(field_11177));
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(
         builder.method_11667(new class_2769[]{WATERLOGGED}).method_11667(new class_2769[]{field_11177}).method_11667(new class_2769[]{ON_FLOOR})
      );
   }

   @Nullable
   @Override
   public class_1269 quietUse(class_1657 player, class_1268 hand, class_2338 pos, class_2680 state) {
      return lookingAtWheel(player, pos, class_310.method_1551().method_60646().method_60637(true), state)
         ? this.getBlockEntityOptional(player.method_37908(), pos).map(be -> {
            if (!be.held && !be.isMaterialValid(player.method_5998(hand)) && !be.angleInput.testHit(this.getPlayerHitLocation())) {
               SimClickInteractions.STEERING_WHEEL_MANAGER.startHold(player.method_37908(), player, pos);
               return class_1269.field_5812;
            } else {
               return null;
            }
         }).orElse(null)
         : null;
   }

   public class_243 getPlayerHitLocation() {
      return class_310.method_1551().field_1765.method_17784();
   }

   protected class_9062 method_55765(
      class_1799 stack, class_2680 state, class_1937 level, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hitResult
   ) {
      if (player.method_5715()) {
         return class_9062.field_47731;
      } else {
         return level.method_8321(pos) instanceof SteeringWheelBlockEntity be ? be.applyMaterialIfValid(stack) : class_9062.field_47731;
      }
   }

   public class_2680 method_9605(class_1750 context) {
      class_2680 defaultState = this.withWater(this.method_9564(), context);

      boolean floor = switch (context.method_8038()) {
         case field_11036 -> true;
         case field_11033 -> false;
         default -> {
            class_2350 verticalLookDir = Arrays.stream(context.method_7718()).filter(d -> d.method_10166().method_10178()).findFirst().get();
            yield verticalLookDir == class_2350.field_11033;
         }
      };
      class_2350 horizontalLookDir = Arrays.stream(context.method_7718()).filter(d -> d.method_10166().method_10179()).findFirst().get();
      return (class_2680)((class_2680)defaultState.method_11657(field_11177, horizontalLookDir.method_10153())).method_11657(ON_FLOOR, floor);
   }

   public class_2680 method_9559(
      class_2680 pState, class_2350 pDirection, class_2680 pNeighborState, class_1936 pLevel, class_2338 pCurrentPos, class_2338 pNeighborPos
   ) {
      this.updateWater(pLevel, pState, pCurrentPos);
      return pState;
   }

   protected boolean method_9498(class_2680 blockState) {
      return true;
   }

   @Override
   public int getAnalogOutputSignalFrom(class_2680 blockState, class_1937 level, class_2338 blockPos, class_2350 dir) {
      class_2350 facing = (class_2350)blockState.method_11654(field_11177);
      SteeringWheelBlockEntity be = (SteeringWheelBlockEntity)this.getBlockEntity(level, blockPos);
      float frac = class_3532.method_15363(be.targetAngleToUpdate / be.angleInput.getValue(), -1.0F, 1.0F);
      if (facing == dir) {
         return be.held ? 15 : 0;
      } else if (Math.abs(be.getAngle()) < 0.99) {
         return 0;
      } else {
         int value = (int)(
            (frac < 0.0F ? Math.floor(frac * 15.0F) : Math.ceil(frac * 15.0F)) * (facing.method_10148() != 1 && facing.method_10165() != 1 ? 1 : -1)
         );
         if (facing.method_10170() == dir && value > 0) {
            return value;
         } else {
            return facing.method_10160() == dir && value < 0 ? -value : 0;
         }
      }
   }

   public class_3610 method_9545(class_2680 pState) {
      return this.fluidState(pState);
   }

   public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
      return face == (state.method_11654(ON_FLOOR) ? class_2350.field_11033 : class_2350.field_11036);
   }

   public class_2351 getRotationAxis(class_2680 state) {
      return class_2351.field_11052;
   }

   public Class<SteeringWheelBlockEntity> getBlockEntityClass() {
      return SteeringWheelBlockEntity.class;
   }

   public class_2591<? extends SteeringWheelBlockEntity> getBlockEntityType() {
      return (class_2591<? extends SteeringWheelBlockEntity>)SimBlockEntityTypes.STEERING_WHEEL.get();
   }
}
