package dev.ryanhcode.offroad;

import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipHelper;
import com.simibubi.create.foundation.item.TooltipModifier;
import com.simibubi.create.foundation.item.ItemDescription.Modifier;
import com.tterrag.registrate.providers.ProviderType;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import dev.ryanhcode.offroad.config.OffroadConfig;
import dev.ryanhcode.offroad.data.OffroadLang;
import dev.ryanhcode.offroad.events.OffroadCommonEvents;
import dev.ryanhcode.offroad.index.OffroadBlockEntityTypes;
import dev.ryanhcode.offroad.index.OffroadBlocks;
import dev.ryanhcode.offroad.index.OffroadContraptionTypes;
import dev.ryanhcode.offroad.index.OffroadDataComponents;
import dev.ryanhcode.offroad.index.OffroadEntityTypes;
import dev.ryanhcode.offroad.index.OffroadItems;
import dev.ryanhcode.offroad.index.OffroadSoundEvents;
import dev.ryanhcode.offroad.network.OffroadPacketManager;
import dev.ryanhcode.sable.platform.SableEventPlatform;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import dev.simulated_team.simulated.util.SimColors;
import falleneden.aero.LeDok;
import net.createmod.catnip.lang.FontHelper.Palette;
import net.minecraft.class_1814;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Offroad {
   public static final String MOD_ID = "offroad";
   public static final Logger LOGGER = LoggerFactory.getLogger("offroad");
   private static final NonNullSupplier<SimulatedRegistrate> REGISTRATE = LeDok.lazy(
      () -> (SimulatedRegistrate)new SimulatedRegistrate(path("offroad"), "offroad").defaultCreativeTab((class_5321)null)
   );

   public static void init() {
      setTooltips();
      getRegistrate().addDataGenerator(ProviderType.LANG, OffroadLang::registrateLang);
      OffroadBlocks.init();
      OffroadBlockEntityTypes.init();
      OffroadEntityTypes.init();
      OffroadDataComponents.init();
      OffroadItems.init();
      OffroadSoundEvents.init();
      OffroadPacketManager.init();
      OffroadContraptionTypes.init();
      listenCommonEvents();
      getRegistrate().register();
      OffroadConfig.INSTANCE.getServerConfig();
   }

   public static void setTooltips() {
      getRegistrate().setTooltipModifierFactory(item -> {
         class_1814 rarity = item.method_7854().method_7932();
         Palette color = Palette.STANDARD_CREATE;
         if (rarity == class_1814.field_8904) {
            color = new Palette(TooltipHelper.styleFromColor(SimColors.EPIC_OURPLE), TooltipHelper.styleFromColor(rarity.method_58413()));
         }

         return new Modifier(item, color).andThen(TooltipModifier.mapNull(KineticStats.create(item)));
      });
   }

   private static void listenCommonEvents() {
      SableEventPlatform.INSTANCE.onPhysicsTick(OffroadCommonEvents::physicsTick);
   }

   public static SimulatedRegistrate getRegistrate() {
      return (SimulatedRegistrate)REGISTRATE.get();
   }

   public static class_2960 path(String path) {
      return class_2960.method_43902("offroad", path);
   }
}
