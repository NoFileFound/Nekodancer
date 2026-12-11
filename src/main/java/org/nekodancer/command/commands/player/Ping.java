package org.nekodancer.command.commands.player;

// Imports
import java.util.List;
import org.nekodancer.GamePlayer;
import org.nekodancer.GameServer;
import org.nekodancer.command.Command;
import org.nekodancer.command.CommandHandler;
import org.psframework.utils.PSRandom;

// Packets
import org.nekodancer.packets.send.informations.PacketSendPing;

@Command(name = "ping", description = "Sends the player's ping latency.")
@SuppressWarnings("unused")
public final class Ping implements CommandHandler {
    @Override
    public void execute(GamePlayer player, GameServer server, List<String> args) {
        player.lastPingPayload = PSRandom.nextInt(0, 250);
        player.lastPingTimeStart = System.currentTimeMillis();
        player.broadcastPacket(new PacketSendPing(player.lastPingPayload, true));
        CommandHandler.sendServerMessage(player, "~" + player.lastPingTimeEnd);
    }
}