package net.apocalypse.caerulawitherstoria.client;

import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.apocalypse.caerulawitherstoria.item.base.AlphaBadgeItemBase;
import net.minecraft.client.Minecraft;
import net.minecraft.util.RandomSource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(value = Dist.CLIENT,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        modid = CaerulaWitherstoriaMod.MODID)
public class OnClientStart {
//    @SubscribeEvent
//    public static void clientSetUp(FMLClientSetupEvent event){
//        event.enqueueWork(()->GlitchNoise.BADGE = GlitchNoise.createGlitchTexture(
//                Minecraft.getInstance().getTextureManager(),
//                AlphaBadgeItemBase.loc,
//                14, 14, 1, 1, 1,
//                GlitchNoise.random.nextLong()
//        ));
//    }
}
