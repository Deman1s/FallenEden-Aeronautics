package dev.ryanhcode.offroad.handlers.client;

import com.simibubi.create.content.kinetics.base.BlockBreakingKineticBlockEntity;
import dev.engine_room.flywheel.lib.util.LevelAttached;
import dev.ryanhcode.offroad.handlers.MultiminingDataTickResult;
import dev.ryanhcode.offroad.mixin.client.multimining_destruction_progress.ClientLevelAccessor;
import dev.ryanhcode.offroad.mixin_interface.level_renderer.MultiMiningDestructionExtension;
import dev.ryanhcode.sable.util.LevelAccelerator;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.createmod.ponder.api.level.PonderLevel;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2388;
import net.minecraft.class_2398;
import net.minecraft.class_2680;
import net.minecraft.class_3419;
import net.minecraft.class_638;
import net.minecraft.class_761;

public class MultiMiningClientHandler {
   public static final LevelAttached<MultiMiningClientHandler> LEVEL_ATTACHED = new LevelAttached(level -> {
      if (!(level instanceof PonderLevel) && level.method_8608()) {
         MultiMiningClientHandler clientHandler = new MultiMiningClientHandler();
         clientHandler.accelerator = new LevelAccelerator((class_1937)level);
         return clientHandler;
      } else {
         return null;
      }
   });
   private static int soundCount = 0;
   private final Map<class_2338, MultiMiningClientHandler.ClientBlockBreakingData> clientBlockBreakingData = new Object2ObjectOpenHashMap();
   private final Map<class_2338, MultiMiningClientHandler.ClientBlockBreakingData> dirtyData = new Object2ObjectOpenHashMap();
   private int breakingID;
   private LevelAccelerator accelerator;

   public static void handleInboundClientUpdate(
      class_1937 level, Map<class_2338, MultiMiningClientHandler.ClientBlockBreakingData> incomingData, int breakingID
   ) {
      if (level.field_9236 && !incomingData.isEmpty()) {
         MultiMiningClientHandler clientHandler = (MultiMiningClientHandler)LEVEL_ATTACHED.get(level);
         if (clientHandler != null) {
            clientHandler.clientBlockBreakingData.putAll(incomingData);
            clientHandler.breakingID = breakingID;
         }
      }
   }

   public static void tick(class_1937 level) {
      if (!(level instanceof PonderLevel) && level.field_9236) {
         MultiMiningClientHandler clientHandler = (MultiMiningClientHandler)LEVEL_ATTACHED.get(level);
         if (clientHandler != null) {
            clientHandler.handleTick(level);
         }
      }
   }

   private void handleTick(class_1937 level) {
      int blocksBeingBroken = this.clientBlockBreakingData.size();
      Iterator<Entry<class_2338, MultiMiningClientHandler.ClientBlockBreakingData>> iter = this.clientBlockBreakingData.entrySet().iterator();

      while (iter.hasNext()) {
         Entry<class_2338, MultiMiningClientHandler.ClientBlockBreakingData> dataSet = iter.next();
         MultiminingDataTickResult result = dataSet.getValue().tick(level, this.accelerator, dataSet.getKey(), blocksBeingBroken);
         switch (result) {
            case BROKEN:
               this.dirtyData.put(dataSet.getKey(), dataSet.getValue());
               iter.remove();
               break;
            case CONTINUE:
               this.dirtyData.put(dataSet.getKey(), dataSet.getValue());
         }
      }

      this.accelerator.clearCache();
      if (level.method_8510() % 20L == 0L) {
         soundCount = 0;
      }

      if (!this.dirtyData.isEmpty()) {
         this.bulkUpdateDestructionProgress(level);
         this.dirtyData.clear();
      }
   }

   private void bulkUpdateDestructionProgress(class_1937 level) {
      class_761 levelRenderer = ((ClientLevelAccessor)level).getLevelRenderer();
      ((MultiMiningDestructionExtension)levelRenderer).offroad$manuallyAddMultiDestructionProgress(this.breakingID, this.dirtyData);
   }

   public static class ClientBlockBreakingData {
      public boolean invalid;
      public float destroyProgress;

      public MultiminingDataTickResult tick(class_1937 level, LevelAccelerator accelerator, class_2338 pos, int blocksBeingBroken) {
         class_2680 state = accelerator.method_8320(pos);
         if (BlockBreakingKineticBlockEntity.isBreakable(state, state.method_26214(level, pos))
            && !this.invalid
            && !(this.destroyProgress >= 10.0F)
            && !(this.destroyProgress < 0.0F)) {
            class_638 clientLevel = (class_638)level;
            double radius = 0.5;
            if (accelerator.method_8320(pos.method_10074()).method_26215()) {
               if (level.field_9229.method_43057() > 0.8) {
                  class_2388 blockBreakingParticles = new class_2388(class_2398.field_11217, state);
                  clientLevel.method_8406(
                     blockBreakingParticles,
                     pos.method_10263() + 0.5 + (level.field_9229.method_43057() - 0.5) * 2.0 * 0.5,
                     pos.method_10264(),
                     pos.method_10260() + 0.5 + (level.field_9229.method_43057() - 0.5) * 2.0 * 0.5,
                     0.0,
                     -1.0,
                     0.0
                  );
                  if (level.field_9229.method_43057() > 0.8) {
                     clientLevel.method_8406(
                        class_2398.field_22247,
                        pos.method_10263() + 0.5 + (level.field_9229.method_43057() - 0.5) * 2.0 * 0.5,
                        pos.method_10264(),
                        pos.method_10260() + 0.5 + (level.field_9229.method_43057() - 0.5) * 2.0 * 0.5,
                        0.0,
                        -1.0,
                        0.0
                     );
                  }
               }
            } else if (accelerator.method_8320(pos.method_10084()).method_26215()
               && level.field_9229.method_43057() > 0.9
               && level.field_9229.method_43057() > 0.5) {
               clientLevel.method_8406(
                  class_2398.field_11205,
                  pos.method_10263() + 0.5 + (level.field_9229.method_43057() - 0.5) * 2.0 * 0.5,
                  pos.method_10264() + 1.2,
                  pos.method_10260() + 0.5 + (level.field_9229.method_43057() - 0.5) * 2.0 * 0.5,
                  0.0,
                  0.0,
                  0.0
               );
            }

            double chance = 1.0 - 0.4 / Math.sqrt(Math.pow(blocksBeingBroken, 2.0));
            if (MultiMiningClientHandler.soundCount < 64 && level.field_9229.method_43057() > chance) {
               MultiMiningClientHandler.soundCount++;
               clientLevel.method_8486(
                  pos.method_10263() + 0.5,
                  pos.method_10264() + 0.5,
                  pos.method_10260() + 0.5,
                  state.method_26231().method_10596(),
                  class_3419.field_15245,
                  0.4F,
                  0.1F,
                  false
               );
            }

            return MultiminingDataTickResult.CONTINUE;
         } else {
            this.destroyProgress = -1.0F;
            return MultiminingDataTickResult.BROKEN;
         }
      }
   }
}
