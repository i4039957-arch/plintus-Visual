package com.plintusvisuals.mixin.client;

import com.plintusvisuals.hud.HitColorOverlay;
import com.plintusvisuals.hud.ReachDisplayOverlay;
import com.plintusvisuals.manager.HitTracker;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerMixin {

    @Inject(method = "attackEntity", at = @At("HEAD"))
    private void onAttackEntity(PlayerEntity player, Entity target, CallbackInfo ci) {
        HitTracker.registerHit(target);
        HitColorOverlay.onHit();
        HitTracker.registerLeftClick();

        Vec3d playerPos = new Vec3d(player.getX(), player.getY(), player.getZ());
        Vec3d targetPos = new Vec3d(target.getX(), target.getY(), target.getZ());
        double dist = playerPos.distanceTo(targetPos);
        ReachDisplayOverlay.onHit((float) dist);
    }
}