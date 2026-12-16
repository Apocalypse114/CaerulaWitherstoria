package net.apocalypse.caerulawitherstoria.mobeffect;

import net.mcreator.caerulaarbor.init.CaerulaArborModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

import java.util.function.Supplier;

public class SimpleModEffect extends MobEffect{
    public SimpleModEffect(MobEffectCategory pCategory, int pColor) {
        super(pCategory, pColor);
    }

    public static Supplier<MobEffect> harmful(int pColor){
        return () -> new SimpleModEffect(MobEffectCategory.HARMFUL, pColor);
    }
}
