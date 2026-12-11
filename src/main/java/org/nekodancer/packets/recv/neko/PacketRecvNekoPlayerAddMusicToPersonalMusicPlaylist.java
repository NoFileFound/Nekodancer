package org.nekodancer.packets.recv.neko;

// Imports
import java.util.List;
import org.nekodancer.GamePlayer;
import org.nekodancer.GameServer;
import org.nekodancer.database.data.MusicData;
import org.nekodancer.database.data.PlayerEntity;
import org.nekodancer.network.NetByteArray;
import org.nekodancer.network.NetSession;
import org.nekodancer.packets.PacketOpcodes;
import org.nekodancer.utils.Utils;
import org.psframework.network.PSPacket;
import org.psframework.network.PSReceivePacket;
import org.psframework.network.PSReceivePacketException;

// Packets
import org.nekodancer.packets.send.neko.PacketSendNekoPlayerPersonalMusicPlaylist;
import org.nekodancer.packets.send.chat.PacketSendServerMessage;

@SuppressWarnings("unused")
@PSPacket(id = PacketOpcodes.RECV_NEKO_PLAYER_ADD_MUSIC_TO_PERSONAL_MUSIC_PLAYLIST)
public final class PacketRecvNekoPlayerAddMusicToPersonalMusicPlaylist extends PSReceivePacket<GameServer, NetSession, NetByteArray> {
    @Override
    public void handle(GameServer gameServer, NetSession client, NetByteArray psHeader, NetByteArray psData) throws PSReceivePacketException {
        String url = psData.readUTF();
        GamePlayer player = client.getPlayer();
        String ytId = Utils.getYoutubeID(url);
        if (ytId == null) {
            player.broadcastPacket(new PacketSendServerMessage(true, "Error 1000: The provided url is not a valid YouTube url."));
            player.broadcastPacket(new PacketSendNekoPlayerPersonalMusicPlaylist(player.getPlayerData().getPersonalMusicPlaylist(), true, player.getPlayerRoom().lastMusicId));
            return;
        }

        MusicData musicData = gameServer.getDatabase().getMusicDataById(ytId);
        if (musicData == null) {
            player.broadcastPacket(new PacketSendServerMessage(true, "Error 1001: You have to contact admin to request your song."));
            player.broadcastPacket(new PacketSendNekoPlayerPersonalMusicPlaylist(player.getPlayerData().getPersonalMusicPlaylist(), true, player.getPlayerRoom().lastMusicId));
            return;
        }

        List<PlayerEntity.MusicInfo> playlist = player.getPlayerData().getPersonalMusicPlaylist();
        if (playlist.stream().noneMatch(music -> music.getYoutubeVideoId().equals(ytId)))
            playlist.add(new PlayerEntity.MusicInfo(musicData.getId(), musicData.getTitle(), "https://img.youtube.com/vi/" + ytId + "/maxresdefault.jpg", ytId));

        player.broadcastPacket(new PacketSendNekoPlayerPersonalMusicPlaylist(player.getPlayerData().getPersonalMusicPlaylist(), true, player.getPlayerRoom().lastMusicId));
    }
}