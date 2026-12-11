package org.nekodancer.database.data;

// Imports
import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import org.psframework.utils.PSBase64;

@Entity(value = "musicdata")
public class MusicData {
    @Id private int id;
    private String youtubeId;
    private String url;
    private String title;
    private long duration;
    private String author;
    private String payloadData; // base64

    /**
     * Creates a new music data.
     */
    public MusicData() {
        // Required by Morphia.
    }

    /**
     * Creates a new music data.
     * @param id The music's id.
     * @param url The music's url.
     * @param title The music's title.
     * @param duration The music's duration.
     * @param author The music's requested author.
     * @param payloadData The music's payload data.
     */
    public MusicData(int id, String youtubeId, String url, String title, long duration, String author, String payloadData) {
        this();
        this.id = id;
        this.youtubeId = youtubeId;
        this.url = url;
        this.title = title;
        this.duration = duration;
        this.author = author;
        this.payloadData = payloadData;
    }

    /**
     * Gets the music's id.
     * @return The music's id.
     */
    public int getId() {
        return this.id;
    }

    /**
     * Gets the music's youtube id.
     * @return The music's youtube id.
     */
    public String getYoutubeId() {
        return this.youtubeId;
    }

    /**
     * Gets the music's url.
     * @return The music's url.
     */
    public String getUrl() {
        return this.url;
    }

    /**
     * Gets the music's title.
     * @return The music's title.
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * Gets the music's duration.
     * @return The music's duration.
     */
    public long getDuration() {
        return this.duration;
    }

    /**
     * Gets the music's author.
     * @return The music's author.
     */
    public String getAuthor() {
        return this.author;
    }

    /**
     * Gets the music's payload data.
     * @return The music's payload data.
     */
    public byte[] getPayloadData() {
        return PSBase64.decode(this.payloadData.getBytes());
    }
}