package dev.simulated_team.simulated.index;

import com.tterrag.registrate.builders.MenuBuilder.ForgeMenuFactory;
import com.tterrag.registrate.builders.MenuBuilder.ScreenFactory;
import com.tterrag.registrate.util.entry.MenuEntry;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.LinkedTypewriterMenuCommon;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.LinkedTypewriterScreen;
import dev.simulated_team.simulated.service.SimMenuService;
import net.minecraft.class_1703;
import net.minecraft.class_3936;
import net.minecraft.class_437;

public class SimMenuTypes {
   public static final MenuEntry<LinkedTypewriterMenuCommon> LINKED_TYPEWRITER = register(
      "linked_typewriter", SimMenuService.INSTANCE::getLoaderLinkedTypewriter, () -> LinkedTypewriterScreen::new
   );

   private static <C extends class_1703, S extends class_437 & class_3936<C>> MenuEntry<C> register(
      String name, ForgeMenuFactory<C> factory, NonNullSupplier<ScreenFactory<C, S>> screenFactory
   ) {
      return Simulated.getRegistrate().menu(name, factory, screenFactory).register();
   }

   public static void register() {
   }
}
