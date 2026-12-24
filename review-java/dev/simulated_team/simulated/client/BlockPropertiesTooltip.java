package dev.simulated_team.simulated.client;

import com.simibubi.create.AllKeys;
import com.simibubi.create.content.equipment.goggles.GogglesItem;
import dev.ryanhcode.sable.mixinterface.block_properties.BlockStateExtension;
import dev.ryanhcode.sable.physics.config.FloatingBlockMaterialDataHandler;
import dev.ryanhcode.sable.physics.config.block_properties.PhysicsBlockPropertyTypes;
import dev.ryanhcode.sable.physics.config.block_properties.PhysicsBlockPropertyTypes.PhysicsBlockPropertyType;
import dev.ryanhcode.sable.physics.floating_block.FloatingBlockMaterial;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.index.SimRegistries;
import dev.simulated_team.simulated.index.SimTags;
import dev.simulated_team.simulated.mixin.accessor.BlockBehaviourAccessor;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import dev.simulated_team.simulated.util.SimColors;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;
import net.createmod.ponder.foundation.ui.PonderUI;
import net.minecraft.class_124;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5250;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BlockPropertiesTooltip {
   public static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat();
   private static final class_2561 NONE = class_2561.method_43471("simulated.tooltip.mass.none").method_27692(class_124.field_1080);
   private static final class_2561 SUPER_LIGHT = class_2561.method_43471("simulated.tooltip.mass.super_light").method_27692(class_124.field_1075);
   private static final class_2561 LIGHT = class_2561.method_43471("simulated.tooltip.mass.light").method_27692(class_124.field_1060);
   private static final class_2561 HEAVY = class_2561.method_43471("simulated.tooltip.mass.heavy").method_27692(class_124.field_1054);
   private static final class_2561 SUPER_HEAVY = class_2561.method_43471("simulated.tooltip.mass.super_heavy").method_54663(SimColors.NUH_UH_RED);
   private static final class_2561 ABSURDLY_HEAVY = class_2561.method_43471("simulated.tooltip.mass.absurdly_heavy").method_54663(SimColors.NUH_UH_RED);
   private static final class_2561 BOUNCY = class_2561.method_43471("simulated.tooltip.bouncy").method_27692(class_124.field_1060);
   private static final class_2561 SLIPPERY = class_2561.method_43471("simulated.tooltip.friction.slippery").method_27692(class_124.field_1075);
   private static final class_2561 STICKY = class_2561.method_43471("simulated.tooltip.friction.sticky").method_27692(class_124.field_1077);
   private static final class_2561 FRAGILE = class_2561.method_43471("simulated.tooltip.fragile").method_54663(SimColors.NUH_UH_RED);
   private static final class_2561 AIRTIGHT = class_2561.method_43471("simulated.tooltip.airtight").method_27692(class_124.field_1068);
   private static final class_2561 FLOATING = class_2561.method_43471("simulated.tooltip.floating").method_27692(class_124.field_1077);

   public static boolean shouldShowTooltip(BlockPropertiesTooltip.Condition condition, class_1836 iTooltipFlag, @Nullable class_1657 player) {
      if (class_310.method_1551().field_1755 instanceof PonderUI) {
         return true;
      } else {
         return player == null ? condition.allows() : condition.test(AllKeys.isKeyDown(340), GogglesItem.isWearingGoggles(player));
      }
   }

   public static void register(SimulatedRegistrate registrate, String name, BlockPropertiesTooltip.TooltipFunction tooltipFunction, float priority) {
      registrate.propertyTooltip(name, () -> new BlockPropertiesTooltip.Entry(tooltipFunction, priority));
   }

   public static void init() {
      SimulatedRegistrate registrate = Simulated.getRegistrate();
      int priority = 0;
      register(registrate, "mass", BlockPropertiesTooltip::getMassComponent, priority++);
      register(registrate, "friction", BlockPropertiesTooltip::getFrictionComponent, priority++);
      register(registrate, "restitution", BlockPropertiesTooltip::getRestitutionComponent, priority++);
      register(registrate, "fragile", BlockPropertiesTooltip::getFragileComponent, priority++);
      register(registrate, "airtight", BlockPropertiesTooltip::getAirtightComponent, priority++);
      register(registrate, "floating", BlockPropertiesTooltip::getFloatingComponent, priority++);
   }

   public static void appendTooltip(class_1799 stack, class_1836 iTooltipFlag, class_1657 player, List<class_2561> itemTooltip) {
      if (stack.method_7909() instanceof class_1747 blockItem) {
         boolean showNumbers = true;
         BlockStateExtension properties = (BlockStateExtension)blockItem.method_7711().method_9564();
         List<class_2561> toAdd = new ObjectArrayList();
         SimRegistries.PROPERTY_TOOLTIP.method_29722().stream().sorted(Map.Entry.comparingByValue()).forEach(f -> {
            class_2561 component = ((BlockPropertiesTooltip.Entry)f.getValue()).tooltipFunction.apply(properties, blockItem, true);
            if (component != null) {
               toAdd.add(component);
            }
         });
         if (!toAdd.isEmpty()) {
            for (class_2561 property : toAdd) {
               itemTooltip.add(class_2561.method_43470(" ").method_10852(property));
            }
         }
      }
   }

   public static class_2561 getMassComponent(BlockStateExtension properties, class_1747 item, boolean showNumbers) {
      double mass = ((BlockBehaviourAccessor)item.method_7711()).getHasCollision()
         ? (Double)properties.sable$getProperty((PhysicsBlockPropertyType)PhysicsBlockPropertyTypes.MASS.get())
         : 0.0;
      if (mass == 1.0) {
         return null;
      } else {
         class_2561 comp;
         if (mass <= 0.0) {
            comp = NONE;
         } else if (mass <= 0.25) {
            comp = SUPER_LIGHT;
         } else if (mass <= 0.5) {
            comp = LIGHT;
         } else if (mass < 4.0) {
            comp = HEAVY;
         } else if (mass < 50.0) {
            comp = SUPER_HEAVY;
         } else {
            comp = ABSURDLY_HEAVY;
         }

         return (class_2561)(showNumbers
            ? class_2561.method_43473().method_10852(comp).method_10852(formatValue("simulated.unit.mass", mass).method_27692(class_124.field_1063))
            : comp);
      }
   }

   @Nullable
   public static class_2561 getRestitutionComponent(BlockStateExtension properties, class_1747 item, boolean showNumbers) {
      double restitution = (Double)properties.sable$getProperty((PhysicsBlockPropertyType)PhysicsBlockPropertyTypes.RESTITUTION.get());
      if (restitution == 0.0) {
         return null;
      } else {
         return (class_2561)(showNumbers
            ? class_2561.method_43473()
               .method_10852(BOUNCY)
               .method_10852(formatValue("simulated.unit.restitution", restitution * 100.0).method_27692(class_124.field_1063))
            : BOUNCY);
      }
   }

   @Nullable
   public static class_2561 getFrictionComponent(BlockStateExtension properties, class_1747 item, boolean showNumbers) {
      double friction = (Double)properties.sable$getProperty((PhysicsBlockPropertyType)PhysicsBlockPropertyTypes.FRICTION.get());
      if (friction == 1.0) {
         return null;
      } else {
         class_2561 comp;
         if (friction < 1.0) {
            comp = SLIPPERY;
         } else {
            comp = STICKY;
         }

         return (class_2561)(showNumbers
            ? class_2561.method_43473().method_10852(comp).method_10852(formatValue("simulated.unit.friction", friction).method_27692(class_124.field_1063))
            : comp);
      }
   }

   @Nullable
   public static class_2561 getFragileComponent(BlockStateExtension properties, class_1747 item, boolean showNumbers) {
      boolean fragile = (Boolean)properties.sable$getProperty((PhysicsBlockPropertyType)PhysicsBlockPropertyTypes.FRAGILE.get());
      return fragile ? FRAGILE : null;
   }

   @Nullable
   public static class_2561 getAirtightComponent(BlockStateExtension properties, class_1747 item, boolean showNumbers) {
      return item.method_7711().method_9564().method_26164(SimTags.Blocks.AIRTIGHT) ? AIRTIGHT : null;
   }

   @Nullable
   public static class_2561 getFloatingComponent(BlockStateExtension properties, class_1747 item, boolean showNumbers) {
      class_2960 materialID = (class_2960)properties.sable$getProperty((PhysicsBlockPropertyType)PhysicsBlockPropertyTypes.FLOATING_MATERIAL.get());
      if (materialID == null) {
         return null;
      } else {
         FloatingBlockMaterial material = (FloatingBlockMaterial)FloatingBlockMaterialDataHandler.allMaterials.get(materialID);
         if (material == null) {
            return null;
         } else {
            double materialScale = (Double)properties.sable$getProperty((PhysicsBlockPropertyType)PhysicsBlockPropertyTypes.FLOATING_SCALE.get());
            double liftStrength = material.liftStrength() * materialScale;
            if (liftStrength <= 0.0) {
               return null;
            } else {
               return (class_2561)(showNumbers
                  ? class_2561.method_43473()
                     .method_10852(FLOATING)
                     .method_10852(formatValue("simulated.unit.floating", liftStrength).method_27692(class_124.field_1063))
                  : FLOATING);
            }
         }
      }
   }

   private static class_5250 formatValue(String key, double value) {
      String valueString = DECIMAL_FORMAT.format(value);
      return class_2561.method_43470(" (").method_10852(class_2561.method_43469(key, new Object[]{valueString})).method_27693(")");
   }

   static {
      DECIMAL_FORMAT.setDecimalSeparatorAlwaysShown(false);
      DECIMAL_FORMAT.setMaximumFractionDigits(2);
      DECIMAL_FORMAT.setMinimumIntegerDigits(1);
   }

   public static enum Condition {
      ALWAYS(true, false, false),
      SHIFT(true, true, false),
      GOGGLES(true, false, true),
      SHIFT_GOGGLES(true, true, true),
      NEVER(false, false, false);

      private final boolean allow;
      private final boolean requireShift;
      private final boolean requireGoggles;

      private Condition(final boolean allow, final boolean requireShift, final boolean requireGoggles) {
         this.allow = allow;
         this.requireShift = requireShift;
         this.requireGoggles = requireGoggles;
      }

      public boolean test(boolean shift, boolean goggles) {
         return this.allow && (!this.requireShift || shift) && (!this.requireGoggles || goggles);
      }

      public boolean allows() {
         return this.allow;
      }
   }

   public record Entry(BlockPropertiesTooltip.TooltipFunction tooltipFunction, float priority) implements Comparable<BlockPropertiesTooltip.Entry> {
      public int compareTo(@NotNull BlockPropertiesTooltip.Entry o) {
         return Float.compare(this.priority, o.priority);
      }
   }

   @FunctionalInterface
   public interface TooltipFunction {
      @Nullable
      class_2561 apply(BlockStateExtension var1, class_1747 var2, boolean var3);
   }
}
