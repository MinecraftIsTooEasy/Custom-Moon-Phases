package com.inf1nlty.custommoonphases.compat;

import com.inf1nlty.custommoonphases.CustomMoonPhasesConfigs;
import io.github.prospector.modmenu.api.ConfigScreenFactory;
import io.github.prospector.modmenu.api.ModMenuApi;

public class ModMenuImpl implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> CustomMoonPhasesConfigs.getInstance().getConfigScreen(parent);
    }
}
