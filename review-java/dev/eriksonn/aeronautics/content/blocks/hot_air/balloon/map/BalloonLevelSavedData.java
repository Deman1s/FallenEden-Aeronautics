package dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.map;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.Balloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.ServerBalloon;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.class_18;
import net.minecraft.class_1937;
import net.minecraft.class_2487;
import net.minecraft.class_2509;
import net.minecraft.class_2520;
import net.minecraft.class_3218;
import net.minecraft.class_18.class_8645;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.NotNull;

public class BalloonLevelSavedData extends class_18 {
   public static final String ID = "aeronautics_unloaded_balloons";
   public static Codec<List<SavedBalloon>> CODEC = Codec.list(SavedBalloon.CODEC);
   private class_1937 level;

   private static BalloonLevelSavedData create(class_3218 level, class_2487 tag, class_7874 registries) {
      BalloonLevelSavedData sd = new BalloonLevelSavedData();
      if (tag.method_10545("aeronautics_unloaded_balloons")) {
         DataResult<Pair<List<SavedBalloon>, class_2520>> result = CODEC.decode(class_2509.field_11560, tag.method_10554("aeronautics_unloaded_balloons", 10));
         BalloonMap map = (BalloonMap)BalloonMap.MAP.get(level);
         result.ifSuccess(x -> map.getUnloadedBalloons().addAll((Collection)x.getFirst()));
      }

      return sd;
   }

   public static BalloonLevelSavedData get(class_3218 level) {
      BalloonLevelSavedData data = (BalloonLevelSavedData)level.method_14178()
         .method_17981()
         .method_17924(new class_8645(BalloonLevelSavedData::new, (nbt, lookup) -> create(level, nbt, lookup), null), "aeronautics_unloaded_balloons");
      data.level = level;
      return data;
   }

   @NotNull
   public class_2487 method_75(class_2487 tag, @NotNull class_7874 provider) {
      BalloonMap map = (BalloonMap)BalloonMap.MAP.get(this.level);
      ObjectArrayList<SavedBalloon> list = new ObjectArrayList(map.getUnloadedBalloons());

      for (Balloon balloon : map.getBalloons()) {
         list.add(BalloonMap.saveBalloon((ServerBalloon)balloon));
      }

      DataResult<class_2520> result = CODEC.encodeStart(class_2509.field_11560, list);
      result.ifSuccess(data -> tag.method_10566("aeronautics_unloaded_balloons", data));
      return tag;
   }
}
