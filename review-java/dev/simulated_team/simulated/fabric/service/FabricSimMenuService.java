package dev.simulated_team.simulated.fabric.service;

import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterBlockEntity;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.LinkedTypewriterMenuCommon;
import dev.simulated_team.simulated.content.linked_typewriter.LinkedTypewriterMenuImpl;
import dev.simulated_team.simulated.service.SimMenuService;
import java.util.function.Consumer;
import net.minecraft.class_1661;
import net.minecraft.class_3222;
import net.minecraft.class_3908;
import net.minecraft.class_3917;
import net.minecraft.class_9129;

public class FabricSimMenuService implements SimMenuService {
   @Override
   public <T extends LinkedTypewriterMenuCommon> T getLoaderLinkedTypewriter(class_3917<?> type, int id, class_1661 inventory, class_9129 extraData) {
      return (T)(new LinkedTypewriterMenuImpl(type, id, inventory, extraData));
   }

   @Override
   public <T extends LinkedTypewriterMenuCommon> T getLoaderLinkedTypewriter(class_3917<?> type, int id, class_1661 inventory, LinkedTypewriterBlockEntity be) {
      return (T)(new LinkedTypewriterMenuImpl(type, id, inventory, be));
   }

   @Override
   public void openScreen(class_3222 player, class_3908 provider, Consumer<class_9129> extraData) {
      player.method_17355(provider);
   }
}
