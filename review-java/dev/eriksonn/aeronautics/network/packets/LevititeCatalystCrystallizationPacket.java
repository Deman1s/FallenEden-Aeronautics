package dev.eriksonn.aeronautics.network.packets;

import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.api.levitite_blend_crystallization.CrystalPropagationContext;
import dev.eriksonn.aeronautics.api.levitite_blend_crystallization.LevititeBlendHelper;
import dev.eriksonn.aeronautics.index.AeroLevititeBlendPropagationContexts;
import dev.eriksonn.aeronautics.index.AeroTags;
import dev.eriksonn.aeronautics.util.CatalyzerHelper;
import foundry.veil.api.network.handler.ServerPacketContext;
import net.createmod.catnip.codecs.stream.CatnipStreamCodecs;
import net.minecraft.class_1268;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_3222;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record LevititeCatalystCrystallizationPacket(class_2338 pos, class_1268 hand) implements class_8710 {
   public static final class_9154<LevititeCatalystCrystallizationPacket> TYPE = new class_9154(Aeronautics.path("levitite_blend_crystallize"));
   public static final class_9139<class_9129, LevititeCatalystCrystallizationPacket> STREAM_CODEC = class_9139.method_56435(
      class_2338.field_48404,
      LevititeCatalystCrystallizationPacket::pos,
      CatnipStreamCodecs.HAND,
      LevititeCatalystCrystallizationPacket::hand,
      LevititeCatalystCrystallizationPacket::new
   );

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(ServerPacketContext context) {
      class_3222 player = context.player();
      if (player != null && context.level() != null) {
         class_1799 item = player.method_5998(this.hand);
         if (CatalyzerHelper.isCatalyzer(item)) {
            if (!item.method_31573(AeroTags.ItemTags.LEVITITE_CATALYZER_NO_CONSUME)) {
               if (item.method_7963()) {
                  item.method_7970(1, player, this.hand == class_1268.field_5808 ? class_1304.field_6173 : class_1304.field_6171);
               } else if (item.method_7946() && !context.player().method_56992()) {
                  item.method_7934(1);
               }
            }

            player.method_6104(this.hand);
            CrystalPropagationContext itemContext = item.method_31573(AeroTags.ItemTags.LEVITITE_SOUL_CATALYZER)
               ? (CrystalPropagationContext)AeroLevititeBlendPropagationContexts.SOUL_CONTEXT.get()
               : (CrystalPropagationContext)AeroLevititeBlendPropagationContexts.STANDARD_CONTEXT.get();
            LevititeBlendHelper.addLevititeBlendTicker(context.level(), this.pos, false, false, itemContext.getContextForSpread(context.level(), this.pos));
         }
      }
   }
}
