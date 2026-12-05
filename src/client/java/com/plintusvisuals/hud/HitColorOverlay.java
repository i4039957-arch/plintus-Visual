package com.plintusvisuals.hud;

import com.plintusvisuals.config.ModConfig;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public class HitColorOverlay implements HudElement {
    private static long lastHitTime = 0;

    public static void onHit() {
        lastHitTime = System.currentTimeMillis();
    }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!ModConfig.get().enabled || !ModConfig.get().showHitFlash) return;

        long elapsed = System.currentTimeMillis() - lastHitTime;
        int duration = ModConfig.get().hitOverlayDuration;
        if (elapsed > duration) return;

        int color = ModConfig.get().hitOverlayColor;
        float progress = 1.0f - (float) elapsed / duration;
        int alpha = (int) ((color >>> 24) * progress);
        if (alpha > 255) alpha = 255;
        if (alpha < 0) alpha = 0;

        int finalColor = (alpha << 24) | (color & 0x00FFFFFF);

        MinecraftClient client = MinecraftClient.getInstance();
        int sw = client.getWindow().getScaledWidth();
        int sh = client.getWindow().getScaledHeight();

        context.fill(0, 0, sw, sh, finalColor);
    }
}