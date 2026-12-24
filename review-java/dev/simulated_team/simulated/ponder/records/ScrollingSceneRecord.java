package dev.simulated_team.simulated.ponder.records;

import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.minecraft.class_2350;

public record ScrollingSceneRecord(
   CreateSceneBuilder scene,
   ElementLink<WorldSectionElement> groundClose,
   ElementLink<WorldSectionElement> groundFar,
   class_2350 directionTravelling,
   int groundLength,
   int ticksPerCycle
) {
}
