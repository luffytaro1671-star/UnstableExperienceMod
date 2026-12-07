
package com.unstable;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UnstableSMPItemsMod implements ModInitializer {
    public static final String MOD_ID = "unstablesmpitems";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Unstable SMP Items Mod loaded!");
    }
}
