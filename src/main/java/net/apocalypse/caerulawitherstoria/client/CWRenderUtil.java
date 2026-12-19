package net.apocalypse.caerulawitherstoria.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public class CWRenderUtil {
    public static void renderViolet(PoseStack poseStack,MultiBufferSource bufferSource,
                                    float prog, Entity pEntity, float partialTick){
        if (prog > 0) {
            float t = pEntity.tickCount + partialTick;
            int p = (int) (prog * 255);
            renderUpwardTranslucent(poseStack, bufferSource, violet, t * 3, LightTexture.FULL_BRIGHT,
                    pEntity.getBbWidth() * 2, pEntity.getBbWidth() * 2, 0, 0.25, 0, p, p, p, p);
            renderUpwardTranslucent(poseStack, bufferSource, violet, -t * 3, LightTexture.FULL_BRIGHT,
                    pEntity.getBbWidth(), pEntity.getBbWidth(), 0, pEntity.getBbHeight() + 0.5, 0, p, p, p, p);
        }
    }

    public static final ResourceLocation violet = CaerulaWitherstoriaMod.modGuiTexture("violet_protection_sign");

    public static void renderUpwardSquare(PoseStack poseStack,
                                          MultiBufferSource bufferSource,
                                          ResourceLocation texture,
                                          float angleDegrees, int light, float size_x, float size_z,
                                          double dx, double dy, double dz) {
        poseStack.pushPose();

        poseStack.mulPose(Axis.YP.rotationDegrees(angleDegrees));
        poseStack.translate(dx, dy, dz);
        RenderType renderType = RenderType.entityCutoutNoCull(texture);
        VertexConsumer consumer = bufferSource.getBuffer(renderType);
        float x0 = -0.5f, z0 = -0.5f;float x1 = 0.5f, z1 = 0.5f;
        x0 *= size_x; x1 *= size_x;z0 *= size_z; z1 *= size_z;
        addVertex(consumer, poseStack, x0, 0, z0, 0, 0, light);addVertex(consumer, poseStack, x1, 0, z0, 1, 0, light);
        addVertex(consumer, poseStack, x1, 0, z1, 1, 1, light);addVertex(consumer, poseStack, x0, 0, z1, 0, 1, light);

        poseStack.popPose();
    }

    public static void renderUpwardTranslucent(PoseStack poseStack,
                                          MultiBufferSource bufferSource,
                                          ResourceLocation texture,
                                          float angleDegrees, int light, float size_x, float size_z,
                                          double dx, double dy, double dz, int r, int g, int b, int a) {
        poseStack.pushPose();

        poseStack.mulPose(Axis.YP.rotationDegrees(angleDegrees));
        poseStack.translate(dx, dy, dz);
        RenderType renderType = RenderType.entityTranslucent(texture);
        VertexConsumer consumer = bufferSource.getBuffer(renderType);
        float x0 = -0.5f, z0 = -0.5f;float x1 = 0.5f, z1 = 0.5f;
        x0 *= size_x; x1 *= size_x;z0 *= size_z; z1 *= size_z;
        addVertex(consumer, poseStack, x0, 0, z0, 0, 0, light, r, g, b ,a);
        addVertex(consumer, poseStack, x1, 0, z0, 1, 0, light, r, g, b ,a);
        addVertex(consumer, poseStack, x1, 0, z1, 1, 1, light, r, g, b ,a);
        addVertex(consumer, poseStack, x0, 0, z1, 0, 1, light, r, g, b ,a);

        poseStack.popPose();
    }

    public static void renderForwardQuad(
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            ResourceLocation texture, float width, float height,
            int r, int g, int b, int alpha, double dx, double dy, double dz, float rot) {

        poseStack.pushPose();
        poseStack.mulPose(Axis.ZP.rotationDegrees(rot));
        poseStack.translate(dx, dy, dz);
        RenderType renderType = RenderType.entityTranslucent(texture);
        VertexConsumer consumer = bufferSource.getBuffer(renderType);
        float halfW = width * 0.5f;float x0 = -halfW;float y0 = 0f;
        addToZVertex(consumer, poseStack, x0, y0, 0f, 1f, r, g, b, alpha); addToZVertex(consumer, poseStack, halfW, y0, 1f, 1f, r, g, b, alpha); // 右下 (uv: 1,1)
        addToZVertex(consumer, poseStack, halfW, height, 1f, 0f, r, g, b, alpha);addToZVertex(consumer, poseStack, x0, height, 0f, 0f, r, g, b, alpha);

        poseStack.popPose();
    }

    private static void addToZVertex(
            VertexConsumer consumer,
            PoseStack poseStack, float x, float y,
            float u, float v, int r, int g, int b,int alpha) {
        consumer.vertex(poseStack.last().pose(), x, y, 0)
                .color(r, g, b, alpha)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(LightTexture.FULL_BRIGHT)
                .normal(poseStack.last().normal(), 0f, 0f, 1f)  // 法线改为 +Z
                .endVertex();
    }


    public static void addVertex(
            VertexConsumer consumer,
            PoseStack poseStack,
            float x, float y, float z,
            float u, float v, int light) {
        consumer.vertex(poseStack.last().pose(), x, y, z)
                .color(255, 255, 255, 255)
                .uv(u, v).overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light).normal(poseStack.last().normal(), 0, 1, 0)
                .endVertex();
    }
    public static void addVertex(
            VertexConsumer consumer,
            PoseStack poseStack,
            float x, float y, float z,
            float u, float v, int light, int r, int g, int b, int a) {
        consumer.vertex(poseStack.last().pose(), x, y, z)
                .color(r, g, b, a)
                .uv(u, v).overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light).normal(poseStack.last().normal(), 0, 1, 0)
                .endVertex();
    }

    @Contract(value = "_ -> new", pure = true)
    public static int @NotNull [] hexToRgb(int hex) {
        int r = (hex >> 16) & 0xFF;
        int g = (hex >> 8)  & 0xFF;
        int b =  hex        & 0xFF;
        return new int[]{r, g, b};
    }
}
