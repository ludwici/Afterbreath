package com.ludwici.afterbreath;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;

public final class GhostCommands {
    private GhostCommands() {
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("afterbreath")
                .requires(source -> source.hasPermission(2))
                .then(Commands.literal("revive")
                        .then(Commands.argument("player", EntityArgument.player())
                                .executes(context -> {
                                    if (!GhostController.revive(EntityArgument.getPlayer(context, "player"))) {
                                        context.getSource().sendFailure(Component.translatable("afterbreath.not_ghost"));
                                        return 0;
                                    }
                                    return 1;
                                }))));
    }
}
