package net.apocalypse.caerulawitherstoria.client;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;

public class GlitchNoise {
    public static long lastUpdateTimeStamp = 0;
    public static RandomSource random = RandomSource.create();

    public static DynamicTexture BADGE = null;

    public static DynamicTexture createGlitchTexture(
            TextureManager textureManager,
            ResourceLocation id,
            int texWidth, int texHeight,
            int baseR, int baseG, int baseB,
            long seed) {

        DynamicTexture texture = new DynamicTexture(texWidth, texHeight, false);
        texture.setFilter(false, false);
        updateGlitchTexture(texture, baseR, baseG, baseB, seed);
        textureManager.register(id, texture);
        return texture;
    }

    public static void updateGlitchTextureSevere(
            DynamicTexture texture,
            int baseR, int baseG, int baseB,
            long seed) {
        long now = System.currentTimeMillis();
        if (now > lastUpdateTimeStamp + 50){
            lastUpdateTimeStamp = now;
        } else return;

        if (texture == null) return;
        NativeImage img = texture.getPixels();
        if (img == null) return;
        int w = img.getWidth();
        int h = img.getHeight();
        int bandHeight = Math.max(2, h / 16);

        for (int y = 0; y < h; y++) {
            int band = hash(0, y / bandHeight, seed ^ 0x51A7L) & 0xFF;
            int shift = (band < 32) ? ((band & 0x0F) - 8) : 0;
            float bandLight = ((band & 0x1F) - 16) / 16.0f * 0.25f;
            float scan = ((y & 1) == 0) ? 0.82f : 1.0f;

            for (int x = 0; x < w; x++) {
                int sx = x + shift;

                int nr = hash(sx, y, seed + 11) & 0xFF;
                int ng = hash(x + shift / 2, y, seed + 22) & 0xFF;
                int nb = hash(x - shift / 2, y, seed + 33) & 0xFF;

                float fr = 1.0f + (nr - 128) / 128.0f * 0.35f + bandLight;
                float fg = 1.0f + (ng - 128) / 128.0f * 0.35f + bandLight;
                float fb = 1.0f + (nb - 128) / 128.0f * 0.35f + bandLight;

                int r = clamp((int) (baseR * fr * scan));
                int g = clamp((int) (baseG * fg * scan));
                int b = clamp((int) (baseB * fb * scan));

                if ((band & 0x3F) == 0
                        && (hash(x / 8, y, seed + 44) & 0x0F) == 0) {
                    r = clamp(r + 70);
                    g = clamp(g + 70);
                    b = clamp(b + 70);
                }

                img.setPixelRGBA(x, y, abgr(r, g, b, 255));
            }
        }

        texture.upload();
    }

    public static void updateGlitchTexture(
            DynamicTexture texture,
            int baseR, int baseG, int baseB,
            long seed) {

        long now = System.currentTimeMillis();
        if (now > lastUpdateTimeStamp + 50){
            lastUpdateTimeStamp = now;
        } else return;

        if (texture == null) return;
        NativeImage img = texture.getPixels();
        if (img == null) return;
        int w = img.getWidth();
        int h = img.getHeight();

        int bandHeight = Math.max(2, h / 16);

        for (int y = 0; y < h; y++) {
            int bandId = y / bandHeight;
            int bandHash = hash(0, bandId, seed ^ 0x51A7L);

            boolean glitched = (bandHash & 0xFF) < 64;
            int shift = glitched ? (((bandHash >>> 8) & 0x03) - 1) : 0;

            int noiseAmp = glitched ? 8 : 2;
            int chroma = glitched ? 2 : 0;

            float scan = ((y & 1) == 0) ? 0.96f : 1.0f;

            for (int x = 0; x < w; x++) {
                int sx = x - shift;
                if (sx < 0) sx += w;
                if (sx >= w) sx -= w;

                int nr = (hash(sx, y, seed + 11) & 0xFF) - 128;
                int ng = (hash(sx + chroma, y, seed + 22) & 0xFF) - 128;
                int nb = (hash(sx - chroma, y, seed + 33) & 0xFF) - 128;

                int r = clamp((int) ((baseR + nr * noiseAmp / 128.0f) * scan));
                int g = clamp((int) ((baseG + ng * noiseAmp / 128.0f) * scan));
                int b = clamp((int) ((baseB + nb * noiseAmp / 128.0f) * scan));

                if (glitched && (hash(x / 4, y, seed + 44) & 0x3F) == 0) {
                    r = clamp(r + 60);
                    g = clamp(g + 60);
                    b = clamp(b + 60);
                }

                img.setPixelRGBA(x, y, abgr(r, g, b, 255));
            }
        }

        texture.upload();
    }

    private static int clamp(int v) {
        return Math.max(0, Math.min(255, v));
    }

    @SuppressWarnings("SameParameterValue")
    private static int abgr(int r, int g, int b, int a) {
        return (a << 24) | (b << 16) | (g << 8) | r;
    }

    private static int hash(int x, int y, long seed) {
        long h = seed;
        h = h * 0x9E3779B97F4A7C15L
                + x * 0xBF58476D1CE4E5B9L
                + y * 0x94D049BB133111EBL;
        h ^= h >>> 30;
        h *= 0xBF58476D1CE4E5B9L;
        h ^= h >>> 27;
        h *= 0x94D049BB133111EBL;
        h ^= h >>> 31;
        return (int) h;
    }
}
