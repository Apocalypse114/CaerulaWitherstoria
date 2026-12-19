package net.apocalypse.caerulawitherstoria.mixins.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.apocalypse.caerulawitherstoria.client.CWRenderUtil;
import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.apocalypse.caerulawitherstoria.entity.base.IVioletProtection;
import net.apocalypse.caerulawitherstoria.util.InquisitionAlphaBadgeUtil;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.Animal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public class EntityRendererMixin {
    @Inject(
            method = {"render"},
            at = {@At("RETURN")}
    )
    private void render(Entity pEntity, float pEntityYaw, float pPartialTick, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, CallbackInfo ci) {
        if (pEntity instanceof Animal animal && pEntity instanceof IAlphaInquisition alphaInquisition){
            int l = alphaInquisition.caWitherstoria$getAlphaBadgeLevel();
            if (l > 0){
                InquisitionAlphaBadgeUtil.renderBadge(pPoseStack, pBuffer, animal, l, pPartialTick);
            }
        }
        if (pEntity instanceof LivingEntity living && living instanceof IVioletProtection violetProtection){
            CWRenderUtil.renderViolet(pPoseStack, pBuffer,
                    violetProtection.caWitherstoria$protProgress(pPartialTick),
                    pEntity, pPartialTick);
        }
    }
}
