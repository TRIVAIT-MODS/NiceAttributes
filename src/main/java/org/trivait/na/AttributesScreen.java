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
                new Attribute(Text.translatable("attribute.name.generic.armor"), Text.translatable("attribute.desc.generic.armor"), EntityAttributes.GENERIC_ARMOR, 0, "minecraft:generic.armor"),
                new Attribute(Text.translatable("attribute.name.generic.armor_toughness"), Text.translatable("attribute.desc.generic.armor_toughness"), EntityAttributes.GENERIC_ARMOR_TOUGHNESS, 10, "minecraft:generic.armor_toughness"),
                new Attribute(Text.translatable("attribute.name.generic.attack_damage"), Text.translatable("attribute.desc.generic.attack_damage"), EntityAttributes.GENERIC_ATTACK_DAMAGE, 1, "minecraft:generic.attack_damage"),
                new Attribute(Text.translatable("attribute.name.generic.attack_knockback"), Text.translatable("attribute.desc.generic.attack_knockback"), EntityAttributes.GENERIC_ATTACK_KNOCKBACK, 0, "minecraft:generic.attack_knockback"),
                new Attribute(Text.translatable("attribute.name.generic.attack_speed"), Text.translatable("attribute.desc.generic.attack_speed"), EntityAttributes.GENERIC_ATTACK_SPEED, 4, "minecraft:generic.attack_speed"),
                new Attribute(Text.translatable("attribute.name.generic.burning_time"), Text.translatable("attribute.desc.generic.burning_time"), EntityAttributes.GENERIC_BURNING_TIME, 1, "minecraft:generic.burning_time"),
                new Attribute(Text.translatable("attribute.name.generic.explosion_knockback_resistance"), Text.translatable("attribute.desc.generic.explosion_knockback_resistance"), EntityAttributes.GENERIC_EXPLOSION_KNOCKBACK_RESISTANCE, 0, "minecraft:generic.explosion_knockback_resistance"),
                new Attribute(Text.translatable("attribute.name.generic.fall_damage_multiplier"), Text.translatable("attribute.desc.generic.fall_damage_multiplier"), EntityAttributes.GENERIC_FALL_DAMAGE_MULTIPLIER, 1, "minecraft:generic.fall_damage_multiplier"),
                new Attribute(Text.translatable("attribute.name.generic.gravity"), Text.translatable("attribute.desc.generic.gravity"), EntityAttributes.GENERIC_GRAVITY, 0.08, "minecraft:generic.gravity"),
                new Attribute(Text.translatable("attribute.name.generic.jump_strength"), Text.translatable("attribute.desc.generic.jump_strength"), EntityAttributes.GENERIC_JUMP_STRENGTH, 0.42, "minecraft:generic.jump_strength"),
                new Attribute(Text.translatable("attribute.name.generic.knockback_resistance"), Text.translatable("attribute.desc.generic.knockback_resistance"), EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0, "minecraft:generic.knockback_resistance"),
                new Attribute(Text.translatable("attribute.name.generic.luck"), Text.translatable("attribute.desc.generic.luck"), EntityAttributes.GENERIC_LUCK, 0, "minecraft:generic.luck"),
                new Attribute(Text.translatable("attribute.name.generic.max_absorption"), Text.translatable("attribute.desc.generic.max_absorption"), EntityAttributes.GENERIC_MAX_ABSORPTION, 0, "minecraft:generic.max_absorption"),
                new Attribute(Text.translatable("attribute.name.generic.max_health"), Text.translatable("attribute.desc.generic.max_health"), EntityAttributes.GENERIC_MAX_HEALTH, 20, "minecraft:generic.max_health"),
                new Attribute(Text.translatable("attribute.name.generic.movement_efficiency"), Text.translatable("attribute.desc.generic.movement_efficiency"), EntityAttributes.GENERIC_MOVEMENT_EFFICIENCY, 0, "minecraft:generic.movement_efficiency"),
                new Attribute(Text.translatable("attribute.name.generic.movement_speed"), Text.translatable("attribute.desc.generic.movement_speed"), EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.1, "minecraft:generic.movement_speed"),
                new Attribute(Text.translatable("attribute.name.generic.oxygen_bonus"), Text.translatable("attribute.desc.generic.oxygen_bonus"), EntityAttributes.GENERIC_OXYGEN_BONUS, 0, "minecraft:generic.oxygen_bonus"),
                new Attribute(Text.translatable("attribute.name.generic.safe_fall_distance"), Text.translatable("attribute.desc.generic.safe_fall_distance"), EntityAttributes.GENERIC_SAFE_FALL_DISTANCE, 3, "minecraft:generic.safe_fall_distance"),
                new Attribute(Text.translatable("attribute.name.generic.scale"), Text.translatable("attribute.desc.generic.scale"), EntityAttributes.GENERIC_SCALE, 1, "minecraft:generic.scale"),
                new Attribute(Text.translatable("attribute.name.generic.step_height"), Text.translatable("attribute.desc.generic.step_height"), EntityAttributes.GENERIC_STEP_HEIGHT, 0.6, "minecraft:generic.step_height"),
                new Attribute(Text.translatable("attribute.name.generic.water_movement_efficiency"), Text.translatable("attribute.desc.generic.water_movement_efficiency"), EntityAttributes.GENERIC_WATER_MOVEMENT_EFFICIENCY, 0, "minecraft:generic.water_movement_efficiency"),
                new Attribute(Text.translatable("attribute.name.player.block_break_speed"), Text.translatable("attribute.desc.player.block_break_speed"), EntityAttributes.PLAYER_BLOCK_BREAK_SPEED, 1, "minecraft:player.block_break_speed"),
                new Attribute(Text.translatable("attribute.name.player.block_interaction_range"), Text.translatable("attribute.desc.player.block_interaction_range"), EntityAttributes.PLAYER_BLOCK_INTERACTION_RANGE, 5, "minecraft:player.block_interaction_range"),
                new Attribute(Text.translatable("attribute.name.player.entity_interaction_range"), Text.translatable("attribute.desc.player.entity_interaction_range"), EntityAttributes.PLAYER_ENTITY_INTERACTION_RANGE, 5, "minecraft:player.entity_interaction_range"),
                new Attribute(Text.translatable("attribute.name.player.mining_efficiency"), Text.translatable("attribute.desc.player.mining_efficiency"), EntityAttributes.PLAYER_MINING_EFFICIENCY, 0, "minecraft:player.mining_efficiency"),
                new Attribute(Text.translatable("attribute.name.player.sneaking_speed"), Text.translatable("attribute.desc.player.sneaking_speed"), EntityAttributes.PLAYER_SNEAKING_SPEED, 0.3, "minecraft:player.sneaking_speed"),
                new Attribute(Text.translatable("attribute.name.player.submerged_mining_speed"), Text.translatable("attribute.desc.player.submerged_mining_speed"), EntityAttributes.PLAYER_SUBMERGED_MINING_SPEED, 0.2, "minecraft:player.submerged_mining_speed"),
                new Attribute(Text.translatable("attribute.name.player.sweeping_damage_ratio"), Text.translatable("attribute.desc.player.sweeping_damage_ratio"), EntityAttributes.PLAYER_SWEEPING_DAMAGE_RATIO, 0, "minecraft:player.sweeping_damage_ratio")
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
