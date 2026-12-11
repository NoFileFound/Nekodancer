package org.nekodancer.command.commands.admin;

// Imports
import java.util.List;
import org.nekodancer.GamePlayer;
import org.nekodancer.GameServer;
import org.nekodancer.command.Command;
import org.nekodancer.command.CommandHandler;

@Command(name = "restart", description = "Schedules a server restart after 120 seconds.", permission = Command.CommandPermission.ADMINISTRATOR)
@SuppressWarnings("unused")
public final class Restart implements CommandHandler {
    @Override
    public void execute(GamePlayer player, GameServer server, List<String> args) {
        server.sendServerRestart(120);
        CommandHandler.sendServerMessage(player, "The server has been scheduled to restart in 120 seconds.");
    }
}