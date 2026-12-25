
package com.donutprofits;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class PriceEntryScreen extends Screen {

    private TextFieldWidget name;
    private TextFieldWidget shop;
    private TextFieldWidget auction;
    private TextFieldWidget order;
    private TextFieldWidget craft;
    private TextFieldWidget farm;

    private String status = "Enter item prices";

    public PriceEntryScreen() {
        super(Text.literal("Add Market Item"));
    }

    @Override
    protected void init() {
        int center = width / 2;
        int left = center - 100;
        int y = 65;

        name = createField(left, y, "Item name");
        shop = createField(left, y + 42, "Shop price");
        auction = createField(left, y + 84, "AH price");
        order = createField(left, y + 126, "Order price");
        craft = createField(left, y + 168, "Crafting cost");
        farm = createField(left, y + 210, "Farming cost");

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Save Item"),
            button -> saveItem()
        ).dimensions(left, y + 250, 200, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Back"),
            button -> close()
        ).dimensions(left, y + 280, 200, 20).build());
    }

    private TextFieldWidget createField(
        int x,
        int y,
        String placeholder
    ) {
        TextFieldWidget field = new TextFieldWidget(
            textRenderer,
            x,
            y,
            200,
            22,
            Text.literal(placeholder)
        );

        field.setPlaceholder(Text.literal(placeholder));
        field.setMaxLength(64);

        addDrawableChild(field);

        return field;
    }

    private void saveItem() {
        try {
            String itemName = name.getText().trim();

            if (itemName.isEmpty()) {
                status = "Enter an item name!";
                return;
            }

            double shopPrice = parse(shop);
            double ahPrice = parse(auction);
            double orderPrice = parse(order);
            double craftCost = parse(craft);
            double farmCost = parse(farm);

            PriceManager.addItem(
                itemName.toLowerCase().replace(" ", "_"),
                itemName,
                shopPrice,
                ahPrice,
                orderPrice,
                craftCost,
                farmCost
            );

            status = "Item saved successfully!";

        } catch (NumberFormatException exception) {
            status = "Enter valid prices!";
        }
    }

    private double parse(TextFieldWidget field) {
        String value = field.getText().trim();

        return value.isEmpty() ? 0 : Double.parseDouble(value);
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
            center - 120, 30,
            center + 120, height - 15,
            0xF0101720
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            "ADD MARKET ITEM",
            center,
            42,
            0xFF35D07F
        );

        super.render(context, mouseX, mouseY, delta);

        context.drawCenteredTextWithShadow(
            textRenderer,
            status,
            center,
            height - 45,
            0xFFFFFFFF
        );
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
