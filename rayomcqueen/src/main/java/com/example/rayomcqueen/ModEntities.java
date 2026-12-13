package com.example.rayomcqueen;

import com.example.rayomcqueen.entity.RayoMcQueenEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, RayoMod.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<RayoMcQueenEntity>> RAYO_MCQUEEN =
            ENTITIES.register("rayo_mcqueen", () -> EntityType.Builder
                    .of(RayoMcQueenEntity::new, MobCategory.MISC)
                    .sized(1.6F, 1.4F)
                    .passengerAttachments(-0.03F) // asiento bajo: el conductor queda sentado adentro, asomando por las ventanillas
                    .clientTrackingRange(10)
                    .build("rayo_mcqueen"));
}
