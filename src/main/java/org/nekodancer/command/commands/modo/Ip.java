package org.nekodancer.command.commands.modo;

// Imports
import java.util.List;
import org.nekodancer.GamePlayer;
import org.nekodancer.GameServer;
import org.nekodancer.command.Command;
import org.nekodancer.command.CommandHandler;
import org.nekodancer.utils.Utils;

@Command(name = "ip", usage = "[playerName]", description = "Gives the IP and country of a connected player.", permission = {Command.CommandPermission.MODERATOR, Command.CommandPermission.ADMINISTRATOR}, requiredArgs = 1)
@SuppressWarnings("unused")
public final class Ip implements CommandHandler {
    @Override
    public void execute(GamePlayer player, GameServer server, List<String> args) {
        String playerName = args.getFirst();
        GamePlayer playerClient = server.getPlayers().get(playerName);
        if (playerClient == null) {
            CommandHandler.sendServerMessage(player, "The supplied argument is neither a valid nickname.");
            return;
        }

        try {
            var info = server.getGeoIP().lookup(playerClient.getIpAddress());
            CommandHandler.sendServerMessage(player, String.format("<BV>%s</BV>'s IP address: %s\n%s - %s (%s) - Community [%s]", playerClient.getPlayerName(), Utils.encodeIP(playerClient.getIpAddress()), info.countryCode().toUpperCase(), info.country(), info.region(), playerClient.getPlayerCommunity()));
        } catch (Exception ignored) {
            CommandHandler.sendServerMessage(player, String.format("Unable to get %s's IP address.", playerClient.getPlayerName()));
        }
    }
}