package org.nekodancer.database.data;

// Imports
import dev.morphia.annotations.Embedded;
import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.nekodancer.data.objects.PlayerGender;
import org.nekodancer.data.objects.ShopItemType;
import org.nekodancer.data.objects.StaffRoleType;
import org.nekodancer.utils.Utils;

@Entity("accounts")
public class PlayerEntity {
    @Id private int accountId;
    private String username;
    public String emailAddress;
    public String password;
    public long playedTime;
    private long createdDate;
    private List<StaffRoleType> staffRoles;
    public boolean hasPublicAuthorization;
    private List<String> friendList;
    private List<String> ignoredList;
    public PlayerGender playerGender;
    public long lastConnectedTime;
    public int shopSushi;
    public String soulmate;
    public String tribeName;
    public TribeEntry.TribeRank tribeRank;
    public int playerKarma;
    public int cafeReputation;
    public int currentCatFurId;
    private List<MusicInfo> personalMusicPlaylist;
    private Map<ShopItemType, List<Integer>> shopItems;
    private List<Integer> shopCatFurs;
    private Map<ShopItemType, Integer> equippedShopItems;
    public int roundsCount;
    public int roundsCompleted;
    public int roundsCompletedPerfect;

    /**
     * Creates a new player entity.
     */
    public PlayerEntity() {
        // Required by Morphia.
        this.staffRoles = new ArrayList<>();
        this.friendList = new ArrayList<>();
        this.ignoredList = new ArrayList<>();
        this.tribeRank = new TribeEntry.TribeRank();
        this.personalMusicPlaylist = new ArrayList<>();
        this.shopItems = new HashMap<>();
        this.equippedShopItems = new HashMap<>();
        this.shopCatFurs = new ArrayList<>();
    }

    /**
     * Creates a new player entity.
     * @param username The player's username.
     * @param password The player's password.
     * @param email The player's email address.
     */
    public PlayerEntity(final int accountId, final String username, final String password, final String email, final String ipAddress) {
        this();
        this.accountId = accountId;
        this.username = username;
        this.emailAddress = email;
        this.password = password;
        this.createdDate = Utils.getUnixTime();
        this.hasPublicAuthorization = false;
        this.playerGender = PlayerGender.FEMALE;
        this.soulmate = "";
        this.tribeName = "";
        this.currentCatFurId = 1;
        this.shopItems.put(ShopItemType.PANTS, List.of(4));
        this.shopItems.put(ShopItemType.T_SHIRT, List.of(1));
        this.shopItems.put(ShopItemType.EYES, List.of(1000));
        this.equippedShopItems.put(ShopItemType.PANTS, 4);
        this.equippedShopItems.put(ShopItemType.T_SHIRT, 1);
        this.equippedShopItems.put(ShopItemType.EYES, 1000);
    }

    /**
     * Creates a new player entity.
     * @param username The player's username.
     */
    public PlayerEntity(String username, String ipAddress) {
        this(0, username, "", "", ipAddress);
    }

    /**
     * Gets the player's account id.
     * @return The player's account id.
     */
    public int getAccountId() {
        return this.accountId;
    }

    /**
     * Gets the player's created date.
     * @return The player's created date.
     */
    public long getCreatedDate() {
        return this.createdDate;
    }

    /**
     * Gets the player's friend list.
     * @return The player's friend list.
     */
    public List<String> getFriendList() {
        return this.friendList;
    }

    /**
     * Gets the player's ignored list.
     * @return The player's blocked list.
     */
    public List<String> getIgnoredList() {
        return this.ignoredList;
    }

    /**
     * Gets the player's shop cat furs.
     * @return The player's shop cat furs.
     */
    public List<Integer> getShopCatFurs() {
        return this.shopCatFurs;
    }

    /**
     * Gets the player's shop items.
     * @return The player's shop items.
     */
    public Map<ShopItemType, List<Integer>> getShopItems() {
        return this.shopItems;
    }

    /**
     * Gets the player's equipped shop items.
     * @return The player's equipped shop items.
     */
    public Map<ShopItemType, Integer> getEquippedShopItems() {
        return this.equippedShopItems;
    }

    /**
     * Gets the player's personal music playlist.
     * @return The player's personal music playlist.
     */
    public List<MusicInfo> getPersonalMusicPlaylist() {
        return this.personalMusicPlaylist;
    }

    /**
     * Gets the player's staff roles.
     * @return The player's staff roles.
     */
    public List<StaffRoleType> getStaffRoles() {
        return this.staffRoles;
    }

    /**
     * Gets the player's name.
     * @return The player's name.
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Creates a music info.
     */
    @Embedded
    public static class MusicInfo {
        @Id private int musicId;
        private String musicTitle;
        private String musicBackgroundImage;
        private String ytId;

        /**
         * Creates a new music info.
         */
        public MusicInfo() {
            // Required by Morphia.
        }

        /**
         * Creates a new music info.
         * @param musicId The music's id.
         * @param musicTitle The music's title.
         * @param musicBackgroundImage The music's background image.
         */
        public MusicInfo(int musicId, String musicTitle, String musicBackgroundImage, String ytId) {
            this();
            this.musicId = musicId;
            this.musicTitle = musicTitle;
            this.musicBackgroundImage = musicBackgroundImage;
            this.ytId = ytId;
        }

        /**
         * Gets the music's id.
         * @return The music's id.
         */
        public int getMusicId() {
            return this.musicId;
        }

        /**
         * Gets the music's title name.
         * @return The music's title name.
         */
        public String getMusicTitle() {
            return this.musicTitle;
        }

        /**
         * Gets the music's background image.
         * @return The music's background image.
         */
        public String getMusicBackgroundImage() {
            return this.musicBackgroundImage;
        }

        /**
         * Gets the youtube's video id.
         * @return The youtube's video id.
         */
        public String getYoutubeVideoId() {
            return this.ytId;
        }
    }
}