package com.ludwici.afterbreath;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;

public record GhostState(String dimension, double x, double y, double z, boolean adventure) {
    public static GhostState capture(ServerPlayer player) {
        return new GhostState(player.level().dimension().location().toString(), player.getX(), player.getY(), player.getZ(), player.gameMode.getGameModeForPlayer() == GameType.ADVENTURE);
    }

    public Vec3 position() {
        return new Vec3(x, y, z);
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putString("Dimension", dimension);
        tag.putDouble("X", x);
        tag.putDouble("Y", y);
        tag.putDouble("Z", z);
        tag.putBoolean("Adventure", adventure);
        return tag;
    }

    public static GhostState load(CompoundTag tag) {
        return new GhostState(tag.getString("Dimension"), tag.getDouble("X"), tag.getDouble("Y"), tag.getDouble("Z"), tag.getBoolean("Adventure"));
    }

    public static boolean isGhost(Player player) {
        return player instanceof GhostAccess access && access.afterbreath$getGhost() != null;
    }
}
