package org.trivait.na;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

import java.util.List;

public class AttributesScreen extends Screen {
    public static boolean isOnlyPlayer = true;

    private AttributeListWidget list;
    private ButtonWidget closeButton;
    private ButtonWidget toggleModeButton;

    public AttributesScreen() {
        super(Text.literal("Test Records"));
    }

    @Override
    protected void init() {
        List<Attribute> records = List.of(
                new Attribute(Text.translatable("attribute.name.armor"), Text.translatable("attribute.desc.armor"), EntityAttributes.ARMOR, 0, "minecraft:armor"),
                new Attribute(Text.translatable("attribute.name.armor_toughness"), Text.translatable("attribute.desc.armor_toughness"), EntityAttributes.ARMOR_TOUGHNESS, 10, "minecraft:armor_toughness"),
                new Attribute(Text.translatable("attribute.name.attack_damage"), Text.translatable("attribute.desc.attack_damage"), EntityAttributes.ATTACK_DAMAGE, 1, "minecraft:attack_damage"),
                new Attribute(Text.translatable("attribute.name.attack_knockback"), Text.translatable("attribute.desc.attack_knockback"), EntityAttributes.ATTACK_KNOCKBACK, 0, "minecraft:attack_knockback"),
                new Attribute(Text.translatable("attribute.name.attack_speed"), Text.translatable("attribute.desc.attack_speed"), EntityAttributes.ATTACK_SPEED, 4, "minecraft:attack_speed"),
                new Attribute(Text.translatable("attribute.name.burning_time"), Text.translatable("attribute.desc.burning_time"), EntityAttributes.BURNING_TIME, 1, "minecraft:burning_time"),
                new Attribute(Text.translatable("attribute.name.explosion_knockback_resistance"), Text.translatable("attribute.desc.explosion_knockback_resistance"), EntityAttributes.EXPLOSION_KNOCKBACK_RESISTANCE, 0, "minecraft:explosion_knockback_resistance"),
                new Attribute(Text.translatable("attribute.name.fall_damage_multiplier"), Text.translatable("attribute.desc.fall_damage_multiplier"), EntityAttributes.FALL_DAMAGE_MULTIPLIER, 1, "minecraft:fall_damage_multiplier"),
                new Attribute(Text.translatable("attribute.name.gravity"), Text.translatable("attribute.desc.gravity"), EntityAttributes.GRAVITY, 0.08, "minecraft:gravity"),
                new Attribute(Text.translatable("attribute.name.jump_strength"), Text.translatable("attribute.desc.jump_strength"), EntityAttributes.JUMP_STRENGTH, 0.42, "minecraft:jump_strength"),
                new Attribute(Text.translatable("attribute.name.knockback_resistance"), Text.translatable("attribute.desc.knockback_resistance"), EntityAttributes.KNOCKBACK_RESISTANCE, 0, "minecraft:knockback_resistance"),
                new Attribute(Text.translatable("attribute.name.luck"), Text.translatable("attribute.desc.luck"), EntityAttributes.LUCK, 0, "minecraft:luck"),
                new Attribute(Text.translatable("attribute.name.max_absorption"), Text.translatable("attribute.desc.max_absorption"), EntityAttributes.MAX_ABSORPTION, 0, "minecraft:max_absorption"),
                new Attribute(Text.translatable("attribute.name.max_health"), Text.translatable("attribute.desc.max_health"), EntityAttributes.MAX_HEALTH, 20, "minecraft:max_health"),
                new Attribute(Text.translatable("attribute.name.movement_efficiency"), Text.translatable("attribute.desc.movement_efficiency"), EntityAttributes.MOVEMENT_EFFICIENCY, 0, "minecraft:movement_efficiency"),
                new Attribute(Text.translatable("attribute.name.movement_speed"), Text.translatable("attribute.desc.movement_speed"), EntityAttributes.MOVEMENT_SPEED, 0.1, "minecraft:movement_speed"),
                new Attribute(Text.translatable("attribute.name.oxygen_bonus"), Text.translatable("attribute.desc.oxygen_bonus"), EntityAttributes.OXYGEN_BONUS, 0, "minecraft:oxygen_bonus"),
                new Attribute(Text.translatable("attribute.name.safe_fall_distance"), Text.translatable("attribute.desc.safe_fall_distance"), EntityAttributes.SAFE_FALL_DISTANCE, 3, "minecraft:safe_fall_distance"),
                new Attribute(Text.translatable("attribute.name.scale"), Text.translatable("attribute.desc.scale"), EntityAttributes.SCALE, 1, "minecraft:scale"),
                new Attribute(Text.translatable("attribute.name.step_height"), Text.translatable("attribute.desc.step_height"), EntityAttributes.STEP_HEIGHT, 0.6, "minecraft:step_height"),
                new Attribute(Text.translatable("attribute.name.water_movement_efficiency"), Text.translatable("attribute.desc.water_movement_efficiency"), EntityAttributes.WATER_MOVEMENT_EFFICIENCY, 0, "minecraft:water_movement_efficiency"),
                new Attribute(Text.translatable("attribute.name.block_break_speed"), Text.translatable("attribute.desc.block_break_speed"), EntityAttributes.BLOCK_BREAK_SPEED, 1, "minecraft:block_break_speed"),
                new Attribute(Text.translatable("attribute.name.block_interaction_range"), Text.translatable("attribute.desc.block_interaction_range"), EntityAttributes.BLOCK_INTERACTION_RANGE, 5, "minecraft:block_interaction_range"),
                new Attribute(Text.translatable("attribute.name.entity_interaction_range"), Text.translatable("attribute.desc.entity_interaction_range"), EntityAttributes.ENTITY_INTERACTION_RANGE, 5, "minecraft:entity_interaction_range"),
                new Attribute(Text.translatable("attribute.name.mining_efficiency"), Text.translatable("attribute.desc.mining_efficiency"), EntityAttributes.MINING_EFFICIENCY, 0, "minecraft:mining_efficiency"),
                new Attribute(Text.translatable("attribute.name.sneaking_speed"), Text.translatable("attribute.desc.sneaking_speed"), EntityAttributes.SNEAKING_SPEED, 0.3, "minecraft:sneaking_speed"),
                new Attribute(Text.translatable("attribute.name.submerged_mining_speed"), Text.translatable("attribute.desc.submerged_mining_speed"), EntityAttributes.SUBMERGED_MINING_SPEED, 0.2, "minecraft:submerged_mining_speed"),
                new Attribute(Text.translatable("attribute.name.sweeping_damage_ratio"), Text.translatable("attribute.desc.sweeping_damage_ratio"), EntityAttributes.SWEEPING_DAMAGE_RATIO, 0, "minecraft:sweeping_damage_ratio")
        );

        list = new AttributeListWidget(20, 40, width-40, height - 79, records);
        addDrawableChild(list);

        closeButton = ButtonWidget.builder(Text.translatable("gui.done"), (b) -> close()).dimensions(width/2-100, height-30, 200, 20).build();
        addDrawableChild(closeButton);
        toggleModeButton = ButtonWidget.builder((Text.translatable("na.gui.mode").append(isOnlyPlayer ? Text.translatable("na.gui.onlyYou").setStyle(Style.EMPTY.withItalic(true)) : Text.translatable("na.gui.allPlayers").setStyle(Style.EMPTY.withItalic(true)))), (b) -> {
            isOnlyPlayer = !isOnlyPlayer;
            updateBtn();
        }).dimensions(5, 5, 120, 20).build();
        addDrawableChild(toggleModeButton);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);

        context.drawHorizontalLine(0, width, 39, 0xFF404040);
        context.drawHorizontalLine(0, width, 38, 0x30FFFFFF);
        context.drawHorizontalLine(0, width, height-39, 0xFF404040);
        context.drawHorizontalLine(0, width, height-38, 0x30FFFFFF);

        context.drawText(MinecraftClient.getInstance().textRenderer, "Attributes", width/2-MinecraftClient.getInstance().textRenderer.getWidth("Attributes")/2, 15, -1, true);
    }


    @Override
    protected void renderDarkening(DrawContext context, int x, int y, int width, int height) {
        context.fill(0, 40, width, height-40, 0x30000000);
    }

    private void updateBtn() {
        toggleModeButton.setMessage((Text.translatable("na.gui.mode").append(isOnlyPlayer ? Text.translatable("na.gui.onlyYou").setStyle(Style.EMPTY.withItalic(true)) : Text.translatable("na.gui.allPlayers").setStyle(Style.EMPTY.withItalic(true)))));
    }
}
