package com.inf1nlty.custommoonphases.network;

import com.inf1nlty.custommoonphases.CustomMoonPhasesConfigs;
import com.inf1nlty.custommoonphases.moon.MoonPhaseSyncState;
import fi.dy.masa.malilib.config.options.ConfigBoolean;
import fi.dy.masa.malilib.config.options.ConfigInteger;
import moddedmite.rustedironcore.api.event.Handlers;
import moddedmite.rustedironcore.api.event.events.PlayerLoggedInEvent;
import moddedmite.rustedironcore.api.event.listener.IConnectionListener;
import moddedmite.rustedironcore.api.event.listener.IPlayerEventListener;
import net.minecraft.NetClientHandler;
import net.minecraft.Packet1Login;
import net.minecraft.Packet255KickDisconnect;
import net.minecraft.server.MinecraftServer;

public final class MoonPhaseSyncEvents implements IPlayerEventListener, IConnectionListener {

    private static final MoonPhaseSyncEvents INSTANCE = new MoonPhaseSyncEvents();

    private MoonPhaseSyncEvents() {}

    public static void register() {
        Handlers.PlayerEvent.register(INSTANCE);
        Handlers.Connection.register(INSTANCE);
        registerConfigCallbacks();
    }

    private static void registerConfigCallbacks() {
        CustomMoonPhasesConfigs.enableCustomSchedule.setValueChangeCallback(MoonPhaseSyncEvents::onConfigChanged);
        CustomMoonPhasesConfigs.bloodMoonEnabled.setValueChangeCallback(MoonPhaseSyncEvents::onConfigChanged);
        CustomMoonPhasesConfigs.bloodMoonIntervalDays.setValueChangeCallback(MoonPhaseSyncEvents::onConfigChanged);
        CustomMoonPhasesConfigs.bloodMoonFirstDay.setValueChangeCallback(MoonPhaseSyncEvents::onConfigChanged);
        CustomMoonPhasesConfigs.bloodMoonPriority.setValueChangeCallback(MoonPhaseSyncEvents::onConfigChanged);
        CustomMoonPhasesConfigs.blueMoonEnabled.setValueChangeCallback(MoonPhaseSyncEvents::onConfigChanged);
        CustomMoonPhasesConfigs.blueMoonIntervalDays.setValueChangeCallback(MoonPhaseSyncEvents::onConfigChanged);
        CustomMoonPhasesConfigs.blueMoonFirstDay.setValueChangeCallback(MoonPhaseSyncEvents::onConfigChanged);
        CustomMoonPhasesConfigs.blueMoonPriority.setValueChangeCallback(MoonPhaseSyncEvents::onConfigChanged);
        CustomMoonPhasesConfigs.harvestMoonEnabled.setValueChangeCallback(MoonPhaseSyncEvents::onConfigChanged);
        CustomMoonPhasesConfigs.harvestMoonIntervalDays.setValueChangeCallback(MoonPhaseSyncEvents::onConfigChanged);
        CustomMoonPhasesConfigs.harvestMoonFirstDay.setValueChangeCallback(MoonPhaseSyncEvents::onConfigChanged);
        CustomMoonPhasesConfigs.harvestMoonPriority.setValueChangeCallback(MoonPhaseSyncEvents::onConfigChanged);
    }

    private static void onConfigChanged(ConfigBoolean config) {
        onLocalConfigChanged();
    }

    private static void onConfigChanged(ConfigInteger config) {
        onLocalConfigChanged();
    }

    private static void onLocalConfigChanged() {
        if (MinecraftServer.getServer() != null) {
            MoonPhaseSyncState.applyServerSnapshot(MoonPhaseSyncState.createLocalSnapshot());
            MoonPhasePacketHandler.syncToAllPlayers();
        }
    }

    @Override
    public void onPlayerLoggedIn(PlayerLoggedInEvent event) {
        MoonPhasePacketHandler.syncToPlayer(event.player());
    }

    @Override
    public void onClientConnection(NetClientHandler clientHandler, String server, int port) {
        MoonPhaseSyncState.clearServerSnapshot();
    }

    @Override
    public void onIntegratedConnection(NetClientHandler clientHandler, MinecraftServer server) {
        MoonPhaseSyncState.clearServerSnapshot();
    }

    @Override
    public void onClientLoggedIn(NetClientHandler clientHandler, Packet1Login login) {
        MoonPhaseSyncState.clearServerSnapshot();
    }

    @Override
    public void onClientQuit(NetClientHandler clientHandler, Packet255KickDisconnect disconnect) {
        MoonPhaseSyncState.clearServerSnapshot();
    }
}
