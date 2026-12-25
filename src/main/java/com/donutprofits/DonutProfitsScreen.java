
package com.donutprofits;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class DonutProfitsScreen extends Screen {

    private String activeModule = "Dashboard";

    public DonutProfitsScreen() {
        super(Text.literal("DonutProfits"));
    }

    @Override
    protected void init() {
        clearChildren();

        int center = width / 2;
        int buttonWidth = 150;
        int startX = center - 160;

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Auction Flips"),
            button -> select("Auction Flips")
        ).dimensions(startX, 105, buttonWidth, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Crafts"),
            button -> select("Crafts")
        ).dimensions(startX + 170, 105, buttonWidth, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Farmable"),
            button -> select("Farmable")
        ).dimensions(startX, 140, buttonWidth, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Order Flips"),
            button -> select("Order Flips")
        ).dimensions(startX + 170, 140, buttonWidth, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Close"),
            button -> close()
        ).dimensions(center - 60, height - 40, 120, 25).build());
    }

    private void select(String module) {
        activeModule = module;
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

        context.fill(
            center - 180, 35,
            center + 180, height - 25,
            0xF0101720
        );

        context.fill(
            center - 180, 35,
            center + 180, 37,
            0xFF35D07F
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            "DONUTPROFITS",
            center,
            49,
            0xFF35D07F
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            activeModule.equals("Dashboard")
                ? "PROFIT OVERVIEW"
                : activeModule.toUpperCase(),
            center,
            78,
            0xFFFFFFFF
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            "Your DonutSMP market analyzer",
            center,
            190,
            0xFF9AA8B7
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            "Price data: Not connected",
            center,
            210,
            0xFFFFC857
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            "Graphs and profit calculations coming soon",
            center,
            235,
            0xFF9AA8B7
        );

        super.render(context, mouseX, mouseY, deltaTicks);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
