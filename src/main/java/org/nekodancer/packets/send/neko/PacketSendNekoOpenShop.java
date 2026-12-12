package org.nekodancer.packets.send.neko;

// Imports
import java.util.List;
import java.util.Map;
import org.nekodancer.data.objects.ShopItemType;
import org.nekodancer.modules.ModuleShop;
import org.nekodancer.network.NetByteArray;
import org.nekodancer.packets.PacketOpcodes;
import org.psframework.network.PSSendPacket;
import org.psframework.network.PSSendPacketException;
import org.psframework.utils.PSByteArray;

public final class PacketSendNekoOpenShop extends PSSendPacket {
    private final int sushiCount;
    private final Map<ShopItemType, List<Integer>> playerShopItems;
    private final Map<ShopItemType, List<ModuleShop.ShopItem>> shopItems;
    private final Map<ShopItemType, Integer> equippedShopItems;
    private final int playerCatFurId;
    private final List<Integer> shopCatFurs;
    private final List<Integer> ownedCatFurs;

    /**
     * Creates a new player of SEND_NEKO_OPEN_SHOP.
     * @param sushiCount The player's shop sushi.
     * @param playerShopItems The player's owned shop items.
     * @param shopItems The server's shop items.
     * @param playerCatFurId The player's cat fur id.
     * @param shopCatFurs The server's shop cat furs.
     */
    public PacketSendNekoOpenShop(int sushiCount, Map<ShopItemType, List<Integer>> playerShopItems, Map<ShopItemType, List<ModuleShop.ShopItem>> shopItems, Map<ShopItemType, Integer> equippedShopItems, int playerCatFurId, List<Integer> shopCatFurs, List<Integer> ownedCatFurs) {
        super(PacketOpcodes.SEND_NEKO_OPEN_SHOP);
        this.sushiCount = sushiCount;
        this.playerShopItems = playerShopItems;
        this.shopItems = shopItems;
        this.equippedShopItems = equippedShopItems;
        this.playerCatFurId = playerCatFurId;
        this.shopCatFurs = shopCatFurs;
        this.ownedCatFurs = ownedCatFurs;
    }


    @Override
    public PSByteArray build() throws PSSendPacketException {
        NetByteArray packet = new NetByteArray();
        packet.writeInt(this.sushiCount);
        packet.writeByte(this.playerCatFurId);
        packet.writeByte(this.shopCatFurs.size());
        for (int furId : this.shopCatFurs) {
            packet.writeByte(furId);
            packet.writeShort((short) (this.ownedCatFurs.contains(furId) ? 0 : 300));
        }

        packet.writeByte(this.equippedShopItems.size());
        for (var entry : this.equippedShopItems.entrySet()) {
            int category = entry.getKey().ordinal();
            int itemId = entry.getValue();
            int globalItemId = 0;
            for (var item : this.shopItems.getOrDefault(entry.getKey(), List.of())) {
                if (item.itemId() == itemId) {
                    globalItemId = item.globalItemId();
                    break;
                }
            }

            int count = 1;
            for (var equippedEntry : this.equippedShopItems.entrySet())
                if (equippedEntry.getKey() != entry.getKey())
                    count++;

            packet.writeShort((short) globalItemId);
            packet.writeByte(category);
            packet.writeByte(count);
            packet.writeByte(category);
            packet.writeShort((short) itemId);
            for (var equippedEntry : this.equippedShopItems.entrySet()) {
                if (equippedEntry.getKey() == entry.getKey())
                    continue;

                packet.writeByte(equippedEntry.getKey().ordinal());
                packet.writeShort(equippedEntry.getValue().shortValue());
            }
        }

        int shopItemCount = this.shopItems.values().stream().mapToInt(List::size).sum();
        packet.writeShort((short) shopItemCount);
        for (var entry : this.shopItems.entrySet()) {
            int category = entry.getKey().ordinal();
            int visualCategory = category == 0 ? 1 : category == 10 ? 0 : category == 3 ? 4 : category == 7 ? 6 : category == 9 ? 7 : 2;
            List<Integer> ownedItems = this.playerShopItems.getOrDefault(entry.getKey(), List.of());
            for (var itemId : entry.getValue()) {
                boolean owned = ownedItems.contains(itemId.itemId());
                int price = owned ? 0 : 300;
                int count = 1;
                for (var equippedEntry : this.equippedShopItems.entrySet()) {
                    if (equippedEntry.getKey().ordinal() != category)
                        count++;
                }

                packet.writeShort((short) itemId.globalItemId());
                packet.writeByte(visualCategory);
                packet.writeShort((short) price);
                packet.writeByte(count);
                packet.writeByte(category);
                packet.writeShort((short) itemId.itemId());
                for (var equippedEntry : this.equippedShopItems.entrySet()) {
                    if (equippedEntry.getKey().ordinal() == category)
                        continue;

                    packet.writeByte(equippedEntry.getKey().ordinal());
                    packet.writeShort(equippedEntry.getValue().shortValue());
                }
            }
        }

        return packet;
    }
}