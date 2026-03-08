package org.trivait.na;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public class AttributeListWidget extends ClickableWidget {
    private final List<AttributeEntryWidget> entries = new ArrayList<>();
    private int scrollOffset = 0;

    private final int entryHeight = 40;

    public AttributeListWidget(int x, int y, int width, int height, List<Attribute> records) {
        super(x, y, width, height, Text.empty());

        int offsetY = y;

        for (Attribute rec : records) {
            AttributeEntryWidget entry = new AttributeEntryWidget(x + 2, offsetY, width - 4, rec);
            entries.add(entry);
            offsetY += entryHeight + 7;
        }
    }

    private int getContentHeight() {
        return entries.size() * (entryHeight + 7);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        for (AttributeEntryWidget entry : entries) {
            if (entry.keyPressed(input)) return true;
        }
        return false;
    }

    @Override
    public boolean charTyped(CharInput input) {
        for (AttributeEntryWidget entry : entries) {
            if (entry.charTyped(input)) return true;
        }
        return false;
    }

    @Override
    public void renderWidget(DrawContext context, int mouseX, int mouseY, float delta) {
        int top = getY();
        int bottom = getY() + getHeight();

        context.enableScissor(getX(), top, getX() + getWidth(), bottom);

        for (int i = 0; i < entries.size(); i++) {
            AttributeEntryWidget entry = entries.get(i);

            int newY = getY() + i * (entryHeight + 7) - scrollOffset;
            entry.setPosition(getX() + 2, newY);

            if (newY + entryHeight < top || newY > bottom) continue;

            entry.renderWidget(context, mouseX, mouseY, delta);
        }

        context.disableScissor();
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        int top = getY();
        int bottom = getY() + getHeight();

        for (AttributeEntryWidget entry : entries) {
            if (entry.getY() + entryHeight < top || entry.getY() > bottom) continue;

            if (entry.mouseClicked(click, doubled)) return true;
        }

        return false;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        scrollOffset -= (int) (verticalAmount * 10);

        int maxScroll = Math.max(0, getContentHeight() - getHeight());
        scrollOffset = Math.max(0, Math.min(scrollOffset, maxScroll));

        return true;
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {}
}
