package com.ludwici.afterbreath.mixin;

import com.ludwici.afterbreath.GhostAccess;
import com.ludwici.afterbreath.GhostController;
import com.ludwici.afterbreath.GhostState;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin implements GhostAccess {
    @Unique
    private GhostState afterbreath$ghost;

    @Override
    public GhostState afterbreath$getGhost() {
        return afterbreath$ghost;
    }

    @Override
    public void afterbreath$setGhost(GhostState state) {
        afterbreath$ghost = state;
    }

    @Inject(method = "die", at = @At("TAIL"))
    private void afterbreath$recordDeath(DamageSource source, CallbackInfo ci) {
        ServerPlayer player = (ServerPlayer) (Object) this;
        if (afterbreath$ghost == null && !player.isCreative() && !player.isSpectator() && !player.serverLevel().getServer().isHardcore()) {
            afterbreath$ghost = GhostState.capture(player);
        }
    }

    @Inject(method = "restoreFrom", at = @At("TAIL"))
    private void afterbreath$restoreGhost(ServerPlayer oldPlayer, boolean keepEverything, CallbackInfo ci) {
        afterbreath$ghost = ((GhostAccess) oldPlayer).afterbreath$getGhost();
        if (afterbreath$ghost != null && !keepEverything) {
            ((ServerPlayer) (Object) this).displayClientMessage(Component.translatable("afterbreath.ghost"), false);
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void afterbreath$save(CompoundTag tag, CallbackInfo ci) {
        if (afterbreath$ghost != null) {
            tag.put("AfterbreathGhost", afterbreath$ghost.save());
        }
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void afterbreath$load(CompoundTag tag, CallbackInfo ci) {
        afterbreath$ghost = tag.contains("AfterbreathGhost", 10) ? GhostState.load(tag.getCompound("AfterbreathGhost")) : null;
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void afterbreath$tick(CallbackInfo ci) {
        ServerPlayer player = (ServerPlayer) (Object) this;
        if (afterbreath$ghost != null && player.isAlive()) {
            GhostController.tick(player, afterbreath$ghost);
        }
    }

    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
    private void afterbreath$preventDamage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (afterbreath$ghost != null && !source.is(DamageTypes.FELL_OUT_OF_WORLD) && !source.is(DamageTypes.GENERIC_KILL)) {
            cir.setReturnValue(false);
        }
    }
}
