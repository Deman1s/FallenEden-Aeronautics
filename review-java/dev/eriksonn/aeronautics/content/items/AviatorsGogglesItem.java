package dev.eriksonn.aeronautics.content.items;

import com.simibubi.create.content.equipment.armor.BaseArmorItem;
import com.simibubi.create.content.equipment.goggles.GogglesItem;
import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.index.AeroArmorMaterials;
import dev.eriksonn.aeronautics.index.AeroItems;
import net.minecraft.class_1304;
import net.minecraft.class_2960;
import net.minecraft.class_1738.class_8051;
import net.minecraft.class_1792.class_1793;

public class AviatorsGogglesItem extends BaseArmorItem {
   public static final class_8051 TYPE = class_8051.field_41934;
   private static final class_2960 TEXTURE = Aeronautics.path("aviators_goggles");

   public AviatorsGogglesItem(class_1793 properties) {
      super(AeroArmorMaterials.AVIATORS_GOGGLES.asHolder(), TYPE, properties, TEXTURE);
      GogglesItem.addIsWearingPredicate(player -> AeroItems.AVIATORS_GOGGLES.isIn(player.method_6118(class_1304.field_6169)));
   }
}
