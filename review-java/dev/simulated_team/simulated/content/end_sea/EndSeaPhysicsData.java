package dev.simulated_team.simulated.content.end_sea;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.network.packets.end_sea.ClientboundEndSeaPacket;
import foundry.veil.api.network.VeilPacketManager.PacketSink;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1937;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3300;
import net.minecraft.class_3695;
import net.minecraft.class_4309;
import net.minecraft.class_5321;
import net.minecraft.class_7924;
import net.minecraft.class_8710;
import org.jetbrains.annotations.Nullable;

public class EndSeaPhysicsData {
   private static final HashMap<class_5321<class_1937>, EndSeaPhysics> END_SEA_PHYSICS_DATA = new HashMap<>();

   @Nullable
   public static EndSeaPhysics of(class_1937 level) {
      return END_SEA_PHYSICS_DATA.get(level.method_27983());
   }

   public static void physicsTick(double substepTimeStep, class_3218 level) {
      EndSeaPhysics physics = of(level);
      if (physics != null) {
         physics.physicsTick(substepTimeStep, level);
      }
   }

   public static void addKeyWithPriority(class_5321<class_1937> dimension, EndSeaPhysics newPhysics) {
      EndSeaPhysics existing = END_SEA_PHYSICS_DATA.get(dimension);
      if (existing != null) {
         if (existing.priority().isEmpty()) {
            END_SEA_PHYSICS_DATA.put(dimension, newPhysics);
         } else if (!newPhysics.priority().isEmpty() && newPhysics.priority().get() > existing.priority().get()) {
            END_SEA_PHYSICS_DATA.put(dimension, newPhysics);
         }
      } else {
         END_SEA_PHYSICS_DATA.put(dimension, newPhysics);
      }
   }

   public static void syncDataPacket(PacketSink sink) {
      sink.sendPacket(new class_8710[]{new ClientboundEndSeaPacket(END_SEA_PHYSICS_DATA.entrySet().stream().map(Entry::getValue).toList())});
   }

   public static void handleDataPacket(ClientboundEndSeaPacket packet) {
      END_SEA_PHYSICS_DATA.clear();

      for (EndSeaPhysics physics : packet.physics()) {
         addKeyWithPriority(class_5321.method_29179(class_7924.field_41223, physics.dimension()), physics);
      }
   }

   public static class ReloadListener extends class_4309 {
      private static final Gson GSON = new Gson();
      public static final EndSeaPhysicsData.ReloadListener INSTANCE = new EndSeaPhysicsData.ReloadListener();
      public static final String NAME = "end_sea";
      public static final class_2960 ID = Simulated.path("end_sea");

      public ReloadListener() {
         super(GSON, "end_sea");
      }

      protected void apply(Map<class_2960, JsonElement> map, class_3300 resourceManager, class_3695 profiler) {
         EndSeaPhysicsData.END_SEA_PHYSICS_DATA.clear();

         for (Entry<class_2960, JsonElement> entry : map.entrySet()) {
            try {
               DataResult<EndSeaPhysics> dataResult = EndSeaPhysics.CODEC.parse(JsonOps.INSTANCE, entry.getValue());
               if (dataResult.isError()) {
                  Simulated.LOGGER.error(String.valueOf(dataResult.error().get()));
               }

               EndSeaPhysics physics = (EndSeaPhysics)dataResult.getOrThrow();
               class_5321<class_1937> dimension = class_5321.method_29179(class_7924.field_41223, physics.dimension());
               EndSeaPhysicsData.addKeyWithPriority(dimension, physics);
            } catch (Exception var9) {
               Simulated.LOGGER.error("Error while parsing EndSeaPhysics \"{}\" : {}", entry.getKey(), var9.getMessage());
            }
         }
      }

      public String method_22322() {
         return "end_sea";
      }
   }
}
