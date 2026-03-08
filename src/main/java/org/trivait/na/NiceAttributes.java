package org.trivait.na;

import net.fabricmc.api.ClientModInitializer;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NiceAttributes implements ClientModInitializer {
	public static final String MOD_ID = "na";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		KeyBinding key = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"na.key",
				GLFW.GLFW_KEY_R,
				KeyBinding.Category.create(Identifier.of("na.category"))
		));

		ClientTickEvents.END_CLIENT_TICK.register(minecraftClient -> {
			while (key.wasPressed()) {
				minecraftClient.setScreen(new AttributesScreen());
			}
		});
	}
}