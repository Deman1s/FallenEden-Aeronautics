package dev.simulated_team.simulated;

import com.mojang.logging.LogUtils;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipHelper;
import com.simibubi.create.foundation.item.TooltipModifier;
import com.simibubi.create.foundation.item.ItemDescription.Modifier;
import com.tterrag.registrate.providers.ProviderType;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import dev.ryanhcode.sable.platform.SableEventPlatform;
import dev.simulated_team.simulated.client.BlockPropertiesTooltip;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.data.advancements.SimAdvancementTriggers;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.events.SimulatedCommonEvents;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockMovementChecks;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimDataComponents;
import dev.simulated_team.simulated.index.SimEntityDataSerializers;
import dev.simulated_team.simulated.index.SimEntityTypes;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.index.SimMenuTypes;
import dev.simulated_team.simulated.index.SimNavigationTargets;
import dev.simulated_team.simulated.index.SimParticleTypes;
import dev.simulated_team.simulated.index.SimRecipeTypes;
import dev.simulated_team.simulated.index.SimRegistries;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.index.SimSpriteShifts;
import dev.simulated_team.simulated.index.SimTags;
import dev.simulated_team.simulated.network.SimPacketManager;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.service.SimModCompatibilityService;
import dev.simulated_team.simulated.util.SimAssemblyHelper;
import dev.simulated_team.simulated.util.SimColors;
import falleneden.aero.LeDok;
import net.createmod.catnip.lang.FontHelper.Palette;
import net.minecraft.class_1814;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import org.slf4j.Logger;

public final class Simulated {
   public static final String MOD_ID = "simulated";
   public static final String MOD_NAME = "Create Simulated";
   public static final Logger LOGGER = LogUtils.getLogger();
   private static final NonNullSupplier<SimulatedRegistrate> REGISTRATE = LeDok.lazy(
      () -> (SimulatedRegistrate)new SimulatedRegistrate(path("simulated"), "simulated").defaultCreativeTab((class_5321)null)
   );

   public static void init() {
      setTooltips();
      SimEntityDataSerializers.register();
      getRegistrate().addDataGenerator(ProviderType.LANG, SimLang::registrateLang);
      SimRegistries.register();
      SimTags.register();
      SimBlocks.register();
      SimItems.register();
      SimBlockEntityTypes.register();
      SimParticleTypes.register();
      SimSoundEvents.init();
      SimSpriteShifts.init();
      SimPacketManager.init();
      SimEntityTypes.register();
      SimMenuTypes.register();
      SimNavigationTargets.register();
      BlockPropertiesTooltip.init();
      SimDataComponents.register();
      SimRecipeTypes.register();
      SimulatedCommonEvents.register();
      SimBlockMovementChecks.register();
      SimAssemblyHelper.register();
      SimModCompatibilityService.initLoaded();
      getRegistrate().register();
      SimAdvancements.register();
      SimAdvancementTriggers.register();
      SimConfigService.INSTANCE.server();
      SableEventPlatform.INSTANCE.onPhysicsTick(SimulatedCommonEvents::onPhysicsTick);
      SableEventPlatform.INSTANCE.onPostPhysicsTick(SimulatedCommonEvents::onPostPhysicsTick);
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

   public static SimulatedRegistrate getRegistrate() {
      return (SimulatedRegistrate)REGISTRATE.get();
   }

   public static class_2960 path(String path) {
      return class_2960.method_43902("simulated", path);
   }
}
