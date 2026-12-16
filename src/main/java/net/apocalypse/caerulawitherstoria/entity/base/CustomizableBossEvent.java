package net.apocalypse.caerulawitherstoria.entity.base;

import net.apocalypse.caerulawitherstoria.client.bossbar.BossEventRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;

public class CustomizableBossEvent<T extends BossEventRenderer> extends ServerBossEvent {
    public final T renderer;
    public CustomizableBossEvent(Component pName, BossBarColor pColor, BossBarOverlay pOverlay, T renderer) {
        super(pName, pColor, pOverlay);
        this.renderer = renderer;
        BossEventRenderer.putBossEvent(this, renderer);
    }
    public T getRenderer(){
        return renderer;
    }
}
