package com.example.mobcapture.item;

import com.example.mobcapture.MobCaptureMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = 
        DeferredRegister.create(ForgeRegistries.ITEMS, MobCaptureMod.MOD_ID);

 
    public static final RegistryObject<Item> MOB_CAPTURE_ORB = ITEMS.register("mob_capture_orb",
        () -> new MobCaptureOrbItem(new Item.Properties().stacksTo(16)));

   
    public static final RegistryObject<Item> MOB_RELEASE_ORB = ITEMS.register("mob_release_orb",
        () -> new MobReleaseOrbItem(new Item.Properties().stacksTo(16)));
}
