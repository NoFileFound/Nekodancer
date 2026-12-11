package org.nekodancer.command.commands.admin;

// Imports
import java.util.List;
import org.nekodancer.GamePlayer;
import org.nekodancer.GameServer;
import org.nekodancer.command.Command;
import org.nekodancer.command.CommandHandler;
import org.nekodancer.database.data.PlayerEntity;

@Command(name = "playersql", usage = "[playerName]", description = "Updates the database of a specified player.", permission = Command.CommandPermission.ADMINISTRATOR, requiredArgs = 1)
@SuppressWarnings("unused")
public final class Playersql implements CommandHandler {
    @Override
    public void execute(GamePlayer player, GameServer server, List<String> args) {
        PlayerEntity playerAccount = server.getDatabase().loadPlayerByName(args.getFirst());
        if (playerAccount == null) {
            CommandHandler.sendServerMessage(player, "The supplied argument isn't a valid nickname.");
            return;
        }

        server.getDatabase().savePlayer(playerAccount);
        CommandHandler.sendServerMessage(player, String.format("Successfully saved the database of the player %s", playerAccount.getUsername()));
    }
}