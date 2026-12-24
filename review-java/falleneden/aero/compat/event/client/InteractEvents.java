package falleneden.aero.compat.event.client;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_239;
import net.minecraft.class_310;

public class InteractEvents {
   public static final Event<InteractEvents.Use> USE = EventFactory.createArrayBacked(InteractEvents.Use.class, callbacks -> (mc, hit, hand) -> {
      for (InteractEvents.Use callback : callbacks) {
         class_1269 result = callback.onUse(mc, hit, hand);
         if (result != class_1269.field_5811) {
            return result;
         }
      }

      return class_1269.field_5811;
   });
   public static final Event<InteractEvents.Attack> ATTACK = EventFactory.createArrayBacked(InteractEvents.Attack.class, callbacks -> (mc, hit) -> {
      for (InteractEvents.Attack callback : callbacks) {
         class_1269 result = callback.onAttack(mc, hit);
         if (result != class_1269.field_5811) {
            return result;
         }
      }

      return class_1269.field_5811;
   });
   public static final Event<InteractEvents.Pick> PICK = EventFactory.createArrayBacked(InteractEvents.Pick.class, callbacks -> (mc, hit) -> {
      for (InteractEvents.Pick callback : callbacks) {
         if (callback.onPick(mc, hit)) {
            return true;
         }
      }

      return false;
   });

   public interface Attack {
      class_1269 onAttack(class_310 var1, class_239 var2);
   }

   public interface Pick {
      boolean onPick(class_310 var1, class_239 var2);
   }

   public interface Use {
      class_1269 onUse(class_310 var1, class_239 var2, class_1268 var3);
   }
}
