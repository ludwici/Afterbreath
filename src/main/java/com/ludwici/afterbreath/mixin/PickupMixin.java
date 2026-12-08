package com.ludwici.afterbreath.mixin;

import com.ludwici.afterbreath.GhostState;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ItemEntity.class, ExperienceOrb.class})
public abstract class PickupMixin {
    @Inject(method = "playerTouch", at = @At("HEAD"), cancellable = true)
    private void afterbreath$pickup(Player player, CallbackInfo ci) {
        if (GhostState.isGhost(player)) {
            ci.cancel();
        }
    }
}
