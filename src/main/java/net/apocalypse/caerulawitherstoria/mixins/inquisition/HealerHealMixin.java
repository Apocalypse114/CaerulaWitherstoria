package net.apocalypse.caerulawitherstoria.mixins.inquisition;

import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.apocalypse.caerulawitherstoria.util.InquisitionAlphaBadgeUtil;
import net.mcreator.caerulaarbor.procedures.SingleHealProcedure;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SingleHealProcedure.class)
public class HealerHealMixin {
    @Inject(method = "execute", at = @At("TAIL"), remap = false)
    private static void healAttack(LevelAccessor world, Entity entity, Entity obj, double num, double perc, CallbackInfo ci){
        if (entity instanceof TamableAnimal animal && animal instanceof IAlphaInquisition alphaInquisition
                && obj instanceof LivingEntity target){
            int l = alphaInquisition.caWitherstoria$getAlphaBadgeLevel();
            if (l > 0) {
                InquisitionAlphaBadgeUtil.handleHealerHeal(animal, target, l == 1? 0.4f: 0.8f);
                if (l > 1) {
                    InquisitionAlphaBadgeUtil.healerAttack(animal, target, (float) num);
                }
            }
        }
    }
}
