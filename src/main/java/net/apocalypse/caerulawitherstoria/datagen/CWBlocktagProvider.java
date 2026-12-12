package net.apocalypse.caerulawitherstoria.datagen;

import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CWBlocktagProvider extends BlockTagsProvider {
    public CWBlocktagProvider(PackOutput output,
                              CompletableFuture<HolderLookup.Provider> lookupProvider,
                              @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, CaerulaWitherstoriaMod.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {

    }
}
