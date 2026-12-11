package org.nekodancer.command.commands.modo;

// Imports
import java.util.List;
import org.nekodancer.GamePlayer;
import org.nekodancer.GameServer;
import org.nekodancer.command.Command;
import org.nekodancer.command.CommandHandler;

@Command(name = "max", description = "Gives the maximum number of players connected since the last reboot.", permission = {Command.CommandPermission.MODERATOR, Command.CommandPermission.ADMINISTRATOR})
@SuppressWarnings("unused")
public final class Max implements CommandHandler {
    @Override
    public void execute(GamePlayer player, GameServer server, List<String> args) {
        CommandHandler.sendServerMessage(player, String.format("Maximum number of players connected since the last reboot: <BV>%d</BV>.", server.getMaximumPlayerCount().size()));
    }
}