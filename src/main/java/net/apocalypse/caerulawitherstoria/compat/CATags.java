package net.apocalypse.caerulawitherstoria.compat;

import net.mcreator.caerulaarbor.CaerulaArborMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;

public class CATags {
    public static ResourceLocation caLoc(String path) {
        return new ResourceLocation(CaerulaArborMod.MODID, path);
    }
    public static final TagKey<EntityType<?>> INQUISITION = TagKey.create(Registries.ENTITY_TYPE, caLoc("inquisition"));
    public static final ResourceKey<DamageType> ISHMAEL_MAGIC = ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("caerula_arbor:ishmael_magic"));
}
