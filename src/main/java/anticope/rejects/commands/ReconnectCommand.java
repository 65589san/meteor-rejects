package anticope.rejects.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import meteordevelopment.meteorclient.commands.Command;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class ReconnectCommand extends Command {
    public ReconnectCommand() {
        super("reconnect", "Reconnects to the current multiplayer server.", "rejoin");
    }

    @Override
    public void build(LiteralArgumentBuilder<ClientSuggestionProvider> builder) {
        builder.executes(context -> {
            if (!reconnect()) {
                info("You are not connected to a multiplayer server.");
            }
            return SINGLE_SUCCESS;
        });
    }

    public boolean reconnect() {
        ServerData server = mc.isLocalServer() ? null : mc.getCurrentServer();
        if (server == null || mc.level == null) return false;

        mc.level.disconnect(net.minecraft.network.chat.Component.literal("Reconnecting"));
        ConnectScreen.startConnecting(new JoinMultiplayerScreen(new TitleScreen()), mc,
                ServerAddress.parseString(server.ip), server, false, null);
        return true;
    }
}
