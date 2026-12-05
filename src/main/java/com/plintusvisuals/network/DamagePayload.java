package com.plintusvisuals.network;

import com.plintusvisuals.PlintusVisuals;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record DamagePayload(int entityId, float damage) implements CustomPayload {
    public static final CustomPayload.Id<DamagePayload> ID =
        new CustomPayload.Id<>(Identifier.of(PlintusVisuals.MOD_ID, "damage"));

    public static final PacketCodec<RegistryByteBuf, DamagePayload> CODEC =
        PacketCodec.tuple(
            PacketCodecs.VAR_INT, DamagePayload::entityId,
            PacketCodecs.FLOAT, DamagePayload::damage,
            DamagePayload::new
        );

    @Override
    public CustomPayload.Id<? extends CustomPayload> getId() {
        return ID;
    }
}