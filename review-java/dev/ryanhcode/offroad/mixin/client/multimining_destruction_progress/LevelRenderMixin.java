package dev.ryanhcode.offroad.mixin.client.multimining_destruction_progress;

import com.google.common.collect.Sets;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.ryanhcode.offroad.handlers.client.MultiMiningBlockDestructionProgress;
import dev.ryanhcode.offroad.handlers.client.MultiMiningClientHandler;
import dev.ryanhcode.offroad.mixin_interface.level_renderer.MultiMiningDestructionExtension;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import java.util.Map;
import java.util.SortedSet;
import net.minecraft.class_2338;
import net.minecraft.class_3191;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({class_761.class})
public abstract class LevelRenderMixin implements MultiMiningDestructionExtension {
   @Shadow
   @Final
   private Int2ObjectMap<class_3191> field_4058;
   @Shadow
   @Final
   private Long2ObjectMap<SortedSet<class_3191>> field_20950;
   @Shadow
   private int field_4073;

   @Shadow
   protected abstract void method_22987(class_3191 var1);

   @WrapMethod(
      method = {"method_22987(Lnet/minecraft/class_3191;)V"}
   )
   private void offroad$handleMultiMiningProgressRemoval(class_3191 progress, Operation<Void> original) {
      if (progress instanceof MultiMiningBlockDestructionProgress mmProgress) {
         if (!mmProgress.otherProgresses.isEmpty()) {
            for (class_3191 innerProgress : mmProgress.otherProgresses.values()) {
               original.call(new Object[]{innerProgress});
            }

            mmProgress.otherProgresses.clear();
         }
      } else {
         original.call(new Object[]{progress});
      }
   }

   @Override
   public void offroad$manuallyAddMultiDestructionProgress(int id, Map<class_2338, MultiMiningClientHandler.ClientBlockBreakingData> clientData) {
      class_3191 multiMineBlockHolder = (class_3191)this.field_4058
         .computeIfAbsent(id, $ -> new MultiMiningBlockDestructionProgress(id, class_2338.field_10980));
      if (multiMineBlockHolder instanceof MultiMiningBlockDestructionProgress mmProgress) {
         Map<class_2338, class_3191> heldProgresses = mmProgress.otherProgresses;
         clientData.forEach((bPos, data) -> {
            float clientDataProgress = data.destroyProgress;
            boolean clientDataInvalid = data.invalid;
            heldProgresses.compute(bPos, (k, heldBlockBreakingProgress) -> {
               if (heldBlockBreakingProgress != null || clientDataProgress != -1.0F && !clientDataInvalid) {
                  if (heldBlockBreakingProgress == null || clientDataProgress != -1.0F && !clientDataInvalid) {
                     if (heldBlockBreakingProgress == null) {
                        heldBlockBreakingProgress = new class_3191(id, bPos);
                     }

                     heldBlockBreakingProgress.method_13987((byte)clientDataProgress);
                     ((SortedSet)this.field_20950.computeIfAbsent(bPos.method_10063(), l -> Sets.newTreeSet())).add(heldBlockBreakingProgress);
                     return (class_3191)heldBlockBreakingProgress;
                  } else {
                     this.offroad$removeProgress(heldBlockBreakingProgress);
                     return null;
                  }
               } else {
                  return null;
               }
            });
         });
         mmProgress.method_13989(this.field_4073);
      }
   }

   @Unique
   private void offroad$removeProgress(class_3191 innerProgress) {
      long progressID = innerProgress.method_13991().method_10063();
      SortedSet<class_3191> progressSet = (SortedSet<class_3191>)this.field_20950.get(progressID);
      if (progressSet != null) {
         progressSet.remove(innerProgress);
         if (progressSet.isEmpty()) {
            this.field_20950.remove(progressID);
         }
      }
   }
}
