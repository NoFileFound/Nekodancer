package org.nekodancer.data.objects;

public class MusicNote {
    private final int timeOffset;
    private final int flags;
    private final int noteType;

    /**
     * Creates a music note.
     * @param timeOffset The time offset.
     * @param flags The flags bitmask.
     * @param noteType The note category/type.
     */
    public MusicNote(int timeOffset, int flags, int noteType) {
        this.timeOffset = timeOffset;
        this.flags = flags;
        this.noteType = noteType;
    }

    /**
     * Gets the time offset.
     * @return The time offset.
     */
    public int getTimeOffset() {
        return this.timeOffset;
    }

    /**
     * Gets the flags.
     * @return The flags bitmask.
     */
    public int getFlags() {
        return this.flags;
    }

    /**
     * Gets the note category/type.
     * @return The note category/type.
     */
    public int getNoteType() {
        return this.noteType;
    }
}