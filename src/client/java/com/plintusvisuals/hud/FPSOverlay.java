package com.plintusvisuals.hud;

import com.plintusvisuals.config.ModConfig;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;

public class FPSOverlay implements HudElement {
    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!ModConfig.get().enabled || !ModConfig.get().showFPS) return;

        MinecraftClient client = MinecraftClient.getInstance();
        int fps = MinecraftClient.getInstance().getCurrentFps();

        String text = Text.translatable("plintusvisuals.fps", fps).getString();
        int color = fps < 30 ? 0xFFFF4444 : fps < 60 ? 0xFFFFAA00 : 0xFF44FF44;

        int x = client.getWindow().getScaledWidth() - client.textRenderer.getWidth(text) - 5;
        int y = 5;
        context.drawTextWithShadow(client.textRenderer, text, x, y, color);
    }
}