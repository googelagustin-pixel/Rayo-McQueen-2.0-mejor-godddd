package com.example.rayomcqueen;

import com.example.rayomcqueen.client.ClientSetup;
import com.example.rayomcqueen.entity.RayoMcQueenEntity;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@Mod(RayoMod.MODID)
public class RayoMod {
    public static final String MODID = "rayomcqueen";

    public RayoMod(IEventBus modEventBus) {
        ModEntities.ENTITIES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        modEventBus.addListener(this::onAttributes);
        modEventBus.addListener(this::onCreativeTab);

        // Las clases de cliente (modelo/renderer) solo se cargan en el cliente
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ClientSetup.init(modEventBus);
        }
    }

    private void onAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.RAYO_MCQUEEN.get(), RayoMcQueenEntity.createAttributes().build());
    }

    private void onCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.RAYO_MCQUEEN.get());
        }
    }
}
