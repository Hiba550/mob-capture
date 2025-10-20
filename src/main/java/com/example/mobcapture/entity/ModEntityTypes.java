package com.example.mobcapture.entity;

import com.example.mobcapture.MobCaptureMod;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModEntityTypes {
    public static final EntityType<MobCaptureOrbEntity> MOB_CAPTURE_ORB = register(
        "mob_capture_orb",
        EntityType.Builder.<MobCaptureOrbEntity>create(MobCaptureOrbEntity::new, SpawnGroup.MISC)
            .dimensions(0.25F, 0.25F)
            .maxTrackingRange(4)
            .trackingTickInterval(10)
    );

    public static final EntityType<MobReleaseOrbEntity> MOB_RELEASE_ORB = register(
        "mob_release_orb",
        EntityType.Builder.<MobReleaseOrbEntity>create(MobReleaseOrbEntity::new, SpawnGroup.MISC)
            .dimensions(0.25F, 0.25F)
            .maxTrackingRange(4)
            .trackingTickInterval(10)
    );

    private static <T extends EntityType<?>> T register(String name, EntityType.Builder<?> builder) {
        RegistryKey<EntityType<?>> key = RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(MobCaptureMod.MOD_ID, name));
        return (T) Registry.register(Registries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void initialize() {
        // Static initialization
    }
}
