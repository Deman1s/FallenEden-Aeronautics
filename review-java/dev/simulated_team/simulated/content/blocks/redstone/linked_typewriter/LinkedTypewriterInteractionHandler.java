package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter;

import com.simibubi.create.content.redstone.link.RedstoneLinkNetworkHandler.Frequency;
import com.simibubi.create.content.redstone.link.controller.LinkedControllerItem;
import com.simibubi.create.foundation.transfer.item.ItemStackHandler;
import com.simibubi.create.foundation.utility.ControlsUtil;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.mixin.accessor.KeyMappingsAccessor;
import dev.simulated_team.simulated.network.packets.linked_typewriter.TypewriterDisconnectUser;
import dev.simulated_team.simulated.network.packets.linked_typewriter.TypewriterKeyInteractionPacket;
import dev.simulated_team.simulated.network.packets.linked_typewriter.TypewriterKeySavePacket;
import foundry.veil.api.network.VeilPacketManager;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Vector;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_5819;
import net.minecraft.class_746;
import net.minecraft.class_8710;

public class LinkedTypewriterInteractionHandler {
   private static final Vector<Integer> renderPressed = new Vector<>();
   private static final Int2IntMap presetKeys = new Int2IntOpenHashMap();
   private static WeakReference<LinkedTypewriterBlockEntity> TYPEWRITER = new WeakReference<>(null);
   private static LinkedTypewriterInteractionHandler.Mode MODE = LinkedTypewriterInteractionHandler.Mode.IDLE;

   public static void associateTypewriter(LinkedTypewriterBlockEntity be) {
      if (be == null) {
         MODE = LinkedTypewriterInteractionHandler.Mode.IDLE;
         stopInteraction();
      } else {
         MODE = LinkedTypewriterInteractionHandler.Mode.ACTIVE;
      }

      TYPEWRITER = new WeakReference<>(be);
   }

   public static void tick() {
      LinkedTypewriterRenderer.tick();
      if (getMode() == LinkedTypewriterInteractionHandler.Mode.BINDING_FROM_ITEM) {
         LinkedTypewriterItemBindHandler.tick();
      }

      LinkedTypewriterBlockEntity be = TYPEWRITER.get();
      if (be != null) {
         if (getMode() == LinkedTypewriterInteractionHandler.Mode.ACTIVE
            && !LinkedTypewriterBlockEntity.playerInRange(class_310.method_1551().field_1724, be.method_10997(), be.method_11016())) {
            VeilPacketManager.server().sendPacket(new class_8710[]{new TypewriterDisconnectUser(be.method_11016())});
            associateTypewriter(null);
         }

         if (getMode() != LinkedTypewriterInteractionHandler.Mode.SCREEN_BINDING && class_310.method_1551().field_1755 != null && !be.method_11015()) {
            VeilPacketManager.server().sendPacket(new class_8710[]{new TypewriterDisconnectUser(be.method_11016())});
            associateTypewriter(null);
         }
      }
   }

   private static void stopInteraction() {
      LinkedTypewriterRenderer.resetKeys();
      renderPressed.clear();
   }

   public static void onKeyPress(int key, int scanCode, int action, int modifiers) {
      class_310 minecraft = class_310.method_1551();
      if (minecraft.field_1724 != null) {
         LinkedTypewriterBlockEntity be = TYPEWRITER.get();
         if (getMode() == LinkedTypewriterInteractionHandler.Mode.BINDING_FROM_ITEM) {
            LinkedTypewriterItemBindHandler.keyPress(key, scanCode, action, modifiers);
         } else if (getMode() != LinkedTypewriterInteractionHandler.Mode.SCREEN_BINDING) {
            if (be != null && !be.method_11015()) {
               LinkedTypewriterEntries.KeyboardEntry frequency = be.getTypewriterEntries().getEntry(key);
               if (key == 256) {
                  be.disconnectUser();
                  VeilPacketManager.server().sendPacket(new class_8710[]{new TypewriterDisconnectUser(be.method_11016())});
                  minecraft.method_1507(null);
               }

               if (frequency != null) {
                  preventPress(key, scanCode);
                  if (action != 2) {
                     VeilPacketManager.server().sendPacket(new class_8710[]{new TypewriterKeyInteractionPacket(be.method_11016(), key, scanCode, action)});
                  }

                  class_746 player = minecraft.field_1724;
                  if (action == 1) {
                     SimSoundEvents.LINKED_TYPEWRITER_TAP.playAt(player.method_37908(), player.method_24515(), 1.0F, 1.0F, true);
                     checkKeyCodeAndSetPressed(key, true);
                  } else if (action == 0) {
                     SimSoundEvents.LINKED_TYPEWRITER_UNTAP.playAt(player.method_37908(), player.method_24515(), 1.0F, 1.0F, true);
                     checkKeyCodeAndSetPressed(key, false);
                  }
               }

               for (class_304 control : ControlsUtil.getControls()) {
                  if (control.method_1417(key, scanCode)) {
                     control.method_1436();
                     control.method_23481(false);
                     break;
                  }
               }
            } else {
               MODE = LinkedTypewriterInteractionHandler.Mode.IDLE;
               stopInteraction();
            }
         }
      }
   }

   public static void preventPress(int key, int scanCode) {
      for (class_304 mapping : class_310.method_1551().field_1690.field_1839) {
         if (mapping.method_1417(key, scanCode)) {
            mapping.method_1436();
            mapping.method_23481(false);
            break;
         }
      }
   }

   private static void checkKeyCodeAndSetPressed(int keycode, boolean pressed) {
      int indexPressed;
      if (presetKeys.containsKey(keycode)) {
         indexPressed = presetKeys.get(keycode);
      } else {
         class_5819 random = class_5819.method_43049(keycode);
         indexPressed = random.method_43048(13);
      }

      if (pressed) {
         renderPressed.addElement(indexPressed);
      } else {
         renderPressed.removeElement(indexPressed);
      }
   }

   public static LinkedTypewriterInteractionHandler.Mode getMode() {
      return MODE;
   }

   public static void setMode(LinkedTypewriterInteractionHandler.Mode newMode) {
      MODE = newMode;
   }

   public static Vector<Integer> getPressedKeys() {
      return renderPressed;
   }

   public static void sendLinkedControllerData(class_1937 level, class_2338 blockPos, class_1799 item) {
      class_2586 blockEntity = level.method_8321(blockPos);
      if (blockEntity instanceof LinkedTypewriterBlockEntity) {
         ItemStackHandler frequencyItems = LinkedControllerItem.getFrequencyItems(item);
         List<class_1799> linkedControllerItems = new ObjectArrayList(12);

         for (int i = 0; i < 12; i++) {
            linkedControllerItems.add(i < frequencyItems.getSlots() ? frequencyItems.getStackInSlot(i) : class_1799.field_8037);
         }

         Int2ObjectMap<LinkedTypewriterEntries.KeyboardEntry> newKeyBindings = new Int2ObjectOpenHashMap();
         int controlIndex = 0;

         for (class_304 mapping : ControlsUtil.getControls()) {
            int control = ((KeyMappingsAccessor)mapping).falleneden$getBoundKey().method_1444();
            class_1799 first = linkedControllerItems.get(2 * controlIndex);
            class_1799 second = linkedControllerItems.get(2 * controlIndex + 1);
            newKeyBindings.put(control, new LinkedTypewriterEntries.KeyboardEntry(Frequency.of(first), Frequency.of(second), control, blockPos));
            controlIndex++;
         }

         VeilPacketManager.server().sendPacket(new class_8710[]{new TypewriterKeySavePacket(newKeyBindings, blockPos, false)});
      }
   }

   static {
      presetKeys.put(81, 0);
      presetKeys.put(87, 1);
      presetKeys.put(69, 2);
      presetKeys.put(65, 6);
      presetKeys.put(83, 7);
      presetKeys.put(68, 8);
      presetKeys.put(265, 4);
      presetKeys.put(263, 10);
      presetKeys.put(264, 11);
      presetKeys.put(262, 12);
      presetKeys.put(32, 13);
      presetKeys.put(48, 12);
      presetKeys.put(320, 12);

      for (int i = 0; i < 9; i++) {
         presetKeys.put(49 + i, i);
         presetKeys.put(321 + i, i);
      }
   }

   public static enum Mode {
      IDLE,
      ACTIVE,
      BIND,
      SCREEN_BINDING,
      BINDING_FROM_ITEM;
   }
}
