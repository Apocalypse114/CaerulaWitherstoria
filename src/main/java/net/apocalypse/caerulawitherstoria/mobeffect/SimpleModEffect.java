package net.apocalypse.caerulawitherstoria.mobeffect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

import java.util.function.Supplier;

public class SimpleModEffect extends MobEffect{
    public SimpleModEffect(MobEffectCategory pCategory, int pColor) {
        super(pCategory, pColor);
    }

    public static Supplier<MobEffect> beneficial(int color){
        return () -> new SimpleModEffect(MobEffectCategory.BENEFICIAL, color);
    }

    public static Supplier<MobEffect> harmful(int pColor){
        return () -> new SimpleModEffect(MobEffectCategory.HARMFUL, pColor);
    }
}
