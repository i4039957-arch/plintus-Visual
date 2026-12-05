package com.plintusvisuals.hud;

import com.plintusvisuals.config.ModConfig;
import com.plintusvisuals.manager.HitTracker;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;

public class CPSCounterOverlay implements HudElement {
    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!ModConfig.get().enabled || !ModConfig.get().showCPS) return;

        MinecraftClient client = MinecraftClient.getInstance();
        int cps = HitTracker.getCPS();

        String text = Text.translatable("plintusvisuals.cps", cps).getString();
        int color = cps >= 12 ? 0xFFFF4444 : cps >= 8 ? 0xFFFFAA00 : 0xFFFFFFFF;

        int x = 5;
        int y = client.getWindow().getScaledHeight() - 25;
        context.drawTextWithShadow(client.textRenderer, text, x, y, color);
    }
}