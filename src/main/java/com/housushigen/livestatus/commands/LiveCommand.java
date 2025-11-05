package com.housushigen.livestatus.commands;

import com.housushigen.livestatus.LiveStatusMod;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class LiveCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("live")
                        .requires(source -> true) // Permission level 0 - anyone can use
                        .executes(LiveCommand::execute)
        );
    }

    private static int execute(CommandContext<CommandSourceStack> context) {
        CommandSourceStack source = context.getSource();

        // Check if the command source is a player
        if (!(source.getEntity() instanceof ServerPlayer player)) {
            source.sendFailure(Component.literal("このコマンドはプレイヤーのみが実行できます。"));
            return 0;
        }

        // Toggle live status
        boolean isNowLive = LiveStatusMod.LIVE_STATUS_MANAGER.toggleLiveStatus(player);

        // Send feedback message
        if (isNowLive) {
            Component message = Component.literal("配信状態をONにしました。")
                    .withStyle(ChatFormatting.GREEN);
            player.sendSystemMessage(message);
        } else {
            Component message = Component.literal("配信状態をOFFにしました。")
                    .withStyle(ChatFormatting.YELLOW);
            player.sendSystemMessage(message);
        }

        return 1;
    }
}
