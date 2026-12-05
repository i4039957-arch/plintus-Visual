package com.plintusvisuals.hud;

import com.plintusvisuals.config.ModConfig;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Formatting;

public class TargetInfoOverlay implements HudElement {
    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!ModConfig.get().enabled || !ModConfig.get().showTargetInfo) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.targetedEntity instanceof LivingEntity target && target != client.player) {
            if (target.isRemoved()) return;

            TextRenderer tr = client.textRenderer;

            int sw = client.getWindow().getScaledWidth();
            int sh = client.getWindow().getScaledHeight();
            int x = sw / 2;

            String name = target.getName().getString();
            if (target instanceof PlayerEntity) {
                name = Formatting.YELLOW + name;
            }

            float health = target.getHealth();
            float maxHealth = target.getMaxHealth();
            float healthPct = health / maxHealth;
            int healthColor = healthPct > 0.5f ? 0xFF44FF44 : healthPct > 0.25f ? 0xFFFFAA00 : 0xFFFF4444;

            String hpText = String.format("%s (%.0f/%.0f)", Formatting.RESET + "❤", health, maxHealth);

            int bgColor = 0x66000000;
            int barWidth = 80;
            int barHeight = 4;
            int barX = x - barWidth / 2;
            int barY = sh / 2 + 20;

            context.fill(barX - 1, barY - 1, barX + barWidth + 1, barY + barHeight + 1, 0xAA000000);
            context.fill(barX, barY, barX + (int) (barWidth * healthPct), barY + barHeight, healthColor);

            int nameWidth = tr.getWidth(name);
            context.drawTextWithShadow(tr, name, x - nameWidth / 2, barY - 12, 0xFFFFFFFF);

            int hpWidth = tr.getWidth(hpText);
            context.drawTextWithShadow(tr, hpText, x - hpWidth / 2, barY + barHeight + 2, 0xFFFFFFFF);
        }
    }
}