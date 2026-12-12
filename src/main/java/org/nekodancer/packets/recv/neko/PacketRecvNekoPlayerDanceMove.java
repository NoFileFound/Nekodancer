package org.nekodancer.packets.recv.neko;

// Imports
import org.nekodancer.GamePlayer;
import org.nekodancer.packets.send.neko.PacketSendNekoMusicJudgment;
import org.psframework.network.PSPacket;
import org.psframework.network.PSReceivePacket;
import org.psframework.network.PSReceivePacketException;
import org.nekodancer.GameServer;
import org.nekodancer.network.NetByteArray;
import org.nekodancer.network.NetSession;
import org.nekodancer.packets.PacketOpcodes;

// Packets
import org.nekodancer.packets.send.neko.PacketSendNekoPlayerDanceMove;
import org.psframework.network.PSSendPacket;
import org.psframework.network.PSSendPacketException;
import org.psframework.utils.PSByteArray;

@SuppressWarnings("unused")
@PSPacket(id = PacketOpcodes.RECV_NEKO_PLAYER_DANCE_MOVE)
public class PacketRecvNekoPlayerDanceMove extends PSReceivePacket<GameServer, NetSession, NetByteArray> {
    @Override
    public void handle(GameServer gameServer, NetSession client, NetByteArray psHeader, NetByteArray psData) throws PSReceivePacketException {
        int unk = psData.readByte();
        int musicTime = psData.readInt();
        int direction = psData.readByte();
        int type = psData.readByte();
        GamePlayer player = client.getPlayer();


        if (player.getPlayerRoom().getIsCurrentlyPlay()) {
            player.broadcastPacket(new PacketSendNekoMusicJudgment(true, 100, 100, 100));
        }


        player.getPlayerRoom().broadcastPacket(player, new PacketSendNekoPlayerDanceMove(player.getSessionId(), direction, type));
    }
}