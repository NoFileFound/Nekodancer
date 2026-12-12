package org.nekodancer.packets.send.neko;

// Imports
import org.nekodancer.network.NetByteArray;
import org.nekodancer.packets.PacketOpcodes;
import org.psframework.network.PSSendPacket;
import org.psframework.network.PSSendPacketException;
import org.psframework.utils.PSByteArray;

public class PacketSendNekoMap extends PSSendPacket {
    private final long musicDuration;
    private final int mapId;
    private final boolean hasOverlay;
    private final int mapBoundsX;
    private final int mapBoundsY;
    private final int mapBoundsWidthX;
    private final int mapBoundsWidthY;

    /**
     * Creates a new send packet of SEND_NEKO_MAP.
     * @param musicDuration The music's duration.
     * @param mapId The map's id.
     * @param hasOverlay Has the map an overlay.
     * @param mapBoundsX The map bounds X.
     * @param mapBoundsY The map bounds Y.
     * @param mapBoundsWidthX The map bounds width X.
     * @param mapBoundsWidthY The map bounds width Y.
     */
    public PacketSendNekoMap(long musicDuration, int mapId, boolean hasOverlay, int mapBoundsX, int mapBoundsY, int mapBoundsWidthX, int mapBoundsWidthY) {
        super(PacketOpcodes.SEND_NEKO_MAP);
        this.musicDuration = musicDuration;
        this.mapId = mapId;
        this.hasOverlay = hasOverlay;
        this.mapBoundsX = mapBoundsX;
        this.mapBoundsY = mapBoundsY;
        this.mapBoundsWidthX = mapBoundsWidthX;
        this.mapBoundsWidthY = mapBoundsWidthY;
    }

    @Override
    public PSByteArray build() throws PSSendPacketException {
        NetByteArray packet = new NetByteArray();
        packet.writeUnsignedShort((int)this.musicDuration);
        packet.writeShort((short) this.mapId);
        packet.writeBoolean(this.hasOverlay);
        packet.writeShort((short) this.mapBoundsX);
        packet.writeShort((short) this.mapBoundsY);
        packet.writeShort((short) this.mapBoundsWidthX);
        packet.writeShort((short) this.mapBoundsWidthY);
        packet.writeShort((short) 7);
        packet.writeByte(8);
        return packet;
    }
}

/// TODO: FIX THIS.