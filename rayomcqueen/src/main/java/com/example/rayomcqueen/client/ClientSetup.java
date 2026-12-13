package com.example.rayomcqueen.client;

import com.example.rayomcqueen.ModEntities;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public class ClientSetup {
    public static void init(IEventBus modEventBus) {
        modEventBus.addListener(ClientSetup::registerLayers);
        modEventBus.addListener(ClientSetup::registerRenderers);
    }

    private static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(RayoMcQueenModel.LAYER, RayoMcQueenModel::createBodyLayer);
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.RAYO_MCQUEEN.get(), RayoMcQueenRenderer::new);
    }
}
