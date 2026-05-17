package com.inf1nlty.custommoonphases.moon;

import net.minecraft.World;

public final class CustomMoonPhaseResolver {

    public static final int NONE = 0;
    public static final int BLOOD = 1;
    public static final int BLUE = 2;
    public static final int HARVEST = 3;

    private static final long TICKS_PER_DAY = 24000L;

    private static final MoonRule[] RULES = new MoonRule[] {
        new MoonRule(BLUE, MoonPhaseSyncState::isBlueMoonEnabled, MoonPhaseSyncState::getBlueMoonIntervalDays, MoonPhaseSyncState::getBlueMoonFirstDay, MoonPhaseSyncState::getBlueMoonPriority),
        new MoonRule(BLOOD, MoonPhaseSyncState::isBloodMoonEnabled, MoonPhaseSyncState::getBloodMoonIntervalDays, MoonPhaseSyncState::getBloodMoonFirstDay, MoonPhaseSyncState::getBloodMoonPriority),
        new MoonRule(HARVEST, MoonPhaseSyncState::isHarvestMoonEnabled, MoonPhaseSyncState::getHarvestMoonIntervalDays, MoonPhaseSyncState::getHarvestMoonFirstDay, MoonPhaseSyncState::getHarvestMoonPriority)
    };

    public static int getActivePhase(long unadjustedTick, boolean exclusivelyAtNight) {
        if (!MoonPhaseSyncState.isCustomScheduleEnabled()) {
            return NONE;
        }

        if (exclusivelyAtNight && World.isDaytime(unadjustedTick)) {
            return NONE;
        }

        long day = unadjustedTick / TICKS_PER_DAY + 1L;
        int bestPhase = NONE;
        int bestPriority = Integer.MIN_VALUE;

        for (MoonRule rule : RULES) {
            if (rule.isScheduled(day)) {
                int candidatePriority = rule.priority().getAsInt();

                // Higher number wins. If priorities are equal, the earlier rule in RULES keeps the lead.
                if (candidatePriority > bestPriority) {
                    bestPhase = rule.phase();
                    bestPriority = candidatePriority;
                }
            }
        }

        return bestPhase;
    }

    public static boolean isActive(long unadjustedTick, boolean exclusivelyAtNight, int phase) {
        return getActivePhase(unadjustedTick, exclusivelyAtNight) == phase;
    }
}
