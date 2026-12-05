package com.plintusvisuals.hud;

import com.plintusvisuals.config.ModConfig;
import com.plintusvisuals.manager.HitTracker;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;

public class ComboCounterOverlay implements HudElement {
    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!ModConfig.get().enabled || !ModConfig.get().showComboCounter) return;

        int combo = HitTracker.getCombo();
        if (combo < 2) return;

        MinecraftClient client = MinecraftClient.getInstance();
        int sw = client.getWindow().getScaledWidth();
        int sh = client.getWindow().getScaledHeight();

        String text = Text.translatable("plintusvisuals.combo", combo).getString();
        int color = combo >= 10 ? 0xFFFF4444 : combo >= 5 ? 0xFFFFAA00 : 0xFFFFFFFF;

        int x = sw / 2 - client.textRenderer.getWidth(text) / 2;
        int y = sh / 2 + 30;

        context.drawTextWithShadow(client.textRenderer, text, x, y, color);
    }
}