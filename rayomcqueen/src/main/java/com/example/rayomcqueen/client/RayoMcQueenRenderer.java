package com.example.rayomcqueen.client;

import com.example.rayomcqueen.RayoMod;
import com.example.rayomcqueen.entity.RayoMcQueenEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RayoMcQueenRenderer extends MobRenderer<RayoMcQueenEntity, RayoMcQueenModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(RayoMod.MODID, "textures/entity/rayo_mcqueen.png");

    public RayoMcQueenRenderer(EntityRendererProvider.Context context) {
        super(context, new RayoMcQueenModel(context.bakeLayer(RayoMcQueenModel.LAYER)), 1.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(RayoMcQueenEntity entity) {
        return TEXTURE;
    }
}
