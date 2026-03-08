package org.trivait.na;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class AttributeEntryWidget extends ClickableWidget {
    private final Attribute attribute;
    private final ButtonWidget reload;
    private final ButtonWidget save;
    private final TextFieldWidget textFieldWidget;

    private final int HEIGHT = 40;

    public AttributeEntryWidget(int x, int y, int width, Attribute attribute) {
        super(x, y, width, 40, Text.empty());
        this.attribute = attribute;

        this.textFieldWidget = new TextFieldWidget(MinecraftClient.getInstance().textRenderer, x + width - 130, y + 10, 90, 30, Text.of(""));
        this.textFieldWidget.setText("" + getAttributeValue(attribute.getAttribute()));

        this.reload = ButtonWidget.builder(
                Text.literal("🔄"),
                b -> {
                    this.textFieldWidget.setText("" + this.attribute.getDefaultValue());
                    writeCommand(attribute, attribute.getDefaultValue());
                }
        ).dimensions(x + width - 35, y + 5, 30, 15).build();

        this.save = ButtonWidget.builder(
                Text.literal("💾"),
                b -> {
                    writeCommand(attribute, Double.parseDouble(this.textFieldWidget.getText()));
                }
        ).dimensions(x + width - 35, y + 20, 30, 15).build();
    }

    public void setPosition(int x, int y) {
        this.setX(x);
        this.setY(y);
        reload.setX(x + getWidth() - 35);
        reload.setY(y + 5);
        save.setX(x + getWidth() - 35);
        save.setY(y + 20);
        textFieldWidget.setX(x + getWidth() - 130);
        textFieldWidget.setY(y + 5);
    }

    @Override
    public void renderWidget(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(this.getX(), this.getY(), this.getX()+this.getWidth(), this.getY()+HEIGHT, 0x50000000);
        context.drawHorizontalLine(this.getX(), this.getX()+this.getWidth(), this.getY(), -1);
        context.drawHorizontalLine(this.getX(), this.getX()+this.getWidth(), this.getY()+HEIGHT, -1);
        context.drawVerticalLine(this.getX(), this.getY(), this.getY()+HEIGHT, -1);
        context.drawVerticalLine(this.getX()+this.getWidth(), this.getY(), this.getY()+HEIGHT, -1);

        if (this.isMouseOver(mouseX, mouseY)) {
            context.drawHorizontalLine(this.getX()-1, this.getX()+this.getWidth()+1, this.getY()-1, -1);
            context.drawHorizontalLine(this.getX()-1, this.getX()+this.getWidth()+1, this.getY()+HEIGHT+1, -1);
            context.drawVerticalLine(this.getX()-1, this.getY()-1, this.getY()+HEIGHT+1, -1);
            context.drawVerticalLine(this.getX()+this.getWidth()+1, this.getY()-1, this.getY()+HEIGHT+1, -1);
        }

        if (Double.parseDouble(textFieldWidget.getText()) != getAttributeValue(this.attribute.getAttribute())) {
            this.attribute.setChanged(true);
        } else {
            this.attribute.setChanged(false);
        }

        context.drawText(
                MinecraftClient.getInstance().textRenderer,
                attribute.isChanged() ? attribute.getName().copy().setStyle(Style.EMPTY.withItalic(true)) : attribute.getName(),
                getX() + 5,
                getY() + 6,
                attribute.isChanged() ? Color.YELLOW.getRGB() : 0xFFFFFF,
                true
        );
        context.drawText(
                MinecraftClient.getInstance().textRenderer,
                attribute.getDesc(),
                getX() + 7,
                getY() + 6 + MinecraftClient.getInstance().textRenderer.fontHeight + 2,
                Color.LIGHT_GRAY.getRGB(),
                false
        );

        reload.render(context, mouseX, mouseY, delta);
        save.render(context, mouseX, mouseY, delta);
        textFieldWidget.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (textFieldWidget.mouseClicked(mouseX, mouseY, button)) {
            textFieldWidget.setFocused(true);
            return true;
        } else {
            textFieldWidget.setFocused(false);
        }

        if (this.reload.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        if (this.save.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }

        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        this.textFieldWidget.mouseReleased(mouseX, mouseY, button);
        this.save.mouseReleased(mouseX, mouseY, button);
        return this.reload.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (textFieldWidget.isFocused()) {
            return textFieldWidget.keyPressed(keyCode, scanCode, modifiers);
        }
        return false;
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {
        textFieldWidget.appendClickableNarrations(builder);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (Character.isDigit(chr) || chr == 46 || chr == 45) {
            return textFieldWidget.charTyped(chr, modifiers);
        }

        return false;
    }

    private void writeCommand(Attribute attribute, double value) {
        MinecraftClient mc = MinecraftClient.getInstance();

        if (AttributesScreen.isOnlyPlayer) {
            mc.getNetworkHandler().sendChatCommand("attribute @p " + attribute.getCommandName() + " base set " + value);
        } else {
            for (PlayerEntity p : mc.world.getPlayers()) {
                mc.getNetworkHandler().sendChatCommand("attribute " + p.getName().getString() + " " + attribute.getCommandName() + " base set " + value);
            }
        }
    }

    private double getAttributeValue(RegistryEntry<EntityAttribute> attribute) {
        MinecraftClient mc = MinecraftClient.getInstance();
        EntityAttributeInstance instance = mc.player.getAttributeInstance(attribute);
        double value = instance.getValue();

        return new BigDecimal(value)
                .setScale(2, RoundingMode.HALF_UP)
                .stripTrailingZeros()
                .doubleValue();
    }
}
