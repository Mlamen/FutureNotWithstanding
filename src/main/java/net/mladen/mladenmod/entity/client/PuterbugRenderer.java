package net.mladen.mladenmod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.entity.custom.PuterbugEntity;

public class PuterbugRenderer extends MobRenderer<PuterbugEntity, PuterbugModel<PuterbugEntity>> {
    public PuterbugRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new PuterbugModel<>(pContext.bakeLayer(PuterbugModel.LAYER_LOCATION)),  0.55f);
    }

    @Override
    public ResourceLocation getTextureLocation(PuterbugEntity puterbugEntity) {
        return ResourceLocation.fromNamespaceAndPath(MladenMod.MOD_ID, "textures/entity/puterbug/puterbugtexture.png");
    }

    @Override
    public void render(PuterbugEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack,
                       MultiBufferSource pBuffer, int pPackedLight) {

        pPoseStack.translate(0.0D, -1.2D, 0.0D);
        if(pEntity.isBaby()) {
            pPoseStack.scale(1f, 1f, 1f);
        } else {
            pPoseStack.scale(1f, 1f, 1f);
        }
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);

    }

}
