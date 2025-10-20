package com.example.mobcapture.client;

import com.example.mobcapture.entity.ModEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;

public class MobCaptureModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntityTypes.MOB_CAPTURE_ORB, FlyingItemEntityRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.MOB_RELEASE_ORB, FlyingItemEntityRenderer::new);
    }
}
