package net.apocalypse.caerulawitherstoria.datagen;

import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(modid = CaerulaWitherstoriaMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        //generator.addProvider(event.includeServer(), new CWEntityTagProvider(packOutput, lookupProvider, existingFileHelper));
//        BlockTagsProvider provider = new CWBlocktagProvider(packOutput, lookupProvider, existingFileHelper);
//        generator.addProvider(true, provider);
//        generator.addProvider(true,
//                new CWItemtagProvider(packOutput, lookupProvider, provider.contentsGetter(), existingFileHelper));
        generator.addProvider(event.includeServer(), new CERecipeGen(packOutput));
    }
}
