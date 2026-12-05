package com.plintusvisuals.config;

import com.plintusvisuals.PlintusVisuals;
import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import net.minecraft.util.Identifier;

import java.nio.file.Path;

public class ModConfig {
    public static final ConfigClassHandler<ModConfig> HANDLER =
        ConfigClassHandler.createBuilder(ModConfig.class)
            .id(Identifier.of(PlintusVisuals.MOD_ID, "config"))
            .serializer(config -> GsonConfigSerializerBuilder.create(config)
                .setPath(Path.of("config", "plintusvisuals.json"))
                .build())
            .build();

    @SerialEntry public boolean enabled = true;

    // HUD
    @SerialEntry public boolean showAttackIndicator = true;
    @SerialEntry public boolean showEffectTimers = true;
    @SerialEntry public boolean showDamageIndicators = true;
    @SerialEntry public boolean showComboCounter = true;
    @SerialEntry public boolean showCPS = false;
    @SerialEntry public boolean showFPS = false;
    @SerialEntry public boolean showTargetInfo = true;
    @SerialEntry public boolean showItemCooldowns = true;
    @SerialEntry public boolean showHitFlash = true;
    @SerialEntry public boolean showReach = false;

    // Combat Visuals
    @SerialEntry public boolean playerESP = false;
    @SerialEntry public boolean hitParticles = true;

    // Values
    @SerialEntry public int hitOverlayColor = 0x44FF0000;
    @SerialEntry public int hitOverlayDuration = 200;
    @SerialEntry public float damageIndicatorScale = 1.0f;
    @SerialEntry public double comboTimout = 3.0;

    public static ModConfig get() {
        return HANDLER.instance();
    }

    public static void save() {
        HANDLER.save();
    }

    public static void load() {
        HANDLER.load();
    }
}