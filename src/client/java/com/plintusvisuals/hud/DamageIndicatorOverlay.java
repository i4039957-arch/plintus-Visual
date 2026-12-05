package com.plintusvisuals.hud;

import com.plintusvisuals.config.ModConfig;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DamageIndicatorOverlay implements HudElement {
    private static final List<DamageEntry> entries = new ArrayList<>();
    private static final long DURATION = 1500;

    public record DamageEntry(int entityId, float damage, long time, Vec3d startPos) {}

    public static void addDamage(int entityId, float damage) {
        MinecraftClient client = MinecraftClient.getInstance();
        Vec3d pos = null;
        if (client.world != null) {
            Entity entity = client.world.getEntityById(entityId);
            if (entity != null) {
                pos = new Vec3d(entity.getX(), entity.getY(), entity.getZ());
            }
        }
        if (pos == null) pos = Vec3d.ZERO;
        entries.add(new DamageEntry(entityId, damage, System.currentTimeMillis(), pos));
    }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!ModConfig.get().enabled || !ModConfig.get().showDamageIndicators) return;
        if (entries.isEmpty()) return;

        MinecraftClient client = MinecraftClient.getInstance();
        TextRenderer textRenderer = client.textRenderer;

        long now = System.currentTimeMillis();
        Iterator<DamageEntry> it = entries.iterator();

        while (it.hasNext()) {
            DamageEntry entry = it.next();
            long age = now - entry.time();
            if (age > DURATION) {
                it.remove();
                continue;
            }

            Vec3d pos = entry.startPos();
            if (client.world != null) {
                Entity entity = client.world.getEntityById(entry.entityId());
                if (entity != null) pos = new Vec3d(entity.getX(), entity.getY(), entity.getZ());
            }

            Vec3d screen = projectToScreen(client, pos.add(0, 1.5, 0));
            if (screen == null) continue;

            double x = screen.x;
            double y = screen.y - (age * 0.02);

            float alpha = 1.0f - (float) age / DURATION;
            int color = (int) (alpha * 255) << 24 | 0xFFFFFF;

            String text = String.format("%.1f", entry.damage());
            float scale = ModConfig.get().damageIndicatorScale;

            var matrices = context.getMatrices();
            matrices.pushMatrix();
            matrices.translate((float) x, (float) y);
            matrices.scale(scale, scale);
            context.drawText(textRenderer, text, -textRenderer.getWidth(text) / 2, 0, color, true);
            matrices.popMatrix();
        }
    }

    private Vec3d projectToScreen(MinecraftClient client, Vec3d pos) {
        Entity camera = client.getCameraEntity();
        if (camera == null) return null;

        Vec3d cameraPos = new Vec3d(camera.getX(), camera.getY(), camera.getZ());
        float pitch = camera.getPitch();
        float yaw = camera.getYaw();

        double dx = pos.x - cameraPos.x;
        double dy = pos.y - cameraPos.y;
        double dz = pos.z - cameraPos.z;

        double pitchRad = Math.toRadians(pitch);
        double yawRad = Math.toRadians(yaw);

        double cosPitch = Math.cos(pitchRad);
        double sinPitch = Math.sin(pitchRad);
        double cosYaw = Math.cos(yawRad);
        double sinYaw = Math.sin(yawRad);

        double xp = dx * cosYaw - dz * sinYaw;
        double yp = dy * cosPitch - (dx * sinYaw + dz * cosYaw) * sinPitch;
        double zp = dy * sinPitch + (dx * sinYaw + dz * cosYaw) * cosPitch;

        if (zp < 0.1) return null;

        int sw = client.getWindow().getScaledWidth();
        int sh = client.getWindow().getScaledHeight();
        double fov = Math.toRadians(client.options.getFov().getValue());
        double scale = (sh / 2.0) / Math.tan(fov / 2.0);
        double sx = sw / 2.0 + xp * scale / zp;
        double sy = sh / 2.0 - yp * scale / zp;

        return new Vec3d(sx, sy, zp);
    }
}