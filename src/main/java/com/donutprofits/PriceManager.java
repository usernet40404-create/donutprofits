
package com.donutprofits;

import java.util.ArrayList;
import java.util.List;

public class PriceManager {

    public static void addItem(
        String id,
        String name,
        double shop,
        double auction,
        double order,
        double craft,
        double farm
    ) {
        MarketDatabase.addItem(id, name);

        MarketDatabase.updateShopPrice(id, shop);
        MarketDatabase.updateAuctionPrice(id, auction);
        MarketDatabase.updateOrderPrice(id, order);
        MarketDatabase.updateCraftCost(id, craft);
        MarketDatabase.updateFarmCost(id, farm);
    }

    public static List<OpportunityFinder.Opportunity> getBestDeals() {
        return OpportunityFinder.findAll();
    }

    public static List<OpportunityFinder.Opportunity> getDealsFor(
        String module
    ) {
        List<OpportunityFinder.Opportunity> results =
            new ArrayList<>();

        for (OpportunityFinder.Opportunity deal : getBestDeals()) {
            if (deal.method.equalsIgnoreCase(module)) {
                results.add(deal);
            }
        }

        return results;
    }

    public static void recordSale(
        double profit,
        String module
    ) {
        ProfitHistory.record(profit, module);
    }
}
