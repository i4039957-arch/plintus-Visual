package com.plintusvisuals.hud;

import com.plintusvisuals.config.ModConfig;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.text.Text;

public class EffectTimerOverlay implements HudElement {
    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!ModConfig.get().enabled || !ModConfig.get().showEffectTimers) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        var effects = client.player.getStatusEffects();
        if (effects.isEmpty()) return;

        TextRenderer textRenderer = client.textRenderer;
        int sw = client.getWindow().getScaledWidth();
        int y = client.getWindow().getScaledHeight() - 68;
        int x = sw / 2 - 91;

        for (StatusEffectInstance effect : effects) {
            int duration = effect.getDuration();
            if (duration <= 0) continue;

            String timeStr = formatDuration(duration / 20);
            int amplifier = effect.getAmplifier();
            String ampStr = amplifier > 0 ? " " + getRomanNumeral(amplifier + 1) : "";

            int color = effect.getEffectType().value().getColor();
            String name = effect.getEffectType().value().getName().getString();

            String text = name + ampStr + " " + timeStr;
            context.drawTextWithShadow(textRenderer, text, x, y, color);
            y -= 10;
        }
    }

    private String formatDuration(int seconds) {
        int m = seconds / 60;
        int s = seconds % 60;
        return String.format("%d:%02d", m, s);
    }

    private String getRomanNumeral(int n) {
        return switch (n) {
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            case 4 -> "IV";
            case 5 -> "V";
            default -> String.valueOf(n);
        };
    }
}