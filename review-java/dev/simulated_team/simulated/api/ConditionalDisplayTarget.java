package dev.simulated_team.simulated.api;

import com.simibubi.create.api.behaviour.display.DisplayTarget;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import net.minecraft.class_2561;

public abstract class ConditionalDisplayTarget extends DisplayTarget {
   public abstract boolean allowsWriting(DisplayLinkContext var1);

   public abstract class_2561 getErrorMessage(DisplayLinkContext var1);
}
