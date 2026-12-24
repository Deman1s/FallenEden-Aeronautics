package dev.simulated_team.simulated.content.blocks.redstone_magnet;

import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.class_243;
import org.joml.Quaternionfc;
import org.joml.Vector3d;

public interface SimMagnet {
   Quaternionfc getOrientation();

   SubLevel getLatestSubLevel();

   class_243 getMagnetPosition();

   Vector3d setMagneticMoment(Vector3d var1);

   boolean magnetActive();
}
