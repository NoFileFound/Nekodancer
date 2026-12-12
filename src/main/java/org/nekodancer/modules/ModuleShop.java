package org.nekodancer.modules;

// Imports
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.nekodancer.GamePlayer;
import org.nekodancer.GameServer;
import org.nekodancer.data.objects.ShopItemType;
import org.nekodancer.modules.impl.ModuleServer;

// Packets
import org.nekodancer.packets.send.neko.PacketSendNekoOpenShop;

public final class ModuleShop extends ModuleServer {
    public final Map<ShopItemType, List<ShopItem>> shopItems = new LinkedHashMap<>() {{
        put(ShopItemType.HEAD_1, List.of(new ShopItem(5000, 1), new ShopItem(5001, 2), new ShopItem(5002, 3), new ShopItem(5005, 4), new ShopItem(5008, 5)));
        put(ShopItemType.EYES, List.of(new ShopItem(1000, 6), new ShopItem(1004, 7), new ShopItem(1002, 8), new ShopItem(1006, 9), new ShopItem(1008, 10), new ShopItem(1010, 11), new ShopItem(1012, 12), new ShopItem(1014, 13), new ShopItem(1016, 14), new ShopItem(1018, 15)));
        put(ShopItemType.T_SHIRT, List.of(new ShopItem(1, 16), new ShopItem(5, 17), new ShopItem(11, 18), new ShopItem(13, 19), new ShopItem(15, 20), new ShopItem(17, 21), new ShopItem(19, 22), new ShopItem(21, 23), new ShopItem(25, 24), new ShopItem(28, 25), new ShopItem(31, 26)));
        put(ShopItemType.PANTS, List.of(new ShopItem(4, 27), new ShopItem(9, 28), new ShopItem(24, 29), new ShopItem(35, 30), new ShopItem(38, 31), new ShopItem(40, 32)));
        put(ShopItemType.SHOES, List.of(new ShopItem(3, 33)));
        put(ShopItemType.GLASSES, List.of(new ShopItem(2001, 34), new ShopItem(2004, 35), new ShopItem(2007, 36), new ShopItem(2010, 37), new ShopItem(2014, 38), new ShopItem(2016, 39)));
    }};

    public final List<Integer> shopCatSkins = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));

    /**
     * Creates a shop module.
     *
     * @param server The game server.
     */
    public ModuleShop(GameServer server) {
        super(server);
    }

    /**
     * Handles when the player equips a shop item.
     * @param player The player's instance.
     * @param itemType The item's type.
     * @param itemId The item's id.
     */
    public void sendEquipItem(GamePlayer player, int itemType, int itemId) {
        var playerData = player.getPlayerData();
        if (itemType == 0) {
            if (!playerData.getShopCatFurs().contains(itemId))
                return;

            playerData.currentCatFurId = itemId;
        } else if (itemType == 1) {
            ShopItemType type = null;
            ShopItem shopItem = null;
            for (var entry : this.shopItems.entrySet()) {
                for (var item : entry.getValue()) {
                    if (item.globalItemId() == itemId) {
                        type = entry.getKey();
                        shopItem = item;
                        break;
                    }
                }

                if (shopItem != null)
                    break;
            }

            if (shopItem == null)
                return;

            List<Integer> ownedItems = playerData.getShopItems().get(type);
            if (ownedItems == null || !ownedItems.contains(shopItem.itemId()))
                return;

            playerData.getEquippedShopItems().put(type, shopItem.itemId());
        }

        this.sendOpenShopWindow(player);
    }

    /**
     * Handles when the player purchases a regular shop item.
     * @param player The player's instance.
     * @param itemType The item's type.
     * @param itemId The item's id.
     */
    public void sendPurchaseItem(GamePlayer player, int itemType, int itemId) {
        var playerData = player.getPlayerData();
        if (itemType == 0) {
            if (!this.shopCatSkins.contains(itemId))
                return;

            if (playerData.getShopCatFurs().contains(itemId))
                return;

            if (playerData.shopSushi < 300)
                return;

            playerData.shopSushi -= 300;
            playerData.getShopCatFurs().add(itemId);
        } else if (itemType == 1) {
            ShopItemType type = null;
            ShopItem shopItem = null;
            for (var entry : this.shopItems.entrySet()) {
                for (var item : entry.getValue()) {
                    if (item.globalItemId() == itemId) {
                        type = entry.getKey();
                        shopItem = item;
                        break;
                    }
                }

                if (shopItem != null)
                    break;
            }

            if (shopItem == null)
                return;

            List<Integer> ownedItems = playerData.getShopItems().computeIfAbsent(type, _ -> new ArrayList<>());
            if (ownedItems.contains(shopItem.itemId()) || playerData.shopSushi < 300)
                return;

            playerData.shopSushi -= 300;
            ownedItems.add(shopItem.itemId());
        }

        this.sendOpenShopWindow(player);
    }

    /**
     * Handles when the player opens the shop.
     * @param player The player's instance.
     */
    public void sendOpenShopWindow(GamePlayer player) {
        player.broadcastPacket(new PacketSendNekoOpenShop(player.getPlayerData().shopSushi, player.getPlayerData().getShopItems(), shopItems, player.getPlayerData().getEquippedShopItems(), player.getPlayerData().currentCatFurId, shopCatSkins, player.getPlayerData().getShopCatFurs()));
    }

    /**
     * Creates a new shop item.
     * @param itemId The shop item's id.
     * @param globalItemId The shop item's global id.
     */
    public record ShopItem(int itemId, int globalItemId) {}
}