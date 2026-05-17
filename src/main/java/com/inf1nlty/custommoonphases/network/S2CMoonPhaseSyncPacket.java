package com.inf1nlty.custommoonphases.network;

import com.inf1nlty.custommoonphases.CustomMoonPhasesMod;
import com.inf1nlty.custommoonphases.moon.MoonPhaseSnapshot;
import com.inf1nlty.custommoonphases.moon.MoonPhaseSyncState;
import moddedmite.rustedironcore.network.Packet;
import moddedmite.rustedironcore.network.PacketByteBuf;
import net.minecraft.EntityPlayer;
import net.minecraft.ResourceLocation;

public final class S2CMoonPhaseSyncPacket implements Packet {

    public static final ResourceLocation CHANNEL = new ResourceLocation(CustomMoonPhasesMod.NAMESPACE, "moon_phase_sync");

    private final MoonPhaseSnapshot snapshot;

    public S2CMoonPhaseSyncPacket(PacketByteBuf buf) {
        this(MoonPhaseSnapshot.read(buf));
    }

    public S2CMoonPhaseSyncPacket(MoonPhaseSnapshot snapshot) {
        this.snapshot = snapshot;
    }

    @Override
    public void write(PacketByteBuf buf) {
        this.snapshot.write(buf);
    }

    @Override
    public void apply(EntityPlayer player) {
        MoonPhaseSyncState.applyServerSnapshot(this.snapshot);
    }

    @Override
    public ResourceLocation getChannel() {
        return CHANNEL;
    }
}
