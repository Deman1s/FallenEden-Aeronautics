package dev.eriksonn.aeronautics.index;

import com.simibubi.create.content.kinetics.mechanicalArm.ArmBlockEntity;
import com.simibubi.create.content.kinetics.mechanicalArm.ArmInteractionPoint;
import com.simibubi.create.content.kinetics.mechanicalArm.ArmInteractionPointType;
import com.simibubi.create.content.kinetics.mechanicalArm.AllArmInteractionPointTypes.DepositOnlyArmInteractionPoint;
import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.content.blocks.mounted_potato_cannon.MountedPotatoCannonBlockEntity;
import falleneden.aero.RegistryBridge;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import org.jetbrains.annotations.Nullable;

public class AeroArmInteractionPoints {
   private static <T extends ArmInteractionPointType> void register(String name, T type) {
      RegistryBridge.arm(type, "aeronautics:".concat(name));
   }

   public static void init() {
   }

   static {
      register("mounted_potato_cannon_point", new AeroArmInteractionPoints.MountedPotatoCannonType(Aeronautics.path("mounted_potato_cannon_point")));
   }

   public static class MountedPotatoCannonPoint extends DepositOnlyArmInteractionPoint {
      public MountedPotatoCannonPoint(ArmInteractionPointType type, class_1937 level, class_2338 pos, class_2680 state) {
         super(type, level, pos, state);
      }

      public class_1799 insert(ArmBlockEntity var1, class_1799 var2, boolean var3) {
         return this.cachedState.method_31709() && this.level.method_8321(this.pos) instanceof MountedPotatoCannonBlockEntity var4
            ? var4.getInventory().insertSlot(var2, 0, var3)
            : super.insert(var1, var2, var3);
      }
   }

   public static class MountedPotatoCannonType extends ArmInteractionPointType {
      public MountedPotatoCannonType(class_2960 id) {
      }

      public boolean canCreatePoint(class_1937 var1, class_2338 var2, class_2680 var3) {
         return AeroBlocks.MOUNTED_POTATO_CANNON.has(var1.method_8320(var2));
      }

      @Nullable
      public ArmInteractionPoint createPoint(class_1937 var1, class_2338 var2, class_2680 var3) {
         return new AeroArmInteractionPoints.MountedPotatoCannonPoint(this, var1, var2, var3);
      }
   }
}
