package org.nekodancer.packets.send.neko;

// Imports
import java.util.List;
import java.util.Map;
import org.nekodancer.data.objects.ShopItemType;
import org.nekodancer.network.NetByteArray;
import org.nekodancer.packets.PacketOpcodes;
import org.psframework.network.PSSendPacket;
import org.psframework.network.PSSendPacketException;
import org.psframework.utils.PSByteArray;

public final class PacketSendNekoOpenShop extends PSSendPacket {
    private final int sushiCount;
    private final Map<ShopItemType, List<Integer>> playerShopItems;
    private final Map<ShopItemType, List<Integer>> shopItems;
    private final Map<ShopItemType, Integer> equippedShopItems;
    private final int playerCatFurId;
    private final List<Integer> shopCatFurs;

    /**
     * Creates a new player of SEND_NEKO_OPEN_SHOP.
     * @param sushiCount The player's shop sushi.
     * @param playerShopItems The player's owned shop items.
     * @param shopItems The server's shop items.
     * @param playerCatFurId The player's cat fur id.
     * @param shopCatFurs The server's shop cat furs.
     */
    public PacketSendNekoOpenShop(int sushiCount, Map<ShopItemType, List<Integer>> playerShopItems, Map<ShopItemType, List<Integer>> shopItems, Map<ShopItemType, Integer> equippedShopItems, int playerCatFurId, List<Integer> shopCatFurs) {
        super(PacketOpcodes.SEND_NEKO_OPEN_SHOP);
        this.sushiCount = sushiCount;
        this.playerShopItems = playerShopItems;
        this.shopItems = shopItems;
        this.equippedShopItems = equippedShopItems;
        this.playerCatFurId = playerCatFurId;
        this.shopCatFurs = shopCatFurs;
    }


    @Override
    public PSByteArray build() throws PSSendPacketException {
        NetByteArray packet = new NetByteArray();
        packet.writeInt(this.sushiCount);
        packet.writeByte(this.playerCatFurId);
        packet.writeByte(this.shopCatFurs.size());
        for (var info : this.shopCatFurs) {
            packet.writeByte(info);
            packet.writeShort((short)300);
        }

        packet.writeByte(this.playerShopItems.values().stream().mapToInt(List::size).sum());

        for (var entry : this.playerShopItems.entrySet()) {
            int category = entry.getKey().ordinal();

            for (int itemId : entry.getValue()) {
                int count = 1;

                for (var equippedEntry : this.equippedShopItems.entrySet()) {
                    if (equippedEntry.getKey().ordinal() != category)
                        count++;
                }

                packet.writeShort((short) itemId);
                packet.writeByte(category);
                packet.writeByte(count);

                packet.writeByte(category);
                packet.writeShort((short) itemId);

                for (var equippedEntry : this.equippedShopItems.entrySet()) {
                    if (equippedEntry.getKey().ordinal() == category)
                        continue;

                    packet.writeByte(equippedEntry.getKey().ordinal());
                    packet.writeShort(equippedEntry.getValue().shortValue());
                }
            }
        }

        packet.writeShort((short) this.shopItems.values().stream().mapToInt(List::size).sum());
        for (var entry : this.shopItems.entrySet()) {
            int category = entry.getKey().ordinal();
            for (int itemId : entry.getValue()) {
                int cnt = 1;
                for (var equippedEntry : this.equippedShopItems.entrySet()) {
                    if (equippedEntry.getKey().ordinal() != category)
                        cnt++;
                }

                packet.writeShort((short) itemId);
                packet.writeByte(category == 0 ? 1 : category == 10 ? 0 : category == 3 ? 4 : category == 7 ? 6 : category == 9 ? 7 : 2);
                packet.writeShort((short) 300);
                packet.writeByte(cnt);
                packet.writeByte(category);
                packet.writeShort((short) itemId);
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