package org.nekodancer.modules;

// Imports
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import org.nekodancer.GameServer;
import org.nekodancer.data.objects.MusicNote;
import org.nekodancer.modules.impl.ModuleServer;

public final class ModuleMusic extends ModuleServer {
    /**
     * Creates a new server module.
     * @param server The game's server.
     */
    public ModuleMusic(GameServer server) {
        super(server);
    }

    /**
     * Decodes the music notes.
     * @param payload The music note's payload.
     * @return A list of music notes.
     */
    public static List<MusicNote> decodeMusicNotes(byte[] payload) {
        ByteBuffer buffer = ByteBuffer.wrap(payload).order(ByteOrder.BIG_ENDIAN);
        List<MusicNote> notes = new ArrayList<>();
        while (buffer.remaining() >= 6) {
            int timestamp = buffer.getInt();
            int flags = Byte.toUnsignedInt(buffer.get());
            int lane = Byte.toUnsignedInt(buffer.get());
            notes.add(new MusicNote(timestamp, flags, lane));
        }

        return notes;
    }
}