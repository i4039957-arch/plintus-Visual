package com.plintusvisuals;

import com.plintusvisuals.config.ModConfig;
import com.plintusvisuals.network.DamagePayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PlintusVisuals implements ModInitializer {
    public static final String MOD_ID = "plintusvisuals";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModConfig.HANDLER.load();

        PayloadTypeRegistry.playS2C().register(DamagePayload.ID, DamagePayload.CODEC);

        LOGGER.info("Plintus Visuals initialized");
    }
}