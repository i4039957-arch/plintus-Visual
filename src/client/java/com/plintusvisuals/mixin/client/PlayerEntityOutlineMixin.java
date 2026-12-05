package com.plintusvisuals.mixin.client;

import com.plintusvisuals.config.ModConfig;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public class PlayerEntityOutlineMixin {

    @Inject(method = "shouldRenderOutline", at = @At("RETURN"), cancellable = true)
    private void onShouldRenderOutline(CallbackInfoReturnable<Boolean> cir) {
        if (ModConfig.get().enabled && ModConfig.get().playerESP) {
            cir.setReturnValue(true);
        }
    }
}