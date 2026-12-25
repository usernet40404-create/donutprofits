
package com.donutprofits;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.List;

public class DonutProfitsScreen extends Screen {

    private String activeModule = "Dashboard";

    public DonutProfitsScreen() {
        super(Text.literal("DonutProfits"));
    }

    @Override
    protected void init() {
        clearChildren();

        int center = width / 2;
        int left = center - 160;

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Dashboard"),
            b -> select("Dashboard")
        ).dimensions(left, 90, 75, 22).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Auction"),
            b -> select("Auction Flips")
        ).dimensions(left + 80, 90, 75, 22).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Crafts"),
            b -> select("Crafts")
        ).dimensions(left + 160, 90, 75, 22).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Farmable"),
            b -> select("Farmable")
        ).dimensions(left + 240, 90, 75, 22).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Orders"),
            b -> select("Order Flips")
        ).dimensions(left + 320, 90, 75, 22).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Add Item"),
            b -> client.setScreen(new PriceEntryScreen())
        ).dimensions(center - 75, 115, 150, 24).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Close"),
            b -> close()
        ).dimensions(center - 45, height - 35, 90, 20).build());
    }

    private void select(String module) {
        activeModule = module;
        init();
    }

    @Override
    public void render(
        DrawContext context,
        int mouseX,
        int mouseY,
        float deltaTicks
    ) {
        renderBackground(context, mouseX, mouseY, deltaTicks);

        int center = width / 2;
        int panelLeft = center - 205;
        int panelRight = center + 205;

        context.fill(
            panelLeft, 25,
            panelRight, height - 20,
            0xF00C131D
        );

        context.fill(
            panelLeft, 25,
            panelRight, 28,
            0xFF35D07F
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            "DONUTPROFITS",
            center, 40,
            0xFF35D07F
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            activeModule.toUpperCase(),
            center, 70,
            0xFFFFFFFF
        );

        double total = ProfitHistory.getTotalProfit();

        context.drawTextWithShadow(
            textRenderer,
            "RECORDED PROFIT",
            panelLeft + 20, 155,
            0xFF9AA8B7
        );

        context.drawTextWithShadow(
            textRenderer,
            String.format("%.2f", total),
            panelLeft + 20, 170,
            0xFF35D07F
        );

        context.drawTextWithShadow(
            textRenderer,
            "PROFIT HISTORY",
            panelLeft + 20, 195,
            0xFFFFFFFF
        );

        List<Double> values = ProfitHistory.getHistory()
            .stream()
            .map(point -> point.profit)
            .toList();

        ProfitGraph.render(
            context,
            panelLeft + 20,
            210,
            365,
            90,
            values
        );

        super.render(context, mouseX, mouseY, deltaTicks);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
