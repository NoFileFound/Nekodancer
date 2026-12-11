package org.nekodancer.command.commands.admin;

// Imports
import java.util.List;
import org.nekodancer.GamePlayer;
import org.nekodancer.GameServer;
import org.nekodancer.command.Command;
import org.nekodancer.command.CommandHandler;

@Command(name = "updatesql", description = "Updates the database of all players.", permission = Command.CommandPermission.ADMINISTRATOR)
@SuppressWarnings("unused")
public final class Updatesql implements CommandHandler {
    @Override
    public void execute(GamePlayer player, GameServer server, List<String> args) {
        server.saveDatabase();
        CommandHandler.sendServerMessage(player, "Successfully updated the database.");
    }
}