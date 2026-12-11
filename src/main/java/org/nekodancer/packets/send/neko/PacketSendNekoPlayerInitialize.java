package org.nekodancer.packets.send.neko;

// Imports
import java.util.List;
import org.nekodancer.data.objects.MusicNote;
import org.nekodancer.network.NetByteArray;
import org.nekodancer.packets.PacketOpcodes;
import org.psframework.network.PSSendPacket;
import org.psframework.network.PSSendPacketException;
import org.psframework.utils.PSByteArray;

public final class PacketSendNekoPlayerInitialize extends PSSendPacket {
    private final String playerName;
    private final String songTitle;
    private final String songUrl;
    private final int songPosition;
    private final boolean specialMode;
    private final List<MusicNote> notes;

    /**
     * Creates a new send packet of SEND_NEKO_PLAYER_INITIALIZE.
     * @param playerName The name of the player who started the song.
     * @param songTitle The title of the song.
     * @param songUrl The song's url.
     * @param songPosition The song's position on the track.
     * @param specialMode is the note missed.
     * @param notes The music notes.
     */
    public PacketSendNekoPlayerInitialize(String playerName, String songTitle, String songUrl, int songPosition, boolean specialMode, List<MusicNote> notes) {
        super(PacketOpcodes.SEND_NEKO_PLAYER_INITIALIZE);
        this.playerName = playerName;
        this.songTitle = songTitle;
        this.songUrl = songUrl;
        this.songPosition = songPosition;
        this.specialMode = specialMode;
        this.notes = notes;
    }

    @Override
    public PSByteArray build() throws PSSendPacketException {
        NetByteArray packet = new NetByteArray();
        packet.writeUTF(this.playerName, true);
        packet.writeUTF(this.songTitle, true);
        packet.writeUTF(this.songUrl, true);
        packet.writeInt(this.songPosition);
        packet.writeBoolean(this.specialMode);
        for (MusicNote note : this.notes)
        {
            packet.writeInt(note.getTimeOffset());
            packet.writeByte(note.getFlags());
            packet.writeByte(note.getLane());
        }

        return packet;
    }
}