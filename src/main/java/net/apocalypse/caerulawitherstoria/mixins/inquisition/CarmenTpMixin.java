package net.apocalypse.caerulawitherstoria.mixins.inquisition;

import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.apocalypse.caerulawitherstoria.util.InquisitionAlphaBadgeUtil;
import net.mcreator.caerulaarbor.entity.SaintCarmenEntity;
import net.mcreator.caerulaarbor.init.CaerulaArborModMobEffects;
import net.mcreator.caerulaarbor.procedures.AddLivingBarrierProcedure;
import net.mcreator.caerulaarbor.procedures.CarmenTeleportProcedure;
import net.mcreator.caerulaarbor.procedures.SingleHealProcedure;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CarmenTeleportProcedure.class)
public class CarmenTpMixin {
    @Inject(method = "execute", at = @At("HEAD"), remap = false)
    private static void carmenTp(LevelAccessor world, double x, double y, double z, Entity entity, CallbackInfo ci){
        if (entity instanceof SaintCarmenEntity animal && animal instanceof IAlphaInquisition alphaInquisition){
            int l = alphaInquisition.caWitherstoria$getAlphaBadgeLevel();
            if (l > 1) {
                AddLivingBarrierProcedure.execute(entity, animal.getMaxHealth() * 0.4);
                animal.addEffect(new MobEffectInstance(CaerulaArborModMobEffects.ADD_ATTACK_PERCLY.get(),
                        60, 4, false, false));
            }
        }
    }
}
