package net.apocalypse.caerulawitherstoria.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.apocalypse.caerulawitherstoria.client.CWRenderUtil;
import net.apocalypse.caerulawitherstoria.entity.non_living.TyphoeusAlphaSignEntity;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class TyphoeusAlphaSignRenderer extends EntityRenderer<TyphoeusAlphaSignEntity> {
    public TyphoeusAlphaSignRenderer(EntityRendererProvider.Context pContext) {
        super(pContext);
    }

    public static final ResourceLocation loc = CaerulaWitherstoriaMod.modEntityTexture("typheous_alpha_sign");

    @Override
    public ResourceLocation getTextureLocation(TyphoeusAlphaSignEntity pEntity) {
        return loc;
    }

    @Override
    public void render(TyphoeusAlphaSignEntity pEntity, float pEntityYaw, float pPartialTick, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTick, pPoseStack, pBuffer, pPackedLight);
        CWRenderUtil.renderUpwardSquare(
                pPoseStack, pBuffer, loc, pEntity.tickCount * 3,
                LightTexture.FULL_BRIGHT, 1, 1, 0, 0.25, 0);
    }
}
