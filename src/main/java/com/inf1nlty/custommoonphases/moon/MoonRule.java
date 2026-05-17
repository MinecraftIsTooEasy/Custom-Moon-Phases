package com.inf1nlty.custommoonphases.moon;

import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;

record MoonRule(int phase, BooleanSupplier enabled, IntSupplier intervalDays, IntSupplier firstDay, IntSupplier priority) {

    boolean isScheduled(long day) {
        if (!this.enabled.getAsBoolean()) {
            return false;
        }

        int interval = this.intervalDays.getAsInt();
        if (interval <= 0) {
            return false;
        }

        int first = this.firstDay.getAsInt();
        if (first <= 0) {
            return false;
        }

        return day >= (long) first && (day - (long) first) % (long) interval == 0L;
    }
}
