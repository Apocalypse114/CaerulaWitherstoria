package net.apocalypse.caerulawitherstoria.client.bossbar;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.BossEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BossEventRenderer {
    public static Map<UUID, BossEventRenderer> renderingBossEvent = new HashMap<>();
    public static void putBossEvent(BossEvent bossEvent, BossEventRenderer renderer){
        renderingBossEvent.put(bossEvent.getId(), renderer);
    }
    public final ResourceLocation texture;
    public BossEventRenderer(ResourceLocation location){
        this.texture = location;
    }

    @OnlyIn(Dist.CLIENT)
    public void render(GuiGraphics guiGraphics, int x, int y, LerpingBossEvent bossEvent){

    }

    @OnlyIn(Dist.CLIENT)
    @Mod.EventBusSubscriber
    public static class Listener{
        @SubscribeEvent(priority = EventPriority.LOWEST)
        public static void renderBossBar(CustomizeGuiOverlayEvent.BossEventProgress event) {
            if (!event.isCanceled()) {
                LerpingBossEvent bossEvent = event.getBossEvent();
                UUID uuid = bossEvent.getId();
                if (renderingBossEvent.containsKey(uuid)) {
                    BossEventRenderer renderer = renderingBossEvent.get(uuid);
                    renderer.render(event.getGuiGraphics(), event.getX(), event.getY(), bossEvent);
                    event.setCanceled(true);
                }
            }
        }
    }
}
