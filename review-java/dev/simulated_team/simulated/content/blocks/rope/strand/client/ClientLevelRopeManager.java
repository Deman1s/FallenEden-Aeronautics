package dev.simulated_team.simulated.content.blocks.rope.strand.client;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Map;
import java.util.UUID;
import net.createmod.catnip.data.WorldAttached;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_638;
import org.jetbrains.annotations.Nullable;

public class ClientLevelRopeManager {
   private static final WorldAttached<ClientLevelRopeManager> worldAttached = new WorldAttached(ClientLevelRopeManager::create);
   private final class_1937 level;
   private final Map<UUID, ClientRopeStrand> ropeStrands = new Object2ObjectOpenHashMap();

   public ClientLevelRopeManager(class_1937 level) {
      this.level = level;
   }

   public static ClientLevelRopeManager getOrCreate(class_1937 level) {
      return (ClientLevelRopeManager)worldAttached.get(level);
   }

   private static ClientLevelRopeManager create(class_1936 level) {
      return level instanceof class_638 clientLevel ? new ClientLevelRopeManager(clientLevel) : null;
   }

   public void addStrand(ClientRopeStrand strand) {
      this.ropeStrands.put(strand.getUuid(), strand);
   }

   @Nullable
   public ClientRopeStrand getStrand(UUID uuid) {
      return this.ropeStrands.get(uuid);
   }

   public void removeStrand(UUID uuid) {
      this.ropeStrands.remove(uuid);
   }

   public Iterable<ClientRopeStrand> getAllStrands() {
      return this.ropeStrands.values();
   }

   public void tickInterpolation(double interpolationTick) {
      for (ClientRopeStrand strand : this.ropeStrands.values()) {
         strand.tickInterpolation(interpolationTick);
      }
   }
}
