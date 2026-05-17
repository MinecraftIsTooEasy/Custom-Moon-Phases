package com.inf1nlty.custommoonphases;

import fi.dy.masa.malilib.config.ConfigManager;
import com.inf1nlty.custommoonphases.network.MoonPhasePacketHandler;
import com.inf1nlty.custommoonphases.network.MoonPhaseSyncEvents;
import net.fabricmc.api.ModInitializer;
import net.xiaoyu233.fml.ModResourceManager;

public class CustomMoonPhasesMod implements ModInitializer {

    public static final String NAMESPACE = "custommoonphases";

    public void onInitialize() {
        ModResourceManager.addResourcePackDomain(NAMESPACE);
        CustomMoonPhasesConfigs.getInstance().load();
        ConfigManager.getInstance().registerConfig(CustomMoonPhasesConfigs.getInstance());
        MoonPhasePacketHandler.init();
        MoonPhaseSyncEvents.register();
    }
}
