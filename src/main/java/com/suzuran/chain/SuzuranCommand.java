package com.suzuran.chain;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;

public class SuzuranCommand {
    
    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(CommandManager.literal("suzuran")
            .executes(SuzuranCommand::showHelp)
            .then(CommandManager.argument("message", com.mojang.brigadier.arguments.StringArgumentType.greedyString())
                .executes(SuzuranCommand::sendMessageToBackend))
        );
    }
    
    private static int showHelp(CommandContext<ServerCommandSource> context) {
        ServerCommandSource source = context.getSource();
        source.sendFeedback(() -> Text.literal("§b[Suzuran] §fUsage: /suzuran <message>"), false);
        source.sendFeedback(() -> Text.literal("§b[Suzuran] §fExample: /suzuran \"帮助我挖一个3x3的坑\""), false);
        return 1;
    }
    
    private static int sendMessageToBackend(CommandContext<ServerCommandSource> context) {
        ServerCommandSource source = context.getSource();
        String message = com.mojang.brigadier.arguments.StringArgumentType.getString(context, "message");
        
        source.sendFeedback(() -> Text.literal("§b[Suzuran] §f发送消息到Agent: §e" + message), false);
        
        try {
            String response = BackendClient.sendMessage(message);
            source.sendFeedback(() -> Text.literal("§a[Suzuran] §fAgent响应: §e" + response), false);
        } catch (Exception e) {
            source.sendFeedback(() -> Text.literal("§c[Suzuran] §f连接后端失败: §e" + e.getMessage()), false);
            SuzuranChainMod.LOGGER.error("Failed to communicate with backend", e);
        }
        
        return 1;
    }
}
