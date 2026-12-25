
package com.donutprofits;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProfitHistory {

    public static class DataPoint {
        public final long timestamp;
        public final double profit;
        public final String module;

        public DataPoint(
            long timestamp,
            double profit,
            String module
        ) {
            this.timestamp = timestamp;
            this.profit = profit;
            this.module = module;
        }
    }

    private static final List<DataPoint> HISTORY =
        Collections.synchronizedList(new ArrayList<>());

    public static void record(
        double profit,
        String module
    ) {
        HISTORY.add(new DataPoint(
            System.currentTimeMillis(),
            profit,
            module
        ));
    }

    public static List<DataPoint> getHistory() {
        synchronized (HISTORY) {
            return new ArrayList<>(HISTORY);
        }
    }

    public static double getTotalProfit() {
        synchronized (HISTORY) {
            return HISTORY.stream()
                .mapToDouble(point -> point.profit)
                .sum();
        }
    }

    public static double getModuleProfit(String module) {
        synchronized (HISTORY) {
            return HISTORY.stream()
                .filter(point -> point.module.equalsIgnoreCase(module))
                .mapToDouble(point -> point.profit)
                .sum();
        }
    }

    public static void clear() {
        HISTORY.clear();
    }
}
