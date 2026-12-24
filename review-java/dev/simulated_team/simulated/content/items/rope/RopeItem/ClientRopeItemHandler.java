package dev.simulated_team.simulated.content.items.rope.RopeItem;

import dev.ryanhcode.sable.Sable;
import dev.simulated_team.simulated.config.server.blocks.SimBlockConfigs;
import dev.simulated_team.simulated.content.blocks.rope.RopeStrandHolderBehavior;
import dev.simulated_team.simulated.content.blocks.rope.rope_winch.RopeWinchBlockEntity;
import dev.simulated_team.simulated.index.SimDataComponents;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.util.SimColors;
import net.createmod.catnip.outliner.Outliner;
import net.createmod.catnip.theme.Color;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2390;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3965;

public class ClientRopeItemHandler {
   public static void tick() {
      class_1657 player = class_310.method_1551().field_1724;
      class_1937 level = class_310.method_1551().field_1687;
      if (player != null && level != null && class_310.method_1551().field_1755 == null) {
         for (class_1268 hand : class_1268.values()) {
            class_1799 heldItem = player.method_5998(hand);
            if (SimItems.ROPE_COUPLING.isIn(heldItem) && heldItem.method_57826(SimDataComponents.ROPE_FIRST_CONNECTION)) {
               class_2338 firstBlock = (class_2338)heldItem.method_57824(SimDataComponents.ROPE_FIRST_CONNECTION);
               if (class_310.method_1551().field_1765 instanceof class_3965 hitResult) {
                  class_2338 hitBlock = hitResult.method_17777();
                  class_243 firstPoint = firstBlock.method_46558();
                  SimBlockConfigs blockConfig = SimConfigService.INSTANCE.server().blocks;
                  double maxRopeRange = (Double)blockConfig.maxRopeRange.get();
                  boolean inRange = Sable.HELPER.distanceSquaredWithSubLevels(level, firstPoint, hitResult.method_17784()) < maxRopeRange * maxRopeRange;
                  boolean valid = RopeItem.isValidRopeAttachment(level, hitBlock) && !hitBlock.equals(firstBlock) && inRange;
                  RopeStrandHolderBehavior holderA = RopeItem.getRopeHolder(level, hitBlock);
                  RopeStrandHolderBehavior holderB = RopeItem.getRopeHolder(level, firstBlock);
                  if (valid
                     && holderA != null
                     && holderA.blockEntity instanceof RopeWinchBlockEntity
                     && holderB != null
                     && holderB.blockEntity instanceof RopeWinchBlockEntity) {
                     valid = false;
                  }

                  class_243 target = valid ? hitBlock.method_46558() : hitResult.method_17784();
                  Color color;
                  if (valid) {
                     color = new Color(SimColors.SUCCESS_LIME);
                  } else {
                     color = new Color(inRange ? SimColors.PERCHANCE_ORANGE : SimColors.NUH_UH_RED);
                  }

                  Outliner.getInstance()
                     .chaseAABB("FirstRopeAttachmentPoint", new class_238(firstPoint, firstPoint))
                     .colored(color)
                     .lineWidth(0.33333334F)
                     .disableLineNormals();
                  class_243 globalFirstPoint = Sable.HELPER.projectOutOfSubLevel(level, firstPoint);
                  class_243 globalTarget = Sable.HELPER.projectOutOfSubLevel(level, target);
                  if (valid) {
                     Outliner.getInstance()
                        .chaseAABB("SecondRopeAttachmentPoint", new class_238(target, target))
                        .colored(color)
                        .lineWidth(0.33333334F)
                        .disableLineNormals();
                     double points = Math.floor(globalFirstPoint.method_1022(globalTarget));
                     class_243 backwardsDiff = globalFirstPoint.method_1020(globalTarget).method_1029();

                     for (int i = 0; i < points; i++) {
                        class_243 point = globalTarget.method_1019(backwardsDiff.method_1021(i));
                        Outliner.getInstance().chaseAABB("RopePoint" + i, new class_238(point, point)).colored(color).lineWidth(0.125F).disableLineNormals();
                     }
                  } else if (!inRange) {
                     globalTarget = globalTarget.method_1020(globalFirstPoint).method_1029().method_1021(maxRopeRange - 0.5).method_1019(globalFirstPoint);
                     Outliner.getInstance()
                        .chaseAABB("SecondRopeAttachmentPoint", new class_238(globalTarget, globalTarget))
                        .colored(color)
                        .lineWidth(0.33333334F)
                        .disableLineNormals();
                  }

                  class_2390 data = new class_2390(color.asVectorF(), 1.0F);
                  double totalFlyingTicks = 10.0;
                  int segments = 4;

                  for (int i = 0; i < 4; i++) {
                     class_243 vec = globalFirstPoint.method_35590(globalTarget, level.field_9229.method_43057());
                     level.method_8406(data, vec.field_1352, vec.field_1351, vec.field_1350, 0.0, 0.0, 0.0);
                  }
               }

               return;
            }
         }
      }
   }
}
