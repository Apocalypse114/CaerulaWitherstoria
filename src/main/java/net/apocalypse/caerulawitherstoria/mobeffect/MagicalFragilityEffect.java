package net.apocalypse.caerulawitherstoria.mobeffect;

import net.apocalypse.caerulawitherstoria.init.CWParticleTypes;
import net.mcreator.caerulaarbor.item.EnchantedEmeraldTreatyItem;
import net.mcreator.caerulaarbor.item.TreatyNetheriteItem;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;

public class MagicalFragilityEffect extends SimpleModEffect{
    public MagicalFragilityEffect() {
        super(MobEffectCategory.HARMFUL, 0xba92c1);
    }

    @Override
    public boolean isDurationEffectTick(int pDuration, int pAmplifier) {
        return true;
    }

    @Override
    public void applyEffectTick(LivingEntity pLivingEntity, int pAmplifier) {
        super.applyEffectTick(pLivingEntity, pAmplifier);
        if (pLivingEntity.level() instanceof ServerLevel serverLevel && pLivingEntity.tickCount % 2 == 0){
            serverLevel.sendParticles(CWParticleTypes.MAGICAL_FRAGILITY.get(),
                    pLivingEntity.getX(), pLivingEntity.getY() + 0.33, pLivingEntity.getZ(),
                    1, 0.75, 0.33, 0.75, 0.02);
        }
    }
}
