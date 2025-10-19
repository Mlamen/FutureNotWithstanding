package net.mladen.mladenmod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.entity.custom.PuterbugEntity;

public class PuterbugModel<T extends PuterbugEntity> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MladenMod.MOD_ID, "puterbugmodel"), "main");
    private final ModelPart maingroup;
    private final ModelPart body;
    private final ModelPart leg1;
    private final ModelPart leg2;
    private final ModelPart leg3;
    private final ModelPart leg4;
    private final ModelPart leg5;
    private final ModelPart leg6;
    private final ModelPart tail;
    private final ModelPart antena1;
    private final ModelPart antena2;

    public PuterbugModel(ModelPart root) {
        this.maingroup = root.getChild("maingroup");
        this.body = this.maingroup.getChild("body");
        this.leg1 = this.maingroup.getChild("leg1");
        this.leg2 = this.maingroup.getChild("leg2");
        this.leg3 = this.maingroup.getChild("leg3");
        this.leg4 = this.maingroup.getChild("leg4");
        this.leg5 = this.maingroup.getChild("leg5");
        this.leg6 = this.maingroup.getChild("leg6");
        this.tail = this.maingroup.getChild("tail");
        this.antena1 = this.maingroup.getChild("antena1");
        this.antena2 = this.maingroup.getChild("antena2");
    }


    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition maingroup = partdefinition.addOrReplaceChild("maingroup", CubeListBuilder.create(), PartPose.offset(0.0F, 50.0F, -1.0F));

        PartDefinition body = maingroup.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -1.0F, -7.0F, 10.0F, 3.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition leg1 = maingroup.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(0, 27).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 2.0F, -1.0F));

        PartDefinition leg2 = maingroup.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(24, 24).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 4.0F, 3.0F));

        PartDefinition leg3 = maingroup.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(16, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 2.0F, 3.0F));

        PartDefinition leg4 = maingroup.addOrReplaceChild("leg4", CubeListBuilder.create().texOffs(8, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 2.0F, -1.0F));

        PartDefinition leg5 = maingroup.addOrReplaceChild("leg5", CubeListBuilder.create().texOffs(0, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 2.0F, -5.0F));

        PartDefinition leg6 = maingroup.addOrReplaceChild("leg6", CubeListBuilder.create().texOffs(8, 27).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 2.0F, -5.0F));

        PartDefinition tail = maingroup.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, 7.0F));

        PartDefinition cube_r1 = tail.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 16).addBox(-3.0F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2643F, 1.2429F, -1.0F, 0.0F, 1.5708F, 0.0F));

        PartDefinition antena1 = maingroup.addOrReplaceChild("antena1", CubeListBuilder.create().texOffs(18, 16).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -1.0F, -7.0F));

        PartDefinition antena2 = maingroup.addOrReplaceChild("antena2", CubeListBuilder.create().texOffs(18, 20).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -1.0F, -7.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }



    @Override
    public void setupAnim(PuterbugEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);

        this.animateWalk(PuterbugAnimations.PUTERBUG_WALK, limbSwing, limbSwingAmount, 1f, 1.5f);
        this.animate(entity.idleAnimationState, PuterbugAnimations.PUTERBUG_IDLE, ageInTicks, 1f);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        leg1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        leg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        leg3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        leg4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        leg5.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        leg6.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        tail.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        antena1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        antena2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart root() {
        return maingroup;
    }
}


