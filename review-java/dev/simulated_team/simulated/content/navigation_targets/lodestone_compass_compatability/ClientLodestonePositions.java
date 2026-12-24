package dev.simulated_team.simulated.content.navigation_targets.lodestone_compass_compatability;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.UUID;
import net.createmod.catnip.data.WorldAttached;
import org.joml.Vector3d;

public class ClientLodestonePositions {
   public static final WorldAttached<ClientLodestonePositions> clientPositions = new WorldAttached(level -> new ClientLodestonePositions());
   public final Object2ObjectOpenHashMap<UUID, Vector3d> CLIENT_LODESTONE_MAP = new Object2ObjectOpenHashMap();
}
