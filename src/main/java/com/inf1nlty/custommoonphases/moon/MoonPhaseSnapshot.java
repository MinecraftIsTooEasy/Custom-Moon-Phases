package com.inf1nlty.custommoonphases.moon;

import com.inf1nlty.custommoonphases.CustomMoonPhasesConfigs;
import moddedmite.rustedironcore.network.PacketByteBuf;

public record MoonPhaseSnapshot(

    boolean customScheduleEnabled,
    boolean bloodMoonEnabled,
    int bloodMoonIntervalDays,
    int bloodMoonFirstDay,
    int bloodMoonPriority,
    boolean blueMoonEnabled,
    int blueMoonIntervalDays,
    int blueMoonFirstDay,
    int blueMoonPriority,
    boolean harvestMoonEnabled,
    int harvestMoonIntervalDays,
    int harvestMoonFirstDay,
    int harvestMoonPriority
)

{
    public static MoonPhaseSnapshot fromLocalConfig() {
        return new MoonPhaseSnapshot(
            CustomMoonPhasesConfigs.isCustomScheduleEnabled(),
            CustomMoonPhasesConfigs.bloodMoonEnabled.getBooleanValue(),
            CustomMoonPhasesConfigs.bloodMoonIntervalDays.getIntegerValue(),
            CustomMoonPhasesConfigs.bloodMoonFirstDay.getIntegerValue(),
            CustomMoonPhasesConfigs.bloodMoonPriority.getIntegerValue(),
            CustomMoonPhasesConfigs.blueMoonEnabled.getBooleanValue(),
            CustomMoonPhasesConfigs.blueMoonIntervalDays.getIntegerValue(),
            CustomMoonPhasesConfigs.blueMoonFirstDay.getIntegerValue(),
            CustomMoonPhasesConfigs.blueMoonPriority.getIntegerValue(),
            CustomMoonPhasesConfigs.harvestMoonEnabled.getBooleanValue(),
            CustomMoonPhasesConfigs.harvestMoonIntervalDays.getIntegerValue(),
            CustomMoonPhasesConfigs.harvestMoonFirstDay.getIntegerValue(),
            CustomMoonPhasesConfigs.harvestMoonPriority.getIntegerValue()
        );
    }

    public static MoonPhaseSnapshot read(PacketByteBuf buf) {
        return new MoonPhaseSnapshot(
            buf.readBoolean(),
            buf.readBoolean(),
            buf.readInt(),
            buf.readInt(),
            buf.readInt(),
            buf.readBoolean(),
            buf.readInt(),
            buf.readInt(),
            buf.readInt(),
            buf.readBoolean(),
            buf.readInt(),
            buf.readInt(),
            buf.readInt()
        );
    }

    public void write(PacketByteBuf buf) {
        buf.writeBoolean(this.customScheduleEnabled);
        buf.writeBoolean(this.bloodMoonEnabled);
        buf.writeInt(this.bloodMoonIntervalDays);
        buf.writeInt(this.bloodMoonFirstDay);
        buf.writeInt(this.bloodMoonPriority);
        buf.writeBoolean(this.blueMoonEnabled);
        buf.writeInt(this.blueMoonIntervalDays);
        buf.writeInt(this.blueMoonFirstDay);
        buf.writeInt(this.blueMoonPriority);
        buf.writeBoolean(this.harvestMoonEnabled);
        buf.writeInt(this.harvestMoonIntervalDays);
        buf.writeInt(this.harvestMoonFirstDay);
        buf.writeInt(this.harvestMoonPriority);
    }
}
