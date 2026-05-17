package com.inf1nlty.custommoonphases;

import fi.dy.masa.malilib.config.ConfigTab;
import fi.dy.masa.malilib.config.SimpleConfigs;
import fi.dy.masa.malilib.config.options.ConfigBase;
import fi.dy.masa.malilib.config.options.ConfigBoolean;
import fi.dy.masa.malilib.config.options.ConfigInteger;

import java.util.ArrayList;
import java.util.List;

public class CustomMoonPhasesConfigs extends SimpleConfigs {

    private static final CustomMoonPhasesConfigs INSTANCE;

    public static final ConfigBoolean enableCustomSchedule = new ConfigBoolean(
        "custommoonphases.enableCustomSchedule",
        true,
        "Use custom moon scheduling instead of the vanilla MITE cycle."
    );

    public static final ConfigBoolean bloodMoonEnabled = new ConfigBoolean(
        "custommoonphases.bloodMoon.enabled",
        true,
        "Enable custom Blood Moon scheduling."
    );

    public static final ConfigInteger bloodMoonIntervalDays = new ConfigInteger(
        "custommoonphases.bloodMoon.intervalDays",
        32,
        1,
        100000,
        false,
        "Blood Moon interval in in-game days."
    );

    public static final ConfigInteger bloodMoonFirstDay = new ConfigInteger(
        "custommoonphases.bloodMoon.firstDay",
        32,
        1,
        100000,
        false,
        "First in-game day that can be a Blood Moon."
    );

    public static final ConfigInteger bloodMoonPriority = new ConfigInteger(
        "custommoonphases.bloodMoon.priority",
        3,
        -100000,
        100000,
        false,
        "Blood Moon priority."
    );

    public static final ConfigBoolean blueMoonEnabled = new ConfigBoolean(
        "custommoonphases.blueMoon.enabled",
        true,
        "Enable custom Blue Moon scheduling."
    );

    public static final ConfigInteger blueMoonIntervalDays = new ConfigInteger(
        "custommoonphases.blueMoon.intervalDays",
        128,
        1,
        100000,
        false,
        "Blue Moon interval in in-game days."
    );
    public static final ConfigInteger blueMoonFirstDay = new ConfigInteger(
        "custommoonphases.blueMoon.firstDay",
        128,
        1,
        100000,
        false,
        "First in-game day that can be a Blue Moon."
    );
    public static final ConfigInteger blueMoonPriority = new ConfigInteger(
        "custommoonphases.blueMoon.priority",
        4,
        -100000,
        100000,
        false,
        "Blue Moon priority."
    );

    public static final ConfigBoolean harvestMoonEnabled = new ConfigBoolean(
        "custommoonphases.harvestMoon.enabled",
        true,
        "Enable custom Harvest Moon scheduling."
    );

    public static final ConfigInteger harvestMoonIntervalDays = new ConfigInteger(
        "custommoonphases.harvestMoon.intervalDays",
        32,
        1,
        100000,
        false,
        "Harvest Moon interval in in-game days."
    );

    public static final ConfigInteger harvestMoonFirstDay = new ConfigInteger(
        "custommoonphases.harvestMoon.firstDay",
        24,
        1,
        100000,
        false,
        "First in-game day that can be a Harvest Moon."
    );

    public static final ConfigInteger harvestMoonPriority = new ConfigInteger(
        "custommoonphases.harvestMoon.priority",
        2,
        -100000,
        100000,
        false,
        "Harvest Moon priority."
    );

    public static final List<ConfigBase<?>> General;
    public static final List<ConfigBase<?>> BloodMoon;
    public static final List<ConfigBase<?>> BlueMoon;
    public static final List<ConfigBase<?>> HarvestMoon;
    public static final List<ConfigBase<?>> Total;
    public static final List<ConfigTab> Tabs;

    public CustomMoonPhasesConfigs(String name, List<ConfigBase<?>> values) {
        super(name, null, values);
    }

    @Override
    public List<ConfigTab> getConfigTabs() {
        return Tabs;
    }

    public static CustomMoonPhasesConfigs getInstance() {
        return INSTANCE;
    }

    public static boolean isCustomScheduleEnabled() {
        return enableCustomSchedule.getBooleanValue();
    }

    static {
        General = List.of(enableCustomSchedule);
        BloodMoon = List.of(bloodMoonEnabled, bloodMoonIntervalDays, bloodMoonFirstDay, bloodMoonPriority);
        BlueMoon = List.of(blueMoonEnabled, blueMoonIntervalDays, blueMoonFirstDay, blueMoonPriority);
        HarvestMoon = List.of(harvestMoonEnabled, harvestMoonIntervalDays, harvestMoonFirstDay, harvestMoonPriority);

        Total = new ArrayList<>();
        Total.addAll(General);
        Total.addAll(BlueMoon);
        Total.addAll(BloodMoon);
        Total.addAll(HarvestMoon);

        Tabs = new ArrayList<>();
        Tabs.add(new ConfigTab("custommoonphases.general", General));
        Tabs.add(new ConfigTab("custommoonphases.blueMoon", BlueMoon));
        Tabs.add(new ConfigTab("custommoonphases.bloodMoon", BloodMoon));
        Tabs.add(new ConfigTab("custommoonphases.harvestMoon", HarvestMoon));

        INSTANCE = new CustomMoonPhasesConfigs("CustomMoonPhases", Total);
    }
}
