package com.soulsmod;

import com.soulsmod.souls.SoulsEvents;
import com.soulsmod.worldgen.ModStructures;
import net.fabricmc.api.ModInitializer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SoulsMod implements ModInitializer {
    public static final String MOD_ID = "soulsmod";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModStructures.register();
        SoulsEvents.register();
        LOGGER.info("Souls Mod initialised");
    }
}
