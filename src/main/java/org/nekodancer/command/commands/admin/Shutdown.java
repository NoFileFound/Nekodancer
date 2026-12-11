package org.nekodancer.command.commands.admin;

// Imports
import java.util.List;
import org.nekodancer.GamePlayer;
import org.nekodancer.GameServer;
import org.nekodancer.command.Command;
import org.nekodancer.command.CommandHandler;

@Command(name = "shutdown", description = "Shutdowns the server.", permission = Command.CommandPermission.ADMINISTRATOR)
@SuppressWarnings("unused")
public final class Shutdown implements CommandHandler {
    @Override
    public void execute(GamePlayer player, GameServer server, List<String> args) {
        new Thread(server::stop, "GameServer-Shutdown").start();
    }
}