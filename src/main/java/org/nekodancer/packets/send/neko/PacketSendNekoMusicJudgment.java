package org.nekodancer.packets.send.neko;

// Imports
import org.psframework.network.PSSendPacket;
import org.psframework.network.PSSendPacketException;
import org.psframework.utils.PSByteArray;
import org.nekodancer.packets.PacketOpcodes;

public final class PacketSendNekoMusicJudgment extends PSSendPacket {
    private final boolean enabled;
    private final int perfect;
    private final int nice;
    private final int okay;

    /**
     * Creates a new packet of SEND_NEKO_MUSIC_JUDGMENT.
     * @param enabled Is the judgment enabled.
     * @param perfect The perfect note.
     * @param nice The nice note.
     * @param okay The okay note.
     */
    public PacketSendNekoMusicJudgment(boolean enabled, int perfect, int nice, int okay) {
        super(PacketOpcodes.SEND_NEKO_MUSIC_JUDGMENT);
        this.enabled = enabled;
        this.perfect = perfect;
        this.nice = nice;
        this.okay = okay;
    }


    @Override
    public PSByteArray build() throws PSSendPacketException {
        PSByteArray packet = new PSByteArray();
        packet.writeBoolean(this.enabled);
        packet.writeShort((short) this.perfect);
        packet.writeShort((short) this.nice);
        packet.writeShort((short) this.okay);
        return packet;
    }
}