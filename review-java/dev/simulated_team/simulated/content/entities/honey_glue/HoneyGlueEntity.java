package dev.simulated_team.simulated.content.entities.honey_glue;

import com.simibubi.create.api.schematic.requirement.SpecialEntityItemRequirement;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import com.simibubi.create.content.schematics.requirement.ItemRequirement.ItemUseType;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimEntityTypes;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.network.packets.honey_glue.HoneyGlueSyncBoundsPacket;
import foundry.veil.api.network.VeilPacketManager;
import net.createmod.catnip.data.Iterate;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1313;
import net.minecraft.class_1538;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2392;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2470;
import net.minecraft.class_2487;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3619;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
import net.minecraft.class_8710;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_2945.class_9222;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class HoneyGlueEntity extends class_1297 implements SpecialEntityItemRequirement {
   public class_2338 blockMin = null;
   public class_2338 blockMax = null;

   public static HoneyGlueEntity create(class_1299<?> entityType, class_1937 world) {
      return new HoneyGlueEntity(entityType, world);
   }

   public HoneyGlueEntity(class_1299<?> type, class_1937 world) {
      super(type, world);
      this.field_5960 = true;
   }

   protected void method_5693(class_9222 builder) {
   }

   public HoneyGlueEntity(class_1937 world, class_238 boundingBox) {
      this((class_1299<?>)SimEntityTypes.HONEY_GLUE.get(), world);
      this.method_5857(boundingBox);
      this.resetPositionToBounds();
      this.setBoundsAndSync(boundingBox);
   }

   public void method_5773() {
      this.field_6004 = this.method_36455();
      this.field_5982 = this.method_36454();
      this.field_6039 = this.field_5973;
      this.field_6014 = this.method_23317();
      this.field_6036 = this.method_23318();
      this.field_5969 = this.method_23321();
      if (this.method_37908().field_9236) {
         this.updateClientBounds();
      } else if (this.method_5829().method_17939() < 0.9F || this.method_5829().method_17940() < 0.9F || this.method_5829().method_17941() < 0.9F) {
         Simulated.LOGGER.warn("Removing {} ({}) due to invalid bounds!", this.method_5667(), SimLang.builder().add(this.method_5477()).string());
         this.method_31472();
      }
   }

   public void method_5837(class_3222 player) {
      super.method_5837(player);
      VeilPacketManager.player(player).sendPacket(new class_8710[]{new HoneyGlueSyncBoundsPacket(this.method_5829(), this.method_5628(), null)});
   }

   public void updateClientBounds() {
      if (this.blockMin != null && this.blockMax != null) {
         this.method_5857(new class_238(class_243.method_24954(this.blockMin), class_243.method_24954(this.blockMax)));
      }
   }

   public void resetPositionToBounds() {
      class_238 bb = this.method_5829();
      this.method_23327(bb.method_1005().field_1352, bb.field_1322, bb.method_1005().field_1350);
   }

   public void spawnParticles() {
      class_238 bb = this.method_5829();
      class_243 origin = new class_243(bb.field_1323, bb.field_1322, bb.field_1321);
      class_243 extents = new class_243(bb.method_17939(), bb.method_17940(), bb.method_17941());
      if (this.method_37908() instanceof class_3218 serverLevel) {
         label63:
         for (class_2351 axis : Iterate.axes) {
            class_2352 positive = class_2352.field_11056;
            double max = axis.method_10172(extents.field_1352, extents.field_1351, extents.field_1350);
            class_243 normal = class_243.method_24954(class_2350.method_10169(axis, positive).method_10163());

            for (class_2351 axis2 : Iterate.axes) {
               if (axis2 != axis) {
                  double max2 = axis2.method_10172(extents.field_1352, extents.field_1351, extents.field_1350);
                  class_243 normal2 = class_243.method_24954(class_2350.method_10169(axis2, positive).method_10163());

                  for (class_2351 axis3 : Iterate.axes) {
                     if (axis3 != axis2 && axis3 != axis) {
                        double max3 = axis3.method_10172(extents.field_1352, extents.field_1351, extents.field_1350);
                        class_243 normal3 = class_243.method_24954(class_2350.method_10169(axis3, positive).method_10163());

                        for (int i = 0; i <= max * 2.0; i++) {
                           for (int o1 : Iterate.zeroAndOne) {
                              for (int o2 : Iterate.zeroAndOne) {
                                 class_243 v = origin.method_1019(normal.method_1021(i / 2.0F))
                                    .method_1019(normal2.method_1021(max2 * o1))
                                    .method_1019(normal3.method_1021(max3 * o2));
                                 serverLevel.method_14199(
                                    new class_2392(class_2398.field_11218, new class_1799(class_2246.field_21211)),
                                    v.field_1352,
                                    v.field_1351,
                                    v.field_1350,
                                    1,
                                    0.0,
                                    0.0,
                                    0.0,
                                    0.0
                                 );
                              }
                           }
                        }
                        continue label63;
                     }
                  }
                  break;
               }
            }
         }
      }
   }

   protected boolean method_5638() {
      return false;
   }

   public float method_5832(class_2470 transformRotation) {
      class_238 bb = this.method_5829().method_997(this.method_19538().method_1021(-1.0));
      if (transformRotation == class_2470.field_11463 || transformRotation == class_2470.field_11465) {
         this.setBoundsAndSync(
            new class_238(bb.field_1321, bb.field_1322, bb.field_1323, bb.field_1324, bb.field_1325, bb.field_1320).method_997(this.method_19538())
         );
      }

      return super.method_5832(transformRotation);
   }

   public void method_5814(double x, double y, double z) {
      class_238 bb = this.method_5829();
      this.method_23327(x, y, z);
      class_243 center = bb.method_1005();
      this.method_5857(bb.method_989(-center.field_1352, -bb.field_1322, -center.field_1350).method_989(x, y, z));
   }

   public void method_5652(class_2487 compound) {
      class_243 position = this.method_19538();
      class_238 savedBounds = this.method_5829().method_997(position.method_1021(-1.0));
      compound.method_10566("From", VecHelper.writeNBT(new class_243(savedBounds.field_1323, savedBounds.field_1322, savedBounds.field_1321)));
      compound.method_10566("To", VecHelper.writeNBT(new class_243(savedBounds.field_1320, savedBounds.field_1325, savedBounds.field_1324)));
      if (!compound.method_10545("Pos")) {
         compound.method_10566("Pos", VecHelper.writeNBT(position));
      }
   }

   public void method_5749(@NotNull class_2487 compound) {
      class_243 pos = VecHelper.readNBT(compound.method_10554("Pos", 6));
      class_243 from = VecHelper.readNBT(compound.method_10554("From", 6));
      class_243 to = VecHelper.readNBT(compound.method_10554("To", 6));
      class_238 bb = new class_238(from, to).method_997(pos);
      class_1937 level = this.method_37908();
      if (level.field_9236) {
         this.setBounds(bb);
      } else {
         this.setBoundsAndSync(bb);
      }
   }

   public void method_5800(class_3218 serverLevel, class_1538 lightningBolt) {
   }

   public double method_23320() {
      return 0.0;
   }

   public void setBoundsAndSync(class_238 bounds) {
      class_1937 level = this.method_37908();
      if (!level.field_9236) {
         this.setBounds(bounds);
         this.syncBounds(null);
      }
   }

   public void setBoundsAndSync(class_238 bounds, @Nullable class_1657 player) {
      class_1937 level = this.method_37908();
      if (!level.field_9236) {
         this.setBounds(bounds);
         this.syncBounds(player);
      }
   }

   public void syncBounds(@Nullable class_1657 player) {
      VeilPacketManager.tracking(this)
         .sendPacket(new class_8710[]{new HoneyGlueSyncBoundsPacket(this.method_5829(), this.method_5628(), player != null ? player.method_5667() : null)});
   }

   public void setBounds(class_238 bounds) {
      this.method_5857(bounds);
      this.resetPositionToBounds();
      this.blockMin = class_2338.method_49638(bounds.method_61125());
      this.blockMax = class_2338.method_49638(bounds.method_61126());
   }

   public void method_5784(class_1313 typeIn, class_243 pos) {
      if (!this.method_37908().field_9236 && this.method_5805() && pos.method_1027() > 0.0) {
         this.method_31472();
      }
   }

   public class_1269 method_5688(class_1657 player, class_1268 hand) {
      return class_1269.field_5811;
   }

   public void method_18382() {
   }

   public boolean method_5643(class_1282 source, float amount) {
      return false;
   }

   public ItemRequirement getRequiredItems() {
      return new ItemRequirement(ItemUseType.DAMAGE, (class_1792)SimItems.HONEY_GLUE.get());
   }

   public boolean method_5696() {
      return true;
   }

   public boolean contains(class_2338 pos) {
      return this.method_5829().method_1006(class_243.method_24953(pos));
   }

   public class_3619 method_5657() {
      return class_3619.field_15975;
   }

   @NotNull
   public class_4048 method_18377(@NotNull class_4050 pose) {
      return super.method_18377(pose).method_55685(0.0F);
   }
}
