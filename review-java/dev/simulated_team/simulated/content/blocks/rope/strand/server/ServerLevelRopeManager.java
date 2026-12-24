package dev.simulated_team.simulated.content.blocks.rope.strand.server;

import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import net.createmod.catnip.data.WorldAttached;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_3218;
import org.jetbrains.annotations.Nullable;

public class ServerLevelRopeManager {
   private static final WorldAttached<ServerLevelRopeManager> worldAttached = new WorldAttached(level -> create(level));
   private final class_1937 level;
   private final Map<UUID, ServerRopeStrand> ropeStrands = new Object2ObjectOpenHashMap();

   public ServerLevelRopeManager(class_1937 level) {
      this.level = level;
   }

   @Nullable
   public static ServerLevelRopeManager getOrCreate(class_1937 level) {
      return (ServerLevelRopeManager)worldAttached.get(level);
   }

   private static ServerLevelRopeManager create(class_1936 level) {
      return level instanceof class_3218 serverLevel ? new ServerLevelRopeManager(serverLevel) : null;
   }

   public void addStrand(ServerRopeStrand strand) {
      this.ropeStrands.put(strand.getUUID(), strand);
   }

   @Nullable
   public ServerRopeStrand getStrand(UUID uuid) {
      return this.ropeStrands.get(uuid);
   }

   public void removeStrand(UUID uuid) {
      this.ropeStrands.remove(uuid);
   }

   public Collection<ServerRopeStrand> getAllStrands() {
      return this.ropeStrands.values();
   }

   public void physicsTick(SubLevelPhysicsSystem physicsSystem, double timeStep) {
      class_3218 level = physicsSystem.getLevel();

      for (ServerRopeStrand strand : this.ropeStrands.values()) {
         if (strand.isActive()) {
            if (strand.isOwnerLoaded(level) && strand.areAttachmentsLoaded(level)) {
               strand.prePhysicsTick(physicsSystem, level, timeStep);
            } else {
               physicsSystem.removeObject(strand);
            }
         }
      }
   }
}
