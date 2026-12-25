
package com.donutprofits;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OpportunityFinder {

    public static class Opportunity {
        public final String itemName;
        public final String method;
        public final double cost;
        public final double revenue;
        public final double profit;
        public final double roi;

        public Opportunity(
            String itemName,
            String method,
            double cost,
            double revenue
        ) {
            this.itemName = itemName;
            this.method = method;
            this.cost = cost;
            this.revenue = revenue;
            this.profit = revenue - cost;
            this.roi = cost > 0
                ? (profit / cost) * 100
                : 0;
        }
    }

    public static List<Opportunity> findAll() {
        List<Opportunity> results = new ArrayList<>();

        for (MarketDatabase.ItemPrice item :
                MarketDatabase.getAllItems()) {

            add(results, item, "Auction Flip",
                item.auctionPrice, item.orderPrice);

            add(results, item, "Shop to AH",
                item.shopPrice, item.auctionPrice);

            add(results, item, "Shop to Order",
                item.shopPrice, item.orderPrice);

            add(results, item, "Craft to AH",
                item.craftCost, item.auctionPrice);

            add(results, item, "Farm to AH",
                item.farmCost, item.auctionPrice);
        }

        results.sort(
            Comparator.comparingDouble(
                (Opportunity o) -> o.profit
            ).reversed()
        );

        return results;
    }

    private static void add(
        List<Opportunity> results,
        MarketDatabase.ItemPrice item,
        String method,
        double cost,
        double revenue
    ) {
        if (cost <= 0 || revenue <= 0 || revenue <= cost) {
            return;
        }

        results.add(new Opportunity(
            item.displayName,
            method,
            cost,
            revenue
        ));
    }
}
