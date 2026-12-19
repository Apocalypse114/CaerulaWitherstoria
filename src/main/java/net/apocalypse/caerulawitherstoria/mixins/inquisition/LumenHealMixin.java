package net.apocalypse.caerulawitherstoria.mixins.inquisition;

import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.apocalypse.caerulawitherstoria.util.InquisitionAlphaBadgeUtil;
import net.mcreator.caerulaarbor.procedures.LumenSingleHealProcedure;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LumenSingleHealProcedure.class)
public class LumenHealMixin {

    @Inject(method = "execute", at = @At("TAIL"), remap = false)
    private static void lumenHeal(LevelAccessor world, Entity entity, Entity obj, boolean square, double num, CallbackInfo ci){
        if (entity instanceof TamableAnimal animal && animal instanceof IAlphaInquisition alphaInquisition
                && obj instanceof LivingEntity target){
            int l = alphaInquisition.caWitherstoria$getAlphaBadgeLevel();
            if (l > 0) {
                if (square) InquisitionAlphaBadgeUtil.handleLumenCommonHeal(alphaInquisition, target, (float) num);
                else InquisitionAlphaBadgeUtil.handleLumenSkillHeal(alphaInquisition, target, (float) num);
            }
        }
    }
}
