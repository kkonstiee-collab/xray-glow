package com.example.chunkoreglow.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class OreGlowConfigScreen extends Screen {

    private final Screen parent;

    public OreGlowConfigScreen(Screen parent) {
        super(Text.literal("Chunk Ore Glow Settings"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int y = this.height / 4;

        // Glow toggle button
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Ore Glow: ")
                        .append(Text.literal(ChunkOreGlowClient.glowEnabled ? "ON" : "OFF")
                                .formatted(ChunkOreGlowClient.glowEnabled ? Formatting.GREEN : Formatting.RED)),
                button -> {
                    ChunkOreGlowClient.glowEnabled = !ChunkOreGlowClient.glowEnabled;
                    ModConfig.save();
                    button.setMessage(Text.literal("Ore Glow: ")
                            .append(Text.literal(ChunkOreGlowClient.glowEnabled ? "ON" : "OFF")
                                    .formatted(ChunkOreGlowClient.glowEnabled ? Formatting.GREEN : Formatting.RED)));
                }
        ).dimensions(centerX - 100, y, 200, 20).build());

        y += 30;

        // Sound toggle button
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Mining Sound: ")
                        .append(Text.literal(ChunkOreGlowClient.soundEnabled ? "ON" : "OFF")
                                .formatted(ChunkOreGlowClient.soundEnabled ? Formatting.GREEN : Formatting.RED)),
                button -> {
                    ChunkOreGlowClient.soundEnabled = !ChunkOreGlowClient.soundEnabled;
                    ModConfig.save();
                    button.setMessage(Text.literal("Mining Sound: ")
                            .append(Text.literal(ChunkOreGlowClient.soundEnabled ? "ON" : "OFF")
                                    .formatted(ChunkOreGlowClient.soundEnabled ? Formatting.GREEN : Formatting.RED)));
                }
        ).dimensions(centerX - 100, y, 200, 20).build());

        y += 40;

        // Info text
        // Done button
        this.addDrawableChild(ButtonWidget.builder(ScreenTexts.DONE, button -> {
            this.client.setScreen(this.parent);
        }).dimensions(centerX - 100, this.height - 40, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 20, 0xFFFFFF);

        // Help text
        context.drawCenteredTextWithShadow(this.textRenderer,
                Text.literal("Keybinds are changeable in Options → Controls"),
                this.width / 2, this.height / 4 + 80, 0xAAAAAA);

        context.drawCenteredTextWithShadow(this.textRenderer,
                Text.literal("Default: G = Toggle Glow | H = Toggle Sound | O = This Menu"),
                this.width / 2, this.height / 4 + 95, 0xAAAAAA);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
