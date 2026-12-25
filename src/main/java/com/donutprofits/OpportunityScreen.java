
package com.donutprofits;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.List;

public class OpportunityScreen extends Screen {

    private final String module;

    public OpportunityScreen(String module) {
        super(Text.literal(module));
        this.module = module;
    }

    @Override
    protected void init() {
        clearChildren();

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Back"),
            button -> close()
        ).dimensions(width / 2 - 50, height - 35, 100, 22).build());
    }

    @Override
    public void render(
        DrawContext context,
        int mouseX,
        int mouseY,
        float delta
    ) {
        renderBackground(context, mouseX, mouseY, delta);

        int center = width / 2;

        context.fill(
            center - 190, 25,
            center + 190, height - 20,
            0xF0101720
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            module.toUpperCase(),
            center, 40,
            0xFF35D07F
        );

        List<OpportunityFinder.Opportunity> deals =
            OpportunityFinder.findAll();

        int y = 75;
        int shown = 0;

        for (OpportunityFinder.Opportunity deal : deals) {
            if (!deal.method.equalsIgnoreCase(module)) {
                continue;
            }

            if (shown >= 8) break;

            context.fill(
                center - 175, y - 4,
                center + 175, y + 36,
                0xFF202D3A
            );

            context.drawTextWithShadow(
                textRenderer,
                deal.itemName + " - " + deal.method,
                center - 165, y,
                0xFFFFFFFF
            );

            context.drawTextWithShadow(
                textRenderer,
                "Cost: " + String.format("%.2f", deal.cost),
                center - 165, y + 13,
                0xFF9AA8B7
            );

            context.drawTextWithShadow(
                textRenderer,
                "Profit: +" + String.format("%.2f", deal.profit),
                center + 25, y + 13,
                0xFF35D07F
            );

            y += 45;
            shown++;
        }

        if (shown == 0) {
            context.drawCenteredTextWithShadow(
                textRenderer,
                "No profitable opportunities found.",
                center, 100,
                0xFFFFC857
            );

            context.drawCenteredTextWithShadow(
                textRenderer,
                "Add prices to discover deals.",
                center, 115,
                0xFF9AA8B7
            );
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
