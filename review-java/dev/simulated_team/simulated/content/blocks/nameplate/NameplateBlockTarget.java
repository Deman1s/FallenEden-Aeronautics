package dev.simulated_team.simulated.content.blocks.nameplate;

import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;
import com.simibubi.create.foundation.utility.CreateLang;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.api.ConditionalDisplayTarget;
import dev.simulated_team.simulated.data.SimLang;
import falleneden.aero.RegistryBridge;
import java.util.List;
import net.createmod.catnip.theme.Color;
import net.minecraft.class_2561;
import net.minecraft.class_5250;

public class NameplateBlockTarget extends ConditionalDisplayTarget {
   public static final NameplateBlockTarget NAMEPLATE = register();

   private static NameplateBlockTarget register() {
      NameplateBlockTarget target = new NameplateBlockTarget();
      RegistryBridge.register(Simulated.path("nameplate"), target);
      return target;
   }

   @Override
   public boolean allowsWriting(DisplayLinkContext context) {
      return context.getTargetBlockEntity() instanceof NameplateBlockEntity nbe && nbe.waxed;
   }

   @Override
   public class_2561 getErrorMessage(DisplayLinkContext context) {
      return SimLang.translate("nameplate.target.unwaxed").color(Color.RED).component();
   }

   public void acceptText(int line, List<class_5250> text, DisplayLinkContext context) {
      if (context.getTargetBlockEntity() instanceof NameplateBlockEntity nbe && nbe.waxed) {
         nbe.setName(text.get(0).getString(), true, null);
      }
   }

   public DisplayTargetStats provideStats(DisplayLinkContext context) {
      return new DisplayTargetStats(1, 0, this);
   }

   public class_2561 getLineOptionText(int line) {
      return CreateLang.translateDirect("display_target.single_line", new Object[0]);
   }
}
