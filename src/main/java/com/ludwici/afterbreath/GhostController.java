package com.ludwici.afterbreath;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.GameType;

public final class GhostController {
    private static final double REVIVE_RADIUS_SQUARED = 16.0;

    private GhostController() {
    }

    public static void tick(ServerPlayer player, GhostState state) {
        if (player.gameMode.getGameModeForPlayer() != GameType.ADVENTURE) {
            player.setGameMode(GameType.ADVENTURE);
        }
        player.getFoodData().setFoodLevel(20);
        player.setAirSupply(player.getMaxAirSupply());
        boolean sameDimension = player.level().dimension().location().toString().equals(state.dimension());
        double distanceSquared = player.position().distanceToSqr(state.position());
        if (sameDimension && distanceSquared <= REVIVE_RADIUS_SQUARED) {
            revive(player);
            return;
        }
        if (player.tickCount % 20 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, false, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.GLOWING, 40, 0, false, false, false));
            int x = (int) Math.floor(state.x());
            int y = (int) Math.floor(state.y());
            int z = (int) Math.floor(state.z());
            Component message = sameDimension
                    ? Component.translatable("afterbreath.distance", (int) Math.ceil(Math.sqrt(distanceSquared)), x, y, z)
                    : Component.translatable("afterbreath.dimension", state.dimension(), x, y, z);
            player.displayClientMessage(message, true);
        }
    }

    public static boolean revive(ServerPlayer player) {
        GhostAccess access = (GhostAccess) player;
        GhostState state = access.afterbreath$getGhost();
        if (state == null || !player.isAlive()) {
            return false;
        }
        access.afterbreath$setGhost(null);
        player.setGameMode(state.adventure() ? GameType.ADVENTURE : GameType.SURVIVAL);
        player.removeEffect(MobEffects.GLOWING);
        player.removeEffect(MobEffects.MOVEMENT_SPEED);
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200, 4, false, false, false));
        player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 200, 0, false, false, false));
        player.displayClientMessage(Component.translatable("afterbreath.revived"), true);
        return true;
    }
}
