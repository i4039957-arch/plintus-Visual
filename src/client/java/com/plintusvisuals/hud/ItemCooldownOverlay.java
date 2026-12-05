package com.plintusvisuals.hud;

import com.plintusvisuals.config.ModConfig;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.item.ItemStack;

public class ItemCooldownOverlay implements HudElement {
    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!ModConfig.get().enabled || !ModConfig.get().showItemCooldowns) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        var cooldownManager = client.player.getItemCooldownManager();
        var inventory = client.player.getInventory();
        int sw = client.getWindow().getScaledWidth();

        for (int i = 0; i < 9; i++) {
            ItemStack stack = inventory.getStack(i);
            if (stack.isEmpty()) continue;

            float progress = cooldownManager.getCooldownProgress(stack, 0.0f);
            if (progress <= 0.0f) continue;

            int slotX = sw / 2 - 90 + i * 20;
            int slotY = client.getWindow().getScaledHeight() - 22;

            int barHeight = (int) (16 * (1.0f - progress));
            if (barHeight > 0) {
                context.fill(slotX, slotY + 16 - barHeight, slotX + 16, slotY + 16, 0xCC000000);
            }
        }
    }
}