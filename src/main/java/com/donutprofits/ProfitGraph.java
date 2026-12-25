
package com.donutprofits;

import net.minecraft.client.gui.DrawContext;
import java.util.List;

public class ProfitGraph {

    private static final int GREEN = 0xFF35D07F;
    private static final int GRID = 0x334A6475;

    public static void render(
        DrawContext context,
        int x,
        int y,
        int width,
        int height,
        List<Double> values
    ) {
        context.fill(
            x, y, x + width, y + height,
            0xFF151F2A
        );

        for (int i = 0; i <= 4; i++) {
            int lineY = y + (height * i / 4);

            context.fill(
                x + 8, lineY,
                x + width - 8, lineY + 1,
                GRID
            );
        }

        if (values == null || values.size() < 2) {
            return;
        }

        double min = values.stream()
            .mapToDouble(Double::doubleValue)
            .min().orElse(0);

        double max = values.stream()
            .mapToDouble(Double::doubleValue)
            .max().orElse(1);

        if (max == min) max = min + 1;

        int padding = 12;
        int graphWidth = width - padding * 2;
        int graphHeight = height - padding * 2;

        int previousX = 0;
        int previousY = 0;

        for (int i = 0; i < values.size(); i++) {
            double value = values.get(i);

            int pointX = x + padding +
                (graphWidth * i / (values.size() - 1));

            int pointY = y + height - padding -
                (int) ((value - min) / (max - min) * graphHeight);

            if (i > 0) {
                drawLine(
                    context,
                    previousX,
                    previousY,
                    pointX,
                    pointY,
                    GREEN
                );
            }

            context.fill(
                pointX - 2, pointY - 2,
                pointX + 3, pointY + 3,
                0xFFFFFFFF
            );

            previousX = pointX;
            previousY = pointY;
        }
    }

    private static void drawLine(
        DrawContext context,
        int x1,
        int y1,
        int x2,
        int y2,
        int color
    ) {
        int steps = Math.max(
            Math.abs(x2 - x1),
            Math.abs(y2 - y1)
        );

        if (steps == 0) {
            context.fill(x1, y1, x1 + 1, y1 + 1, color);
            return;
        }

        for (int i = 0; i <= steps; i++) {
            int px = x1 + (x2 - x1) * i / steps;
            int py = y1 + (y2 - y1) * i / steps;

            context.fill(px, py, px + 2, py + 2, color);
        }
    }
}
