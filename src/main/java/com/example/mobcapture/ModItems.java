package com.example.mobcapture;

import com.example.mobcapture.item.MobCaptureOrbItem;
import com.example.mobcapture.item.MobReleaseOrbItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModItems {
    //mobcaptureorb
    public static final Item MOB_CAPTURE_ORB = register("mob_capture_orb", 
        MobCaptureOrbItem::new, new Item.Settings().maxCount(16));
    
    //mobreleaseorb
    public static final Item MOB_RELEASE_ORB = register("mob_release_orb", 
        MobReleaseOrbItem::new, new Item.Settings().maxCount(16));

    public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        //item key
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MobCaptureMod.MOD_ID, name));

        Item item = itemFactory.apply(settings.registryKey(itemKey));

        Registry.register(Registries.ITEM, itemKey, item);

        return item;
    }

    public static void initialize() {
        //  groups
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
            .register((itemGroup) -> {
                itemGroup.add(ModItems.MOB_CAPTURE_ORB);
                itemGroup.add(ModItems.MOB_RELEASE_ORB);
            });
    }
}
