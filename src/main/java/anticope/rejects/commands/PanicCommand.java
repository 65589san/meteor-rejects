package anticope.rejects.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import meteordevelopment.meteorclient.commands.Command;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import java.util.ArrayList;

public class PanicCommand extends Command {
    public PanicCommand() {
        super("panic", "Disables all modules.", "disable-all");
    }

    @Override
    public void build(LiteralArgumentBuilder<ClientSuggestionProvider> builder) {
        builder.executes(context -> {
            disableModules();

            return SINGLE_SUCCESS;
        });

        builder.then(literal("rejoin").executes(context -> {
            disableModules();
            if (!new ReconnectCommand().reconnect()) {
                info("Disabled all modules, but you are not connected to a multiplayer server.");
            }

            return SINGLE_SUCCESS;
        }));
    }

    private void disableModules() {
        new ArrayList<>(Modules.get().getActive()).forEach(Module::toggle);
    }
}
