package com.example.mobcapture.entity;

import com.example.mobcapture.MobCaptureMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = 
        DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MobCaptureMod.MOD_ID);

    public static final RegistryObject<EntityType<MobCaptureOrbEntity>> MOB_CAPTURE_ORB = 
        ENTITY_TYPES.register("mob_capture_orb",
            () -> EntityType.Builder.<MobCaptureOrbEntity>of(MobCaptureOrbEntity::new, MobCategory.MISC)
                .sized(0.25F, 0.25F)
                .clientTrackingRange(4)
                .updateInterval(10)
                .build("mob_capture_orb"));

    public static final RegistryObject<EntityType<MobReleaseOrbEntity>> MOB_RELEASE_ORB = 
        ENTITY_TYPES.register("mob_release_orb",
            () -> EntityType.Builder.<MobReleaseOrbEntity>of(MobReleaseOrbEntity::new, MobCategory.MISC)
                .sized(0.25F, 0.25F)
                .clientTrackingRange(4)
                .updateInterval(10)
                .build("mob_release_orb"));
}
