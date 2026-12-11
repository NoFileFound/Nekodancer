package org.nekodancer.packets.recv.informations;

// Imports
import org.nekodancer.GamePlayer;
import org.psframework.network.PSPacket;
import org.psframework.network.PSReceivePacket;
import org.psframework.network.PSReceivePacketException;
import org.nekodancer.GameServer;
import org.nekodancer.network.NetByteArray;
import org.nekodancer.network.NetSession;
import org.nekodancer.packets.PacketOpcodes;

@SuppressWarnings("unused")
@PSPacket(id = PacketOpcodes.RECV_PONG)
public final class PacketRecvPong extends PSReceivePacket<GameServer, NetSession, NetByteArray> {
    @Override
    public void handle(GameServer gameServer, NetSession client, NetByteArray psHeader, NetByteArray psData) throws PSReceivePacketException {
        int value = psData.readByte();
        GamePlayer player = client.getPlayer();
        if (value != player.lastPingPayload) {
            player.disconnect(false);
            return;
        }

        player.lastPingTimeEnd = (int) (System.currentTimeMillis() - player.lastPingTimeStart);
    }
}