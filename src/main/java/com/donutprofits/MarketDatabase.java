
package com.donutprofits;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MarketDatabase {

    public enum Module {
        AUCTION_FLIPS,
        CRAFTS,
        FARMABLE,
        ORDER_FLIPS
    }

    public static class ItemPrice {
        public final String itemId;
        public final String displayName;

        public double shopPrice;
        public double auctionPrice;
        public double orderPrice;

        public double craftCost;
        public double farmCost;

        public ItemPrice(String itemId, String displayName) {
            this.itemId = itemId;
            this.displayName = displayName;
        }
    }

    private static final Map<String, ItemPrice> ITEMS =
        new ConcurrentHashMap<>();

    public static void addItem(String id, String name) {
        ITEMS.putIfAbsent(id, new ItemPrice(id, name));
    }

    public static ItemPrice getItem(String id) {
        return ITEMS.get(id);
    }

    public static void updateShopPrice(String id, double price) {
        ItemPrice item = ITEMS.get(id);
        if (item != null && price >= 0) {
            item.shopPrice = price;
        }
    }

    public static void updateAuctionPrice(String id, double price) {
        ItemPrice item = ITEMS.get(id);
        if (item != null && price >= 0) {
            item.auctionPrice = price;
        }
    }

    public static void updateOrderPrice(String id, double price) {
        ItemPrice item = ITEMS.get(id);
        if (item != null && price >= 0) {
            item.orderPrice = price;
        }
    }

    public static void updateCraftCost(String id, double cost) {
        ItemPrice item = ITEMS.get(id);
        if (item != null && cost >= 0) {
            item.craftCost = cost;
        }
    }

    public static void updateFarmCost(String id, double cost) {
        ItemPrice item = ITEMS.get(id);
        if (item != null && cost >= 0) {
            item.farmCost = cost;
        }
    }

    public static Collection<ItemPrice> getAllItems() {
        return ITEMS.values();
    }

    public static double calculateProfit(
        double purchasePrice,
        double sellingPrice,
        int quantity
    ) {
        return (sellingPrice - purchasePrice) * quantity;
    }
}
