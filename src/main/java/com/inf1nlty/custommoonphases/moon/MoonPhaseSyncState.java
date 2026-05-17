package com.inf1nlty.custommoonphases.moon;

import com.inf1nlty.custommoonphases.CustomMoonPhasesConfigs;

public final class MoonPhaseSyncState {

    private static volatile MoonPhaseSnapshot serverSnapshot;

    public static void clearServerSnapshot() {
        serverSnapshot = null;
    }

    public static void applyServerSnapshot(MoonPhaseSnapshot snapshot) {
        serverSnapshot = snapshot;
    }

    public static boolean isCustomScheduleEnabled() {
        MoonPhaseSnapshot snapshot = serverSnapshot;
        return snapshot != null ? snapshot.customScheduleEnabled() : CustomMoonPhasesConfigs.isCustomScheduleEnabled();
    }

    public static boolean isBloodMoonEnabled() {
        MoonPhaseSnapshot snapshot = serverSnapshot;
        return snapshot != null ? snapshot.bloodMoonEnabled() : CustomMoonPhasesConfigs.bloodMoonEnabled.getBooleanValue();
    }

    public static int getBloodMoonIntervalDays() {
        MoonPhaseSnapshot snapshot = serverSnapshot;
        return snapshot != null ? snapshot.bloodMoonIntervalDays() : CustomMoonPhasesConfigs.bloodMoonIntervalDays.getIntegerValue();
    }

    public static int getBloodMoonFirstDay() {
        MoonPhaseSnapshot snapshot = serverSnapshot;
        return snapshot != null ? snapshot.bloodMoonFirstDay() : CustomMoonPhasesConfigs.bloodMoonFirstDay.getIntegerValue();
    }

    public static int getBloodMoonPriority() {
        MoonPhaseSnapshot snapshot = serverSnapshot;
        return snapshot != null ? snapshot.bloodMoonPriority() : CustomMoonPhasesConfigs.bloodMoonPriority.getIntegerValue();
    }

    public static boolean isBlueMoonEnabled() {
        MoonPhaseSnapshot snapshot = serverSnapshot;
        return snapshot != null ? snapshot.blueMoonEnabled() : CustomMoonPhasesConfigs.blueMoonEnabled.getBooleanValue();
    }

    public static int getBlueMoonIntervalDays() {
        MoonPhaseSnapshot snapshot = serverSnapshot;
        return snapshot != null ? snapshot.blueMoonIntervalDays() : CustomMoonPhasesConfigs.blueMoonIntervalDays.getIntegerValue();
    }

    public static int getBlueMoonFirstDay() {
        MoonPhaseSnapshot snapshot = serverSnapshot;
        return snapshot != null ? snapshot.blueMoonFirstDay() : CustomMoonPhasesConfigs.blueMoonFirstDay.getIntegerValue();
    }

    public static int getBlueMoonPriority() {
        MoonPhaseSnapshot snapshot = serverSnapshot;
        return snapshot != null ? snapshot.blueMoonPriority() : CustomMoonPhasesConfigs.blueMoonPriority.getIntegerValue();
    }

    public static boolean isHarvestMoonEnabled() {
        MoonPhaseSnapshot snapshot = serverSnapshot;
        return snapshot != null ? snapshot.harvestMoonEnabled() : CustomMoonPhasesConfigs.harvestMoonEnabled.getBooleanValue();
    }

    public static int getHarvestMoonIntervalDays() {
        MoonPhaseSnapshot snapshot = serverSnapshot;
        return snapshot != null ? snapshot.harvestMoonIntervalDays() : CustomMoonPhasesConfigs.harvestMoonIntervalDays.getIntegerValue();
    }

    public static int getHarvestMoonFirstDay() {
        MoonPhaseSnapshot snapshot = serverSnapshot;
        return snapshot != null ? snapshot.harvestMoonFirstDay() : CustomMoonPhasesConfigs.harvestMoonFirstDay.getIntegerValue();
    }

    public static int getHarvestMoonPriority() {
        MoonPhaseSnapshot snapshot = serverSnapshot;
        return snapshot != null ? snapshot.harvestMoonPriority() : CustomMoonPhasesConfigs.harvestMoonPriority.getIntegerValue();
    }

    public static MoonPhaseSnapshot createLocalSnapshot() {
        return MoonPhaseSnapshot.fromLocalConfig();
    }

}
