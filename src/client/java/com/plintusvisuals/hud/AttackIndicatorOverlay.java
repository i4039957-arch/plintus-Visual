package com.plintusvisuals.hud;

import com.plintusvisuals.config.ModConfig;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public class AttackIndicatorOverlay implements HudElement {

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!ModConfig.get().enabled || !ModConfig.get().showAttackIndicator) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        float cooldown = client.player.getAttackCooldownProgress(0.0f);
        if (cooldown >= 1.0f) return;

        int sw = client.getWindow().getScaledWidth();
        int sh = client.getWindow().getScaledHeight();
        int cx = sw / 2;
        int cy = sh / 2;

        int radius = 18;
        int segments = (int) (32 * (1.0f - cooldown));

        for (int i = 0; i < segments; i++) {
            double angle = (2.0 * Math.PI * i) / 32.0 - Math.PI / 2.0;
            int px = cx + (int) (radius * Math.cos(angle));
            int py = cy + (int) (radius * Math.sin(angle));

            float progress = (float) i / 32.0f;
            int alpha = (int) (200 * (1.0f - progress));
            int color = (cooldown < 0.5f ? 0xFF_FF4444 : 0xFF_FFFF44) & 0x00FFFFFF | (alpha << 24);

            context.fill(px - 1, py - 1, px + 1, py + 1, color);
        }
    }
}