package com.plintusvisuals.manager;

import com.plintusvisuals.config.ModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public class HitTracker {
    private static int combo;
    private static long lastHitTime;

    private static final Deque<Long> leftClicks = new ArrayDeque<>();
    private static final Deque<Long> rightClicks = new ArrayDeque<>();

    public static void init() {
        combo = 0;
        lastHitTime = 0;
    }

    public static void registerHit(Entity target) {
        long now = System.currentTimeMillis();
        double timeoutMs = ModConfig.get().comboTimout * 1000;

        if (lastHitTime > 0 && (now - lastHitTime) < timeoutMs) {
            combo++;
        } else {
            combo = 1;
        }
        lastHitTime = now;
    }

    public static int getCombo() {
        long now = System.currentTimeMillis();
        double timeoutMs = ModConfig.get().comboTimout * 1000;
        if (lastHitTime > 0 && (now - lastHitTime) > timeoutMs) {
            combo = 0;
        }
        return combo;
    }

    public static void registerLeftClick() {
        leftClicks.addLast(System.currentTimeMillis());
        pruneClicks(leftClicks);
    }

    public static void registerRightClick() {
        rightClicks.addLast(System.currentTimeMillis());
        pruneClicks(rightClicks);
    }

    public static int getCPS() {
        pruneClicks(leftClicks);
        return leftClicks.size() + rightClicks.size();
    }

    private static void pruneClicks(Deque<Long> clicks) {
        long oneSecondAgo = System.currentTimeMillis() - 1000;
        while (!clicks.isEmpty() && clicks.peekFirst() < oneSecondAgo) {
            clicks.removeFirst();
        }
    }
}