package com.plintusvisuals;

import com.plintusvisuals.hud.*;
import com.plintusvisuals.manager.HitTracker;
import com.plintusvisuals.network.DamagePayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class PlintusVisualsClient implements ClientModInitializer {
    public static final KeyBinding.Category CATEGORY = KeyBinding.Category.create(
        Identifier.of(PlintusVisuals.MOD_ID, "main")
    );

    public static final KeyBinding OPEN_CONFIG_KEY = KeyBindingHelper.registerKeyBinding(
        new KeyBinding("key.plintusvisuals.toggleMenu", GLFW.GLFW_KEY_RIGHT_SHIFT, CATEGORY)
    );

    @Override
    public void onInitializeClient() {
        HitTracker.init();

        HudElementRegistry.addLast(
            Identifier.of(PlintusVisuals.MOD_ID, "attack_indicator"),
            new AttackIndicatorOverlay()
        );
        HudElementRegistry.addLast(
            Identifier.of(PlintusVisuals.MOD_ID, "effect_timer"),
            new EffectTimerOverlay()
        );
        HudElementRegistry.addLast(
            Identifier.of(PlintusVisuals.MOD_ID, "combo_counter"),
            new ComboCounterOverlay()
        );
        HudElementRegistry.addLast(
            Identifier.of(PlintusVisuals.MOD_ID, "cps_counter"),
            new CPSCounterOverlay()
        );
        HudElementRegistry.addLast(
            Identifier.of(PlintusVisuals.MOD_ID, "fps_overlay"),
            new FPSOverlay()
        );
        HudElementRegistry.addLast(
            Identifier.of(PlintusVisuals.MOD_ID, "target_info"),
            new TargetInfoOverlay()
        );
        HudElementRegistry.addLast(
            Identifier.of(PlintusVisuals.MOD_ID, "hit_color"),
            new HitColorOverlay()
        );
        HudElementRegistry.addLast(
            Identifier.of(PlintusVisuals.MOD_ID, "item_cooldown"),
            new ItemCooldownOverlay()
        );
        HudElementRegistry.addLast(
            Identifier.of(PlintusVisuals.MOD_ID, "reach_display"),
            new ReachDisplayOverlay()
        );
        HudElementRegistry.addLast(
            Identifier.of(PlintusVisuals.MOD_ID, "damage_indicator"),
            new DamageIndicatorOverlay()
        );

        ClientPlayNetworking.registerGlobalReceiver(DamagePayload.ID, (payload, context) -> {
            DamageIndicatorOverlay.addDamage(payload.entityId(), payload.damage());
        });
    }
}