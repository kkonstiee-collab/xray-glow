package com.example.chunkoreglow.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.lwjgl.glfw.GLFW;

public class ChunkOreGlowClient implements ClientModInitializer {

    public static final String MOD_ID = "chunkoreglow";

    // Keybinds (changeable in Options > Controls)
    public static KeyBinding toggleGlowKey;
    public static KeyBinding toggleSoundKey;
    public static KeyBinding openMenuKey;

    // Feature toggles
    public static boolean glowEnabled = true;
    public static boolean soundEnabled = true;

    @Override
    public void onInitializeClient() {
        // Register keybinds
        toggleGlowKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.chunkoreglow.toggle_glow",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                "category.chunkoreglow"
        ));

        toggleSoundKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.chunkoreglow.toggle_sound",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                "category.chunkoreglow"
        ));

        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.chunkoreglow.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_O,
                "category.chunkoreglow"
        ));

        // Load config
        ModConfig.load();

        // Tick handler for key presses
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            while (toggleGlowKey.wasPressed()) {
                glowEnabled = !glowEnabled;
                ModConfig.save();
                client.player.sendMessage(
                        Text.literal("[Chunk Ore Glow] Glow: ")
                                .append(Text.literal(glowEnabled ? "ON" : "OFF")
                                        .formatted(glowEnabled ? Formatting.GREEN : Formatting.RED)),
                        true
                );
            }

            while (toggleSoundKey.wasPressed()) {
                soundEnabled = !soundEnabled;
                ModConfig.save();
                client.player.sendMessage(
                        Text.literal("[Chunk Ore Glow] Mining Sound: ")
                                .append(Text.literal(soundEnabled ? "ON" : "OFF")
                                        .formatted(soundEnabled ? Formatting.GREEN : Formatting.RED)),
                        true
                );
            }

            while (openMenuKey.wasPressed()) {
                client.setScreen(new OreGlowConfigScreen(client.currentScreen));
            }
        });

        // Register the renderer for glowing outlines
        WorldRenderEvents.AFTER_TRANSLUCENT.register(OreGlowRenderer::render);
    }
}
