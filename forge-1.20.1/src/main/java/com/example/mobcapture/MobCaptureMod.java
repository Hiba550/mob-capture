package com.example.mobcapture;

import com.example.mobcapture.entity.ModEntityTypes;
import com.example.mobcapture.item.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(MobCaptureMod.MOD_ID)
public class MobCaptureMod {
    public static final String MOD_ID = "mobcapture";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public MobCaptureMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        
        ModItems.ITEMS.register(modEventBus);
        
       
        ModEntityTypes.ENTITY_TYPES.register(modEventBus);

        LOGGER.info("MobCapture mod initialized! Registered throwable mob_capture_orb and mob_release_orb items.");
    }
}
