package net.apocalypse.caerulawitherstoria.init;

import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.apocalypse.caerulawitherstoria.mobeffect.MagicalFragilityEffect;
import net.apocalypse.caerulawitherstoria.mobeffect.PhysicalFragilityEffect;
import net.apocalypse.caerulawitherstoria.mobeffect.SimpleModEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CWModEffects {
    public static final DeferredRegister<MobEffect> REGISTER = DeferredRegister.create(Registries.MOB_EFFECT, CaerulaWitherstoriaMod.MODID);
    public static final RegistryObject<MobEffect> PHYSICAL_FRAGILITY = REGISTER.register("physical_fragility", PhysicalFragilityEffect::new);
    public static final RegistryObject<MobEffect> MAGICAL_FRAGILITY = REGISTER.register("magical_fragility", MagicalFragilityEffect::new);
    public static final RegistryObject<MobEffect> VIOLET_PROTECTION = REGISTER.register("violet_protection", SimpleModEffect.beneficial(0x87456b));
}
