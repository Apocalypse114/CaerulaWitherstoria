package net.apocalypse.caerulawitherstoria.mobeffect;

import net.apocalypse.caerulawitherstoria.init.CWParticleTypes;
import net.mcreator.caerulaarbor.item.AlchemyBaseItemItem;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class PhysicalFragilityEffect extends SimpleModEffect{
    public PhysicalFragilityEffect() {
        super(MobEffectCategory.HARMFUL, 0xc1be92);
    }

    @Override
    public boolean isDurationEffectTick(int pDuration, int pAmplifier) {
        return true;
    }

    @Override
    public void applyEffectTick(LivingEntity pLivingEntity, int pAmplifier) {
        super.applyEffectTick(pLivingEntity, pAmplifier);
        if (pLivingEntity.level() instanceof ServerLevel serverLevel && pLivingEntity.tickCount % 2 == 0){
            serverLevel.sendParticles(CWParticleTypes.PHYSICAL_FRAGILITY.get(),
                    pLivingEntity.getX(), pLivingEntity.getY() + 0.33, pLivingEntity.getZ(),
                    1, 0.75, 0.33, 0.75, 0.02);
        }
    }
}
