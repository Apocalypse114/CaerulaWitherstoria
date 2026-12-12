package net.apocalypse.caerulawitherstoria.datagen;

import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.apocalypse.caerulawitherstoria.init.CWModEntities;
import net.mcreator.caerulaarbor.CaerulaUtil;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CWEntityTagProvider extends EntityTypeTagsProvider {
    public static final TagKey<EntityType<?>> SEABORN_BOSS = TagKey.create(
            Registries.ENTITY_TYPE,
            new ResourceLocation("caerula_arbor:bossoffspring"));;

    public CWEntityTagProvider(PackOutput pOutput,
                               CompletableFuture<HolderLookup.Provider> pProvider,
                               @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pProvider, CaerulaWitherstoriaMod.MODID, existingFileHelper);
    }

    public void addTags(HolderLookup.@NotNull Provider pProvider){
        this.tag(CaerulaUtil.Tags.SEABORNS).add(
                CWModEntities.PATH_SHAPER_SHAPER.get(),
                CWModEntities.CHITIN_GHAST.get()
        );
        this.tag(SEABORN_BOSS).add(
                CWModEntities.PATH_SHAPER_SHAPER.get(),
                CWModEntities.CHITIN_GHAST.get()
        );
    }
}
