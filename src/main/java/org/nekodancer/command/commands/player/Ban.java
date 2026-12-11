package org.nekodancer.command.commands.player;

// Imports
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.nekodancer.GamePlayer;
import org.nekodancer.GameRoom;
import org.nekodancer.GameServer;
import org.nekodancer.command.Command;
import org.nekodancer.command.CommandHandler;
import org.nekodancer.data.objects.StaffRoleType;

// Packets
import org.nekodancer.packets.send.chat.PacketSendServerMessage;

@Command(name = "ban", usage = "[playerName] [hours] [reason]", description = "Bans the player name.", permission = Command.CommandPermission.PLAYER, requiredArgs = 1)
@SuppressWarnings("unused")
public final class Ban implements CommandHandler {
    @Override
    public void execute(GamePlayer player, GameServer server, List<String> args) {
        String playerName = args.getFirst();
        if (args.size() >= 3 && (player.hasStaffPermission(StaffRoleType.ARBITRE, false) || player.hasStaffPermission(StaffRoleType.PRIVATE_MODO, false) || player.hasStaffPermission(StaffRoleType.PUBLIC_MODO, false) || player.hasStaffPermission(StaffRoleType.ADMIN, false))) {
            try {
                server.sendPlayerBan(playerName, Integer.parseInt(args.get(1)), String.join(" ", args.subList(2, args.size())), player, false);
            } catch (NumberFormatException ignored) {
                CommandHandler.sendServerMessage(player, "Invalid number.");
            }

            return;
        }

        if (args.size() != 1)
            return;

        GameRoom room = player.getPlayerRoom();
        GamePlayer client = server.getPlayers().get(playerName);
        if (client == null || client == player || client.getPlayerRoom() != room)
            return;

        if (player.getPlayerName().equalsIgnoreCase(client.getPlayerName()))
            return;

        String roomName = client.getRoomName();
        Set<String> votes = client.getVoteBans().computeIfAbsent(roomName, key -> new HashSet<>());
        if (!votes.add(player.getPlayerName()))
            return;

        if (votes.size() >= (int) Math.ceil(room.getDistinctPlayerCount() * 0.9) && room.getDistinctPlayerCount() >= 4) {
            votes.clear();
            client.getPlayerRoom().broadcastPacket(client, new PacketSendServerMessage(true, String.format("%s o/", client.getPlayerName())));
            client.sendEnterRoom("", "");
            server.getTempRestrictedRoomTimer(client.getPlayerName(), roomName).schedule();
        }
    }
}