package org.nekodancer.data.objects;

public class MusicNote
{
    private final int timeOffset;
    private final int flags;
    private final int lane;

    /**
     * Creates a music note.
     * @param timeOffset The time offset.
     * @param flags The flags.
     * @param lane The lane.
     */
    public MusicNote(int timeOffset, int flags, int lane)
    {
        this.timeOffset = timeOffset;
        this.flags = flags;
        this.lane = lane;
    }

    /**
     * Gets the time offset.
     * @return The time offset.
     */
    public int getTimeOffset()
    {
        return this.timeOffset;
    }

    /**
     * Gets the flags.
     * @return The flags.
     */
    public int getFlags()
    {
        return this.flags;
    }

    /**
     * Gets the lane.
     * @return The lane.
     */
    public int getLane()
    {
        return this.lane;
    }
}