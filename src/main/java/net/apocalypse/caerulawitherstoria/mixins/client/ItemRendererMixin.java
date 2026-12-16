package net.apocalypse.caerulawitherstoria.mixins.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.apocalypse.caerulawitherstoria.client.GlitchNoise;
import net.apocalypse.caerulawitherstoria.item.base.AlphaBadgeItemBase;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemRenderer.class)
public class ItemRendererMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void renderBadge(ItemStack pItemStack, ItemDisplayContext pDisplayContext,
                             boolean pLeftHand, PoseStack pPoseStack, MultiBufferSource pBuffer,
                             int pCombinedLight, int pCombinedOverlay, BakedModel pModel, CallbackInfo ci){
        if (pDisplayContext == ItemDisplayContext.GUI && pItemStack.getItem() instanceof AlphaBadgeItemBase base){
            int color = base.shadowColor(), level = base.getLevel();
            Player player = Minecraft.getInstance().player;
            if (player != null) {
                float t = player.tickCount + Minecraft.getInstance().getPartialTick();
                AlphaBadgeItemBase.renderShadow(pPoseStack, pBuffer, level, color, t * 3);
            }
        }
    }
}
