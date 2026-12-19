package net.apocalypse.caerulawitherstoria.mixins.inquisition;

import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.apocalypse.caerulawitherstoria.init.CWModEffects;
import net.mcreator.caerulaarbor.entity.IshmaelEntity;
import net.mcreator.caerulaarbor.procedures.IshmaelAttackProcedure;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(IshmaelAttackProcedure.class)
public class IshmaelAttackMixin {
    @Inject(method = "execute", at = @At("HEAD"), remap = false)
    private static void ishmaelAttack(LevelAccessor world, double x, double y, double z, Entity entity, Entity target, CallbackInfo ci){
        if (entity instanceof IshmaelEntity animal && animal instanceof IAlphaInquisition alphaInquisition
                && target instanceof LivingEntity living){
            int l = alphaInquisition.caWitherstoria$getAlphaBadgeLevel();
            if (l > 0) {
                if (animal.getRandom().nextFloat() < (l == 1 ? 0.6f : 99)) {
                    animal.getEntityData().set(IshmaelEntity.DATA_CHARGED_SPELL, animal.getEntityData().get(IshmaelEntity.DATA_CHARGED_SPELL) + 1);
                }
                int amplifier = animal.getEntityData().get(IshmaelEntity.DATA_CHARGED_SPELL);
                if (amplifier > 0) {
                    amplifier *= (l == 1 ? 2 : 3);
                    living.addEffect(new MobEffectInstance(CWModEffects.MAGICAL_FRAGILITY.get(), 100, amplifier - 1));
                }
            }
        }
    }
}
