package net.apocalypse.caerulawitherstoria.client.bossbar;

import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.mcreator.caerulaarbor.procedures.CustomBossBarProcedure;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class SimpleBossRenderer extends BossEventRenderer{
    public static final BossBarRenderContext PATHSHAPER = BossBarRenderContext.of(bossbarLocation("path_sshaper_bossbar"))
            .frame(182, 13).bar(180, 7, 1, 4).offset(-1, -5).color(0xdc1930);

    public SimpleBossRenderer(ResourceLocation location, BossBarRenderContext context) {
        super(location);
        this.context = context;
    }

    public static SimpleBossRenderer simply(BossBarRenderContext context){
        return new SimpleBossRenderer(context.texture, context);
    }

    public static ResourceLocation bossbarLocation(String name){
        return CaerulaWitherstoriaMod.modLoc("textures/entity/bossbar/"+name+".png");
    }

    public BossBarRenderContext context;

    @OnlyIn(Dist.CLIENT)
    @Override
    public void render(GuiGraphics gui, int x, int y, LerpingBossEvent bossEvent){
        super.render(gui, x, y, bossEvent);
        int offset_y = context.render_offset_y;
        int real_px = (int)(context.bar_x * bossEvent.getProgress());
        x = (gui.guiWidth() - context.frame_x) / 2;
        gui.blit(texture, x, y + offset_y, 0.0F, 0.0F, context.frame_x, context.frame_y, 256, 32);
        int bx = x + context.bar_offset_x;
        int by = y + context.bar_offset_y + offset_y;
        gui.blit(texture, bx, by, 0.0F, context.frame_y, real_px, context.bar_y, 256, 32);
        int name_y = y + context.name_y + context.name_offset_y;
        gui.drawCenteredString(Minecraft.getInstance().font, bossEvent.getName(), gui.guiWidth()/2 + context.name_x, name_y, context.color);
    }

    public static class BossBarRenderContext {
        public ResourceLocation texture;
        public int frame_x;
        public int frame_y;
        public int bar_x;
        public int bar_y;
        public int name_x;
        public int name_y;
        public int bar_offset_x;
        public int bar_offset_y;
        public int color;
        public int name_offset_y;
        public int render_offset_y;

        public BossBarRenderContext(ResourceLocation texture) {
            this.texture = texture;
        }

        public static BossBarRenderContext of(ResourceLocation texture) {
            BossBarRenderContext context = new BossBarRenderContext(texture);
            context.frame_x = 0;
            context.frame_y = 0;
            context.bar_x = 0;
            context.bar_y = 5;
            context.name_x = 0;
            context.name_y = 0;
            context.color = 16777215;
            return context;
        }

        public BossBarRenderContext frame(int x, int y) {
            this.frame_x = x;
            this.frame_y = y;
            return this;
        }

        public BossBarRenderContext bar(int size_x, int size_y, int offset_x, int offset_y) {
            this.bar_x = size_x;
            this.bar_y = size_y;
            this.bar_offset_x = offset_x;
            this.bar_offset_y = offset_y;
            return this;
        }

        public BossBarRenderContext name(int x, int y) {
            this.name_x = x;
            this.name_y = y;
            return this;
        }

        public BossBarRenderContext offset(int main, int name) {
            this.name_offset_y = name;
            this.render_offset_y = main;
            return this;
        }

        public BossBarRenderContext color(int color) {
            this.color = color;
            return this;
        }
    }
}
