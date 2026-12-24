package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DataResult.Error;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.simibubi.create.Create;
import com.simibubi.create.content.redstone.link.IRedstoneLinkable;
import com.simibubi.create.content.redstone.link.RedstoneLinkNetworkHandler.Frequency;
import dev.simulated_team.simulated.Simulated;
import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import net.createmod.catnip.data.Couple;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2499;
import net.minecraft.class_2509;
import net.minecraft.class_2520;
import net.minecraft.class_6903;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class LinkedTypewriterEntries {
   private final Int2ObjectLinkedOpenHashMap<LinkedTypewriterEntries.KeyboardEntry> keyMap = new Int2ObjectLinkedOpenHashMap();
   private final Set<LinkedTypewriterEntries.KeyboardEntry> newlyActivatedKeyboardEntries = new HashSet<>();
   private final Set<LinkedTypewriterEntries.KeyboardEntry> newlyDeactivatedKeyboardEntries = new HashSet<>();

   public static LinkedTypewriterEntries readKeys(class_7874 registryAccess, class_2499 tags, class_2338 pos) {
      LinkedTypewriterEntries keys = new LinkedTypewriterEntries();

      for (class_2520 tag : tags) {
         class_6903<class_2520> ops = registryAccess.method_57093(class_2509.field_11560);
         DataResult<Pair<LinkedTypewriterEntries.KeyboardEntry, class_2520>> result = LinkedTypewriterEntries.KeyboardEntry.CODEC.decode(ops, tag);
         if (result.isError()) {
            Simulated.LOGGER.error(((Error)result.error().get()).message());
         } else {
            LinkedTypewriterEntries.KeyboardEntry entry = (LinkedTypewriterEntries.KeyboardEntry)((Pair)result.getOrThrow()).getFirst();
            entry.setLocation(pos);
            keys.setKey(entry.glfwKeyCode, entry);
         }
      }

      return keys;
   }

   public void updateNetworks(class_1937 level) {
      if (!level.field_9236) {
         for (LinkedTypewriterEntries.KeyboardEntry keyboardEntry : this.newlyActivatedKeyboardEntries) {
            Create.REDSTONE_LINK_NETWORK_HANDLER.addToNetwork(level, keyboardEntry);
         }

         this.newlyActivatedKeyboardEntries.clear();

         for (LinkedTypewriterEntries.KeyboardEntry keyboardEntry : this.newlyDeactivatedKeyboardEntries) {
            Create.REDSTONE_LINK_NETWORK_HANDLER.removeFromNetwork(level, keyboardEntry);
         }

         this.newlyDeactivatedKeyboardEntries.clear();
      }
   }

   public void activateKey(int index, LinkedTypewriterBlockEntity lbe) {
      LinkedTypewriterEntries.KeyboardEntry frequency = this.getEntry(index);
      if (frequency != null) {
         frequency.activate();
         this.newlyActivatedKeyboardEntries.add(frequency);
      }
   }

   public void deactivateKey(int index) {
      LinkedTypewriterEntries.KeyboardEntry frequency = this.getEntry(index);
      if (frequency != null) {
         frequency.deactivate();
         this.newlyDeactivatedKeyboardEntries.add(frequency);
      }
   }

   public void deactivateAll() {
      this.keyMap.forEach((index, key) -> {
         if (key.isAlive()) {
            this.newlyDeactivatedKeyboardEntries.add(key);
         }

         key.deactivate();
      });
   }

   public void setKey(int index, @Nullable LinkedTypewriterEntries.KeyboardEntry keyboardEntry) {
      if (keyboardEntry == null) {
         this.keyMap.remove(index);
      } else {
         if (this.keyMap.containsKey(index)) {
            ((LinkedTypewriterEntries.KeyboardEntry)this.keyMap.get(index)).deactivate();
         }

         this.keyMap.put(index, keyboardEntry);
      }
   }

   public LinkedTypewriterEntries.KeyboardEntry getEntry(int key) {
      return (LinkedTypewriterEntries.KeyboardEntry)this.keyMap.get(key);
   }

   public void clearAll() {
      this.deactivateAll();
      this.keyMap.clear();
      this.newlyDeactivatedKeyboardEntries.clear();
      this.newlyActivatedKeyboardEntries.clear();
   }

   public void addAll(Map<Integer, LinkedTypewriterEntries.KeyboardEntry> newMap) {
      this.keyMap.putAll(newMap);
   }

   public class_2499 saveKeys(class_7874 registryAccess) {
      class_2499 tags = new class_2499();
      if (this.keyMap.isEmpty()) {
         return tags;
      } else {
         ObjectBidirectionalIterator var3 = this.keyMap.entrySet().iterator();

         while (var3.hasNext()) {
            Entry<Integer, LinkedTypewriterEntries.KeyboardEntry> set = (Entry<Integer, LinkedTypewriterEntries.KeyboardEntry>)var3.next();
            class_6903<class_2520> ops = registryAccess.method_57093(class_2509.field_11560);
            DataResult<class_2520> result = LinkedTypewriterEntries.KeyboardEntry.CODEC.encodeStart(ops, set.getValue());
            if (result.isError()) {
               Simulated.LOGGER.error(((Error)result.error().get()).message());
            } else {
               tags.add((class_2520)result.getOrThrow());
            }
         }

         return tags;
      }
   }

   public List<LinkedTypewriterEntries.KeyboardEntry> getEntries() {
      return List.copyOf(this.keyMap.sequencedValues());
   }

   public int getSize() {
      return this.keyMap.size();
   }

   public Map<Integer, LinkedTypewriterEntries.KeyboardEntry> getKeyMap() {
      return this.keyMap;
   }

   public static class KeyboardEntry implements IRedstoneLinkable {
      public static final Codec<LinkedTypewriterEntries.KeyboardEntry> CODEC = RecordCodecBuilder.create(
         instance -> instance.group(
               class_1799.field_49266.fieldOf("FirstItem").forGetter(LinkedTypewriterEntries.KeyboardEntry::getFirstAsItemStack),
               class_1799.field_49266.fieldOf("SecondItem").forGetter(LinkedTypewriterEntries.KeyboardEntry::getSecondAsItemStack),
               Codec.INT.fieldOf("GLFWKey").forGetter(LinkedTypewriterEntries.KeyboardEntry::getGLFWKeyCode)
            )
            .apply(instance, LinkedTypewriterEntries.KeyboardEntry::createFromCodec)
      );
      public static final class_9139<class_9129, LinkedTypewriterEntries.KeyboardEntry> STREAM_CODEC = class_9139.method_56436(
         class_1799.field_49268,
         LinkedTypewriterEntries.KeyboardEntry::getFirstAsItemStack,
         class_1799.field_49268,
         LinkedTypewriterEntries.KeyboardEntry::getSecondAsItemStack,
         class_9135.field_49675,
         LinkedTypewriterEntries.KeyboardEntry::getGLFWKeyCode,
         LinkedTypewriterEntries.KeyboardEntry::createFromCodec
      );
      public final int glfwKeyCode;
      private final Frequency first;
      private final Frequency second;
      private boolean currentlyActive;
      private class_2338 pos;

      public KeyboardEntry(Frequency first, Frequency second, int constant, class_2338 pos) {
         if (first == null) {
            first = Frequency.EMPTY;
         }

         if (second == null) {
            second = Frequency.EMPTY;
         }

         this.first = first;
         this.second = second;
         this.currentlyActive = false;
         this.pos = pos;
         this.glfwKeyCode = constant;
      }

      private KeyboardEntry(Frequency first, Frequency second, int constant) {
         this(first, second, constant, null);
      }

      public static LinkedTypewriterEntries.KeyboardEntry createFromCodec(class_1799 first, class_1799 second, int glfwKey) {
         Frequency firstFreq = Frequency.of(first);
         Frequency secondFreq = Frequency.of(second);
         return new LinkedTypewriterEntries.KeyboardEntry(firstFreq, secondFreq, glfwKey);
      }

      private static Optional<class_1792> mapItem(class_1792 item) {
         return item == class_1802.field_8162 ? Optional.empty() : Optional.of(item);
      }

      @NotNull
      private static class_1792 mapOptional(Optional<class_1792> optional) {
         return optional.orElse(class_1802.field_8162);
      }

      public void activate() {
         this.currentlyActive = true;
      }

      public void deactivate() {
         this.currentlyActive = false;
      }

      public Couple<Frequency> getAsCouple() {
         return Couple.create(this.first, this.second);
      }

      public int getGLFWKeyCode() {
         return this.glfwKeyCode;
      }

      public Frequency getFirst() {
         return this.first;
      }

      public class_1799 getFirstAsItemStack() {
         return this.getFirst().getStack();
      }

      private class_1792 getFirstItem() {
         return this.getFirstAsItemStack().method_7909();
      }

      public Frequency getSecond() {
         return this.second;
      }

      public class_1799 getSecondAsItemStack() {
         return this.getSecond().getStack();
      }

      private class_1792 getSecondItem() {
         return this.getSecondAsItemStack().method_7909();
      }

      public int getTransmittedStrength() {
         return this.isAlive() ? 15 : 0;
      }

      public void setReceivedStrength(int i) {
      }

      public boolean isListening() {
         return false;
      }

      public boolean isAlive() {
         return this.currentlyActive;
      }

      public Couple<Frequency> getNetworkKey() {
         return this.getAsCouple();
      }

      public class_2338 getLocation() {
         return this.pos;
      }

      public void setLocation(class_2338 newPos) {
         this.pos = newPos;
      }
   }
}
