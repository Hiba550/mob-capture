package com.example.mobcapture;

import com.example.mobcapture.entity.ModEntityTypes;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MobCaptureMod implements ModInitializer {
    public static final String MOD_ID = "mobcapture";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        // init
        ModEntityTypes.initialize();
        
        ModItems.initialize();
        
        LOGGER.info("MobCapture mod initialized! Registered throwable mob_capture_orb and mob_release_orb items.");
    }
}
