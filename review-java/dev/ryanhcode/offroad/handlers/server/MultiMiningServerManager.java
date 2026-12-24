package dev.ryanhcode.offroad.handlers.server;

import com.simibubi.create.content.kinetics.base.BlockBreakingKineticBlockEntity;
import com.simibubi.create.foundation.utility.BlockHelper;
import dev.ryanhcode.offroad.handlers.MultiminingDataTickResult;
import dev.ryanhcode.offroad.network.borehead_bearing.ClientboundMultiMiningSync;
import foundry.veil.api.network.VeilPacketManager;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_8710;

public class MultiMiningServerManager {
   private static final Map<class_1937, MultiMiningServerManager> ATTACHED_DATA = new WeakHashMap<>();
   private static final AtomicInteger MULTIMINING_IDS = BlockBreakingKineticBlockEntity.NEXT_BREAKER_ID;
   private final int breakingId = -MULTIMINING_IDS.incrementAndGet();
   private final Map<class_2338, MultiMiningServerManager.BlockBreakingData> breakingDataMap = new Object2ObjectOpenHashMap();
   private final Map<class_2338, ClientboundMultiMiningSync> dirtyBreakingData = new Object2ObjectOpenHashMap();

   private static MultiMiningServerManager getAttached(class_1937 level) {
      return level.field_9236 ? null : ATTACHED_DATA.computeIfAbsent(level, ignored -> new MultiMiningServerManager());
   }

   public static boolean addOrRefreshPos(class_1937 level, class_2338 pos, MultiMiningSupplier supplier) {
      if (level.field_9236) {
         return false;
      } else {
         MultiMiningServerManager breakingDataMap = getAttached(level);
         return breakingDataMap != null ? breakingDataMap.handleAddedPos(pos, supplier) : false;
      }
   }

   public static void tick(class_1937 level) {
      if (!level.field_9236) {
         MultiMiningServerManager breakingDataMap = getAttached(level);
         if (breakingDataMap != null) {
            breakingDataMap.handleTicking(level);
         }
      }
   }

   public boolean handleAddedPos(class_2338 pos, MultiMiningSupplier supplier) {
      MultiMiningServerManager.BlockBreakingData existingData = this.breakingDataMap.get(pos);
      if (existingData == null) {
         existingData = new MultiMiningServerManager.BlockBreakingData(pos);
         this.breakingDataMap.put(pos, existingData);
         existingData.addSupplier(supplier, true);
         return true;
      } else {
         existingData.addSupplier(supplier, true);
         return false;
      }
   }

   private void handleTicking(class_1937 level) {
      Iterator<Entry<class_2338, MultiMiningServerManager.BlockBreakingData>> iter = this.breakingDataMap.entrySet().iterator();

      while (iter.hasNext()) {
         Entry<class_2338, MultiMiningServerManager.BlockBreakingData> set = iter.next();
         MultiMiningServerManager.BlockBreakingData data = set.getValue();
         byte beforeProgress = data.getDestroyProgressByted();
         MultiminingDataTickResult result = data.tick(level);
         switch (result) {
            case BROKEN:
               iter.remove();
               break;
            case STOP:
               data.setDestroyProgress(-1.0F);
               this.addSyncingData(data);
               iter.remove();
               break;
            case CONTINUE:
               if (beforeProgress != data.getDestroyProgressByted()) {
                  this.addSyncingData(data);
               }
         }
      }

      if (!this.dirtyBreakingData.isEmpty()) {
         for (Entry<class_2338, ClientboundMultiMiningSync> set : this.dirtyBreakingData.entrySet()) {
            VeilPacketManager.tracking((class_3218)level, set.getKey()).sendPacket(new class_8710[]{set.getValue()});
         }

         this.dirtyBreakingData.clear();
      }
   }

   private void addSyncingData(MultiMiningServerManager.BlockBreakingData data) {
      if (data.getLastKnownSupplierPosition() != null) {
         this.dirtyBreakingData.computeIfAbsent(data.getLastKnownSupplierPosition(), p -> ClientboundMultiMiningSync.serverOutboundData(this.breakingId))
            .inData
            .put(data.getBreakingPos(), data);
      }
   }

   public static class BlockBreakingData {
      private static final int MAX_TIMEOUT = 20;
      private final List<MultiMiningSupplier> suppliers = new ArrayList<>();
      private final class_2338 breakingPos;
      private float timeoutTicks = 0.0F;
      private float destroyProgress = 0.0F;
      private class_2338 lastKnownSupplierPosition = null;

      public BlockBreakingData(class_2338 breakingPos) {
         this.breakingPos = breakingPos;
      }

      public MultiminingDataTickResult tick(class_1937 level) {
         if (this.timeoutTicks++ > 20.0F) {
            this.cleanData();
            return MultiminingDataTickResult.STOP;
         } else {
            this.suppliers.removeIf(supplierx -> !supplierx.isActive());
            if (this.suppliers.isEmpty()) {
               this.cleanData();
               return MultiminingDataTickResult.STOP;
            } else {
               this.lastKnownSupplierPosition = this.suppliers.getFirst().getLocation();
               class_2680 state = level.method_8320(this.getBreakingPos());
               float hardness = state.method_26214(level, this.getBreakingPos());
               if (!state.method_26215() && BlockBreakingKineticBlockEntity.isBreakable(state, hardness)) {
                  if (this.timeoutTicks < 5.0F) {
                     float averageMiningSpeed = 0.0F;

                     for (MultiMiningSupplier supplier : this.suppliers) {
                        averageMiningSpeed += Math.abs(supplier.getBreakingSpeed(level, this.breakingPos, state)) / this.suppliers.size();
                     }

                     double nextProgressStep = averageMiningSpeed / hardness;
                     this.setDestroyProgress((float)(this.getDestroyProgress() + nextProgressStep));
                     if (this.getDestroyProgress() >= 10.0F) {
                        Collections.shuffle(this.suppliers);
                        BlockHelper.destroyBlock(level, this.getBreakingPos(), 1.0F, stack -> {
                           for (MultiMiningSupplier supplierx : this.suppliers) {
                              supplierx.itemCallback(stack);
                              if (stack.method_7960()) {
                                 break;
                              }
                           }

                           if (!stack.method_7960()) {
                              class_2248.method_9577(level, this.getBreakingPos(), stack);
                           }
                        });
                        this.cleanData();
                        return MultiminingDataTickResult.BROKEN;
                     }
                  }

                  return MultiminingDataTickResult.CONTINUE;
               } else {
                  this.cleanData();
                  return MultiminingDataTickResult.STOP;
               }
            }
         }
      }

      private void cleanData() {
         this.suppliers.clear();
      }

      public void addSupplier(MultiMiningSupplier supplier, boolean refreshTimeout) {
         if (!this.suppliers.contains(supplier)) {
            this.suppliers.add(supplier);
         }

         if (refreshTimeout) {
            this.timeoutTicks = 0.0F;
         }
      }

      public byte getDestroyProgressByted() {
         return (byte)this.getDestroyProgress();
      }

      public void clientAimedSerialization(ByteBuf buf) {
         boolean invalid = this.getDestroyProgress() >= 10.0F;
         buf.writeBoolean(invalid);
         if (!invalid) {
            buf.writeByte((byte)this.getDestroyProgress());
         }
      }

      public class_2338 getBreakingPos() {
         return this.breakingPos;
      }

      public class_2338 getLastKnownSupplierPosition() {
         return this.lastKnownSupplierPosition;
      }

      public float getDestroyProgress() {
         return this.destroyProgress;
      }

      public void setDestroyProgress(float destroyProgress) {
         this.destroyProgress = destroyProgress;
      }
   }
}
