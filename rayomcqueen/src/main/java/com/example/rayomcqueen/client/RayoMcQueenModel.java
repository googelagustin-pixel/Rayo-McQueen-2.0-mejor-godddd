package com.example.rayomcqueen.client;

import com.example.rayomcqueen.RayoMod;
import com.example.rayomcqueen.entity.RayoMcQueenEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

/**
 * Rayo McQueen estilo deportivo (tipo Porsche): carroceria baja y ancha, capo inclinado,
 * parabrisas muy tumbado, techo con caida tipo fastback y el mismo aleron de siempre.
 * 1 unidad = 1/16 de bloque. El frente apunta a -Z y el suelo esta en y = 24.
 * Textura: 256x128.
 *
 * Se dibuja con "entityCutout" (con culling): las caras solo se ven desde afuera, asi que desde
 * adentro (primera persona) la carroceria no tapa la vista, y las ventanillas son transparentes
 * para que se vea al conductor sentado adentro.
 */
public class RayoMcQueenModel extends EntityModel<RayoMcQueenEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(RayoMod.MODID, "rayo_mcqueen"), "main");

    private final ModelPart root;
    private final ModelPart wheelFrontLeft;
    private final ModelPart wheelFrontRight;
    private final ModelPart wheelBackLeft;
    private final ModelPart wheelBackRight;

    public RayoMcQueenModel(ModelPart root) {
        super(RenderType::entityCutout);
        this.root = root;
        this.wheelFrontLeft = root.getChild("wheel_fl");
        this.wheelFrontRight = root.getChild("wheel_fr");
        this.wheelBackLeft = root.getChild("wheel_bl");
        this.wheelBackRight = root.getChild("wheel_br");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-10, 13, -18, 20, 10, 36)
                        .texOffs(38, 46).addBox(-9, 2, -4, 18, 2, 10)
                        .texOffs(112, 0).addBox(-9, 4, -9, 1, 9, 23)
                        .texOffs(112, 0).addBox(8, 4, -9, 1, 9, 23)
                        .texOffs(132, 46).addBox(8, 13, -16, 4, 4, 10)
                        .texOffs(132, 46).addBox(8, 13, 6, 4, 4, 10)
                        .texOffs(132, 46).addBox(-12, 13, -16, 4, 4, 10)
                        .texOffs(132, 46).addBox(-12, 13, 6, 4, 4, 10)
                        .texOffs(160, 46).addBox(-8, 2, 13, 16, 1, 5)
                        .texOffs(202, 46).addBox(-6, 3, 14, 1, 10, 2)
                        .texOffs(202, 46).addBox(5, 3, 14, 1, 10, 2),
                PartPose.ZERO);

        root.addOrReplaceChild("hood", CubeListBuilder.create()
                        .texOffs(160, 0).addBox(-9, -1, -9, 18, 2, 9),
                PartPose.offsetAndRotation(0F, 12F, -9F, 0.2F, 0.0F, 0.0F));

        root.addOrReplaceChild("windshield", CubeListBuilder.create()
                        .texOffs(0, 46).addBox(-9, -10, -1, 18, 10, 1),
                PartPose.offsetAndRotation(0F, 12F, -9F, -0.6F, 0.0F, 0.0F));

        root.addOrReplaceChild("fastback", CubeListBuilder.create()
                        .texOffs(94, 46).addBox(-9, 0, 0, 18, 13, 1),
                PartPose.offsetAndRotation(0F, 3F, 6F, 0.675F, 0.0F, 0.0F));

        CubeListBuilder wheel = CubeListBuilder.create()
                .texOffs(214, 0).addBox(-1.5F, -4.0F, -4.0F, 3.0F, 8.0F, 8.0F);

        root.addOrReplaceChild("wheel_fl", wheel, PartPose.offset(10.0F, 20.0F, -11.0F));
        root.addOrReplaceChild("wheel_fr", wheel, PartPose.offset(-10.0F, 20.0F, -11.0F));
        root.addOrReplaceChild("wheel_bl", wheel, PartPose.offset(10.0F, 20.0F, 11.0F));
        root.addOrReplaceChild("wheel_br", wheel, PartPose.offset(-10.0F, 20.0F, 11.0F));

        return LayerDefinition.create(mesh, 256, 128);
    }

    @Override
    public void setupAnim(RayoMcQueenEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        // Las ruedas giran segun lo que se mueve
        float spin = limbSwing * 1.2F;
        wheelFrontLeft.xRot = spin;
        wheelFrontRight.xRot = spin;
        wheelBackLeft.xRot = spin;
        wheelBackRight.xRot = spin;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer,
                               int packedLight, int packedOverlay, int color) {
        root.render(poseStack, buffer, packedLight, packedOverlay, color);
    }
}
