
package com.donutprofits;

public class ProfitCalculator {

    public static class Result {
        public final double cost;
        public final double revenue;
        public final double profit;
        public final double roi;
        public final double profitPerItem;

        public Result(double cost, double revenue, int quantity) {
            this.cost = cost;
            this.revenue = revenue;
            this.profit = revenue - cost;
            this.roi = cost > 0 ? (profit / cost) * 100 : 0;
            this.profitPerItem =
                quantity > 0 ? profit / quantity : 0;
        }
    }

    public static Result calculate(
        double buyPrice,
        double sellPrice,
        int quantity
    ) {
        if (buyPrice < 0 || sellPrice < 0 || quantity <= 0) {
            throw new IllegalArgumentException(
                "Prices must be non-negative and quantity must be positive."
            );
        }

        double totalCost = buyPrice * quantity;
        double totalRevenue = sellPrice * quantity;

        return new Result(totalCost, totalRevenue, quantity);
    }

    public static double profitMargin(Result result) {
        if (result.revenue <= 0) return 0;

        return (result.profit / result.revenue) * 100;
    }
}
