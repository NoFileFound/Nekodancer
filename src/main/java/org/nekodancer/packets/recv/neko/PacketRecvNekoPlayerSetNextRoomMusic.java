package org.nekodancer.packets.recv.neko;

// Imports
import org.nekodancer.GamePlayer;
import org.nekodancer.GameRoom;
import org.nekodancer.database.data.MusicData;
import org.psframework.network.PSPacket;
import org.psframework.network.PSReceivePacket;
import org.psframework.network.PSReceivePacketException;
import org.nekodancer.GameServer;
import org.nekodancer.network.NetByteArray;
import org.nekodancer.network.NetSession;
import org.nekodancer.packets.PacketOpcodes;

// Packets
import org.nekodancer.packets.send.neko.PacketSendNekoPlayerPersonalMusicPlaylist;

@SuppressWarnings("unused")
@PSPacket(id = PacketOpcodes.RECV_NEKO_PLAYER_SET_NEXT_ROOM_MUSIC)
public final class PacketRecvNekoPlayerSetNextRoomMusic extends PSReceivePacket<GameServer, NetSession, NetByteArray> {
    @Override
    public void handle(GameServer gameServer, NetSession client, NetByteArray psHeader, NetByteArray psData) throws PSReceivePacketException {
        int musicId = psData.readInt();
        MusicData musicData = gameServer.getDatabase().getMusicDataByInternalId(musicId);
        if (musicData == null)
            return;

        GamePlayer player = client.getPlayer();
        GameRoom room = client.getPlayer().getPlayerRoom();
        if (!player.canSelectMusic)
            return;

        player.broadcastPacket(new PacketSendNekoPlayerPersonalMusicPlaylist(player.getPlayerData().getPersonalMusicPlaylist(), true, musicId));
        player.canSelectMusic = false;
        room.sendInitRoomMusic(musicData, player);
    }
}