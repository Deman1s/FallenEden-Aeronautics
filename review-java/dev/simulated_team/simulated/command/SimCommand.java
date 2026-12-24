package dev.simulated_team.simulated.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.simibubi.create.content.contraptions.glue.SuperGlueEntity;
import dev.ryanhcode.sable.api.command.SubLevelArgumentType;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.simulated_team.simulated.content.entities.honey_glue.HoneyGlueEntity;
import dev.simulated_team.simulated.content.physics_staff.PhysicsStaffServerHandler;
import java.util.Collection;
import net.createmod.catnip.platform.CatnipServices;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2262;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_7157;

public class SimCommand {
   public static void register(CommandDispatcher<class_2168> dispatcher, class_7157 buildContext) {
      LiteralArgumentBuilder<class_2168> cmd = class_2170.method_9247("simulated");
      if (CatnipServices.PLATFORM.isDevelopmentEnvironment()) {
         cmd.then(
            ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247("debugthing")
                           .requires(command -> command.method_9259(2)))
                        .then(
                           class_2170.method_9247("start")
                              .then(class_2170.method_9244("steps", IntegerArgumentType.integer()).executes(SimDebugThingCommands::start))
                        ))
                     .then(class_2170.method_9247("stop").executes(SimDebugThingCommands::stop)))
                  .then(class_2170.method_9247("abort").executes(SimDebugThingCommands::abort)))
               .then(class_2170.method_9247("stop_sublevels").executes(SimDebugThingCommands::stopSublevels))
         );
      }

      cmd.then(
         ((LiteralArgumentBuilder)class_2170.method_9247("lock").requires(command -> command.method_9259(2)))
            .then(
               ((RequiredArgumentBuilder)class_2170.method_9244("sub_levels", SubLevelArgumentType.subLevels()).executes(ctx -> lockSubLevels(ctx, true)))
                  .then(class_2170.method_9244("locked", BoolArgumentType.bool()).executes(ctx -> lockSubLevels(ctx, false)))
            )
      );
      cmd.then(
         ((LiteralArgumentBuilder)class_2170.method_9247("glue").requires(command -> command.method_9259(2)))
            .then(
               class_2170.method_9244("from", class_2262.method_9698())
                  .then(class_2170.method_9244("to", class_2262.method_9698()).executes(SimCommand::glueArea))
            )
      );
      dispatcher.register(cmd);
   }

   private static int glueArea(CommandContext<class_2168> ctx) throws CommandSyntaxException {
      class_2338 from = class_2262.method_9696(ctx, "from");
      class_2338 to = class_2262.method_9696(ctx, "to");
      class_3218 world = ((class_2168)ctx.getSource()).method_9225();
      HoneyGlueEntity entity = new HoneyGlueEntity(world, SuperGlueEntity.span(from, to));
      world.method_8649(entity);
      return 1;
   }

   private static int lockSubLevels(CommandContext<class_2168> ctx, boolean toggle) throws CommandSyntaxException {
      Collection<ServerSubLevel> subLevels = SubLevelArgumentType.getSubLevels(ctx, "sub_levels");
      int updated = 0;
      PhysicsStaffServerHandler handler = PhysicsStaffServerHandler.get(((class_2168)ctx.getSource()).method_9225());

      for (ServerSubLevel subLevel : subLevels) {
         if (toggle) {
            handler.toggleLock(subLevel.getUniqueId());
            updated++;
         } else {
            boolean isLocked = handler.isLocked(subLevel);
            boolean shouldLock = BoolArgumentType.getBool(ctx, "locked");
            if (shouldLock != isLocked) {
               handler.toggleLock(subLevel.getUniqueId());
               updated++;
            }
         }
      }

      class_2561 message = class_2561.method_43469("commands.simulated.lock.success", new Object[]{updated, updated == 1 ? "" : "s"});
      ((class_2168)ctx.getSource()).method_9226(() -> message, true);
      return updated;
   }
}
