package dev.simulated_team.simulated.service;

import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterBlockEntity;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.LinkedTypewriterMenuCommon;
import java.util.function.Consumer;
import net.minecraft.class_1661;
import net.minecraft.class_3222;
import net.minecraft.class_3908;
import net.minecraft.class_3917;
import net.minecraft.class_9129;

public interface SimMenuService {
   SimMenuService INSTANCE = ServiceUtil.load(SimMenuService.class);

   <T extends LinkedTypewriterMenuCommon> T getLoaderLinkedTypewriter(class_3917<?> var1, int var2, class_1661 var3, class_9129 var4);

   <T extends LinkedTypewriterMenuCommon> T getLoaderLinkedTypewriter(class_3917<?> var1, int var2, class_1661 var3, LinkedTypewriterBlockEntity var4);

   void openScreen(class_3222 var1, class_3908 var2, Consumer<class_9129> var3);
}
