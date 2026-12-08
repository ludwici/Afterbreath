package com.ludwici.afterbreath.mixin;

import com.ludwici.afterbreath.GhostState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerMixin {
    @Inject(method = "attack", at = @At("HEAD"), cancellable = true)
    private void afterbreath$attack(Entity target, CallbackInfo ci) {
        if (GhostState.isGhost((Player) (Object) this)) {
            ci.cancel();
        }
    }

    @Inject(method = "interactOn", at = @At("HEAD"), cancellable = true)
    private void afterbreath$interact(Entity target, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        if (GhostState.isGhost((Player) (Object) this)) {
            cir.setReturnValue(InteractionResult.FAIL);
        }
    }
}
