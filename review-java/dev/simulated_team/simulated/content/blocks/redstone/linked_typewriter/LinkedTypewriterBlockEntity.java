package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter;

import com.simibubi.create.AllSoundEvents;
import com.simibubi.create.content.equipment.clipboard.ClipboardCloneable;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.ryanhcode.sable.Sable;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.LinkedTypewriterMenuCommon;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.mixin_interface.PlayerTypewriterExtension;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3419;
import net.minecraft.class_3908;
import net.minecraft.class_5134;
import net.minecraft.class_9334;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.Nullable;

public class LinkedTypewriterBlockEntity extends SmartBlockEntity implements class_3908, ClipboardCloneable {
   private LinkedTypewriterEntries entryMap;
   private final List<Integer> pressedKeys = new ArrayList<>();
   private UUID currentUser;
   private String typedEntry = "";
   public boolean powered;

   public LinkedTypewriterBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.entryMap = new LinkedTypewriterEntries();
   }

   public void addBehaviours(List<BlockEntityBehaviour> list) {
   }

   public void tick() {
      super.tick();

      assert this.field_11863 != null;

      this.entryMap.updateNetworks(this.field_11863);
      if (!this.field_11863.field_9236) {
         if ((Boolean)this.method_11010().method_11654(LinkedTypewriterBlock.POWERED) != this.powered) {
            this.field_11863.method_8501(this.method_11016(), (class_2680)this.method_11010().method_11657(LinkedTypewriterBlock.POWERED, this.powered));
         }

         if (this.currentUser != null) {
            class_1657 currentPlayer = this.field_11863.method_18470(this.currentUser);
            if (currentPlayer == null || !playerInRange(currentPlayer, this.field_11863, this.method_11016())) {
               this.disconnectUser();
            }
         }
      }
   }

   public static boolean playerInRange(class_1657 player, class_1937 world, class_2338 pos) {
      double range = player.method_5996(class_5134.field_47758).method_6194();
      return Sable.HELPER
            .distanceSquaredWithSubLevels(world, player.method_33571(), pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5)
         < range * range;
   }

   public LinkedTypewriterEntries getTypewriterEntries() {
      return this.entryMap;
   }

   public boolean checkAndStartUsing(UUID userID) {
      if (this.currentUser == null) {
         class_1657 player = this.field_11863.method_18470(userID);
         if (player != null) {
            PlayerTypewriterExtension playerEx = (PlayerTypewriterExtension)player;
            this.currentUser = userID;
            class_2338 previousTypewriter = playerEx.simulated$getCurrentTypewriter();
            if (previousTypewriter != null && this.field_11863.method_8321(previousTypewriter) instanceof LinkedTypewriterBlockEntity nbe && nbe != this) {
               nbe.disconnectUser();
            }

            this.powered = true;
            playerEx.simulated$setCurrentTypewriter(this.method_11016());
            if (this.field_11863.field_9236) {
               LinkedTypewriterInteractionHandler.associateTypewriter(this);
            } else {
               this.field_11863
                  .method_8396(
                     null,
                     this.field_11867,
                     AllSoundEvents.CONTROLLER_PUT.getMainEvent(),
                     class_3419.field_15245,
                     1.0F,
                     0.95F + 0.1F * this.field_11863.method_8409().method_43057()
                  );
               this.sendConnectMessage(player);
            }

            return true;
         }
      }

      return false;
   }

   public void sendConnectMessage(class_1657 player) {
      class_2561 customName = (class_2561)this.method_58693().method_57830(class_9334.field_49631, SimLang.translate("linked_typewriter.title").component());
      player.method_7353(SimLang.translate("linked_typewriter.start_controlling", customName.getString()).component(), true);
   }

   public void sendDisconnectMessage(class_1657 player) {
      class_2561 customName = (class_2561)this.method_58693().method_57830(class_9334.field_49631, SimLang.translate("linked_typewriter.title").component());
      player.method_7353(SimLang.translate("linked_typewriter.stop_controlling", customName.getString()).component(), true);
   }

   public boolean checkUser(UUID user) {
      return user.equals(this.currentUser);
   }

   public boolean isInUse() {
      return this.currentUser != null;
   }

   public void disconnectUser() {
      if (!this.field_11863.field_9236) {
         this.pressedKeys.clear();
         this.entryMap.deactivateAll();
         this.method_5431();
         this.sendData();
         this.field_11863
            .method_8396(
               null,
               this.field_11867,
               SimSoundEvents.LINKED_TYPEWRITER_DING.event(),
               class_3419.field_15245,
               1.0F,
               0.95F + 0.1F * this.field_11863.method_8409().method_43057()
            );
         class_1657 player = this.field_11863.method_18470(this.currentUser);
         if (player != null) {
            this.sendDisconnectMessage(player);
            ((PlayerTypewriterExtension)player).simulated$setCurrentTypewriter(null);
         }
      } else {
         LinkedTypewriterInteractionHandler.associateTypewriter(null);
      }

      this.powered = false;
      this.currentUser = null;
   }

   public List<Integer> getPressedKeys() {
      return this.pressedKeys;
   }

   public void onKeyInteraction(UUID user, @Nullable LinkedTypewriterEntries.KeyboardEntry toBind, int key, boolean press) {
      if (this.checkUser(user)) {
         if (press && toBind != null) {
            this.entryMap.setKey(key, toBind);
         } else if (press) {
            this.pressKey(key);
         } else {
            this.releaseKey(key);
         }
      }
   }

   public void pressKey(int key) {
      this.pressedKeys.add(key);
      if (key == 259) {
         if (!this.typedEntry.isEmpty()) {
            this.typedEntry = this.typedEntry.substring(0, this.typedEntry.length() - 1);
         }
      } else {
         this.typedEntry = this.typedEntry + (char)key;
      }

      if (this.typedEntry.length() >= 25) {
         this.typedEntry = this.typedEntry.substring(1);
      }

      this.entryMap.activateKey(key, this);
   }

   public void releaseKey(int key) {
      this.pressedKeys.remove(Integer.valueOf(key));
      this.entryMap.deactivateKey(key);
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.write(tag, registries, clientPacket);
      tag.method_10582("typedEntry", this.typedEntry);
      tag.method_10566("Keys", this.entryMap.saveKeys(registries));
      if (this.currentUser != null) {
         tag.method_25927("CurrentUser", this.currentUser);
      }
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.read(tag, registries, clientPacket);
      this.typedEntry = tag.method_10558("typedEntry");
      this.entryMap = LinkedTypewriterEntries.readKeys(registries, tag.method_10554("Keys", 10), this.method_11016());
      if (tag.method_10545("CurrentUser")) {
         this.currentUser = tag.method_25926("CurrentUser");
      } else {
         this.currentUser = null;
      }
   }

   public String getTypedEntry() {
      return this.typedEntry;
   }

   public void invalidate() {
      this.pressedKeys.clear();
      this.entryMap.deactivateAll();
      this.entryMap.updateNetworks(this.field_11863);
      super.invalidate();
   }

   public void destroy() {
      this.pressedKeys.clear();
      this.entryMap.deactivateAll();
      this.entryMap.updateNetworks(this.field_11863);
      super.destroy();
   }

   @Nullable
   public class_1703 createMenu(int id, class_1661 inventory, class_1657 player) {
      return LinkedTypewriterMenuCommon.create(id, inventory, this);
   }

   public class_2561 method_5476() {
      return ((LinkedTypewriterBlock)SimBlocks.LINKED_TYPEWRITER.get()).method_9518();
   }

   public String getClipboardKey() {
      return "TypewriterKeys";
   }

   public boolean writeToClipboard(class_2487 tag, class_2350 side) {
      class_7874 registries = this.field_11863.method_30349();
      tag.method_10566("Keys", this.entryMap.saveKeys(registries));
      return true;
   }

   public boolean readFromClipboard(class_2487 tag, class_1657 player, class_2350 side, boolean simulate) {
      if (simulate) {
         return true;
      } else {
         class_7874 registries = this.field_11863.method_30349();
         this.entryMap = LinkedTypewriterEntries.readKeys(registries, tag.method_10554("Keys", 10), this.method_11016());
         return true;
      }
   }
}
