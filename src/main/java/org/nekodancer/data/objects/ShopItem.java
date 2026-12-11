package org.nekodancer.data.objects;

// Imports
import dev.morphia.annotations.Embedded;

@Embedded
public final class ShopItem {
    public ShopItemType shopItemType;
    public int shopItemId;

    /**
     * Creates a new shop item info.
     */
    public ShopItem() {
        // For Morphia.
    }

    /**
     * Creates a new shop item info.
     * @param shopItemType The shop item's category.
     * @param shopItemId The shop item's id.
     */
    public ShopItem(ShopItemType shopItemType, int shopItemId) {
        this();
        this.shopItemType = shopItemType;
        this.shopItemId = shopItemId;
    }
}