package net.apocalypse.caerulawitherstoria.datagen;

import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.apocalypse.caerulawitherstoria.compat.CuriosCompatUtil;
import net.mcreator.caerulaarbor.init.CaerulaArborModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.concurrent.CompletableFuture;

public class CWItemtagProvider extends ItemTagsProvider {

    public CWItemtagProvider(PackOutput pOutput,
                             CompletableFuture<HolderLookup.Provider> pLookupProvider,
                             CompletableFuture<TagLookup<Block>> pBlockTags,
                             @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, CaerulaWitherstoriaMod.MODID, existingFileHelper);
    }

    public static final TagKey<Item> mod_slot = ItemTags.create(new ResourceLocation(CuriosApi.MODID, CuriosCompatUtil.CW_SLOT));

    @Override
    public void addTags(HolderLookup.Provider pProvider) {
        this.tag(mod_slot).add(
                CaerulaArborModItems.MOIST_ECHO_SHARD.get(),
                CaerulaArborModItems.MOIST_DRAGON_HEART.get(),
                CaerulaArborModItems.MOIST_STAR.get()
        );
    }
}
