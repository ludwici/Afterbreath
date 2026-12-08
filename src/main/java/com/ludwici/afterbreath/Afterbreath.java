package com.ludwici.afterbreath;

import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@Mod("afterbreath")
public final class Afterbreath {
    public Afterbreath() {
        NeoForge.EVENT_BUS.addListener(Afterbreath::registerCommands);
    }

    private static void registerCommands(RegisterCommandsEvent event) {
        GhostCommands.register(event.getDispatcher());
    }
}
