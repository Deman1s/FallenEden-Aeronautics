package dev.simulated_team.simulated.content.blocks.nameplate;

import com.simibubi.create.content.equipment.clipboard.ClipboardCloneable;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.index.SimStats;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import java.util.Objects;
import net.minecraft.class_1657;
import net.minecraft.class_1767;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2512;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_5253.class_5254;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.Nullable;

public class NameplateBlockEntity extends SmartBlockEntity implements ClipboardCloneable {
   protected boolean glowing;
   protected boolean waxed;
   private class_1767 textColor = class_1767.field_7963;
   private String name;
   private SubLevel connectedSubLevel;
   private class_2338 controllerPos;
   private class_2338 supportingPos = null;
   private boolean controller = false;
   private int controllerWidth = -1;

   public NameplateBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.name = null;
      this.controllerPos = pos;
   }

   private static boolean checkNameplate(class_1767 color, class_2350 facing, class_2680 state) {
      return state.method_26204() instanceof NameplateBlock npb && npb.getColor() == color && state.method_11654(NameplateBlock.field_11177) == facing;
   }

   public static boolean canPlayerReach(NameplateBlockEntity be, class_1657 player) {
      return getClosestDistance(be, player.method_33571()) < player.method_55754() + 4.0;
   }

   public void initialize() {
      super.initialize();
      class_1767 color = this.getColor();
      class_2350 facing = (class_2350)this.method_11010().method_11654(NameplateBlock.field_11177);
      this.checkAndUpdateController(color, facing);
      this.connectedSubLevel = Sable.HELPER.getContaining(this);
      if (this.connectedSubLevel != null && this.allowsEditing()) {
         this.name = this.connectedSubLevel.getName();
      }
   }

   public void tick() {
      super.tick();
      if (!this.field_11863.field_9236) {
         class_1767 color = this.getColor();
         class_2350 facing = (class_2350)this.method_11010().method_11654(NameplateBlock.field_11177);
         if (this.controller && (this.controllerWidth == -1 || this.controllerWidth == 0)) {
            this.updateNameplates(color, facing);
         }
      }
   }

   public void lazyTick() {
      super.lazyTick();
      if (!this.field_11863.field_9236
         && this.controller
         && this.allowsEditing()
         && this.connectedSubLevel != null
         && !Objects.equals(this.connectedSubLevel.getName(), this.name)) {
         this.setName(this.connectedSubLevel.getName(), true, null);
      }
   }

   public void checkAndUpdateController(class_1767 color, class_2350 facing) {
      class_2338 leftPos = this.method_11016().method_10081(facing.method_35833(class_2351.field_11052).method_10163());
      boolean wasController = this.controller;
      class_2680 leftState = this.method_10997().method_8320(leftPos);
      this.controller = !(
         leftState.method_26204() instanceof NameplateBlock npb && npb.getColor() == color && leftState.method_11654(NameplateBlock.field_11177) == facing
      );
      if (wasController && !this.controller && checkNameplate(color, facing, leftState)) {
         NameplateBlockEntity leftBE = (NameplateBlockEntity)this.method_10997().method_8321(leftPos);
         this.moveController(leftBE);
         leftBE.checkAndUpdateController(color, facing);
      }

      if (this.controller) {
         this.controllerPos = this.method_11016();
         this.updateNameplates(color, facing);
         this.invalidateRenderBoundingBox();
      }

      this.notifyUpdate();
   }

   public void updateNameplates(class_1767 color, class_2350 facing) {
      int preControllerWidth = this.controllerWidth;
      this.controllerWidth = 1;

      for (class_2339 p = this.method_11016().method_25503();
         checkNameplate(color, facing, this.field_11863.method_8320(p.method_25505(p, facing.method_35834(class_2351.field_11052))));
         this.controllerWidth++
      ) {
         this.transferData((NameplateBlockEntity)this.method_10997().method_8321(p));
      }

      this.invalidateRenderBoundingBox();
      if (this.controllerWidth != preControllerWidth) {
         this.notifyUpdate();
      }
   }

   private void transferData(NameplateBlockEntity namePlate) {
      namePlate.resetData();
      namePlate.controllerPos = this.controllerPos;
      namePlate.name = this.getName();
      namePlate.textColor = this.textColor;
      namePlate.glowing = this.glowing;
      namePlate.invalidateRenderBoundingBox();
      namePlate.sendData();
   }

   private void moveController(NameplateBlockEntity other) {
      other.controller = true;
      other.glowing = this.glowing;
      other.setName(this.getName(), false, null);
      other.setTextColor(this.textColor, false);
      this.resetData();
   }

   public static double getClosestDistance(NameplateBlockEntity nbe, class_243 point) {
      if (!nbe.controller) {
         return getClosestDistance(nbe.findController(), point);
      } else {
         class_2382 dir = ((class_2350)nbe.method_11010().method_11654(NameplateBlock.field_11177)).method_10160().method_10163();
         class_243 A = nbe.method_11016().method_46558();
         class_243 B = A.method_1031(
            dir.method_10263() * nbe.controllerWidth, dir.method_10264() * nbe.controllerWidth, dir.method_10260() * nbe.controllerWidth
         );
         SubLevel subLevel = Sable.HELPER.getContaining(nbe);
         if (subLevel != null) {
            A = subLevel.logicalPose().transformPosition(A);
            B = subLevel.logicalPose().transformPosition(B);
         }

         class_243 v = B.method_1020(A);
         class_243 u = A.method_1020(point);
         double t = Math.clamp(-v.method_1026(u) / v.method_1026(v), 0.0, 1.0);
         class_243 closest = A.method_1019(v.method_1021(t));
         return point.method_1022(closest);
      }
   }

   public boolean allowsEditing() {
      return !this.waxed;
   }

   private void resetData() {
      this.controller = false;
      this.name = null;
      this.glowing = false;
      this.controllerWidth = -1;
   }

   private class_1767 getColor() {
      return ((NameplateBlock)this.method_11010().method_26204()).getColor();
   }

   public class_1767 getTextColor() {
      return this.textColor;
   }

   public void setTextColor(class_1767 textColor, boolean updateNameplates) {
      if (this.controller) {
         this.textColor = textColor;
         if (updateNameplates) {
            this.updateNameplates(this.getColor(), (class_2350)this.method_11010().method_11654(NameplateBlock.field_11177));
         }
      }
   }

   public int getDarkColor(class_1767 textColor) {
      int i = textColor.method_16357();
      if (i == class_1767.field_7963.method_16357() && this.glowing) {
         return -988212;
      } else {
         double d = 0.4;
         int j = (int)(class_5254.method_27765(i) * 0.4);
         int k = (int)(class_5254.method_27766(i) * 0.4);
         int l = (int)(class_5254.method_27767(i) * 0.4);
         return class_5254.method_27764(0, j, k, l);
      }
   }

   public NameplateBlockEntity findController() {
      if (!this.controller) {
         if (this.method_10997().method_8321(this.controllerPos) instanceof NameplateBlockEntity nbe) {
            nbe.controller = true;
            return nbe;
         }

         this.controller = true;
      }

      return this;
   }

   public boolean isController() {
      return this.method_11016().equals(this.controllerPos);
   }

   public int getControllerWidth() {
      return this.controllerWidth;
   }

   public String getName() {
      if (this.connectedSubLevel != null && this.connectedSubLevel.getName() != null && this.allowsEditing()) {
         return this.connectedSubLevel.getName();
      } else {
         return this.name == null ? "" : this.name;
      }
   }

   public void setName(String name, boolean updateNameplates, @Nullable class_1657 player) {
      this.name = name;
      if (this.connectedSubLevel != null && !this.waxed && !Objects.equals(this.connectedSubLevel.getName(), name)) {
         this.connectedSubLevel.setName(name);
         if (player != null) {
            SimStats.SIMULATED_CONTRAPTIONS_NAMED.awardTo(player);
            SimAdvancements.I_DECLARE_THEE.awardTo(player);
         }
      }

      if (updateNameplates) {
         this.updateNameplates(this.getColor(), (class_2350)this.method_11010().method_11654(NameplateBlock.field_11177));
         this.sendData();
      }
   }

   public static boolean hasSupport(NameplateBlockEntity nbe) {
      if (!nbe.controller) {
         return hasSupport(nbe.findController());
      } else {
         class_2350 facing = (class_2350)nbe.method_11010().method_11654(NameplateBlock.field_11177);
         if (nbe.supportingPos != null) {
            if (nbe.field_11863.method_8320(nbe.supportingPos).method_27852(nbe.method_11010().method_26204())
               && NameplateBlock.hasBackSupport(facing, nbe.field_11863, nbe.supportingPos)) {
               return true;
            }

            nbe.supportingPos = null;
         }

         class_2350 next = facing.method_10160();
         class_2339 pos = new class_2339();
         pos.method_10101(nbe.method_11016());

         for (int i = 0; i < nbe.controllerWidth; i++) {
            if (NameplateBlock.hasBackSupport(facing, nbe.field_11863, pos)) {
               nbe.supportingPos = pos.method_10062();
               break;
            }

            pos.method_10098(next);
         }

         return nbe.supportingPos != null;
      }
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.write(tag, registries, clientPacket);
      tag.method_10569("TextColor", this.textColor.method_7789());
      tag.method_10556("Glow", this.glowing);
      tag.method_10556("Waxed", this.waxed);
      if (this.name != null) {
         tag.method_10582("Name", this.name);
      }

      if (this.controller) {
         tag.method_10569("Width", this.controllerWidth);
      } else {
         tag.method_10566("ControllerPos", class_2512.method_10692(this.controllerPos));
      }
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.read(tag, registries, clientPacket);
      this.textColor = class_1767.method_7791(tag.method_10550("TextColor"));
      this.glowing = tag.method_10577("Glow");
      this.waxed = tag.method_10577("Waxed");
      if (tag.method_10545("Name")) {
         this.name = tag.method_10558("Name");
      }

      if (tag.method_10545("ControllerPos")) {
         this.controller = false;
         this.controllerPos = (class_2338)class_2512.method_10691(tag, "ControllerPos").get();
      } else {
         this.controller = true;
         this.controllerPos = this.method_11016();
         this.controllerWidth = tag.method_10550("Width");
      }

      if (clientPacket) {
         this.invalidateRenderBoundingBox();
      }
   }

   protected class_238 createRenderBoundingBox() {
      if (!this.controller) {
         return new class_238(this.method_11016());
      } else {
         class_2350 facing = (class_2350)this.method_11010().method_11654(NameplateBlock.field_11177);
         class_2382 off = facing.method_35834(class_2351.field_11052).method_10163();
         return class_238.method_54784(this.method_11016(), this.method_11016().method_10081(off.method_35862(this.controllerWidth - 1)));
      }
   }

   public String getClipboardKey() {
      return "Name";
   }

   public boolean writeToClipboard(class_2487 tag, class_2350 var3) {
      NameplateBlockEntity controller = this.findController();
      tag.method_10582("StoredName", controller.getName());
      tag.method_10569("TextColor", controller.textColor.method_7789());
      return true;
   }

   public boolean readFromClipboard(class_2487 tag, class_1657 player, class_2350 var4, boolean simulate) {
      NameplateBlockEntity controller = this.findController();
      if (!controller.allowsEditing()) {
         return false;
      } else if (!tag.method_10545("StoredName")) {
         return false;
      } else if (simulate) {
         return true;
      } else {
         controller.setName(tag.method_10558("StoredName"), true, player);
         controller.textColor = class_1767.method_7791(tag.method_10550("TextColor"));
         this.sendData();
         return true;
      }
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
   }
}
