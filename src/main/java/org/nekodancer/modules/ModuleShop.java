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
    public final Map<ShopItemType, List<Integer>> shopItems = new LinkedHashMap<>() {{
        put(ShopItemType.HEAD_1, List.of(5000, 5001, 5002, 5005, 5008));
        put(ShopItemType.EYES, List.of(1000, 1004, 1002, 1006, 1008, 1010, 1012, 1014, 1016, 1018));
        put(ShopItemType.T_SHIRT, List.of(1, 5, 11, 13, 15, 17, 19, 21, 25, 28, 31));
        put(ShopItemType.PANTS, List.of(4, 9, 24, 35, 38, 40));
        put(ShopItemType.SHOES, List.of(3));
        put(ShopItemType.GLASSES, List.of(2001, 2004, 2007, 2010, 2014, 2016));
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
     * @param itemCategory The item's category.
     * @param itemId The item's id.
     */
    public void sendEquipItem(GamePlayer player, int itemCategory, int itemId) {

    }

    /**
     * Handles when the player purchases a regular shop item.
     * @param player The player's instance.
     * @param itemCategory The item's category.
     * @param itemId The item's id.
     */
    public void sendPurchaseItem(GamePlayer player, int itemCategory, int itemId) {
        var playerData = player.getPlayerData();
        if (itemCategory == 0) {
            if (!this.shopCatSkins.contains(itemId))
                return;

            if (playerData.getShopCatFurs().contains(itemId))
                return;

            if (playerData.shopSushi < 300)
                return;

            playerData.shopSushi -= 300;
            playerData.getShopCatFurs().add(itemId);
        } else if (itemCategory == 1) {
            ShopItemType type = null;
            for (var entry : this.shopItems.entrySet()) {
                if (entry.getValue().contains(itemId)) {
                    type = entry.getKey();
                    break;
                }
            }

            if (type == null)
                return;

            List<Integer> ownedItems = playerData.getShopItems().computeIfAbsent(type, key -> new ArrayList<>());
            if (ownedItems.contains(itemId) || playerData.shopSushi < 300)
                return;

            playerData.shopSushi -= 300;
            ownedItems.add(itemId);
        } else {
            return;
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
}