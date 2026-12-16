package net.apocalypse.caerulawitherstoria.init;

import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.apocalypse.caerulawitherstoria.mobeffect.SimpleModEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CWModEffects {
    public static final DeferredRegister<MobEffect> REGISTER = DeferredRegister.create(Registries.MOB_EFFECT, CaerulaWitherstoriaMod.MODID);

    public static final RegistryObject<MobEffect> PHYSICAL_FRAGILITY = REGISTER.register("physical_fragility", SimpleModEffect.harmful(0xc1be92));
}
