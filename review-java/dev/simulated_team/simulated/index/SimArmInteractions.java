package dev.simulated_team.simulated.index;

import com.simibubi.create.content.kinetics.mechanicalArm.ArmBlockEntity;
import com.simibubi.create.content.kinetics.mechanicalArm.ArmInteractionPoint;
import com.simibubi.create.content.kinetics.mechanicalArm.ArmInteractionPointType;
import com.simibubi.create.content.kinetics.mechanicalArm.AllArmInteractionPointTypes.DepotPoint;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.portable_engine.PortableEngineBlockEntity;
import dev.simulated_team.simulated.multiloader.inventory.AbstractContainer;
import falleneden.aero.CommitBridge;
import falleneden.aero.RegistryBridge;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import org.jetbrains.annotations.Nullable;

public class SimArmInteractions {
   private static <T extends ArmInteractionPointType> void register(String name, T type) {
      RegistryBridge.arm(type, "simulated:".concat(name));
   }

   public static void init() {
   }

   public static class_1799 insertTransactional(AbstractContainer inventory, class_1799 stack, TransactionContext ctx) {
      class_1799 remainder = inventory.insertSlot(stack, 0, true);
      int inserted = stack.method_7947() - remainder.method_7947();
      if (inserted > 0) {
         class_1799 toInsert = stack.method_46651(inserted);
         CommitBridge.onSuccess(ctx, () -> inventory.insertSlot(toInsert, 0, false));
      }

      return remainder;
   }

   static {
      register("portable_engine", new SimArmInteractions.PortableEngineType(Simulated.path("portable_engine")));
      register("navigation_table", new SimArmInteractions.NavTableType(Simulated.path("navigation_table")));
   }

   public static class NavTablePoint extends DepotPoint {
      public NavTablePoint(ArmInteractionPointType type, class_1937 level, class_2338 pos, class_2680 state) {
         super(type, level, pos, state);
      }
   }

   public static class NavTableType extends ArmInteractionPointType {
      public NavTableType(class_2960 id) {
      }

      public boolean canCreatePoint(class_1937 level, class_2338 pos, class_2680 state) {
         return SimBlocks.NAVIGATION_TABLE.has(state);
      }

      @Nullable
      public ArmInteractionPoint createPoint(class_1937 level, class_2338 pos, class_2680 state) {
         return new SimArmInteractions.NavTablePoint(this, level, pos, state);
      }
   }

   public static class PortableEngineInteractionPoint extends DepotPoint {
      public PortableEngineInteractionPoint(ArmInteractionPointType type, class_1937 level, class_2338 pos, class_2680 state) {
         super(type, level, pos, state);
      }

      public class_1799 insert(ArmBlockEntity var1, class_1799 var2, boolean var3) {
         return this.cachedState.method_31709() && this.level.method_8321(this.pos) instanceof PortableEngineBlockEntity var4
            ? var4.inventory.insertSlot(var2, 0, var3)
            : super.insert(var1, var2, var3);
      }
   }

   public static class PortableEngineType extends ArmInteractionPointType {
      public PortableEngineType(class_2960 id) {
      }

      public boolean canCreatePoint(class_1937 level, class_2338 pos, class_2680 state) {
         return SimBlocks.PORTABLE_ENGINES.contains(state.method_26204());
      }

      @Nullable
      public ArmInteractionPoint createPoint(class_1937 level, class_2338 pos, class_2680 state) {
         return new SimArmInteractions.PortableEngineInteractionPoint(this, level, pos, state);
      }
   }
}
