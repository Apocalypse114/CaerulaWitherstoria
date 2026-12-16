package net.apocalypse.caerulawitherstoria.util;

import net.mcreator.caerulaarbor.procedures.MagicResisFuncProcedure;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;

public class DamageUtil {
    public static TagKey<DamageType> B_PROTECTION = MagicResisFuncProcedure.B_PROTECTION;
    public static TagKey<DamageType> IS_MAGIC = MagicResisFuncProcedure.IS_MAGIC;
    public static TagKey<DamageType> B_DEFENSE = MagicResisFuncProcedure.B_DEFENSE;

    @SuppressWarnings("BooleanMethodIsAlwaysInverted")
    public static boolean isCAReal(DamageSource source){
        return source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)
                || source.is(DamageTypeTags.BYPASSES_EFFECTS)
                || source.is(B_PROTECTION);
    }

    public static boolean isCAMagic(DamageSource source){
        return !isCAReal(source)
                && source.is(IS_MAGIC) && !source.is(DamageTypeTags.BYPASSES_ENCHANTMENTS);
    }

    public static boolean isCAPhysical(DamageSource source){
        return !isCAReal(source) && !isCAMagic(source) && !source.is(B_DEFENSE);
    }
}
