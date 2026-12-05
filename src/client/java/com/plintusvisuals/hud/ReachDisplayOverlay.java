package com.plintusvisuals.hud;

import com.plintusvisuals.config.ModConfig;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;

public class ReachDisplayOverlay implements HudElement {
    private static float lastReach = 0;
    private static long lastReachTime = 0;

    public static void onHit(float reach) {
        lastReach = reach;
        lastReachTime = System.currentTimeMillis();
    }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!ModConfig.get().enabled || !ModConfig.get().showReach) return;
        if (System.currentTimeMillis() - lastReachTime > 3000) return;

        MinecraftClient client = MinecraftClient.getInstance();
        String text = Text.translatable("plintusvisuals.reach", lastReach).getString();

        int x = client.getWindow().getScaledWidth() / 2 - client.textRenderer.getWidth(text) / 2;
        int y = client.getWindow().getScaledHeight() / 2 + 45;

        context.drawTextWithShadow(client.textRenderer, text, x, y, 0xFFFFFFFF);
    }
}