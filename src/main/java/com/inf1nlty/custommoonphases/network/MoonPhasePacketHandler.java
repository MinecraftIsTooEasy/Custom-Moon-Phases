package com.inf1nlty.custommoonphases.network;

import com.inf1nlty.custommoonphases.moon.MoonPhaseSyncState;
import moddedmite.rustedironcore.network.Network;
import moddedmite.rustedironcore.network.PacketReader;
import net.minecraft.ServerPlayer;
import net.minecraft.server.MinecraftServer;

public final class MoonPhasePacketHandler {

    public static void init() {
        PacketReader.registerClientPacketReader(S2CMoonPhaseSyncPacket.CHANNEL, S2CMoonPhaseSyncPacket::new);
    }

    public static void syncToPlayer(ServerPlayer player) {
        Network.sendToClient(player, new S2CMoonPhaseSyncPacket(MoonPhaseSyncState.createLocalSnapshot()));
    }

    public static void syncToAllPlayers() {
        if (MinecraftServer.getServer() != null) {
            Network.sendToAllPlayers(new S2CMoonPhaseSyncPacket(MoonPhaseSyncState.createLocalSnapshot()));
        }
    }
}
